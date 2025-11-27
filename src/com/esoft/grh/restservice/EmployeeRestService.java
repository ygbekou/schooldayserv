/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.grh.dao.AvantageValueDao;
import com.esoft.grh.service.EmployeeService;
import com.esoft.model.grh.AccountNumber;
import com.esoft.model.grh.Avantage;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Civility;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.PaySlipHisory;
import com.esoft.model.grh.Periode;
import com.esoft.model.grh.SocietyBank;
import com.esoft.model.grh.TeacherType;
import com.esoft.model.kiosk.EmployeeKiosk;
import com.esoft.model.grh.EmployeeDocumentType;
import com.esoft.model.grh.EmployeeType;
import com.esoft.model.grh.LetterContent;
import com.esoft.model.grh.LetterContentVo;
import com.esoft.model.grh.LetterNumeroRef;
import com.esoft.model.grh.LetterObject;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
//import com.esoft.vo.EmployeePeriode;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.Course;
import com.esoft.model.Parameter;
import com.esoft.model.Report;
import com.esoft.model.SchoolYear;
import com.esoft.model.Teacher;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.User;
import com.esoft.util.Constants;
import com.esoft.util.ReportParam;
import com.esoft.vo.RunReportVO;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.ServletContext;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author kpizia
 */
@RestController
@RequestMapping("/service/Employee")
public class EmployeeRestService {

	private static final Logger LOGGER = Logger.getLogger(EmployeeRestService.class);

	@Autowired
	BaseService baseService;

	@Autowired
	ServletContext context;

	@Autowired
	@Qualifier(value = "employeeService")
	private EmployeeService service;
	

	@Autowired
	UserService userService;
	
	@Autowired
	AvantageValueDao avt;

