package com.esoft.restservice;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.time.ZoneId;
import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.Bank;
import com.esoft.model.BaseEntity;
import com.esoft.model.Cico;
import com.esoft.model.Course;
import com.esoft.model.CourseRegistration;
import com.esoft.model.CourseView;
import com.esoft.model.Degree;
import com.esoft.model.Document;
import com.esoft.model.DocumentType;
import com.esoft.model.InvoiceDetail;
import com.esoft.model.MarkView;
import com.esoft.model.NewsLetter;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.Parameter;
import com.esoft.model.Payment;
import com.esoft.model.PaymentCommitment;
import com.esoft.model.PaymentCommitmentVO;
import com.esoft.model.Report;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.StudentAttendanceResponse;
import com.esoft.model.StudentBulletin;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentTranscript;
import com.esoft.model.StudentTuition;
import com.esoft.model.StudentTuitionComment;
import com.esoft.model.Teacher;
import com.esoft.model.Tuition;
import com.esoft.model.TuitionType;
import com.esoft.model.TuitionView;
import com.esoft.model.User;
import com.esoft.model.UserLight;
import com.esoft.model.Video;
import com.esoft.model.kiosk.StudentKiosk;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;
import com.esoft.vo.AnyVO;
import com.esoft.vo.CourseVO;
import com.esoft.vo.ParentAssignmentVO;
import com.esoft.vo.ParentVO;
import com.esoft.vo.RunReportVO;
import com.google.common.io.Files;

@RestController
@RequestMapping("/service/student")
public class StudentRestService {

	private static final Logger LOGGER = Logger.getLogger(StudentRestService.class);

	@Autowired
	BaseService baseService;
	