	/*
	 * @RequestMapping(value = "/save", method = RequestMethod.POST, headers =
	 * "Accept=application/json") public @ResponseBody Employee save(@RequestBody
	 * Employee employee) { LOGGER.info("Saving Employee:" + employee); try {
	 * baseService.save(employee); LOGGER.info("Employee saved:" + employee); }
	 * catch (Exception e) { e.printStackTrace(); } finally { return employee; } }
	 */
	@RequestMapping(value = "/avt", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AvantageValue> getAv(@RequestBody Employee employee) {
		return avt.findActiveAvantageValueByEmploye(employee);
	}
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Employee save(@RequestBody Employee employee) {
		LOGGER.info("Saving Employee or Teacher:" + employee);
		Boolean newUser = false;
		Teacher teacher=null;
		try {
			if (employee.getMatricule() == null) {
				try {
					
					// S'il s'agit d'un étudiant et d'un personnel permanent ou un contractuel ou un stagiaire - 08/2022 - Adébayor
					Boolean predicatEtudiantPersonnel = employee.getUser().getRole() == 3 && 
						(
							employee.getEmployeeType().equals(EmployeeType.PERSONNEL) || 
							employee.getEmployeeType().equals(EmployeeType.CONTRACTUEL) || 
							employee.getEmployeeType().equals(EmployeeType.STAGIAIRE)
						);

					// Si c'est un personnel
					if (employee.getUser().getRole() == (short) 15 || employee.getUser().getRole() == (short) 8 || 
							employee.getUser().getRole() == (short) 9 || employee.getUser().getRole() == (short) 10 || 
							employee.getUser().getRole() == (short) 11 || 
							predicatEtudiantPersonnel
					) {
						
						this.saveNouvelEmploye(employee);
						
					} 
					// Si c'est un enseignant
					else {
						
						/* 
						 * S'il s'agit d'un étudiant et d'un enseignant externe
						 * Pas besoin d'utiliser ce prédicat pour le moment
						 * 08/2022 - Adébayor
						 */
						// Boolean predicatEtudiantEnseignantExterne = employee.getUser().getRole() == 3 && employee.getEmployeeType().equals(EmployeeType.EXTERNE);
								
						if (employee.getEmployeeType().equals(EmployeeType.EXTERNE)) {
							
							this.saveNouvelEnseignantExterne(employee);

						} else {
							
							this.saveNouvelEnseignantInterne(employee);
							
						}
					}

					newUser = true;

				} catch (Exception e) {
					e.printStackTrace();
				}
				
				
				/* Génération et activation du kioskCardNumber pour un nouvel employé ou 
				 * lors de l'activation d'un employé existant (il aura un kioskCardNumber désactivé) - Ajouté le 12052020 - Adébayor */
				if (newUser || employee.getStatus() == (short) 1) {
					this.generateEmployeeKioskCardNumber(employee);
				}
				/* Désactivation du kioskCardNumber lors de la désactivation d'un employé existant - Ajouté le 12052020 - Adébayor */
				else {
					this.manageEmployeeKioskCardNumber(employee, (short) 0);
				}
			}else {
				//La modification

				System.out.println("Modification");
				
				// Commenté par Adébayor - 08/2022
				// Cette action devrait être fait dans le if
				//baseService.save(employee);
				
				if (employee.getUser().getRole() == (short) 15 
						/* Condition du if complètée par Adébayor - 08/2022 */
						|| employee.getUser().getRole() == (short) 8 || 
						employee.getUser().getRole() == (short) 9 || employee.getUser().getRole() == (short) 10 || 
						employee.getUser().getRole() == (short) 11) {
					
					this.modifierEmploye(employee);
					
				} else {
					if (employee.getEmployeeType().equals(EmployeeType.EXTERNE)) {
						
						this.modifierEnseignantExterne(employee);

					} else {

						this.modifierEnseignantInterne(employee);
						
					}
				}
			}

			/*
			 * GÃ©nÃ©ration des diffÃ©rents documents de l'employÃ© pour un nouvel employÃ©
			 */

			if (newUser) {
				
				this.enregistrementDocumentsNouvelEmployee(employee);
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return employee;
		}
	}
	
	/* Déplacements des codes de save() dans des fonctions 08/2022 - Adébayor */
	
	public void saveNouvelEmploye(Employee employee) {
		
		User user = employee.getUser();
		user.setStatus(employee.getStatus());
		employee = updateEmployee(employee);
//		employee.setEmployeeType(EmployeeType.PERSONNEL);
		employee.setMatricule(baseService.generateMatricule(Employee.class,
				user.getFirstName(), user.getLastName(),
				user.getBirthDate(), user.getRole()));
								
		// Ne pas faire la mise à jour dans USERS si le personnel provient d'un étudiant actif 08/2022 - Adébayor
		if( !(employee.getUser().getRole() == 3 && employee.getUser().getStatus() == 1) ) {
			
			// Gestion temporaire de mot de passe
			if(user.getPassword() == null) {
				User oldUser = (User) userService.getById(User.class, user.getId());
				user.setPassword(oldUser.getPassword());
			}
			
			baseService.save(user);
			LOGGER.info("User saved:" + user);
			
		}

		employee.setUser(user);

		baseService.save(employee);
		LOGGER.info("Employee saved:" + employee);
		
	}
	
	public void saveNouvelEnseignantExterne(Employee employee) {
		
		Teacher teacher=null;
		
		User user = employee.getUser();
		user.setStatus(employee.getStatus());

		teacher = copyTeacher(employee);
		teacher.setTeacherType(TeacherType.EXTERNE);
		teacher.setMatricule(baseService.generateMatricule(Employee.class, user.getFirstName(),
				user.getLastName(), user.getBirthDate(), user.getRole()));

		// Ne pas faire la mise à jour dans USERS si le personnel provient d'un étudiant actif 08/2022 - Adébayor
		if( !(employee.getUser().getRole() == 3 && employee.getUser().getStatus() == 1) ) {

			// Gestion temporaire de mot de passe
			if(user.getPassword() == null) {
				User oldUser = (User) userService.getById(User.class, user.getId());
				user.setPassword(oldUser.getPassword());
			}
			
			baseService.save(user);
			LOGGER.info("User saved:" + user);
			
		}

		teacher.setUser(user);
		baseService.save(teacher);
		LOGGER.info("Teacher saved:" + teacher);
		
	}
	
	public void saveNouvelEnseignantInterne(Employee employee) {
		
		Teacher teacher=null;
		
		User user = employee.getUser();
		user.setStatus(employee.getStatus());

		teacher = copyTeacher(employee);
		teacher.setTeacherType(TeacherType.INTERNE);
		teacher.setMatricule(baseService.generateMatricule(Employee.class, user.getFirstName(),
				user.getLastName(), user.getBirthDate(), user.getRole()));
		
		System.out.println("Avant :" + employee.toString());
		employee = updateEmployee(employee);
		System.out.println("Apres" + employee.toString());
		employee.setEmployeeType(EmployeeType.INTERNE);
		employee.setMatricule(baseService.generateMatricule(Employee.class, user.getFirstName(),
				user.getLastName(), user.getBirthDate(), user.getRole()));


		// Ne pas faire la mise à jour dans USERS si le personnel provient d'un étudiant actif 08/2022 - Adébayor
		if( !(employee.getUser().getRole() == 3 && employee.getUser().getStatus() == 1) ) {

			// Gestion temporaire de mot de passe
			if(user.getPassword() == null) {
				User oldUser = (User) userService.getById(User.class, user.getId());
				user.setPassword(oldUser.getPassword());
			}
			
			baseService.save(user);
			LOGGER.info("User saved:" + user);
			
		}

		teacher.setUser(user);
		baseService.save(teacher);
		LOGGER.info("Teacher saved:" + teacher);

		employee.setUser(user);
		baseService.save(employee);
		LOGGER.info("Employee saved:" + employee);
		
	}
	
	public void modifierEmploye(Employee employee) {
		
		baseService.save(employee);
		LOGGER.info("Employee saved:" + employee);
		
	}
	
	public void modifierEnseignantExterne(Employee employee) {
		
		Teacher teacher=null;
		
		teacher = copyTeacher(employee);
		teacher.setTeacherType(TeacherType.EXTERNE);

		baseService.save(teacher);
		LOGGER.info("Teacher saved:" + teacher);
		
	}
	
	public void modifierEnseignantInterne(Employee employee) {
		
		Teacher teacher=null;
		
		teacher = copyTeacher(employee);
		teacher.setTeacherType(TeacherType.INTERNE);
		
		System.out.println("Avant :" + employee.toString());
		employee = updateEmployee(employee);
		System.out.println("Apres" + employee.toString());
		employee.setEmployeeType(EmployeeType.INTERNE);

		baseService.save(teacher);
		LOGGER.info("Teacher saved:" + teacher);

		baseService.save(employee);
		LOGGER.info("Employee saved:" + employee);
		
	}
	
	public void enregistrementDocumentsNouvelEmployee (Employee employee) {
		
		List<EmployeeDocumentType> employeeDocumentTypes = null;

		employeeDocumentTypes = (List) baseService.findByColumn(EmployeeDocumentType.class, "status", (short) 1);

		if (employeeDocumentTypes.size() > 0 && (employee.getId()!=null)) {
			for (EmployeeDocumentType employeeDocumentType : employeeDocumentTypes) {
				EmployeeDocument employeeDocument = new EmployeeDocument();
				employeeDocument.setEmployee(employee);
				employeeDocument.setEmployeeDocumentType(employeeDocumentType);
				employeeDocument.setCreateDate(new Date());
				baseService.save(employeeDocument);
			}
		}
		
	}
	
	/* FIN - Déplacements des codes de save() dans des fonctions 08/2022 - Adébayor */
	
	
	
	/* Ajoutés le 12052020 - Adébayor */
	
	public EmployeeKiosk generateEmployeeKioskCardNumber(Employee employee) {
		EmployeeKiosk employeeKiosk = new EmployeeKiosk();
		
		employeeKiosk.setEmployee(employee);
		employeeKiosk.setKioskCardNumber(employee.getMatricule() + "-" + System.currentTimeMillis());
		employeeKiosk.setStatus((short) 1);
		
		try {
			baseService.save(employeeKiosk);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return employeeKiosk;
	}
	
	public void manageEmployeeKioskCardNumber(Employee employee, Short status) {
		EmployeeKiosk employeeKiosk = (EmployeeKiosk) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(EmployeeKiosk.class, "employee", employee.getId());
		
		employeeKiosk.setStatus(status);
		employeeKiosk.setModDate(new Date());
		
		try {
			baseService.save(employeeKiosk);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@RequestMapping(value = "/desactivateAndGenerateNewEmployeeKioskCardNumber", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody EmployeeKiosk desactivateAndGenerateNewEmployeeKioskCardNumber(@RequestBody Employee employee) {
		LOGGER.info("Desactivation and generation new employee kiosk card number for : " + employee);
		
		this.manageEmployeeKioskCardNumber(employee, (short) 0);
		
		return this.generateEmployeeKioskCardNumber(employee);
		
	}

	@RequestMapping(value = "/getActiveEmployeeKiosk", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody EmployeeKiosk getActiveEmployeeKioskCardNumber(@RequestBody Employee employee) {
		EmployeeKiosk employeeKiosk = null;
		
		try {
			employeeKiosk = (EmployeeKiosk) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(EmployeeKiosk.class, "employee", employee.getId());
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return employeeKiosk == null ? new EmployeeKiosk() : employeeKiosk;
	}
	
	/* Fin Ajouts du 12052020 - Adébayor */

	private Teacher copyTeacher(Employee employee) {
		User user = employee.getUser();
		Teacher teacher = new Teacher();
		teacher.setFirstName(user.getFirstName());
		teacher.setLastName(user.getLastName());
		teacher.setMiddleName(user.getMiddleName());
		teacher.setStatus(employee.getStatus());
		teacher.setDepartment(employee.getDepartment() != null ? employee.getDepartment() : null);
		teacher.setPosition(employee.getPosition() != null ? employee.getPosition() : null);
		teacher.setLevel(employee.getLevel() != null ? employee.getLevel() : null);
		return teacher;
	}

	private Employee updateEmployee(Employee employee) {
		User user = employee.getUser();
		employee.setFirstName(user.getFirstName());
		employee.setLastName(user.getLastName());
		employee.setMiddleName(user.getMiddleName());
		return employee;
	}

//    private Employee copyEmployee(User user) {	
//		Employee employee=new Employee();
//		employee.setFirstName(user.getFirstName());
//		employee.setLastName(user.getLastName());
//		employee.setMiddleName(user.getMiddleName());
//		employee.setStatus(user.getStatus());
//		return employee;
//   }

//    private Teacher copyEmployee(Employee employee) {
//    	
//		Teacher teacher=new Teacher();
//		teacher.setFirstName(employee.getFirstName());
//		teacher.setLastName(employee.getLastName());
//		teacher.setStatus(employee.getStatus());
//		teacher.setMiddleName(employee.getMiddleName());
//		teacher.setDepartment(employee.getDepartment()!=null?employee.getDepartment():null);
//		teacher.setPosition(employee.getPosition()!=null?employee.getPosition():null);
//		teacher.setUser(employee.getUser()!=null?employee.getUser():null);
//		return teacher;
//    }

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Employee employee) {
		LOGGER.info("Deleting Employee:" + employee);
		String ret = "Success";
		try {
			baseService.delete(employee);
			LOGGER.info("Employee deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Employee> getAll() {
		System.out.println("Les employes");
		LOGGER.info("Employee list Requested");
		List<Employee> retList = (List) baseService.loadAll(Employee.class);
		return retList;
	}

//    @RequestMapping(value = "/calculateEmpPeriodPaySlip", method = RequestMethod.POST, headers = "Accept=application/json")
//    public @ResponseBody PaySlip calculateEmployePaySlip(@RequestBody EmployeePeriode employeePeriode) {
//    	LOGGER.info("Calculate Employe PaySlip");
//    	return this.service.calculateEmployePaySlip(employeePeriode);
//    }

	@RequestMapping(value = "/calculateAllEmpPeriodPaySlip", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<PaySlip> calculateEmployePaySlip(@RequestBody Periode periode) {
		LOGGER.info("Calculate Employe PaySlip");
		return this.service.calculateAllEmployeePaySlip(periode);
	}

	@RequestMapping(value = "/calculateActiveEmpPeriodPaySlipAndReturnTheirReport", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Map<String, String> calculateActiveEmpPeriodPaySlipAndReturnTheirReport(@RequestBody PaySlip paySlip) {
		LOGGER.info("Calculate Employe PaySlip");

		List<PaySlip> paySlips = null;
		List<Report> reports = null;
		String reportName = null;

		Map<String, String> codeAndReportsName = new HashMap<>();

		try {
			paySlips = this.service.calculateAllEmployeePaySlip(paySlip.getPeriode(), paySlip.getPaiementMode());

			/* Génération des états */
			codeAndReportsName.put("RGB", this.printRecapitulatifGlobalVirementSalaireParBanque(paySlip.getPeriode()));
			codeAndReportsName.put("RB", this.printRecapitulatifVirementSalaireParBanque(paySlip.getPeriode()));
			codeAndReportsName.put("RE", this.printRecapitulatifVirementSalaireParEmployee(paySlip.getPeriode()));
			codeAndReportsName.put("RPS", this.printPaySlipAllEmployee(paySlip.getPeriode()));
			codeAndReportsName.put("SPPS", this.printServiceProviderPay(paySlip.getPeriode()));
		} catch (Exception e) {
			System.out.println("ERREUR " + e.getMessage());
		}

		// return reportName;
		System.out.println(codeAndReportsName);
		return codeAndReportsName;
	}
	
	/* Modification des informations sur une paie */
	@RequestMapping(value = "/calculateActiveEmpPeriodPaySlipAndReturnPaySlipHistory", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PaySlipHisory calculateActiveEmpPeriodPaySlipAndReturnPaySlipHistory(@RequestBody PaySlipHisory paySlipHistory) {
		LOGGER.info("Calculate Employe PaySlipHisory");
		
		System.out.println(paySlipHistory);

		//try {
			//S'il s'agit de la modification d'une paie
			if(paySlipHistory.getId() !=null) {
				//paySlipHistory = this.service.updateCalculateAllEmployeePaySlipAndReturnPaySlipHistory(paySlipHistory);
				paySlipHistory = this.service.updateCalculateAllEmployeePaySlipAndReturnPaySlipHistoryByDeleteAndCreate(paySlipHistory);
			}
			//S'il s'agit d'une nouvelle paie
			else {
				//paySlipHistory = this.service.calculateAllEmployeePaySlipAndReturnPaySlipHistory(paySlipHistory.getPeriode(), paySlipHistory.getPaiementMode());
				paySlipHistory = this.service.createAllEmployeePaySlipAndReturnPaySlipHistory(paySlipHistory);
			}
			
		//} catch (Exception e) {
			//System.out.println("ERREUR " + e.getMessage());
		//}

		return paySlipHistory;
	}

	@RequestMapping(value = "/calculateActiveEmpPeriodPaySlip", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<PaySlip> calculateEmployePaySlipByPeriodAndPaiementMode(@RequestBody PaySlip paySlip) {
		LOGGER.info("Calculate Employe PaySlip");
		return this.service.calculateAllEmployeePaySlip(paySlip.getPeriode(), paySlip.getPaiementMode());
	}

	@RequestMapping(value = "/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Employee getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Employee Requested for id: " + userId);
		Employee employee = (Employee) baseService.findByParents(Employee.class, "user", userId, null, null);
		if (employee == null) {
			employee = new Employee();
			employee.setUser(new User());
		}
		return employee;
	}

	@RequestMapping(value = "/getByUser", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Employee getByUser(@RequestBody User user) {
		LOGGER.info("Employee Requested for id: " + user.getId());
		System.out.println("Employee Requested for id: " + user.getId());
		Employee employee = (Employee) baseService.findByParents(Employee.class, "user", user.getId(), null, null);
		if (employee == null) {
			employee = new Employee();
			employee.setUser(user);
		}
		return employee;
	}

	@RequestMapping(value = "/getDocuments/{employeeId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<EmployeeDocument> getDocuments(@PathVariable("employeeId") Long employeeId) {
		LOGGER.info("Employee document list Requested for employee/status: " + employeeId);
		List<EmployeeDocument> empDocs = new ArrayList<>();
		List<EmployeeDocument> employeeDocuments = (List) baseService.loadAllByColumn(EmployeeDocument.class,"employee.id", employeeId);
		if(employeeDocuments.size()>0){
			for(EmployeeDocument ed:employeeDocuments){
				if(ed.getAnotherDocument()==0)
					empDocs.add(ed);
			}
		}
		return empDocs;
	}

	@RequestMapping(value = "/deleteDocument/{employeeDocumentId}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteDocument(@PathVariable("employeeDocumentId") Long employeeDocumentId) {
		LOGGER.info("delete Employee Document: " + employeeDocumentId);
		try {
			EmployeeDocument employeeDocument = (EmployeeDocument) baseService.getById(EmployeeDocument.class,
					employeeDocumentId);
			new File(Constants.PIC_FOLDER + File.separator + employeeDocument.getFileName()).delete();
			employeeDocument.setFileName(null);
			baseService.save(employeeDocument);
			return "Success";
		} catch (Exception e) {
			return "Failure";
		}
	}

	/*
	 * Génération de la carte d'un employé
	 */
	@RequestMapping(value = "/printCard", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printCard(@RequestBody String matricule) {
		LOGGER.info("getTuitionList:" + matricule);
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("matricule");
			p.setValue(matricule);
			parameters.add(p); 
			runReport.setParameters(parameters);
			runReport.setReportName("idcardEmployee");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération de tous les documents de paie pour une période
	 */
	@RequestMapping(value = "/printAllDocuments", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Map<String, String> printAllDocuments(@RequestBody Periode periode) {
		LOGGER.info("printAllDocuments");
		
		Map<String, String> codeAndReportsName = new HashMap<>();

		try {
			/* Génération des états */
			codeAndReportsName.put("RGB", this.printRecapitulatifGlobalVirementSalaireParBanque(periode));
			codeAndReportsName.put("RB", this.printRecapitulatifVirementSalaireParBanque(periode));
			codeAndReportsName.put("RE", this.printRecapitulatifVirementSalaireParEmployee(periode));
			codeAndReportsName.put("RPS", this.printPaySlipAllEmployee(periode));
			codeAndReportsName.put("SPPS", this.printServiceProviderPay(periode));
			codeAndReportsName.put("FDP", this.printFicheDePaie(periode));
		} catch (Exception e) {
			System.out.println("ERREUR " + e.getMessage());
		}

		System.out.println(codeAndReportsName);
		return codeAndReportsName;
	}

	/*
	 * Génération du bulletin de paie d'un employé pour une période
	 */
	@RequestMapping(value = "/printPaySlip", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printPaySlip(@RequestBody PaySlip paySlip) {
		LOGGER.info("printPaySlip:" + paySlip.getEmployee().getMatricule());
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("matricule");
			System.out.println(paySlip.getEmployee().getMatricule());
			p.setValue(paySlip.getEmployee().getMatricule());
			parameters.add(p);

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("paySlip");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération du bulletin de paie de tous les employés pour une période
	 */
	@RequestMapping(value = "/printPaySlipAllEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printPaySlipAllEmployee(@RequestBody Periode periode) {
		LOGGER.info("printPaySlipAllEmployee");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(periode.getStartDate());
			p2.setValue(simpleDateFormat.format(periode.getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(periode.getEndDate());
			p3.setValue(simpleDateFormat.format(periode.getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("paySlipForAllActiveEmployees");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/*
	 * Génération de la paie des consultants pour une période
	 */
	@RequestMapping(value = "/printServiceProviderPay", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printServiceProviderPay(@RequestBody Periode periode) {
		LOGGER.info("printServiceProviderPay");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(periode.getStartDate());
			p2.setValue(simpleDateFormat.format(periode.getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(periode.getEndDate());
			p3.setValue(simpleDateFormat.format(periode.getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("serviceProviderPay1");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/*
	 * Génération de la fiche de paie pour une période
	 */
	@RequestMapping(value = "/printFicheDePaie", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printFicheDePaie(@RequestBody Periode periode) {
		LOGGER.info("printFicheDePaie");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(periode.getStartDate());
			p2.setValue(simpleDateFormat.format(periode.getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(periode.getEndDate());
			p3.setValue(simpleDateFormat.format(periode.getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatRecapitulatifVirementSalaireFicheDePaie");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}


	/*
	 * Génération de l'état global du virement de salaire par banque
	 */
	@RequestMapping(value = "/printRecapitulatifGlobalVirementSalaireParBanque", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printRecapitulatifGlobalVirementSalaireParBanque(@RequestBody Periode periode) {
		LOGGER.info("printRecapitulatifGlobalVirementSalaireParBanque");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(periode.getStartDate());
			p2.setValue(simpleDateFormat.format(periode.getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(periode.getEndDate());
			p3.setValue(simpleDateFormat.format(periode.getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatRecapitulatifGlobalVirementSalaireParBanque");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération de l'état récapitulatif du virement de salaire par banque
	 */
	@RequestMapping(value = "/printRecapitulatifVirementSalaireParBanque", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printRecapitulatifVirementSalaireParBanque(@RequestBody Periode periode) {
		LOGGER.info("printRecapitulatifGlobalVirementSalaireParBanque");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(periode.getStartDate());
			p2.setValue(simpleDateFormat.format(periode.getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(periode.getEndDate());
			p3.setValue(simpleDateFormat.format(periode.getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatRecapitulatifVirementSalaireParBanque");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération de l'état récapitulatif du virement de salaire par employé
	 */
	@RequestMapping(value = "/printRecapitulatifVirementSalaireParEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printRecapitulatifVirementSalaireParEmployee(@RequestBody Periode periode) {
		LOGGER.info("printRecapitulatifVirementSalaireParEmployee");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(periode.getStartDate());
			p2.setValue(simpleDateFormat.format(periode.getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(periode.getEndDate());
			p3.setValue(simpleDateFormat.format(periode.getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatRecapitulatifVirementSalaireParEmployee");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public @ResponseBody Report reportPaySlipAllEmployee(PaySlip paySlip) {
		Report report = new Report();

		report.setName(this.printPaySlipAllEmployee(paySlip.getPeriode()));

		report.setDescription("Télécharger les bulletins de paie");

		System.out.println("Téléchargement des bulletins de paie " + report.getName() + " " + report.getDescription());

		return report;
	}

	public @ResponseBody Report reportRecapitulatifGlobalVirementSalaireParBanque(PaySlip paySlip) {
		Report report = new Report();

		report.setName(this.printRecapitulatifGlobalVirementSalaireParBanque(paySlip.getPeriode()));

		report.setDescription("Télécharger le récapitulatif Global de virement de salaire par banque");

		System.out.println("Téléchargement le récapitulatif Global de virement de salaire par banque "
				+ report.getName() + " " + report.getDescription());

		report.setId((long) 1);

		return report;
	}

	public @ResponseBody Report reportRecapitulatifVirementSalaireParBanque(PaySlip paySlip) {
		Report report = new Report();

		report.setName(this.printRecapitulatifVirementSalaireParBanque(paySlip.getPeriode()));

		report.setDescription("Télécharger le récapitulatif de virement de salaire par banque");

		System.out.println("Téléchargement le récapitulatif de virement de salaire par banque " + report.getName() + " "
				+ report.getDescription());

		return report;
	}

	public @ResponseBody Report reportRecapitulatifVirementSalaireParEmployee(PaySlip paySlip) {
		Report report = new Report();

		report.setName(this.printRecapitulatifVirementSalaireParEmployee(paySlip.getPeriode()));

		report.setDescription("Télécharger le récapitulatif de virement de salaire par employé");

		System.out.println("Téléchargement le récapitulatif de virement de salaire par employé " + report.getName()
				+ " " + report.getDescription());

		return report;
	}

	/*
	 * Génération de l'état honoraire d'un enseignant pour une période
	 */
	@RequestMapping(value = "/printEtatHonoraiePeriodTeacher", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatHonoraiePeriodTeacher(@RequestBody PaySlip paySlip) {
		LOGGER.info("printEtatHonoraiePeriodTeacher : " + paySlip.getEmployee().getMatricule());
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("matricule");
			System.out.println(paySlip.getEmployee().getMatricule());
			p.setValue(paySlip.getEmployee().getMatricule());
			parameters.add(p);

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatHonoraireIndividuelEnseignant");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	@RequestMapping(value = "/printEtatPaieTeachersMonth", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatPaieTeachersMonth(@RequestBody ReportParam param) {
	//public @ResponseBody String printEtatHonoraieMonthlyTeacher(@RequestParam(value="yearId", required=false) String yearId,@RequestParam(value="monthId", required=false) String monthId) {
		//LOGGER.info("printEtatHonoraiePeriodTeacher : " + paySlip.getEmployee().getMatricule());
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("matricule");

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");

			Parameter p2 = new Parameter();
			p2.setName("yearId");
			p2.setValue(param.getYearId());
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("monthId");
			p3.setValue(param.getMonthId());
			parameters.add(p3);
			
			Parameter p4 = new Parameter();
			p4.setName("matricule");
			p4.setValue(param.getMatricule());
			parameters.add(p4);

			runReport.setParameters(parameters);
			runReport.setReportName(param.getReportName());
			
			//Update timesheet entry details
//			17-05-2022
			//01-06-2022 adabounou
			this.recaclculTimeSheetEntryDetailHorus(parameters);
			
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/* 29-12-2024
	 *  Reccupérerations des heures éffectuées par les enseignants Externe entre 2 dates
	 *  
	 *  Fred DJAOURA
	 * */
	
	@RequestMapping(value = "/printEtatPaieTeachersMonthNew", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatPaieTeachersMonth(@RequestBody PaySlip paySlip) {
	
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName(paySlip.getReportName());
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}




	/*
	 * Génération de l'état honoraire détaillé par type d'enseignants pour une
	 * période
	 */
	@RequestMapping(value = "/printEtatHonoraiePeriodTypeTeachers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatHonoraiePeriodTypeTeachers(@RequestBody PaySlip paySlip) {
		LOGGER.info("printEtatHonoraiePeriodTypeTeachers");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("teacherType");
			/*
			 * Le type d'enseignant a été mappé dans le matricule de l'objet paySlip au
			 * niveau du Frontend
			 */
			System.out.println(paySlip.getEmployee().getMatricule());
			p.setValue(paySlip.getEmployee().getMatricule());
			parameters.add(p);

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatHonorairesTypeEnseignant");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération de l'état honoraire récapitulatif par type d'enseignants pour une
	 * période
	 */
	@RequestMapping(value = "/printEtatHonoraieRecapitulatifPeriodTypeTeachers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatHonoraieRecapitulatifPeriodTypeTeachers(@RequestBody PaySlip paySlip) {
		LOGGER.info("printEtatHonoraiePeriodTypeTeachers");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("teacherType");
			/*
			 * Le type d'enseignant a été mappé dans le matricule de l'objet paySlip au
			 * niveau du Frontend
			 */
			System.out.println(paySlip.getEmployee().getMatricule());
			p.setValue(paySlip.getEmployee().getMatricule());
			parameters.add(p);

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatHonorairesRecapitulatifTypeEnseignant");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération de l'état honoraire détaillé de tous les enseignants pour une
	 * période
	 */
	@RequestMapping(value = "/printEtatHonoraiePeriodAllTeachers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatHonoraiePeriodAllTeachers(@RequestBody PaySlip paySlip) {
		LOGGER.info("printEtatHonoraiePeriodAllTeachers");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatHonorairesTousLesEnseignants");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*
	 * Génération de l'état honoraire récapitulatif de tous les enseignants pour une
	 * période
	 */
	@RequestMapping(value = "/printEtatHonoraieRecapitulatifPeriodAllTeachers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatHonoraieRecapitulatifPeriodAllTeachers(@RequestBody PaySlip paySlip) {
		LOGGER.info("printEtatHonoraiePeriodAllTeachers");
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

			Parameter p2 = new Parameter();
			p2.setName("dateDebut");
			System.out.println(paySlip.getPeriode().getStartDate());
			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
			parameters.add(p2);

			Parameter p3 = new Parameter();
			p3.setName("dateFin");
			System.out.println(paySlip.getPeriode().getEndDate());
			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
			parameters.add(p3);

			runReport.setParameters(parameters);
			runReport.setReportName("etatHonorairesRecapitulatifTousLesEnseignants");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}


	
	   @RequestMapping(value = "/saveLetterNumeroRef", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody LetterNumeroRef save(@RequestBody LetterNumeroRef letterNumeroRef) {
			LOGGER.info("Saving LetterNumeroRef:" + letterNumeroRef); 
			try {
				baseService.save(letterNumeroRef);
				LOGGER.info("LetterNumeroRef saved:" + letterNumeroRef);
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return letterNumeroRef;
			}
		}

		@RequestMapping(value = "/deleteLetterNumeroRef", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody String delete(@RequestBody LetterNumeroRef letterNumeroRef) {
			LOGGER.info("Deleting LetterNumeroRef:" + letterNumeroRef);
			String ret = "Success";
			try {
				baseService.delete(letterNumeroRef);
				LOGGER.info("LetterNumeroRef deleted");
			} catch (Exception e) {
				e.printStackTrace();
				ret = "Failure";
			} finally {
				return ret;
			}
		}
		
		@RequestMapping(value = "/getAllLetterNumeroRef", method = RequestMethod.GET, headers = "Accept=application/json")
		public @ResponseBody List<LetterNumeroRef> getAllLetterNumeroRef() {
			LOGGER.info("LetterNumeroRef list Requested");
			List<LetterNumeroRef> retList =(List) baseService.loadAll(LetterNumeroRef.class); 
			return retList;
		}
		
		
		 @RequestMapping(value = "/saveLetterObject", method = RequestMethod.POST, headers = "Accept=application/json")
			public @ResponseBody LetterObject save(@RequestBody LetterObject letterObject) {
				LOGGER.info("Saving LetterObject:" + letterObject); 
				try {
					baseService.save(letterObject);
					LOGGER.info("LetterObject saved:" + letterObject);
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					return letterObject;
				}
			}

			@RequestMapping(value = "/deleteLetterObject", method = RequestMethod.POST, headers = "Accept=application/json")
			public @ResponseBody String delete(@RequestBody LetterObject letterObject) {
				LOGGER.info("Deleting LetterObject:" + letterObject);
				String ret = "Success";
				try {
					baseService.delete(letterObject);
					LOGGER.info("LetterObject deleted");
				} catch (Exception e) {
					e.printStackTrace();
					ret = "Failure";
				} finally {
					return ret;
				}
			}
			@RequestMapping(value = "/getAllLetterObject", method = RequestMethod.GET, headers = "Accept=application/json")
			public @ResponseBody List<LetterObject> getAllLetterObject() {
				LOGGER.info("LetterObject list Requested");
				List<LetterObject> retList =(List) baseService.loadAll(LetterObject.class); 
				return retList;
			}
			 @RequestMapping(value = "/saveCivility", method = RequestMethod.POST, headers = "Accept=application/json")
				public @ResponseBody Civility save(@RequestBody Civility civility) {
					LOGGER.info("Saving Civility:" + civility); 
					try {
						baseService.save(civility);
						LOGGER.info("Civility saved:" + civility);
					} catch (Exception e) {
						e.printStackTrace();
					} finally {
						return civility;
					}
				}

				@RequestMapping(value = "/deleteLCivility", method = RequestMethod.POST, headers = "Accept=application/json")
				public @ResponseBody String delete(@RequestBody Civility civility) {
					LOGGER.info("Deleting Civility:" + civility);
					String ret = "Success";
					try {
						baseService.delete(civility);
						LOGGER.info("Civility deleted");
					} catch (Exception e) {
						e.printStackTrace();
						ret = "Failure";
					} finally {
						return ret;
					}
				}
				@RequestMapping(value = "/getAllCivility", method = RequestMethod.GET, headers = "Accept=application/json")
				public @ResponseBody List<Civility> getAllCivility() {
					LOGGER.info("Civility list Requested");
					List<Civility> retList =(List) baseService.loadAll(Civility.class); 
					return retList;
				}
				
				 @RequestMapping(value = "/saveSocietyBank", method = RequestMethod.POST, headers = "Accept=application/json")
					public @ResponseBody SocietyBank save(@RequestBody SocietyBank societyBank) {
						LOGGER.info("Saving SocietyBank:" + societyBank); 
						try {
							baseService.save(societyBank);
							LOGGER.info("Civility saved:" + societyBank);
						} catch (Exception e) {
							e.printStackTrace();
						} finally {
							return societyBank;
						}
					}

					@RequestMapping(value = "/deleteSocietyBank", method = RequestMethod.POST, headers = "Accept=application/json")
					public @ResponseBody String delete(@RequestBody SocietyBank societyBank) {
						LOGGER.info("Deleting societyBank:" + societyBank);
						String ret = "Success";
						try {
							baseService.delete(societyBank);
							LOGGER.info("societyBank deleted");
						} catch (Exception e) {
							e.printStackTrace();
							ret = "Failure";
						} finally {
							return ret;
						}
					}
					@RequestMapping(value = "/getAllSocietyBank", method = RequestMethod.GET, headers = "Accept=application/json")
					public @ResponseBody List<SocietyBank> getAllSocietyBank() {
						LOGGER.info("SocietyBank list Requested");
						List<SocietyBank> retList =(List) baseService.loadAll(SocietyBank.class); 
						return retList;
					}
					
					 @RequestMapping(value = "/saveAccountNumber", method = RequestMethod.POST, headers = "Accept=application/json")
						public @ResponseBody AccountNumber save(@RequestBody AccountNumber accountNumber) {
							LOGGER.info("Saving accountNumber:" + accountNumber); 
							try {
								baseService.save(accountNumber);
								LOGGER.info("accountNumber saved:" + accountNumber);
							} catch (Exception e) {
								e.printStackTrace();
							} finally {
								return accountNumber;
							}
						}

						@RequestMapping(value = "/deleteAccountNumber", method = RequestMethod.POST, headers = "Accept=application/json")
						public @ResponseBody String delete(@RequestBody AccountNumber accountNumber) {
							LOGGER.info("Deleting accountNumber:" + accountNumber);
							String ret = "Success";
							try {
								baseService.delete(accountNumber);
								LOGGER.info("accountNumber deleted");
							} catch (Exception e) {
								e.printStackTrace();
								ret = "Failure";
							} finally {
								return ret;
							}
						}
						@RequestMapping(value = "/getAllAccountNumber", method = RequestMethod.GET, headers = "Accept=application/json")
						public @ResponseBody List<AccountNumber> getAllAccountNumber() {
							LOGGER.info("SocietyBank list Requested");
							List<AccountNumber> retList =(List) baseService.loadAll(AccountNumber.class); 
							return retList;
						}
						
						 @RequestMapping(value = "/saveLetterContent", method = RequestMethod.POST, headers = "Accept=application/json")
							public @ResponseBody LetterContent save(@RequestBody LetterContent letterContent) {
								LOGGER.info("Saving letterContent:" + letterContent); 
								try {
									baseService.save(letterContent);
									LOGGER.info("letterContent saved:" + letterContent);
								} catch (Exception e) {
									e.printStackTrace();
								} finally {
									return letterContent;
								}
							}
						 
						 @RequestMapping(value = "/saveLetterContentByVo", method = RequestMethod.POST, headers = "Accept=application/json")
							public @ResponseBody LetterContentVo save(@RequestBody LetterContentVo letterContent) {
								LOGGER.info("Saving letterContent:" + letterContent); 
								try {
									LetterContent lc =new LetterContent();
									if(letterContent.getId()!=null)
										lc = (LetterContent)baseService.getById(LetterContent.class, letterContent.getId());
								
									LetterNumeroRef lnr = (LetterNumeroRef)baseService.getById(LetterNumeroRef.class, letterContent.getLetterNumeroRefId());
									LetterObject lo = (LetterObject)baseService.getById(LetterObject.class, letterContent.getLetterObjectId());
									AccountNumber ac = (AccountNumber)baseService.getById(AccountNumber.class, letterContent.getAccountNumberId());
									Civility c = (Civility)baseService.getById(Civility.class, letterContent.getCivilityId());
									lc.setLetterNumeroRef(lnr);
									lc.setLetterObject(lo);
									lc.setAccountNumber(ac);
									lc.setCivility(c);
									lc.setAmountInLetter(letterContent.getAmountInLetter());
									baseService.save(lc);
									LOGGER.info("letterContent saved:" + lc);
								} catch (Exception e) {
									e.printStackTrace();
								} finally {
									return letterContent;
								}
							}
							
							@RequestMapping(value = "/deleteLetterContent", method = RequestMethod.POST, headers = "Accept=application/json")
							public @ResponseBody String delete(@RequestBody LetterContent letterContent) {
								LOGGER.info("Deleting letterContent:" + letterContent);
								String ret = "Success";
								try {
									baseService.delete(letterContent);
									LOGGER.info("letterContent deleted");
								} catch (Exception e) {
									e.printStackTrace();
									ret = "Failure";
								} finally {
									return ret;
								}
							}
						
							@RequestMapping(value = "/deleteLetterContentVo", method = RequestMethod.POST, headers = "Accept=application/json")
							public @ResponseBody String delete(@RequestBody LetterContentVo letterContent) {
								LOGGER.info("Deleting letterContent:" + letterContent);
								String ret = "Success";
								try {
									System.out.println(letterContent.getId());
									LetterContent lc = (LetterContent)baseService.getById(LetterContent.class, letterContent.getId());
									baseService.delete(lc);
									LOGGER.info("letterContent deleted");
								} catch (Exception e) {
									e.printStackTrace();
									ret = "Failure";
								} finally {
									return ret;
								}
							}
							
							@RequestMapping(value = "/getAllLetterContent", method = RequestMethod.GET, headers = "Accept=application/json")
							public @ResponseBody List<LetterContentVo> getAllLetterContent() {
								LOGGER.info("LetterContent list Requested");
								List<LetterContentVo> retList =(List) baseService.getLetterContent(); 
								return retList;
							}
							
							@RequestMapping(value = "/getAllLetterContentVo", method = RequestMethod.GET, headers = "Accept=application/json")
							public @ResponseBody List<LetterContentVo> getAllLetterContentVo() {
								LOGGER.info("LetterContent list Requested");
								List<LetterContentVo> retList =(List) baseService.getLetterContent(); 
								return retList;
							}
							
							@RequestMapping(value = "/getLetterById/{Id}", method = RequestMethod.GET, headers = "Accept=application/json")
							public @ResponseBody LetterContent getLetterContentById(@PathVariable("Id") Long Id) {
								LOGGER.info("LetterContent  Requested");
								LetterContent lc = (LetterContent)baseService.getById(LetterContent.class, Id);
								return lc;
							}
							
							@RequestMapping(value = "/deleteById/{Id}", method = RequestMethod.POST, headers = "Accept=application/json")
							public @ResponseBody String deleteById(@PathVariable("Id") Long Id) {
								LOGGER.info("Deleting letterContent:" + Id);
								String ret = "Success";
								try{
									LetterContent lc = (LetterContent)baseService.getById(LetterContent.class, Id);
									baseService.delete(lc);
									LOGGER.info("letterContent deleted");
								}catch(Exception e){
									e.printStackTrace();
									ret = "Failure";
								}finally{
									return ret;
								}
								
							}
							@RequestMapping(value = "/printLetter", method = RequestMethod.POST, headers = "Accept=application/json")
							public @ResponseBody String printLetter(@RequestBody LetterContent letterContent) {
								LOGGER.info("print lettercontent:" + letterContent);
								try {
									// generate acceptation
									RunReportVO runReport = new RunReportVO();
									List<Parameter> parameters = new ArrayList<Parameter>();
									Parameter p = new Parameter();
									p.setName("letterId");
									p.setValue(letterContent.getId().toString());
									parameters.add(p);
									runReport.setParameters(parameters);
									runReport.setReportName("lettreVirementSalaire");
									return baseService.createReport(runReport);

								} catch (Exception e) {
									e.printStackTrace();
									return null;
								}
							}
							
							
							
							public void recaclculTimeSheetEntryDetailHorus(List<Parameter> parameters) {
								// Récupération des paramètres
								Long schoolYearId = (long) 0;
								Long monthId = (long) 0;
								System.out.println("IL passe par ici");
										
								for(Parameter parameter : parameters) {
									if(parameter.getName().equalsIgnoreCase("yearId")) {
										schoolYearId = Long.valueOf(parameter.getValue());
									}
									if(parameter.getName().equalsIgnoreCase("monthId")) {
										monthId = Long.valueOf(parameter.getValue());
									}
								}

								
								if(schoolYearId > 0 && monthId > 0) {
									List<TimeSheetEntryDetail> timeSheetEntryDetails = baseService.getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(schoolYearId, monthId, null);
								}
								
							}
}