	@Autowired
	UserService userService;
	
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Student save(@RequestBody Student student) {
		LOGGER.info("Saving Student:" + student);
		
		Boolean newStudent = false;
		
		try {
			if (student.getMatricule() == null) {
				try {
					User user = student.getUser();
					student.setMatricule(baseService.generateMatricule(Student.class, student.getUser().getFirstName(),
							student.getUser().getLastName(), student.getUser().getBirthDate(),user.getRole()));
					student.setFirstName(student.getUser().getFirstName());
					student.setLastName(student.getUser().getLastName());
					student.setMiddleName(student.getUser().getMiddleName());
					student.setRegistrationDate(new Date());
					student.setStatus((short) 1);

					// activate the user.
					user.setStatus((short) 1);
					baseService.save(user);
					
					newStudent = true;

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			baseService.save(student);
			LOGGER.info("Student saved:" + student);
			
			/* Génération et activation du kioskCardNumber pour un nouvel étudiant ou 
			 * lors de l'activation d'un étudiant existant (il aura un kioskCardNumber désactivé) - Ajouté le 12052020 - Adébayor */
			if (newStudent || student.getStatus() == (short) 1) {
				this.generateStudentKioskCardNumber(student);
			}
			/* Désactivation du kioskCardNumber lors de la désactivation d'un étudiant existant - Ajouté le 12052020 - Adébayor */
			if ( student.getStatus() != (short) 1) {
				this.manageStudentKioskCardNumber(student, (short) 0);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return student;
		}
	}
	
	
	
	/* Ajoutés le 12052020 - Adébayor */
	
	public StudentKiosk generateStudentKioskCardNumber(Student student) {
		StudentKiosk studentKiosk = new StudentKiosk();
		
		studentKiosk.setStudent(student);
		studentKiosk.setKioskCardNumber(student.getMatricule() + "-" + System.currentTimeMillis());
		studentKiosk.setStatus((short) 1);
		
		try {
			baseService.save(studentKiosk);
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return studentKiosk;
	}
	
	public void manageStudentKioskCardNumber(Student student, Short status) {
		StudentKiosk studentKiosk = (StudentKiosk) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(StudentKiosk.class, "student", student.getId());
		
		if(studentKiosk != null){
			studentKiosk.setStatus(status);
			studentKiosk.setModDate(new Date());
			
			try {
				baseService.save(studentKiosk);
			} catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}else{
			
		}
	}

	@RequestMapping(value = "/desactivateAndGenerateNewStudentKioskCardNumber", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentKiosk desactivateAndGenerateNewStudentKioskCardNumber(@RequestBody Student student) {
		LOGGER.info("Desactivation and generation new student kiosk card number for : " + student);
		
		this.manageStudentKioskCardNumber(student, (short) 0);
		
		return this.generateStudentKioskCardNumber(student);
		
	}

	@RequestMapping(value = "/getActiveStudentKiosk", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentKiosk getActiveStudentKioskCardNumber(@RequestBody Student student) {
		StudentKiosk studentKiosk = null;
		
		try {
			studentKiosk = (StudentKiosk) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(StudentKiosk.class, "student", student.getId());
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		return studentKiosk == null ? new StudentKiosk() : studentKiosk;
	}
	
	/* Fin Ajouts du 12052020 - Adébayor */

	@RequestMapping(value = "/saveEnrollment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentEnrollment saveEnrollment(@RequestBody StudentEnrollment enrollment) {
		LOGGER.info("Saving enrollment:" + enrollment);
		
		StudentEnrollment se = this.getEnrollment(enrollment.getStudent().getId(), enrollment.getSchoolYear().getId());
		try {
			if(enrollment.getId() != null && se.getId() != null) {
						
				if(enrollment.getId().intValue() == se.getId().intValue()) {
					
				baseService.save(enrollment);
					
					try {
						OnlineRegistration cr = (OnlineRegistration) baseService.findByColumn(OnlineRegistration.class,
								"user.id", enrollment.getStudent().getUser().getId().intValue());
						cr.setStatus((short) 3);
						cr.setLevel(enrollment.getLevelClass() == null ? null : enrollment.getLevelClass().getLevel());
						baseService.save(cr);
					} catch (Exception e) {
						e.printStackTrace();
					}
					
				}else {
					
					System.out.println(enrollment.getId().intValue()+ " est différent de : "+se.getId().intValue());
					enrollment = new StudentEnrollment();
					enrollment.setError("Vous ne pouvez inscrire un étudiant qu'une seule fois au cours d'une année.");	
				}
				
			}else if (se.getId() == null){
				
				baseService.save(enrollment);
				
				try {
					OnlineRegistration cr = (OnlineRegistration) baseService.findByColumn(OnlineRegistration.class,
							"user.id", enrollment.getStudent().getUser().getId().intValue());
					cr.setStatus((short) 3);
					cr.setLevel(enrollment.getLevelClass() == null ? null : enrollment.getLevelClass().getLevel());
					baseService.save(cr);
				} catch (Exception e) {
					e.printStackTrace();
				}
				
			}else {
				
				if( se.getId() == null) {
					
					baseService.save(enrollment);
					
					try {
						OnlineRegistration cr = (OnlineRegistration) baseService.findByColumn(OnlineRegistration.class,
								"user.id", enrollment.getStudent().getUser().getId().intValue());
						cr.setStatus((short) 3);
						cr.setLevel(enrollment.getLevelClass() == null ? null : enrollment.getLevelClass().getLevel());
						baseService.save(cr);
					} catch (Exception e) {
						e.printStackTrace();
					}
					
				}else {
					
					enrollment = new StudentEnrollment();
					enrollment.setError("Vous ne pouvez inscrire un étudiant qu'une seule fois au cours d'une année.");
				}
					
			}
				
					
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return enrollment;
		}
	}
	
	@RequestMapping(value = "/saveTuition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView saveTuition(@RequestBody TuitionView tv) {
		LOGGER.info("Saving tuitionView:" + tv);
		try {
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, tv.getStudentTuitionId());

			Payment pay = new Payment();
			pay.setAmount(tv.getNewPay() == null ? 0.0 : tv.getNewPay());
			pay.setRebate(tv.getNewRebate() == null ? tv.getRebate() : tv.getRebate() + tv.getNewRebate());
			pay.setPaymentDate(new Date());
			pay.setStudentTuition(st);
			pay.setReference(tv.getReference());
			pay.setModifiedBy(tv.getModBy());
			baseService.save(pay);
			tv.setBalance(tv.getBalance() - pay.getAmount() - pay.getRebate());
			tv.setPaid(tv.getNewPay() == null ? tv.getPaid() : tv.getPaid() + tv.getNewPay());
			tv.setRebate(tv.getNewRebate() == null ? tv.getRebate() : tv.getRebate() + tv.getNewRebate());
			tv.setNewPay(0.0);
			tv.setNewRebate(0.0);
			LOGGER.info("tuitionView saved:" + tv);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tv;
		}
	}
	@RequestMapping(value = "/saveTuitionNew", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView saveTuitionNew(@RequestBody TuitionView tv) {
		LOGGER.info("Saving tuitionView:" + tv);
		try {
			PaymentCommitment pcmt = new PaymentCommitment();
			
			// StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, tv.getStudentTuitionId());
			System.out.println("Student tuition id origianl "+tv.getStudentTuitionId());
			StudentTuition st = (StudentTuition) baseService.findByColumn(StudentTuition.class, "id", tv.getStudentTuitionId());
			// System.out.println("Tuition id: "+tv.getStudentTuitionId());

			Payment pay = new Payment();
			
			if(tv.getBankId() != null) {
				Bank bk = (Bank) baseService.getById(Bank.class, tv.getBankId());
				pay.setBank(bk);
			}
			
			pay.setAmount(tv.getNewPay() == null ? 0.0 : tv.getNewPay());
			pay.setRebate(tv.getNewRebate() == null ? 0.0 : tv.getNewRebate());
			
			pay.setBankPaymentDate(tv.getBankPaymentDate());
			
			pay.setPaymentDate(new Date());
			pay.setStudentTuition(st);
			
			pay.setSlipNumber(tv.getSlipNumber());

			System.out.println("Student tuition id origianl "+tv.getStudentTuitionId());
			System.out.println("Objet Student tuition "+st);
			System.out.println(pay);
			
			//Vérifier si le paiment provient d'un engagement
			if (tv.getPaymentCommitmentId() != null) {
				pcmt = (PaymentCommitment) baseService.getById(PaymentCommitment.class, tv.getPaymentCommitmentId());
				pay.setPaymentCommitment(pcmt);
			}
			
			pay.setEnable(true);
			
			baseService.save(pay);
			
			tv.setBalance(tv.getBalance() - pay.getAmount() - pay.getRebate());
			tv.setPaid(tv.getNewPay() == null ? tv.getPaid() : tv.getPaid() + tv.getNewPay());
			tv.setRebate(tv.getNewRebate() == null ? tv.getRebate() : tv.getRebate() + tv.getNewRebate());
			tv.setNewPay(0.0);
			tv.setNewRebate(0.0);
			
			//Après les mises à jour, vérifier si le montant restant à payer est égal à 0 s'il s'agit d'un paiement d'un engagement
			//Si oui, mettre son status à true (payé)
			if(tv.getBalance() == 0 && pcmt.getId() != null)
			{
				pcmt.setStatus(true);
				baseService.save(pcmt);
			}
			LOGGER.info("tuitionView saved:" + tv);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tv;
		}
	}

	@RequestMapping(value = "/savePayment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Payment savePayment(@RequestBody Payment pay) {
		LOGGER.info("Saving tuitionView:" + pay);
		try {
			baseService.save(pay);
			UserLight caissier = new UserLight( (User) baseService.getById(User.class, pay.getModifiedBy()));
			pay.setCaissier(caissier);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pay;
		}
	}

	@RequestMapping(value = "/deleteEnrollment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteEnrollment(@RequestBody StudentEnrollment enrollment) {
		LOGGER.info("Deleting enrollment:" + enrollment);
		String ret = "Success";
		List<TuitionView> list = null;
		if (enrollment != null && enrollment.getStudent() != null)
			list = baseService.getTuitions(enrollment.getSchoolYear().getId(), enrollment.getStudent().getId(), enrollment.getId());
		
		try {
			if(list.isEmpty() || list == null){
				try {
					OnlineRegistration cr = (OnlineRegistration) baseService.findByColumn(OnlineRegistration.class,
							"user.id", enrollment.getStudent().getUser().getId().intValue());
					cr.setStatus((short) 1);
					baseService.save(cr);
				} catch (Exception e) {
					e.printStackTrace();
				}

				baseService.delete(enrollment);

				LOGGER.info("enrollment deleted");
			}else{
				ret = "Prière supprimer les tranches affecées à l'étudiant avant de supprimer la classe";
			}
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/assignParent", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String save(@RequestBody ParentAssignmentVO parentAssignmentVO) {
		LOGGER.info("Assigning Parent:" + parentAssignmentVO);
		try {
			
			Student student = getByUser(parentAssignmentVO.getStudentUserId());

			User parentUser = null;
			if (parentAssignmentVO.getParentUserId() != null) {
				parentUser = (User) baseService.getById(User.class, parentAssignmentVO.getParentUserId());

			}

			if ("mother".equalsIgnoreCase(parentAssignmentVO.getParentType())) {
				student.setMother(parentUser);
				student.setMotherStatus((short) 0);
			} else if ("father".equalsIgnoreCase(parentAssignmentVO.getParentType())) {
				student.setFather(parentUser);
				student.setFatherStatus((short) 0);
			} else if ("tutor".equalsIgnoreCase(parentAssignmentVO.getParentType())) {
				student.setTutor(parentUser);
				student.setTutorStatus((short) 0);
			}
			
			System.out.println("----------"+student.getLastName());
			System.out.println("-----**-----"+student.getFirstName());

			baseService.save(student);
			if (parentUser != null) {
				parentUser.setStatus((short) 1);
				baseService.save(parentUser);
			}

			LOGGER.info("Student saved:" + student);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return "true";
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Student student) {
		LOGGER.info("Deleting Student:" + student);
		String ret = "Success";
		try {
			baseService.delete(student);
			LOGGER.info("Student deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Student> getAll() {
		LOGGER.info("Student list Requested");
		List<Student> retList = loadAllStudents(Student.class);
		return retList;
	}

	@RequestMapping(value = "/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Student getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Student Requested for id: " + userId);
		Student student = (Student) baseService.findByColumn(Student.class, "user.id", userId.intValue());
		return student == null ? new Student() : student;
	}

	@RequestMapping(value = "/getEnrollments/{studentId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentEnrollment> getEnrollments(@PathVariable("studentId") Long studentId) {
		LOGGER.info("StudentEnrollment Requested for id: " + studentId);
		List<StudentEnrollment> rets = (List) baseService.loadAllByColumn(StudentEnrollment.class, "student.id",
				studentId);
		return rets;
	}

	@RequestMapping(value = "/getEnrollment/{studentId},{yearId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody StudentEnrollment getEnrollment(@PathVariable("studentId") Long studentId,
			@PathVariable("yearId") Long yearId) {
		LOGGER.info("StudentEnrollment Requested for id: " + studentId + ", yearId=" + yearId);

		StudentEnrollment st = (StudentEnrollment) baseService.findByParents(StudentEnrollment.class, "student",
				studentId, "schoolYear", yearId);
		if (st == null) {
			st = new StudentEnrollment();
		}
		return st;
	}

	@RequestMapping(value = "/getTuitions", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getTuitions(@PathVariable("studentYear") String studentYear) {
		LOGGER.info("Tuition Requested for id: " + studentYear);
		String[] stY = studentYear.split(" ");
		return baseService.getTuitions(new Long(stY[1]), new Long(stY[0]), null);
	}

	@RequestMapping(value = "/getStudentPayments/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Payment> getStudentPayments(@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("getStudentPayments studentTuitionId: " + studentTuitionId);
		List<Payment> pays= (List) baseService.loadByParentsIds(Payment.class, "studentTuition", studentTuitionId, null, null);
		for(Payment pay:pays) {
			UserLight caissier = new UserLight( (User) baseService.getById(User.class, pay.getModifiedBy()));
			pay.setCaissier(caissier);
		}
		
		return pays;
	}
	
	


	@RequestMapping(value = "/getStudentMarks", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<MarkView> getStudentMarks(@RequestBody String studentYear) {
		LOGGER.info("MarkView Requested for id: " + studentYear);
		String[] stY = studentYear.split(",");
		return baseService.getStudentMarks(new Long(stY[1]), new Long(stY[0]));
	}

	@RequestMapping(value = "/getTuitions", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getTuitions(@RequestBody StudentEnrollment enrollment) {
		LOGGER.info("Saving enrollment:" + enrollment);
		 List<TuitionView> retList = new ArrayList<>();
		try {
			if (enrollment != null && enrollment.getStudent() != null){
				System.out.println("Not null");
				 List<TuitionView> list = baseService.getTuitions(enrollment.getSchoolYear().getId(),
							enrollment.getStudent().getId(), enrollment.getId());
				 List<PaymentCommitment> paymentCommitments = new ArrayList<>();
				 for(TuitionView tu: list){
					 System.out.println("Student tuition "+tu.getStudentTuitionId());
					 paymentCommitments = (List) baseService.loadAllByColumn(PaymentCommitment.class, "studentTuition.id", tu.getStudentTuitionId());
					 if(!paymentCommitments.isEmpty()){
						 System.out.println("Engagement");
						 tu.setHasCommitment(true);
						 retList.add(tu);
					 }else{
						 tu.setHasCommitment(false);
						 retList.add(tu);
					 }
					 
				 }
				 System.out.println("Taille: "+retList.size());
				 if(!retList.isEmpty())
					 return retList;
				 else
					 return list;
			}
				
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		return null;
	}

	private List<Student> loadAllStudents(Class<Student> class1) {
		List<BaseEntity> ees = baseService.loadAll(Student.class);
		List<Student> students = null;
		if (ees != null) {
			students = new ArrayList<Student>();
			for (BaseEntity be : ees) {
				Student ee = (Student) be;
				students.add(ee);
			}

		}
		return students;
	}

	@RequestMapping(value = "/approve", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String approve(@RequestBody OnlineRegistration cv) {
		LOGGER.info("Approving OnlineRegistration:" + cv);
		String retVal = "Success";
		try {

			// Approve
			OnlineRegistration cr = (OnlineRegistration) baseService.getById(OnlineRegistration.class, cv.getId());
			cr.setStatus((short) 1);
			baseService.save(cr);
			cr.setComments(cv.getComments());

			// get Statudent
			User user = (User) baseService.findByColumn(User.class, "email", cv.getUser().getEmail());
			Student st = (Student) baseService.findByColumn(Student.class, "user.id", user.getId().intValue());
			if (st == null) {
				try {
					st = new Student();
					st.setUser(user);
					st.setFirstName(user.getFirstName());
					st.setLastName(user.getLastName());
					st.setMiddleName(user.getMiddleName());
					st.setRegistrationDate(new Date());
					st.setStatus((short) 1);
					st.setMatricule(baseService.generateMatricule(Student.class, st.getUser().getFirstName(),
							st.getUser().getLastName(), st.getUser().getBirthDate(),user.getRole()));
					baseService.save(st);
					// activate the user.
					user.setStatus((short) 1);
					baseService.save(user);

					// generate acceptation
					RunReportVO runReport = new RunReportVO();
					List<Parameter> parameters = new ArrayList<Parameter>();
					Parameter p = new Parameter();
					p.setName("matricule");
					p.setValue(st.getMatricule());
					parameters.add(p);
					runReport.setParameters(parameters);
					runReport.setReportName("registrationLetter");
					String reportName = baseService.createReport(runReport);

					File rpt = new File(Constants.PIC_FOLDER + File.separator + "assets" + File.separator + "reports"
							+ File.separator + reportName);
					File dest = new File(Constants.PIC_FOLDER + File.separator + "assets" + File.separator + "docs"
							+ File.separator + "student_docs", reportName);

					boolean renamed = rpt.renameTo(dest);
					if (!renamed) {
						Files.copy(rpt, dest);
					}
					Document doc = new Document();
					doc.setFileName(reportName);
					doc.setUser(user);
					DocumentType docType = (DocumentType) baseService.getById(DocumentType.class, 1000L);
					doc.setDocumentType(docType);
					baseService.save(doc);

					try {
						StringBuffer content = new StringBuffer();
						content.append("<blockquote>Bonjour " + cr.getUser().getFirstName()
								+ ", <br><br> Nous sommes heureux de vous informer que votre dossier a ete accepte.<br><br>"
								+ " <a href=\"" + baseService.getConfig("ORG_WEBSITE").getValue()
								+ "/assets/docs/student_docs/" + reportName
								+ "\">Veillez telecharger votre attestation de pre-inscription en cliquant ici </a><br><br>"
								+ (cv.getComments() != null ? "Commentaires: " + cv.getComments() : "")
								+ "</blockquote>");
						String mail = Constants.EMAIL_TEMPLATE_2;
						mail = mail.replace("AUTHOR", "L'administration");
						mail = mail.replace("EMAIL_BODY", content);
						mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
						mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
						mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
						SimpleMail.sendMail(
								baseService.getConfig("ORG_NAME").getValue()
										+ " : Votre demande d'inscription acceptee.",
								mail, baseService.getConfig("ORG_EMAIL").getValue(),
								baseService.getConfig("ORG_EMAIL").getValue() + "," + cr.getUser().getEmail(),
								baseService.getConfig("ORG_SMTP").getValue(),
								baseService.getConfig("ORG_EMAIL").getValue(),
								baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);
					} catch (Exception e) {
						e.printStackTrace();
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}
	@RequestMapping(value = "/preInscription", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String preInscription(@RequestBody OnlineRegistration cv) {
		LOGGER.info("Approving registration:" + cv);
		String retVal = "Success";
		OnlineRegistration cr = new OnlineRegistration();
		try {
			
			// preInscription
			System.out.println(cv.getId());
			cr = (OnlineRegistration) baseService.getById(OnlineRegistration.class, cv.getId());
			
			if(cr != null){
				System.out.println(cr);
				cr.setStatus((short) 5);
				cr.setComments(cv.getComments());
				baseService.save(cr);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}
	@RequestMapping(value = "/reject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String reject(@RequestBody OnlineRegistration cv) {
		LOGGER.info("Approving registration:" + cv);
		String retVal = "Success";
		OnlineRegistration cr = new OnlineRegistration();
		try {
			
			// Approve
			System.out.println(cv.getId());
			cr = (OnlineRegistration) baseService.getById(OnlineRegistration.class, cv.getId());
			
			if(cr != null){
				System.out.println(cr);
				cr.setStatus((short) 2);
				cr.setComments(cv.getComments());
				baseService.save(cr);
			}
			

			try {

				StringBuffer content = new StringBuffer();
				content.append("<blockquote>Bonjour " + cr.getUser().getFirstName()
						+ ", <br><br> Nous sommes desoles de vous informer que votre dossier n'a pas ete accepte.<br>  "
						+ (cv.getComments() != null ? "Commentaires: " + cv.getComments() : "") + "</blockquote>");

				String mail = Constants.EMAIL_TEMPLATE_2;
				mail = mail.replace("AUTHOR", "L'administration");
				mail = mail.replace("EMAIL_BODY", content);
				mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
				mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
				mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
				SimpleMail.sendMail(
						baseService.getConfig("ORG_NAME").getValue() + " : Votre demande d'inscription rejetee", mail,
						baseService.getConfig("ORG_EMAIL").getValue(),
						baseService.getConfig("ORG_EMAIL").getValue() + "," + cr.getUser().getEmail(),
						baseService.getConfig("ORG_SMTP").getValue(), baseService.getConfig("ORG_EMAIL").getValue(),
						baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/archive", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String archive(@RequestBody OnlineRegistration cv) {
		LOGGER.info("archive registration:" + cv);
		String retVal = "Success";
		try {
			// Approve
			OnlineRegistration cr = (OnlineRegistration) baseService.getById(OnlineRegistration.class, cv.getId());
			cr.setStatus((short) 4);
			cr.setComments(cv.getComments());
			baseService.save(cr);

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/deleteRegistration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteRegistration(@RequestBody OnlineRegistration cv) {
		LOGGER.info("Approving OnlineRegistration:" + cv);
		String retVal = "Success";
		try {

			// Approve
			OnlineRegistration cr = (OnlineRegistration) baseService.getById(OnlineRegistration.class, cv.getId());
			User user = (User) baseService.getById(User.class, cr.getUser().getId());
			Student st = (Student) baseService.findByColumn(Student.class, "user.id", cr.getUser().getId().intValue());

			if (st != null) {
				StudentEnrollment se = (StudentEnrollment) baseService.findByColumn(StudentEnrollment.class,
						"student.id", st.getId().intValue());
				if (se != null) {// don't delete
					retVal = "Erreur: Cet eleve est inscrit. Il faut d'abor supprimer l'inscription";
				} else {
					List<Document> docs = (List) baseService.findByColumn(Document.class, "user.id",
							user.getId().intValue());
					if (docs != null)
						for (Document doc : docs) {
							baseService.delete(doc);
						}
					baseService.delete(cr);
					baseService.delete(st);
					baseService.delete(user);
				}
			} else {
				List<Document> docs = (List) baseService.findByColumn(Document.class, "user.id",
						user.getId().intValue());
				if (docs != null)
					for (Document doc : docs) {
						baseService.delete(doc);
					}
				baseService.delete(cr);
				baseService.delete(user);
			}

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/getTuitionList", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getTuitionList(@RequestBody StudentEnrollment enrollment) {
		LOGGER.info("getTuitionList:" + enrollment);
		try {
			return baseService.getTuitionList(enrollment.getSchoolYear().getId(), enrollment.getStudent().getId());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/addTuition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView addTuition(@RequestBody TuitionView tv) {
		LOGGER.info("addTuition tuitionView:" + tv);
		try {
			Tuition t = (Tuition) baseService.getById(Tuition.class, tv.getTuitionId());
			Student st = (Student) baseService.getById(Student.class, tv.getStudentId());
			StudentEnrollment se = (StudentEnrollment) baseService.getById(StudentEnrollment.class, tv.getEnrollmentId());
			StudentTuition stt = new StudentTuition();
			stt.setStudent(st);
			stt.setTuition(t);
			stt.setModifiedBy(tv.getModBy());
			stt.setsEnrollment(se);
			stt.setEnable(true);
			baseService.save(stt);
			tv.setStudentTuitionId(stt.getId());
			tv.setStudentId(st.getId());
			LOGGER.info("addTuition saved:" + tv);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tv;
		}
	}
	
	@RequestMapping(value = "/addStudentTuitionCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView addStudentTuitionCourse(@RequestBody TuitionView tv) {
		LOGGER.info("addTuition tuitionView:" + tv);
		try {
			StudentCourse sc = (StudentCourse) baseService.getById(StudentCourse.class, tv.getStudentCourseId());
			Student st = (Student) baseService.findByColumn(Student.class, "user.id", tv.getStudentId().intValue());
			//Student st = (Student) baseService.getById(Student.class, tv.getStudentId());
			StudentTuition stt = new StudentTuition();
			stt.setStudent(st);
			stt.setStudentCourse(sc);
			stt.setModifiedBy(tv.getModBy());
			baseService.save(stt);
			tv.setStudentCourseId(stt.getId());
			tv.setStudentId(st.getId());
			LOGGER.info("addTuition saved:" + tv);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tv;
		}
	}
	
	@RequestMapping(value = "/removeTuition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView removeTuition(@RequestBody TuitionView tv) {
		LOGGER.info("removeTuition tuitionView:" + tv);
		boolean isPresent = false;
		String error = "";
		try {
			List<Payment> pays= (List) baseService.loadByParentsIds(Payment.class, "studentTuition", tv.getStudentTuitionId(), null, null);
			StudentTuition t = (StudentTuition) baseService.getById(StudentTuition.class, tv.getStudentTuitionId());
			if(!pays.isEmpty())
				isPresent = true;
			if(isPresent){
				error = "Imossible de supprimer car il y a des payements";
				System.out.println(error);
			}
			else{
				baseService.delete(t);
				tv.setStudentTuitionId(null);
				tv.setStudentId(null);
				LOGGER.info("removeTuition saved:" + tv);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tv;
		}
	}






	@RequestMapping(value = "/addComment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String addComment(@RequestBody OnlineRegistration cv) {
		LOGGER.info("addComment OnlineRegistration:" + cv);
		String retVal = "Success";
		try {
			OnlineRegistration org = (OnlineRegistration) baseService.getById(OnlineRegistration.class, cv.getId());
			if (!cv.isSend()) {
				org.setNotes(cv.getNotes());
				baseService.save(org);
			} else {
				org.setComments(cv.getComments());
				baseService.save(org);
				User user = org.getUser();
				try {

					StringBuffer content = new StringBuffer();
					content.append(" <tr><td> " + cv.getComments() + "</td></tr>");

					String mail = Constants.EMAIL_TEMPLATE_1;

					mail = mail.replace("EMAILHEADER", "Bonjour " + user.getFirstName()
							+ " <br/>Vous avez une mise a jour sur votre dossier. Veuillez lire et prendre l'action adequate.");
					mail = mail.replace("CONTENTHEADER", "Mise a jour");
					mail = mail.replace("CONTENTBODY", content);
					mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
					mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
					mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
					SimpleMail.sendMail(
							baseService.getConfig("ORG_NAME").getValue() + " - Mise a jour sur votre dossier", mail,
							baseService.getConfig("ORG_EMAIL").getValue(),
							baseService.getConfig("ORG_EMAIL").getValue() + "," + user.getEmail()
									+ ((baseService.getConfig("CC_EMAIL").getValue() == null ? ""
											: "," + baseService.getConfig("CC_EMAIL").getValue())),
							baseService.getConfig("ORG_SMTP").getValue(), baseService.getConfig("ORG_EMAIL").getValue(),
							baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/printRecap", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printRecap(@RequestBody StudentEnrollment enrollment) {
		LOGGER.info("getTuitionList:" + enrollment);
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("studentId");
			p.setValue(enrollment.getStudent().getId().toString());
			parameters.add(p);
			Parameter p2 = new Parameter();
			p2.setName("yearId");
			p2.setValue(enrollment.getSchoolYear().getId().toString());
			parameters.add(p2);
			runReport.setParameters(parameters);
			runReport.setReportName("etatFinancierParent");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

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
			
			Parameter p2 = new Parameter();
			p2.setName("yearId");
			
			//Mise à jour de yearId selon la nouvelle méthode
			SchoolYear lastSchoolYear = baseService.getLatestSchoolYear(matricule);
			if (lastSchoolYear != null) {
				System.out.println("Dernière année scolaire - " + lastSchoolYear.getDescription());
				System.out.println("Id de l'année scolaire - " + lastSchoolYear.getId());
				p2.setValue(lastSchoolYear.getId().toString());
			} else {
				//Auquel cas on revient avec l'année scolaire en cours
				SchoolYear sy = baseService.getCurrentSchoolYear();
				System.out.println(sy);
				p2.setValue(sy.getId().toString());
			}
			
			parameters.add(p2);
			
			runReport.setParameters(parameters);
			runReport.setReportName("idcardStudent");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	@RequestMapping(value = "/lastStudentBulletinAndDegree", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<String> getLastStudentBulletinAndDegree(@RequestBody Student st) {
	    List<String> res = new ArrayList<>();

	    try {
	        List<BaseEntity> degrs = baseService.loadAllByColumn(Degree.class, "studentId", st.getId());

	        if (!degrs.isEmpty()) {
	            List<Degree> degrees = degrs.stream()
	                                        .map(entity -> (Degree) entity)
	                                        .collect(Collectors.toList());
	            Collections.reverse(degrees);
	            res.add(degrees.get(0).getDegreePdfName());

	            List<BaseEntity> stBs = baseService.loadAllByColumn(StudentBulletin.class, "studentId", st.getId());

	            if (!stBs.isEmpty()) {
	                List<StudentBulletin> stBulletins = stBs.stream()
	                                                        .map(entity -> (StudentBulletin) entity)
	                                                        .collect(Collectors.toList());
	                Collections.reverse(stBulletins);
	                res.add(stBulletins.get(0).getBulletinPdfName());
	            }
	        } else {
	            return null;
	        }

	        return res;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return res;
	    }
	}

	
	@RequestMapping(value = "/saveStudentTuitionComment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentTuitionComment saveStudentTuitionComment(
			@RequestBody StudentTuitionComment studentTuitionComment) {
		LOGGER.info("Saving studentTuitionComment:" + studentTuitionComment);
		try {
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class,
					studentTuitionComment.getStudentTuitionId());
			studentTuitionComment.setStudentTuition(st);
			baseService.save(studentTuitionComment);

			/*
			 * try { OnlineRegistration cr = (OnlineRegistration)
			 * baseService.findByColumn(OnlineRegistration.class, "user.id",
			 * enrollment.getStudent().getUser().getId().intValue()); cr.setStatus((short)
			 * 3); cr.setLevel(enrollment.getLevelClass() == null ? null :
			 * enrollment.getLevelClass().getLevel()); baseService.save(cr); } catch
			 * (Exception e) { e.printStackTrace(); }
			 */

			LOGGER.info("StudentTuitionComment saved:" + studentTuitionComment);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentTuitionComment;
		}
	}

	@RequestMapping(value = "/getStudentTuitionComments/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentTuitionComment> getStudentTuitionComments(
			@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("StudentTuitionComment Requested for id: " + studentTuitionId);
		List<StudentTuitionComment> rets = (List) baseService.loadAllByColumn(StudentTuitionComment.class,
				"studentTuition.id", studentTuitionId);
		return rets;
	}
	
	


	@RequestMapping(value = "/saveStudentPaymentCommitment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PaymentCommitment saveStudentPaymentCommitment(@RequestBody PaymentCommitment studentPaymentCommitment) {
		LOGGER.info("Saving studentPaymentCommitment:" + studentPaymentCommitment);
		try {
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, studentPaymentCommitment.getStudentTuitionId());
			
			/* 
			Récupération du montant max d'un engagement pouvant être créé sur la tranche
			*/
			Double maxAmountRemaining = this.amountMaxRemainingStudentTuition(st);
			
			if(studentPaymentCommitment.getAmount() > maxAmountRemaining) {
				studentPaymentCommitment.setError("Le montant de l'engagement à créer est supérieur au montant total restant sur la tranche ! \n Montant max pouvant être créé sur un engagement : " + maxAmountRemaining);
			}
			else {
				try {
					studentPaymentCommitment.setStudentTuition(st);
					baseService.save(studentPaymentCommitment);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			LOGGER.info("StudentPaymentCommitment saved:" + studentPaymentCommitment);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentPaymentCommitment;
		}
	}
	
	// Retourne le montant max d'un engagement pouvant être créé sur la tranche
	public Double amountMaxRemainingStudentTuition(StudentTuition st) {
		Double sumAmountCommitmentPaymentActive = 0.0;
		Double sumAmountRebateStudentTuition = 0.0;
		
		try {
			// Récupération de la somme des montants des engagements actifs sur la tranche 
			sumAmountCommitmentPaymentActive = baseService.getSumAmountCommitmentPaymentActiveByStudentTuition(st.getId());
			
			/* Somme des remises effectuées sur une tranche de paiement */
			sumAmountRebateStudentTuition = baseService.getSumAmountRebateStudentTuition(st.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		/* 
		st.getTuition().getAmount() - sumAmountRebateStudentTuition - sumAmountCommitmentPaymentActive   
		Retourne le montant max d'un engagement pouvant être créé sur la tranche
		*/
		Double maxAmountRemaining = st.getTuition().getAmount() - sumAmountRebateStudentTuition - sumAmountCommitmentPaymentActive;
		
		return maxAmountRemaining;
		
	}

	@RequestMapping(value = "/getStudentPaymentCommitments/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<PaymentCommitment> getStudentPaymentCommitments(@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("StudentTuitionComment Requested for id: " + studentTuitionId);
		List<PaymentCommitment> spc = (List) baseService.loadAllByColumn(PaymentCommitment.class, "studentTuition.id",
				studentTuitionId);
		return spc;
	}


	/*
	@RequestMapping(value = "/getStudentPayments/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Payment> getStudentPayments(@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("StudentTuitionComment Requested for id: " + studentTuitionId);
		List<Payment> payments = (List) baseService.loadAllByColumn(Payment.class, "studentTuition.id",
				studentTuitionId);
		return payments;
	}
	*/


	@RequestMapping(value = "/getTuitionCommitments/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getTuitionCommitments(@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("StudentTuitionComment Requested for id: " + studentTuitionId);
		List<TuitionView> ttv = (List) baseService.getTuitionCommitment(studentTuitionId);
		return ttv;
	}


	@RequestMapping(value = "/getTuitionCommitmentsNew/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getTuitionCommitmentsNew(@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("StudentTuitionComment Requested for id: " + studentTuitionId);
		List<TuitionView> ttv = (List) baseService.getTuitionCommitmentNew(studentTuitionId);
		return ttv;
	}

	@RequestMapping(value = "/getCommitmentPaymentByStudentTuition/{studentTuitionId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<PaymentCommitmentVO> getCommitmentPaymentByStudentTuition(@PathVariable("studentTuitionId") Long studentTuitionId) {
		LOGGER.info("StudentTuitionComment Requested for id: " + studentTuitionId);
		
		List<PaymentCommitmentVO> paymentCommitmentVOList = new ArrayList<PaymentCommitmentVO>();
		
		try {
			paymentCommitmentVOList = this.baseService.getCommitmentPayment(studentTuitionId);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return paymentCommitmentVOList;
	}
	
	@RequestMapping(value = "/disablePaymentCommitment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PaymentCommitment disablePaymentCommitment(@RequestBody PaymentCommitment paymentCommitment) {
		LOGGER.info("Disable PaymentCommitment : " + paymentCommitment.getId());
		
		//Récupération de la liste de paiements effectués à partir de cet engagement
		List<Payment> payments = (List) baseService.loadAllByColumn(Payment.class, "paymentCommitment.id", paymentCommitment.getId());
		double totalpaye = 0;
		
		if(payments.size()>0){
			for(Payment p : payments){
				totalpaye += p.getAmount();
			}
		}
		if (payments.size() == 0 || totalpaye== 0) { // Pas de paiements effectués à partir de l'engagement donc on peut désactiver l'engagement
			
			try {
				paymentCommitment.setEnable(false);
				this.baseService.save(paymentCommitment);
				paymentCommitment.setError(null);
			} catch (Exception e) {
				System.out.println(e.getMessage());
				paymentCommitment.setError("Erreur");
			}
			
		}
		else {
			paymentCommitment.setError("Erreur : Paiement déjà effectué à partir de cet engagement");
		}
		
		return paymentCommitment;
	}
	
	@RequestMapping(value = "/disablePaymentCommitmentAfterMakingItPayment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PaymentCommitment disablePaymentCommitmentAfterMakingItPayment(@RequestBody PaymentCommitment paymentCommitment) {
		LOGGER.info("Disable PaymentCommitment : " + paymentCommitment.getId());
		
		//Récupération de la liste de paiements effectués à partir de cet engagement
		List<Payment> payments = (List) baseService.loadAllByColumn(Payment.class, "paymentCommitment.id", paymentCommitment.getId());
		
		PaymentCommitment newPaymentCommitment = new PaymentCommitment();
		
		Double amountPaid = 0.0;
		
		if (payments.size() > 0) {
			
			
			for(Payment payment : payments) {
				if(payment.getEnable()) {
					amountPaid += payment.getAmount();
				}
			}
			
			//newPaymentCommitment.setAmount(amountPaid);
			newPaymentCommitment.setAmount(paymentCommitment.getAmount()-amountPaid);
			newPaymentCommitment.setDueDate(paymentCommitment.getDueDate());
			newPaymentCommitment.setRemindDate(paymentCommitment.getRemindDate());
			newPaymentCommitment.setComment(paymentCommitment.getComment());
			newPaymentCommitment.setStatus(true);
			newPaymentCommitment.setEnable(true);
			newPaymentCommitment.setStudentTuition(paymentCommitment.getStudentTuition());
			
			//Création d'un autre engagement déà réglé
			PaymentCommitment newPaidPaymentCmmitment = new PaymentCommitment();
			newPaidPaymentCmmitment.setAmount(amountPaid);
			newPaidPaymentCmmitment.setDueDate(paymentCommitment.getDueDate());
			newPaidPaymentCmmitment.setRemindDate(paymentCommitment.getRemindDate());
			newPaidPaymentCmmitment.setComment(paymentCommitment.getComment());
			newPaidPaymentCmmitment.setStatus(true);
			newPaidPaymentCmmitment.setEnable(true);
			newPaidPaymentCmmitment.setStudentTuition(paymentCommitment.getStudentTuition());
			try {
				this.baseService.save(newPaymentCommitment);
				this.baseService.save(newPaidPaymentCmmitment);
				
				
				
				/*
				  Désaction des paiements qui ont été effectués sur l'engagement 
				  et ajout de nouveaux paiements actifs correspondant à ces paiements avec l'ID du nouvel engagement créé
				 */
				/*for(Payment payment : payments) {
					Payment newPayment = new Payment(payment);
					newPayment.setEnable(true);
					newPayment.setPaymentCommitment(newPaymentCommitment);
					this.baseService.save(newPayment);
					
					payment.setEnable(false);
					this.baseService.save(payment);
				}*/
				
				for(Payment payment : payments) {
					Payment newPayment = new Payment(payment);
					newPayment.setEnable(true);
					//newPayment.setPaymentCommitment(newPaymentCommitment);
					newPayment.setPaymentCommitment(newPaidPaymentCmmitment);
					this.baseService.save(newPayment);
					
					payment.setEnable(false);
					//payment.setPaymentCommitment(newPaidPaymentCmmitment);
					this.baseService.save(payment);
				}
				
				// Abandon de l'engagement
				paymentCommitment.setEnable(false);
				this.baseService.save(paymentCommitment);
			} catch (Exception e) {
				e.printStackTrace();
				newPaymentCommitment.setError("Erreur lors de la désactivation de la tranche !");
			}
			
		}
		
		//Retour du nouvel engagement actif créé et soldé
		return newPaymentCommitment;
	}
	
	@RequestMapping(value = "/enablePaymentCommitment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PaymentCommitment enablePaymentCommitment(@RequestBody PaymentCommitment paymentCommitment) {
		LOGGER.info("Enable PaymentCommitment : " + paymentCommitment.getId());
		
		StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, paymentCommitment.getStudentTuitionId());
		
		/* 
		Récupération du montant max d'un engagement pouvant être créé sur la tranche
		*/
		Double maxAmountRemaining = this.amountMaxRemainingStudentTuition(st);
		
		if(paymentCommitment.getAmount() > maxAmountRemaining) {
			paymentCommitment.setError("Le montant de l'engagement à activer est supérieur au montant total restant sur la tranche ! \n Montant max pouvant être créé sur un engagement : " + maxAmountRemaining);
		}
		else {
			try {
				paymentCommitment.setEnable(true);
				this.baseService.save(paymentCommitment);
				paymentCommitment.setError(null);
			} catch (Exception e) {
				System.out.println(e.getMessage());
				paymentCommitment.setError("Erreur");
			}
		}
		
		return paymentCommitment;
	}
	
	/* Vérification au niveau du Frontend pour ne pas permettre la désactivation d'une tranche sur laquelle un paiement a été déjà effectué */
	@RequestMapping(value = "/disableStudentTuition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView disableStudentTuition(@RequestBody TuitionView tuitionView) {
		LOGGER.info("Disable StudentTuitoin : " + tuitionView.getStudentTuitionId());
		System.out.println("Entrée 1");
		try {
			
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, tuitionView.getStudentTuitionId());
			List<PaymentCommitment> spc = (List) baseService.loadAllByColumn(PaymentCommitment.class, "studentTuition.id", st.getId());
			Boolean isRebate = false;
			System.out.println("Entrée 2");
			//Liste des engagements de la tranche
			List<PaymentCommitment> paymentCommitments = (List) baseService.loadAllByColumn(PaymentCommitment.class, "studentTuition.id", st.getId());
			if(paymentCommitments.isEmpty()) {
				System.out.println("Pas d'engagement");
				// Vérifier s'il y a des payements sur la tranches
				// List<Payment> payments = (List) baseService.loadAllByColumn(Payment.class, "studentTuition", st.getId());
				List<Payment> payments= (List) baseService.loadByParentsIds(Payment.class, "studentTuition",  st.getId(), null, null);
				if(!payments.isEmpty() || payments.size() > 0) {
					System.out.println("il y a des paiements sur la tranche");
					double totalPayment = 0d, restToPay = 0d;
					for(Payment payment: payments) {
						
						if(payment.getAmount()!=null)
							totalPayment += payment.getAmount();
						if(payment.getRebate()!=0){
							isRebate = true;
							totalPayment += payment.getRebate();
						}
							
					}
					if(totalPayment<st.getTuition().getAmount()){
						restToPay = st.getTuition().getAmount() - totalPayment;
						//Transformer chaque payment en tranche
						System.out.println("reste à payer "+ restToPay);
						for(Payment payment: payments) {
							System.out.println("Création des tranches avec les paiements ");
							Tuition sysTuition = new Tuition();
							sysTuition.setCreateDate(new Date());
							
							sysTuition.setModifiedBy(tuitionView.getModBy() != null ?tuitionView.getModBy():1 );
							sysTuition.setModDate(new Date());
							sysTuition.setDueDate(payment.getStudentTuition().getTuition().getDueDate());
							sysTuition.setRemindDate(payment.getStudentTuition().getTuition().getRemindDate());
							sysTuition.setDisableTuitionGeneration(true);
							//Vérifier s'il y a pas de remise
							
							if(payment.getAmount()!=null){
								sysTuition.setAmount(payment.getAmount());
							}
							if( payment.getRebate()>0){
								System.out.println("Montant remise "+ payment.getRebate());
								sysTuition.setAmount(payment.getRebate());
							}else{
								//
							}
							sysTuition.setSchoolYear(payment.getStudentTuition().getTuition().getSchoolYear());
							sysTuition.setTuitionType(payment.getStudentTuition().getTuition().getTuitionType());
							System.out.println("Montant de la tranche "+payment.getRebate());
							this.baseService.save(sysTuition);
							//Affecter la tranche à l'étudiant
							StudentTuition newSt = new StudentTuition();
							newSt.setCreateDate(st.getCreateDate());
							newSt.setEnable(true);
							newSt.setKioskRemindDate(st.getKioskRemindDate());
							newSt.setLastRemindDate(st.getLastRemindDate());
							newSt.setRemindMethod(st.getRemindMethod());
							newSt.setRemondCount(st.getRemondCount());
							newSt.setsEnrollment(st.getsEnrollment());
							newSt.setStudent(st.getStudent());
							newSt.setStudentCourse(st.getStudentCourse());
							newSt.setTuition(sysTuition);
							this.baseService.save(newSt);
							//effectuer le paiement de la tranche
							if(isRebate == false){
								Payment pay = new Payment();
								pay.setCreateDate(new Date());
								pay.setModDate(new Date());
								pay.setModifiedBy(tuitionView.getModBy()!= null ?tuitionView.getModBy():1);
								pay.setPaymentDate(payment.getPaymentDate());
								pay.setBankPaymentDate(payment.getBankPaymentDate());
								pay.setAmount(payment.getAmount());
								pay.setCurrency(payment.getCurrency());
								pay.setComment("Payement effectué suite à la désactivation de la tranche "+st.getTuition().getTuitionType().getName());
								pay.setModifiedBy(tuitionView.getModBy() != null ?tuitionView.getModBy():1);
								pay.setStudentTuition(newSt);
								pay.setBank(payment.getBank());
								pay.setSlipNumber(payment.getSlipNumber());
								pay.setEnable(true);
								this.baseService.save(pay);
							}
							if(isRebate == true){
								Payment pay = new Payment();
								pay.setCreateDate(new Date());
								pay.setModDate(new Date());
								// pay.setModifiedBy(tuitionView.getModBy()!= null ?tuitionView.getModBy():1);
								pay.setPaymentDate(payment.getPaymentDate());
								pay.setBankPaymentDate(payment.getBankPaymentDate());
								pay.setRebate(payment.getRebate());
								pay.setAmount(0d);
								pay.setCurrency(payment.getCurrency());
								pay.setComment("Remise effectuée suite à la désactivation de la tranche "+st.getTuition().getTuitionType().getName());
								pay.setModifiedBy(tuitionView.getModBy()!= null ?tuitionView.getModBy():1);
								pay.setStudentTuition(newSt);
								pay.setBank(payment.getBank());
								pay.setSlipNumber(payment.getSlipNumber());
								pay.setEnable(true);
								this.baseService.save(pay);
							}
							//Désactiver le payement
							payment.setEnable(false);
							this.baseService.save(payment);
						}
						//Créer une tranche avec le reste non payé
						if(restToPay>0){
							Tuition sysTuition = new Tuition();
							sysTuition.setCreateDate(new Date());
							
							sysTuition.setModifiedBy(tuitionView.getModBy() != null ?tuitionView.getModBy():1 );
							sysTuition.setModDate(new Date());
							sysTuition.setDueDate(tuitionView.getDueDate());
							sysTuition.setRemindDate(st.getTuition().getRemindDate());
							sysTuition.setDisableTuitionGeneration(true);
							sysTuition.setAmount(restToPay);
							
							sysTuition.setSchoolYear(st.getTuition().getSchoolYear());
							sysTuition.setTuitionType(st.getTuition().getTuitionType());
							this.baseService.save(sysTuition);
							//Affecter la tranche à l'étudiant
							StudentTuition newSt = new StudentTuition();
							newSt.setCreateDate(st.getCreateDate());
							newSt.setEnable(true);
							newSt.setKioskRemindDate(st.getKioskRemindDate());
							newSt.setLastRemindDate(st.getLastRemindDate());
							newSt.setRemindMethod(st.getRemindMethod());
							newSt.setRemondCount(st.getRemondCount());
							newSt.setsEnrollment(st.getsEnrollment());
							newSt.setStudent(st.getStudent());
							newSt.setStudentCourse(st.getStudentCourse() != null ? st.getStudentCourse():null);
							newSt.setTuition(sysTuition);
							this.baseService.save(newSt);
						}else{
							//
						}
					
						// Désactiver la tranche principale
						st.setEnable(false);
						
						this.baseService.save(st);
						
						tuitionView.setEnable(false);
					}else{
						//
					}
					
					
					
				}else{
					//S'il n'y a pas de paiements sur la tranche
					st.setEnable(false);
					
					this.baseService.save(st);
					
					tuitionView.setEnable(false);
					
				}
				
				
			}else{
				//Il y a d'engagements
				tuitionView.setHasCommitment(true);
			}
			
			
			// Récupération et désactivation des engagement de la tranches
//			this.enableOrDisablePaymentCommitmentAndPaymentByStudentTuition(st, false);
//			
//			st.setEnable(false);
//			this.baseService.save(st);
//			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return tuitionView;
	}
	
	@RequestMapping(value = "/disableStudentTuitionAfterPayment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView disableStudentTuitionAfterPayment(@RequestBody TuitionView tuitionView) {
		LOGGER.info("Disable StudentTuitoin : " + tuitionView.getStudentTuitionId());
		
		try {
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, tuitionView.getStudentTuitionId());
			st.setEnable(false);
			this.baseService.save(st);
			//TuitionType tuitionType = (TuitionType) baseService.getById(TuitionType.class, st.getTuition().getTuitionType().getId());
			// Récupération et désactivation des engagement de la tranches
			this.enableOrDisablePaymentCommitmentAndPaymentByStudentTuition(st, false);
			
			
			List<PaymentCommitmentVO> paymentCommitmentVOList = new ArrayList<PaymentCommitmentVO>();
			
			try {
				paymentCommitmentVOList = this.baseService.getCommitmentPayment(st.getId());
			} catch(Exception e) {
				e.printStackTrace();
			}
			
			//List<Payment> pays= (List) baseService.loadByParentsIds(Payment.class, "studentTuition", st.getId(), null, null);
			double total = 0.0;
			for(PaymentCommitmentVO payment: paymentCommitmentVOList) {
				total += payment.getPaid();
			}	
			Tuition newSystTuition = st.getTuition();
			newSystTuition.setAmount(tuitionView.getBalance());
			newSystTuition.setId(null);
			this.baseService.save(newSystTuition);
			
			//newSt.getTuition().setAmount(st.getTuition().getAmount()-total);
			StudentTuition newSt = new StudentTuition();
			newSt.setCreateDate(st.getCreateDate());
			newSt.setEnable(true);
			newSt.setKioskRemindDate(st.getKioskRemindDate());
			newSt.setLastRemindDate(st.getLastRemindDate());
			newSt.setRemindMethod(st.getRemindMethod());
			newSt.setRemondCount(st.getRemondCount());
			newSt.setsEnrollment(st.getsEnrollment());
			newSt.setStudent(st.getStudent());
			newSt.setStudentCourse(st.getStudentCourse());
			//newSt.setTuition(st.getTuition());
			
			//newSt.setId(null);
			newSt.setTuition(newSystTuition);
			this.baseService.save(newSt);
			
			Tuition newPaidSystTuition = st.getTuition();
			newPaidSystTuition.setAmount(tuitionView.getPaid());
			newPaidSystTuition.setId(null);
			this.baseService.save(newPaidSystTuition);

			//StudentTuition newPaidSt = st;
			StudentTuition newPaidSt = new StudentTuition();
			newPaidSt.setCreateDate(st.getCreateDate());
			newPaidSt.setEnable(true);
			newPaidSt.setKioskRemindDate(st.getKioskRemindDate());
			newPaidSt.setLastRemindDate(st.getLastRemindDate());
			newPaidSt.setRemindMethod(st.getRemindMethod());
			newPaidSt.setRemondCount(st.getRemondCount());
			newPaidSt.setsEnrollment(st.getsEnrollment());
			newPaidSt.setStudent(st.getStudent());
			newPaidSt.setStudentCourse(st.getStudentCourse());
			//newPaidSt.setId(null);
			newPaidSt.setTuition(newPaidSystTuition);
			this.baseService.save(newPaidSt);
			
			//Lier les paiement à la nouvelle tranche
			List<Payment> payments = (List) baseService.loadAllByColumn(Payment.class, "studentTuition.id", st.getId());
			if(payments.size() > 0) {
				for(Payment payment: payments) {
					if(payment.getRebate() > 0) {
						//payment.setStudentTuition(newSt);
					}
					else {
						payment.setStudentTuition(newPaidSt);
						payment.setEnable(true);
					}
					this.baseService.save(payment);
				}
			}
			
			List<PaymentCommitment> paymentCommitments = (List) baseService.loadAllByColumn(PaymentCommitment.class, "studentTuition.id", st.getId());
			if(paymentCommitments.size() > 0) {
				for(PaymentCommitment paymentCommitment: paymentCommitments) {
					paymentCommitment.setStudentTuition(newPaidSt);
					this.baseService.save(paymentCommitment);
				}
			}
			
			tuitionView.setEnable(false);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return tuitionView;
	}
	
	@RequestMapping(value = "/enableStudentTuition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TuitionView enableStudentTuition(@RequestBody TuitionView tuitionView) {
		LOGGER.info("Enable StudentTuitoin : " + tuitionView.getStudentTuitionId());
		
		try {
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, tuitionView.getStudentTuitionId());
			
			// Récupération et activation des engagement de la tranches
			this.enableOrDisablePaymentCommitmentAndPaymentByStudentTuition(st, true);
			
			st.setEnable(true);
			this.baseService.save(st);
			
			tuitionView.setEnable(true);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return tuitionView;
	}
	
	public void enableOrDisablePaymentCommitmentAndPaymentByStudentTuition(StudentTuition studentTuition, Boolean enable) {
		// Récupération et activation/désactivation des engagement de la tranches
		List<PaymentCommitment> paymentCommitments = (List) baseService.loadAllByColumn(PaymentCommitment.class, "studentTuition.id", studentTuition.getId());
		if(paymentCommitments.size() > 0) {
			for(PaymentCommitment paymentCommitment: paymentCommitments) {
				paymentCommitment.setEnable(enable);
				this.baseService.save(paymentCommitment);
			}
		}
		
		// Récupération et activation/désactivation des remises effectuées sur la tranche 
		List<Payment> payments = (List) baseService.loadAllByColumn(Payment.class, "studentTuition.id", studentTuition.getId());
		if(payments.size() > 0) {
			for(Payment payment: payments) {
				payment.setEnable(enable);
				this.baseService.save(payment);
			}
		}
	}
	
	@RequestMapping(value = "/getStudentParent", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<ParentVO> getStudentParent(@RequestBody Long studentId) {
		LOGGER.info("Parents for studentId: " + studentId);
		List<ParentVO> pts = (List) baseService.getStudentParent(studentId);
		return pts;
	}
	@RequestMapping(value = "/getStudentBySchoolYearAndClass", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getStudentBySchoolYearAndClass(@RequestBody AnyVO any) {
		LOGGER.info("Students for: " + any.getId1()+" "+any.getId2());
		List<AnyVO> retList = new ArrayList<>();
		List<AnyVO> pts = (List) baseService.getStudentBySchoolYearAndClass(any);
		List<Cico> cicos = null;
		List<Long> longList = new ArrayList<>();
		for(AnyVO an: pts){
			User user = (User)this.baseService.getById(User.class, an.getId1());
			if(user!=null)
				 cicos = this.userService.getTodayUserCICO(user, new Date());
			
			if(!cicos.isEmpty()){
				System.out.println("Badger");
				Collections.reverse(cicos);
				Cico ci = cicos.get(0);
				if(ci.getStatus()==0){
					System.out.println("Présent");
					an.setStatus1(0l);
					System.out.println("Présent");
				}
					
				else if(ci.getStatus()==1&&ci.getDuration()>0)
					an.setStatus1(1l);
			}else{
				an.setStatus1(2l);
			}
			
			if(!longList.contains(an.getId1().longValue())){
				longList.add(an.getId1().longValue());
				retList.add(an);
			}
		}
		return retList;
	}
	
	@RequestMapping(value = "/getAllStudentHaveCourseToday", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getAllStudentHaveCourseToday(@RequestBody AnyVO any) {
	    LOGGER.info("Students for: " + any);
	    System.out.println(any.getId1() + " " + any.getId2() + " " + any.getDate1() + " " + any.getId3());
	    
	    List<AnyVO> list = baseService.getAllStudentHaveCourseToday(any);
	    List<AnyVO> retList = new ArrayList<>();
	    List<AnyVO> retList1 = new ArrayList<>();
	    List<Long> longList = new ArrayList<>();
	    List<Cico> cicos = null;

	 
	    for (AnyVO a : list) {
	        if (!longList.contains(a.getId1().longValue())) {
	            longList.add(a.getId1().longValue());
	            retList1.add(a);
	        }
	    }

	    for (AnyVO an : retList1) {
	        if (any.getDate1().getYear() == new Date().getYear() &&
	            any.getDate1().getMonth() == new Date().getMonth() &&
	            any.getDate1().getDay() == new Date().getDay()) {

	            System.out.println("Aujourd'hui");
	            User user = (User) this.baseService.getById(User.class, an.getId1());
	            if (user != null) {
	                System.out.println("User not null " + any.getDate1() + " today java date " + new Date());
	                cicos = this.userService.getADateCico(user, any.getDate1());
	                System.out.println("Cico length " + an.getString1() + " " + cicos.size());
	            }

	            if (cicos != null && !cicos.isEmpty()) {
	                System.out.println(an.getString1() + " Badger");
	                Collections.reverse(cicos);
	                Cico ci = cicos.get(0);

	                if (ci.getStatus() == 0) {
	                    an.setStatus1(0L); // Présent
	                } else if (ci.getStatus() == 1 && ci.getDuration() > 0) {
	                    an.setStatus1(1L); // Sorti
	                }
	            } else {
	                System.out.println(an.getString1() + " Pas Badger");
	                an.setStatus1(2L); // Pas badgé
	            }
	            an.setDate1(any.getDate1());
	            retList.add(an);

	        } else {
	            System.out.println("Autre date");
	            if (any.getId1() == 0) {
	                an.setStatus1(0L);
	            } else {
	                an.setStatus1(2L);
	            }
	            retList.add(an);
	        }
	    }

	    return retList;
	}

	
	@RequestMapping(value = "/getStudentADateCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseVO> getStudentTodayCourse(@RequestBody AnyVO any) {
		LOGGER.info("Students cours for: " + any.getId1());
		// System.out.println(any.getId1()+" "+any.getId2()+" "+ any.getDate1()+" "+any.getId3());
		List<CourseVO> list = baseService.getStudentADateCourse(any.getId1(), any.getDate1());
		List<CourseVO> retLis1 = new ArrayList<>();
		List<CourseVO> retList = new ArrayList<>();
		List<Cico> cicos = null;
		List<Long> longs = new ArrayList<>();
		User user = (User)this.baseService.getById(User.class, any.getId1());
		java.time.LocalDateTime beginHour = null;
		java.time.LocalDateTime endHour = null;
		java.time.LocalDateTime nowHour = new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
		java.time.LocalDateTime coHour = null;
		java.time.LocalDateTime ciHour = null;
		System.out.println("Voir la liste des cours de l'étudiant");
		if(user!=null){
			 cicos = this.userService.getADateCico(user, any.getDate1());
		}else{
			cicos = new ArrayList<>();
		}
		
		if(cicos!=null && !cicos.isEmpty()){// Si l'étudiant a badgé
			System.out.println("Badgé");
			if(!list.isEmpty()){
				System.out.println("Il a cours");
				if(any.getDate1().getYear()==new Date().getYear()&&any.getDate1().getMonth()==new Date().getMonth()
						&&any.getDate1().getDay()==new Date().getDay()){
					System.out.println("Aujourd'hui");
					for(Cico cico : cicos){
						for(CourseVO c:list){
							beginHour = java.time.LocalDateTime.now().withHour(c.getBeginHourTimePeriod().intValue()).withMinute(c.getBeginMinuteTimePeriod().intValue());
							endHour = java.time.LocalDateTime.now().withHour(c.getEndHourTimePeriod().intValue()).withMinute(c.getEndMinuteTimePeriod().intValue());

							ciHour = java.time.LocalDateTime.now().withHour((int)cico.getCi().getHours()).withMinute((int)cico.getCi().getMinutes());
							if(cico.getCo()!=null){
								//Si l'étudiant est reparti après le badge
								coHour =  java.time.LocalDateTime.now().withHour((int)cico.getCo().getHours()).withMinute((int)cico.getCo().getMinutes());
								if(coHour.isAfter(endHour) && ciHour.isBefore(endHour)){
									//Si l'étudiant est reparti après la fin du cours
									System.out.println(c.getSubject()+" l'étudiant est reparti après la fin du cours");
									c.setStatus((byte)1);
									//retList.add(c);
								}
								else if(coHour.isBefore(endHour) && beginHour.isBefore(coHour)){
									//Si l'étudiant est reparti avant la fin du cours qui a déja commencé
									System.out.println(c.getSubject()+" l'étudiant est reparti avant la fin du cours qui a déja commencé");
									c.setStatus((byte)2);
									//retList.add(c);
								}else if(coHour.isBefore(beginHour)&& beginHour.isAfter(nowHour) ){
									//Si l'étudiant est reparti avant la fin du cours qui n'a pas encore commencé
									System.out.println(c.getSubject()+" l'étudiant est reparti avant le d'but d'un cours commencé");
									c.setStatus((byte)0);
									//retList.add(c);
								}else if(coHour.isBefore(beginHour)&& beginHour.isBefore(nowHour) ){
									//Si l'étudiant est reparti avant la fin du cours qui n'a pas encore commencé
									System.out.println(c.getSubject()+" l'étudiant est reparti avant le debut d'un cours qui vient de commencer");
									c.setStatus((byte)2);
									//retList.add(c);
								}
								else if(ciHour.isAfter(endHour)){
									c.setStatus((byte)2);
									//retList.add(c);
								}
								
							}else{
								// L'étudiant a badgé et n'est pas encore reparti (Sorit de l'enceinte du campus)
								if(beginHour.isBefore(ciHour)&&ciHour.isBefore(endHour)){
									//Si l'étudiant est venu avant la fin du cours
									c.setStatus((byte)1);
									//retList.add(c);
								}else if(beginHour.isBefore(ciHour)&&ciHour.isBefore(endHour)&&beginHour.isBefore(nowHour)){
									//Si l'étudiant vient après la fin du cours
									c.setStatus((byte)1);
									//retList.add(c);
								}else if(ciHour.isBefore(beginHour)&&beginHour.isAfter(nowHour)){
									//Si l'étudiant vient après la fin du cours
									c.setStatus((byte)0);
									//retList.add(c);
								}else if(ciHour.isBefore(beginHour)&&beginHour.isBefore(nowHour)){
									//Si l'étudiant vient après la fin du cours
									c.setStatus((byte)1);
									//retList.add(c);
								}else if(ciHour.isAfter(endHour)){
									//Si l'étudiant vient après la fin du cours
									c.setStatus((byte)2);
									//retList.add(c);
								}
							}
							retLis1.add(c);
						}
					}
				}else{
					System.out.println("Autre date");
					for(Cico cico : cicos){
						for(CourseVO c:list){
							beginHour = java.time.LocalDateTime.now().withHour(c.getBeginHourTimePeriod().intValue()).withMinute(c.getBeginMinuteTimePeriod().intValue());
							endHour = java.time.LocalDateTime.now().withHour(c.getEndHourTimePeriod().intValue()).withMinute(c.getEndMinuteTimePeriod().intValue());

							ciHour = java.time.LocalDateTime.now().withHour((int)cico.getCi().getHours()).withMinute((int)cico.getCi().getMinutes());
							if(cico.getCo()!=null){
								//Si l'étudiant est reparti après le badge
								coHour =  java.time.LocalDateTime.now().withHour((int)cico.getCo().getHours()).withMinute((int)cico.getCo().getMinutes());
								if(coHour.isAfter(endHour) && ciHour.isBefore(endHour)){
									//Si l'étudiant est reparti après la fin du cours
									System.out.println(c.getSubject()+" l'étudiant est reparti après la fin du cours");
									c.setStatus((byte)1);
									//retList.add(c);
								}
								
								else if(ciHour.isAfter(endHour)){
									c.setStatus((byte)2);
									//retList.add(c);
								}
								
							}else{
								// L'étudiant a badgé et n'est pas encore reparti (Sorit de l'enceinte du campus)
								if(ciHour.isBefore(endHour)){
									//Si l'étudiant est venu avant la fin du cours
									c.setStatus((byte)1);
									//retList.add(c);
								}else{
									
								}
							}
							retLis1.add(c);
						}
					}
				}
				
				
				//Si l'étudiant a cours
				
			}
			
		}else{// Si l'étudiant n'a pas badgé
			System.out.println("Non Badgé");
			if(!list.isEmpty()){//Si l'étudiant a cours
				for(CourseVO c : list){
					beginHour = java.time.LocalDateTime.now().withHour(c.getBeginHourTimePeriod().intValue()).withMinute(c.getBeginMinuteTimePeriod().intValue());
					if(beginHour.isAfter(nowHour)){
						//SI le cours n'a pas encore commencé
						c.setStatus((byte)0);
						retLis1.add(c);
					}else{
						//Si le cours a déja commencé
						c.setStatus((byte)2);
						retLis1.add(c);
					}
				}
			}else{
				//Si n'a pas de cours à la date demandée
				CourseVO c = new CourseVO();
				c.setStatus((byte)2);
				c.setSubject("Cet étudiant n'a pas de cours à cette date");
				retLis1.add(c);
			}
		}
	
		for(CourseVO c: retLis1){
			if(!longs.contains(c.getId().longValue())){
				longs.add(c.getId().longValue());
				retList.add(c);
			}
		}
		
		return retList;
	}
	
	
	@RequestMapping(value = "/diplomaAuthenticity", method = RequestMethod.POST, headers = "Accept=application/json")
	public String save(@RequestBody Degree degree) {

			Degree dGr = (Degree) userService.findByColumn(Degree.class, "degreeNumber", degree.getDegreeNumber());
			
			if(dGr != null) {
				
				Student std = (Student) baseService.getById(Student.class, dGr.getStudentId());
				
				return  std.getLastName() +" "+ std.getFirstName() + " a obtenu avec succès un diplôme délivré par iPnet Institute of Technology,"+
						" portant le numéro de référence : "+ dGr.getDegreeNumber();
		
			}else {
				return "Le numéro de diplôme fourni n'est pas reconnu par iPnet Institute of Technology !";
			}
			
	}
	
	@RequestMapping(value = "/getStudentAttendanceWithCourses", method = RequestMethod.POST, headers = "Accept=application/json")
	 public List<StudentAttendanceResponse> getStudentAttendanceWithCourses(@RequestBody AnyVO any) {
	        

	        return baseService.getStudentAttendanceWithCourses(any);

	       

	    }
	
	
}