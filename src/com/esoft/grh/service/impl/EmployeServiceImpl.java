package com.esoft.grh.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.grh.dao.EmployeeDao;
import com.esoft.grh.dao.FiscalYearPayParameterDao;
import com.esoft.grh.service.AvantageTypeService;
import com.esoft.grh.service.AvantageValueService;
import com.esoft.grh.service.EmployeeService;
import com.esoft.model.grh.Avantage;
import com.esoft.model.grh.AvantageType;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Contract;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.EmployeeType;
import com.esoft.model.grh.FiscalYearPayParameter;
import com.esoft.model.grh.LetterContentVo;
import com.esoft.model.grh.PaiementMode;
import com.esoft.model.grh.PayDetail;
import com.esoft.model.grh.PayParameter;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.PaySlipAvantageValue;
import com.esoft.model.grh.PaySlipHisory;
import com.esoft.model.grh.Periode;
import com.esoft.model.kiosk.EmployeeKiosk;
import com.esoft.service.BaseService;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Service(value = "employeeService")
public class EmployeServiceImpl implements EmployeeService {

	@Autowired
	@Qualifier(value = "employeeDao")
	private EmployeeDao employeeDao;

	@Autowired
	BaseService baseService;

	@Autowired
	@Qualifier(value = "fiscalYearPayParameterDao")
	private FiscalYearPayParameterDao fiscalYearPayParameterDao;

	@Autowired
	@Qualifier(value = "avantageValueService")
	private AvantageValueService avantageValueService;

	@Autowired
	@Qualifier(value = "avantageTypeService")
	private AvantageTypeService avantageTypeService;

	@Override
	public List<PaySlip> calculateAllEmployeePaySlip(Periode periode) {
		System.out.println("calcul des salaire avec la periode");
		List<PaySlip> paySlips = new ArrayList<>();
		// List<Employee> employees = (List) baseService.loadAll(Employee.class);
		List<Employee> employees = (List) employeeDao.findActiveEmployees();
		System.out.println("emp active liste 1" + employees.toString());

		baseService.save(periode);
		int i = 0;
		for (Employee emp : employees) {
			System.out.println("employee " + i);

			PaySlip ps = new PaySlip();
			ps = this.calculateEmployePaySlip(emp, periode, ps);
			if (ps != null) {
				ps.setPeriode(periode);
				ps.setPayDate(new Date());
				baseService.save(ps);
				System.out.println("paySlip : " + ps);
				System.out.println("debut mis à jour des paySlipAvantageValue ");
				List<AvantageValue> avantageValues = avantageValueService.findActiveAvantageValueByEmploye(emp);

				for (AvantageValue av : avantageValues) {
					PaySlipAvantageValue paySlipAvantageValue = new PaySlipAvantageValue(ps, av);
					System.out.println("paySlipAvantageValue à mettre e jour : " + paySlipAvantageValue);
					baseService.save(paySlipAvantageValue);
				}
				System.out.println("fin mis à jour des paySlipAvantageValue ");
				paySlips.add(ps);
			}
			i++;
		}
		return paySlips;
	}

	@Override
	public List<PaySlip> calculateAllEmployeePaySlip(Periode periode, PaiementMode paiementMode) {
		System.out.println("calcul des salaire avec la periode et le mode de paiement");

		List<PaySlip> paySlips = new ArrayList<>();
		// List<Employee> employees = (List) baseService.loadAll(Employee.class);

		// Active Employee PaySlip calculate
		List<Employee> employees = (List) employeeDao.findActiveEmployees();
		System.out.println("On a au total nbEmployee= " + employees.size());
		baseService.save(periode);

		/* Enregistrement du PAY_SLIP_HISTORY */
		PaySlipHisory paySlipHistory = new PaySlipHisory();
		paySlipHistory.setPeriode(periode);
		paySlipHistory.setPaiementMode(paiementMode);
		paySlipHistory.setPayDate(new Date());
		paySlipHistory.setStatus((short) 1);
		baseService.save(paySlipHistory);

		int i = 0;
		for (Employee emp : employees) {
			System.out.println("employee " + i);

			PaySlip ps = new PaySlip();
			ps = this.calculateEmployePaySlip(emp, periode, ps);

			if (ps != null) {
				ps.setPeriode(periode);
				ps.setPaiementMode(paiementMode);
				// ps.setPayDate(new Date()); Prendre la date de paySlipHistory
				ps.setPayDate(paySlipHistory.getPayDate());
				// Gestion de paySlipHistory sur chaque paySlip
				ps.setPaySlipHisory(paySlipHistory);
				ps.setStatus((short) 1);
				baseService.save(ps);
				System.out.println("paySlip : " + ps);
				System.out.println("debut mis à jour des paySlipAvantageValue ");
				List<AvantageValue> avantageValues = avantageValueService.findActiveAvantageValueByEmploye(emp);

				for (AvantageValue av : avantageValues) {
					PaySlipAvantageValue paySlipAvantageValue = new PaySlipAvantageValue(ps, av);
					System.out.println("paySlipAvantageValue à mettre e jour : " + paySlipAvantageValue);
					baseService.save(paySlipAvantageValue);
				}
				System.out.println("fin mis à jour des paySlipAvantageValue ");
				paySlips.add(ps);
			}
			i++;
		}

		employees = (List) employeeDao.findActiveServiceProvider();
		System.out.println("On a au total nbEmployee= " + employees.size());
		for (Employee emp : employees) {
			PaySlip paySlip = new PaySlip();
			paySlip = this.calculateServiceProviderPaySlip(emp, periode, paySlip);
			if (paySlip != null) {
				paySlip.setPeriode(periode);
				paySlip.setPaiementMode(paiementMode);
				paySlip.setPayDate(new Date());
				paySlip.setEmployee(emp);
				baseService.save(paySlip);
				paySlips.add(paySlip);

			}

		}

		return paySlips;
	}

	@Override
	public PaySlipHisory calculateAllEmployeePaySlipAndReturnPaySlipHistory(Periode periode,
			PaiementMode paiementMode) {
		System.out.println("calcul des salaire avec la periode et le mode de paiement");

		List<PaySlip> paySlips = new ArrayList<>();
		// List<Employee> employees = (List) baseService.loadAll(Employee.class);

		// Active Employee PaySlip calculate
		List<Employee> employees = (List) employeeDao.findActiveEmployees();
		System.out.println("On a au total nbEmployee= " + employees.size());

		baseService.save(periode);

		/* Enregistrement du PAY_SLIP_HISTORY */
		PaySlipHisory paySlipHistory = new PaySlipHisory();
		paySlipHistory.setPeriode(periode);
		paySlipHistory.setPaiementMode(paiementMode);
		paySlipHistory.setPayDate(new Date());
		paySlipHistory.setStatus((short) 0);
		baseService.save(paySlipHistory);

		int i = 0;
		for (Employee emp : employees) {
			System.out.println("employee " + i + emp.getLastName() + " " + emp.getFirstName());
			PaySlip ps = new PaySlip();

			ps = this.calculateEmployePaySlip(emp, periode, ps);

			if (ps != null) {
				ps.setPeriode(periode);

				ps.setPaiementMode(paiementMode);
				// ps.setPayDate(new Date()); Prendre la date de paySlipHistory
				ps.setPayDate(paySlipHistory.getPayDate());
				// Gestion de paySlipHistory sur chaque paySlip
				ps.setPaySlipHisory(paySlipHistory);
				ps.setStatus((short) 1);
				baseService.save(ps);
				System.out.println("paySlip : " + ps);
				System.out.println("debut mis à jour des paySlipAvantageValue ");
				List<AvantageValue> avantageValues = avantageValueService.findActiveAvantageValueByEmploye(emp);

				for (AvantageValue av : avantageValues) {
					PaySlipAvantageValue paySlipAvantageValue = new PaySlipAvantageValue(ps, av);
					System.out.println("paySlipAvantageValue à mettre e jour : " + paySlipAvantageValue);
					baseService.save(paySlipAvantageValue);
				}
				System.out.println("fin mis à jour des paySlipAvantageValue ");
				paySlips.add(ps);
			}
			i++;
		}

		employees = (List) employeeDao.findActiveServiceProvider();
		System.out.println("On a au total nbEmployee= " + employees.size());
		for (Employee emp : employees) {
			PaySlip ps = new PaySlip();

			ps = this.calculateServiceProviderPaySlip(emp, paySlipHistory.getPeriode(), ps);

			if (ps != null) {
				ps.setPeriode(paySlipHistory.getPeriode());
				ps.setPaiementMode(paySlipHistory.getPaiementMode());
				// ps.setPayDate(new Date()); Prendre la date de paySlipHistory
				ps.setPayDate(paySlipHistory.getPayDate());
				// Gestion de paySlipHistory sur chaque paySlip
				ps.setPaySlipHisory(paySlipHistory);
				ps.setStatus((short) 1);

				ps.setEmployee(emp);
				baseService.save(ps);
				paySlips.add(ps);

			}

		}

		// return paySlips;
		return paySlipHistory;
	}

	/* 10/11/2020 - Adébayor */
	@Override
	public PaySlipHisory createAllEmployeePaySlipAndReturnPaySlipHistory(PaySlipHisory paySlipHistory) {
		System.out.println("calcul des salaire avec la periode et le mode de paiement");

		List<Employee> employees = (List) employeeDao.findAllActiveEmployeesAndServiceProvider();
		System.out.println("On a au total nbEmployee= " + employees.size());

		baseService.save(paySlipHistory.getPeriode());

		/* Enregistrement du PAY_SLIP_HISTORY */
		paySlipHistory.setPayDate(new Date());
		paySlipHistory.setStatus((short) 0);
		baseService.save(paySlipHistory);

		int i = 0;
		for (Employee emp : employees) {
			System.out.println("employee " + i + emp.getLastName() + " " + emp.getFirstName());
			PaySlip ps = new PaySlip();

			ps = calculatePaySlipAndAvantagesValuesForEmployee(paySlipHistory, emp, ps);

			i++;

		}

		// return paySlips;
		return paySlipHistory;
	}

	public PaySlip calculatePaySlipAndAvantagesValuesForEmployee(PaySlipHisory paySlipHistory, Employee employee,
			PaySlip ps) {
		// PaySlip ps = new PaySlip();

		if (employee.getEmployeeType() != EmployeeType.CONTRACTUEL
				&& employee.getEmployeeType() != EmployeeType.STAGIAIRE) {
			ps = this.calculateEmployePaySlip(employee, paySlipHistory.getPeriode(), ps);
			System.out.println("passe 001 employee : " + ps);
		}
		// Si CONTRACTUEL ou STAGIAIRE
		else {
			ps = this.calculateServiceProviderPaySlip(employee, paySlipHistory.getPeriode(), ps);
			System.out.println("passe 001 CONTRACTUEL");
		}

		if (ps != null && ps.getEmployee() != null && ps.getEmployee().getStatus().intValue() == 1) {// 10-05-2022 : &&
																										// ps.getEmployee()
																										// != null &&
																										// ps.getEmployee().getStatus().intValue()
																										// == 1
			ps.setPeriode(paySlipHistory.getPeriode());

			ps.setPaiementMode(paySlipHistory.getPaiementMode());
			// ps.setPayDate(new Date()); Prendre la date de paySlipHistory
			ps.setPayDate(paySlipHistory.getPayDate());
			// Gestion de paySlipHistory sur chaque paySlip
			ps.setPaySlipHisory(paySlipHistory);
			ps.setStatus((short) 1);
			baseService.save(ps);
			System.out.println("paySlip : " + ps);

			/* Si ce n'est ni un contractuel ni un stagiaire */
			if (ps.getEmployee().getEmployeeType() != EmployeeType.CONTRACTUEL
					&& ps.getEmployee().getEmployeeType() != EmployeeType.STAGIAIRE) {
				System.out.println("debut mis à jour des paySlipAvantageValue ");
				List<AvantageValue> avantageValues = avantageValueService.findActiveAvantageValueByEmploye(employee);

				for (AvantageValue av : avantageValues) {
					PaySlipAvantageValue paySlipAvantageValue = new PaySlipAvantageValue(ps, av);
					System.out.println("paySlipAvantageValue à mettre e jour : " + paySlipAvantageValue);
					baseService.save(paySlipAvantageValue);
				}
				System.out.println("fin mis à jour des paySlipAvantageValue ");
			}

			// paySlips.add(ps);
		}

		return ps;
	}

	/* OLD UPDATE */
	public PaySlipHisory updateCalculateAllEmployeePaySlipAndReturnPaySlipHistory(PaySlipHisory paySlipHistory) {
		System.out.println("update calcul des salaire avec la periode et le mode de paiement");

		/*
		 * Recupération de la liste des employés actifs qui n'étaient pas pris en compte
		 * avant
		 */
		// List<Employee> newActiveEmployees =
		// employeeDao.findNewActiveEmployeesPeriode(paySlipHistory.getPeriode());

		List<PaySlip> paySlips = (List) baseService.loadAllByColumn(PaySlip.class, "paySlipHisory.id",
				paySlipHistory.getId());

		System.out.println(paySlips);

		int i = 0;
		for (PaySlip paySlip : paySlips) {
			System.out.println("employee " + i + " sur " + paySlips.size());

			if (paySlip.getEmployee().getEmployeeType() != EmployeeType.CONTRACTUEL
					&& paySlip.getEmployee().getEmployeeType() != EmployeeType.STAGIAIRE) {
				paySlip = this.calculateEmployePaySlip(paySlip.getEmployee(), paySlip.getPeriode(), paySlip);
			}
			// Si CONTRACTUEL ou STAGIAIRE, mettre à jour seulement le salaire de base
			else {
				PayDetail payDetail = (PayDetail) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(
						PayDetail.class, "employee", paySlip.getEmployee().getId());
				paySlip.setBaseSalary(payDetail.getBaseSalary());
			}

			baseService.save(paySlip);
			System.out.println("paySlip : " + paySlip);

			System.out.println("debut mis à jour des paySlipAvantageValue ");
			List<AvantageValue> avantageValues = avantageValueService
					.findActiveAvantageValueByEmploye(paySlip.getEmployee());

			for (AvantageValue av : avantageValues) {
				// 27_08_2021

				/* Suppression des PaySlipAvantageValue précédemment créés */

				try {
					PaySlipAvantageValue paySlipAvantageValueCreated = (PaySlipAvantageValue) this.baseService
							.findByParents(
									PaySlipAvantageValue.class, "paySlip", paySlip.getId(), "avantageValue",
									av.getId());

					if (paySlipAvantageValueCreated != null) {
						this.baseService.delete(paySlipAvantageValueCreated);
					}

				} catch (Exception ex) {
					ex.printStackTrace();
				}

				/* Enregistrement du nouvel PaySlipAvantageValue */
				PaySlipAvantageValue paySlipAvantageValue = new PaySlipAvantageValue(paySlip, av);

				System.out.println("paySlipAvantageValue à ajouter : " + paySlipAvantageValue);
				baseService.save(paySlipAvantageValue);
			}
			System.out.println("fin mis à jour des paySlipAvantageValue ");

			i++;

		}

		/* Gestion des employés qui sont activés après le paiement */
		/* Seuls les ids des employés sont retournés */
		List<Employee> newActiveEmployeesIds = baseService.findNewActiveEmployeesPeriode(paySlipHistory.getPeriode());

		if (newActiveEmployeesIds.size() > 0) {
			for (Employee employeeWithOnlyId : newActiveEmployeesIds) {
				Employee employee = (Employee) baseService.getById(Employee.class, employeeWithOnlyId.getId());
				PaySlip ps = new PaySlip();

				ps = calculatePaySlipAndAvantagesValuesForEmployee(paySlipHistory, employee, ps);
			}
		}

		return paySlipHistory;
	}

	// New Update - DELETE & CREATE 07/09/2021
	@Override
	public PaySlipHisory updateCalculateAllEmployeePaySlipAndReturnPaySlipHistoryByDeleteAndCreate(
			PaySlipHisory paySlipHistory) {

		/* DELETE */

		System.out.println("Suppression des données de la paie du " + paySlipHistory.getPeriode().getStartDate()
				+ " au " + paySlipHistory.getPeriode().getEndDate());

		// Suppression des PAY_SLIP

		List<PaySlip> paySlips = (List) baseService.loadAllByColumn(PaySlip.class, "paySlipHisory.id",
				paySlipHistory.getId());

		for (PaySlip paySlip : paySlips) {
			// Suppression des PAY_SLIP_AVANTAGE_VALUE
			List<PaySlipAvantageValue> paySlipAvantageValues = (List) baseService
					.loadAllByColumn(PaySlipAvantageValue.class, "paySlip.id", paySlip.getId());

			this.baseService.deleteAll(paySlipAvantageValues);
		}

		this.baseService.deleteAll(paySlips);

		/* CREATE */

		List<Employee> employees = (List) employeeDao.findAllActiveEmployeesAndServiceProvider();
		System.out.println("On a au total nbEmployee99999999= " + employees.size());

		int i = 0;
		for (Employee emp : employees) {
			System.out.println("employee " + i + emp.getLastName() + " " + emp.getFirstName());
			PaySlip ps = new PaySlip();

			ps = calculatePaySlipAndAvantagesValuesForEmployee(paySlipHistory, emp, ps);

			i++;

		}

		return paySlipHistory;
	}

	public PaySlip calculateServiceProviderPaySlip(Employee employee, Periode periode, PaySlip paySlip) {
		PayDetail payDetail = null;
		try {
			System.out.println("Récupération du PayDetail actif de l'employé");
			payDetail = (PayDetail) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(PayDetail.class, "employee",
					employee.getId());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		if (payDetail != null) {
			paySlip.setPayDetail(payDetail);
			paySlip.setBaseSalary(payDetail.getBaseSalary());
		}

		paySlip.setEmployee(employee);
		return paySlip;
	}

	@Override
	public PaySlip calculateEmployePaySlip(Employee employee, Periode periode, PaySlip paySlip) {

		PayDetail payDetail = null;
		// PaySlip paySlip = null;
		try {
			System.out.println("checking du paydetail de l'employee");
			// payDetail = (PayDetail) baseService.findByParents(PayDetail.class,
			// "employee", employee.getId(), null, null);
			payDetail = (PayDetail) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(PayDetail.class, "employee",
					employee.getId());
		} catch (Exception e) {
			// TODO: handle exception
		}

		if (payDetail != null) {
			System.out.println("nous somme ds le if du payDetail != null");
			// paySlip = new PaySlip();
			paySlip.setBaseSalary(payDetail.getBaseSalary());
			paySlip.setSeniorityPrimeValue(calculateSeniorityPrime(employee, periode, paySlip.getBaseSalary()));
			paySlip.setExtraPay(payDetail.getExtraPay());
			paySlip.setGrossSalary(calculateGrossSalary(employee, paySlip.getSeniorityPrimeValue(), payDetail));
			paySlip.setTotalSalary(calculateTotalSalary(employee, paySlip.getSeniorityPrimeValue(), payDetail));
			paySlip.setCNSSTaxBase(calculateCNSSBaseTaxe(employee, paySlip.getTotalSalary(), payDetail));
			paySlip.setCNSS(calculateCNSS(employee, paySlip.getCNSSTaxBase()));
			paySlip.setSocialCharge(calculateSocialCharge(employee, paySlip.getCNSSTaxBase()));
			paySlip.setIRPPTaxBase(
					calculateIRPPTaxeBase(employee, paySlip.getCNSSTaxBase(), paySlip.getCNSS(), payDetail));
			paySlip.setIRPP(calculateIRPP(employee, paySlip.getIRPPTaxBase()));

			paySlip.setInsurenceTaxBase(
					calculateInsurenceTaxBase(paySlip.getTotalSalary(), paySlip.getCNSS(), paySlip.getIRPP()));
			paySlip.setTotalInsurence(calculateTotalInsurence(paySlip.getInsurenceTaxBase()));
			paySlip.setNetSalary(calculateNetSalary(employee, paySlip.getTotalSalary(), paySlip.getCNSS(),
					paySlip.getIRPP(), paySlip.getTotalInsurence()));

			paySlip.setPayDetail(payDetail);
			paySlip.setEmployee(employee);
			paySlip.setPeriode(periode);

			System.out.println("employee ==============> " + employee.toString());
			System.out.println("paySlip" + paySlip.toString());
		}
		System.out.println("employee0011 ==============> " + employee.toString());
		System.out.println("paySlip0011 ==============> " + paySlip.toString());
		return paySlip;
	}

	/***
	 * calcul du salaire brut (gross salary) qui est la somme du salaire de base et
	 * des Primes
	 * 
	 * @param employee
	 * @return
	 */
	Double calculateGrossSalary(Employee employee, Double seniorityPrimeValue, PayDetail payDetail) {
		Double somme = 0.0;
		// PayDetail payDetail = null;
		// try {
		// payDetail = (PayDetail) baseService.findByParents(PayDetail.class,
		// "employee", employee.getId(), null,
		// null);
		// } catch (Exception e) {
		// // TODO: handle exception
		// }

		if (payDetail != null) {
			PaySlip paySlip = new PaySlip();
			Map<AvantageType, List<AvantageValue>> avantageValuesMap = this.avantageValueService
					.findActiveEmployeAvantageValueByType(employee);

			for (Map.Entry<AvantageType, List<AvantageValue>> entry : avantageValuesMap.entrySet()) {
				System.out.println("Key : " + entry.getKey() + " Value : " + entry.getValue());
				if (entry.getKey().getKey().equalsIgnoreCase("PRM")) {
					somme += Somme(entry.getValue());
				}
			}
			System.out.println("end gross salary " + payDetail.getBaseSalary() + somme);
			return payDetail.getBaseSalary() + somme + seniorityPrimeValue;
		} else {
			return somme;
		}

	}

	/***
	 * calcul de la base imposable CNSS (CNSSBaseTaxe) qui est la somme du salaire
	 * de base, des Primes
	 * et des indemnité sauf les indemnités non imposable (Indemnité de transport)
	 * 
	 * @param employee
	 * @return
	 */
	// Double calculateCNSSBaseTaxe(Employee employee,Double seniorityPrimeValue,
	// PayDetail payDetail) {
	// Double somme = 0.0;
	// if (payDetail != null) {
	// Map<AvantageType, List<AvantageValue>> avantageValuesMap =
	// this.avantageValueService
	// .findActiveEmployeAvantageValueByType(employee);
	// for (Map.Entry<AvantageType, List<AvantageValue>> entry :
	// avantageValuesMap.entrySet()) {
	// System.out.println("Key : " + entry.getKey() + " Value : " +
	// entry.getValue());
	// if (entry.getKey().getKey().equalsIgnoreCase("PRM") ||
	// (entry.getKey().getKey().equalsIgnoreCase("IND")) ) {
	// somme += SommeSansTransport(entry.getValue());
	// }
	// }
	// System.out.println("end CNSSBaseTaxe " + payDetail.getBaseSalary() + somme);
	// return payDetail.getBaseSalary() + somme +seniorityPrimeValue;
	// } else {
	// return somme;
	// }
	// }
	Double calculateCNSSBaseTaxe(Employee employee, Double totalSalary, PayDetail payDetail) {
		Double somme = 0.0;
		Double CNSSBaseTaxe = 0.0;
		if (payDetail != null) {
			Map<AvantageType, List<AvantageValue>> avantageValuesMap = this.avantageValueService
					.findActiveEmployeAvantageValueByType(employee);
			for (Map.Entry<AvantageType, List<AvantageValue>> entry : avantageValuesMap.entrySet()) {
				System.out.println("Key : " + entry.getKey() + " Value : " + entry.getValue());
				if (entry.getKey().getKey().equalsIgnoreCase("IND")) {
					somme += SommeIndemniteNonImposable(entry.getValue());
				}
			}
			System.out.println("end CNSSBaseTaxe " + payDetail.getBaseSalary() + somme);
			CNSSBaseTaxe = totalSalary - somme;
			return CNSSBaseTaxe;
		} else {
			return somme;
		}
	}

	/***
	 * calcul de la CNSS (charge employé) qui est le produit de la base imposable
	 * CNSS et du pourcentage supporté par l'employé
	 * 
	 * @param employee
	 * @return
	 */
	Double calculateCNSS(Employee employee, Double CNSSTaxBase) {
		Double CNSS = 0.0;
		FiscalYearPayParameter fiscalYearPayParameter = null;
		try {
			fiscalYearPayParameter = fiscalYearPayParameterDao.getFiscalYearPayParameter("CNSS-EMP");
		} catch (Exception e) {
			// TODO: handle exception
		}

		if (fiscalYearPayParameter != null) {
			PayParameter parameter = fiscalYearPayParameter.getPayParameter();
			System.out.println("calculateCNSS ");

			if (parameter.getParameterType().getKey().equalsIgnoreCase("PRCT"))
				CNSS = (CNSSTaxBase * fiscalYearPayParameter.getValue() / 100);
			else
				CNSS = CNSSTaxBase * fiscalYearPayParameter.getValue();

			System.out.println(" end calculateCNSS " + CNSS);
		}
		// Integer val=(int)CNSS.intValue();
		// return val.doubleValue();
		Long val = Math.round(CNSS);
		return val.doubleValue();
	}

	/***
	 * calcul de la Charge Sociale (charge suporté par l'employeur) qui est le
	 * produit de la base imposable CNSS et du pourcentage supporté par l'employeur
	 * 
	 * @param employee
	 * @return
	 */
	Double calculateSocialCharge(Employee employee, Double CNSSTaxBase) {
		Double SocialCharge = 0.0;
		// PayDetail payDetail = (PayDetail) baseService.findByParents(PayDetail.class,
		// "employee", employee.getId(), null,
		// null);

		FiscalYearPayParameter fiscalYearPayParameter = null;
		try {
			fiscalYearPayParameter = fiscalYearPayParameterDao.getFiscalYearPayParameter("CNSS-PAT");
		} catch (Exception e) {
			// TODO: handle exception
		}
		if (fiscalYearPayParameter != null) {
			PayParameter parameter = fiscalYearPayParameter.getPayParameter();

			if (parameter != null && parameter.getParameterType().getKey().equalsIgnoreCase("PRCT"))
				SocialCharge = CNSSTaxBase * fiscalYearPayParameter.getValue() / 100;
			else
				SocialCharge = CNSSTaxBase * fiscalYearPayParameter.getValue();

			System.out.println("end SocialCharge " + SocialCharge);
		}
		// Integer val=(int)SocialCharge.intValue();
		// return val.doubleValue();
		Long val = Math.round(SocialCharge);
		return val.doubleValue();
	}

	Double calculateIRPPTaxeBase(Employee employee, Double CNSSTaxBase, Double CNSS, PayDetail payDetail) {
		// • exemple: La base imposable de calcul d’IRPP= ((salaire brut – cnss) * 72%)
		// – personne en charge.
		System.out.println("start calculate IRPPTaxeBase ");
		Double IRPPTaxeBase = 0.0;

		if (payDetail != null) {
			FiscalYearPayParameter fiscalYearPayParameter1 = null;
			try {
				fiscalYearPayParameter1 = fiscalYearPayParameterDao.getFiscalYearPayParameter("IRPP");
			} catch (Exception e) {
				// TODO: handle exception
			}
			int nbPerson = 0;
			Double mnt = 0.0;
			if (payDetail.getNbPersonInCharge() != null && payDetail.getAmountOfSupport() != null) {
				nbPerson = payDetail.getNbPersonInCharge();
				mnt = payDetail.getAmountOfSupport();
			}
			if (fiscalYearPayParameter1 != null) {
				PayParameter parameter = fiscalYearPayParameter1.getPayParameter();
				// DecimalFormat df = new DecimalFormat("#,###0.000");
				// df.setRoundingMode(RoundingMode.DOWN);
				if (parameter.getParameterType().getKey().equalsIgnoreCase("PRCT"))
					IRPPTaxeBase = ((CNSSTaxBase - CNSS)
							* (fiscalYearPayParameter1.getValue() / 100))
							- mnt * nbPerson;

				else
					IRPPTaxeBase = ((CNSSTaxBase - CNSS)
							* (fiscalYearPayParameter1.getValue()))
							- mnt * nbPerson;
			}

		}
		IRPPTaxeBase = aroundDownToTheNearestThousand(IRPPTaxeBase);
		System.out.println("end calculate IRPPTaxeBase " + IRPPTaxeBase);
		// Integer val=(int)IRPPTaxeBase.intValue();
		// return val.doubleValue();
		Long val = Math.round(IRPPTaxeBase);
		return val.doubleValue();
	}

	Double calculateIRPP(Employee employee, Double IRPPTaxeBase) {
		System.out.println("start calculate IRPP ");
		Double IRPP = 0.0;
		// Double IRPPTaxeBase = calculateIRPPTaxeBase(employee);
		if (IRPPTaxeBase < 50000)
			IRPP = 250.0;
		else if (IRPPTaxeBase >= 50000 && IRPPTaxeBase < 75000)
			IRPP = 250 + (IRPPTaxeBase - 50000) * 0.5 / 100;
		else if (IRPPTaxeBase < 333333)
			IRPP = 75000 * 0.5 / 100 + (IRPPTaxeBase - 75000) * 7 / 100;
		else if (IRPPTaxeBase < 500000)
			IRPP = 75000 * 0.5 / 100 + (333333 - 75000) * 7 / 100 + (IRPPTaxeBase - 333333) * 15 / 100;
		else if (IRPPTaxeBase < 833333)
			IRPP = 75000 * 0.5 / 100 + (333333 - 75000) * 7 / 100 + (500000 - 333333) * 15 / 100
					+ (IRPPTaxeBase - 500000) * 25 / 100;
		else
			IRPP = 75000 * 0.5 / 100 + (333333 - 75000) * 7 / 100 + (500000 - 333333) * 15 / 100
					+ (IRPPTaxeBase - 500000) * 25 / 100 + (833333 - 500000) * 30 / 100;

		System.out.println("end calculate IRPP " + IRPP);
		// Integer val=(int)IRPP.intValue();
		// return val.doubleValue();
		Long val = Math.round(IRPP);
		return val.doubleValue();
	}

	Double calculateTotalSalary(Employee employee, Double seniorityPrimeValue, PayDetail payDetail) {
		Double somme = 0.0;
		if (payDetail != null) {
			Map<AvantageType, List<AvantageValue>> avantageValuesMap = this.avantageValueService
					.findActiveEmployeAvantageValueByType(employee);
			for (Map.Entry<AvantageType, List<AvantageValue>> entry : avantageValuesMap.entrySet()) {
				System.out.println("Key : " + entry.getKey() + " Value : " + entry.getValue());
				if (entry.getKey().getKey().equalsIgnoreCase("PRM")
						|| (entry.getKey().getKey().equalsIgnoreCase("IND"))) {
					somme += Somme(entry.getValue());
				}
			}
			System.out.println("end CNSSBaseTaxe " + payDetail.getBaseSalary() + somme);
			return payDetail.getBaseSalary() + somme + seniorityPrimeValue;
		} else {
			return somme;
		}
	}

	/***
	 * Le salaire Net(Net Salary) est la part de la rémunération qui revient à
	 * l’employé après déduction des taxes et impôts de son salaire brut
	 * 
	 * @param employee
	 * @return
	 */
	Double calculateNetSalary(Employee employee, Double totalSalary, Double CNSS, Double IRPP, Double totalInsurence) {
		Double NetSalary = totalSalary - CNSS - IRPP - totalInsurence;
		System.out.println("end calculate NetSalary " + NetSalary);
		return NetSalary;
	}

	Double calculateInsurenceTaxBase(Double totalSalary, Double CNSS, Double IRPP) {
		Double baseInsurence = totalSalary - CNSS - IRPP;
		return baseInsurence;
	}

	/***
	 * calcul le total des Assurances (Insurence)
	 * 
	 * @param employee
	 * @return
	 */
	Double calculateTotalInsurence(Double insurenceTaxBase) {
		Double somme = 0.0;
		FiscalYearPayParameter fiscalYearPayParameter = null;

		try {
			fiscalYearPayParameter = fiscalYearPayParameterDao.getFiscalYearPayParameter("ASS-SANT");
		} catch (Exception e) {
			// TODO: handle exception
		}

		if (fiscalYearPayParameter != null) {
			PayParameter parameter = fiscalYearPayParameter.getPayParameter();
			if (parameter.getParameterType().getKey().equalsIgnoreCase("PRCT")) {
				somme = insurenceTaxBase * fiscalYearPayParameter.getValue() / 100;
			} else {
				somme = insurenceTaxBase * fiscalYearPayParameter.getValue();
			}
		}

		System.out.println("end Insurence " + somme);
		// Integer val=(int)somme.intValue();
		// return val.doubleValue();
		Long val = Math.round(somme);
		return val.doubleValue();
	}
	// Double calculateTotalInsurence(Employee employee) {
	//
	// Map<AvantageType, List<AvantageValue>> avantageValuesMap =
	// this.avantageValueService
	// .findActiveEmployeAvantageValueByType(employee);
	//
	// Double somme = 0.0;
	// for (Map.Entry<AvantageType, List<AvantageValue>> entry :
	// avantageValuesMap.entrySet()) {
	// System.out.println("Key : " + entry.getKey() + " Value : " +
	// entry.getValue());
	// if (entry.getKey().getKey().equalsIgnoreCase("INS")) {
	// somme += Somme(entry.getValue());
	// }
	// }
	// System.out.println("end Insurence " + somme);
	// return somme;
	// }

	Double calculatePayDayAdvance(Employee employee) {

		Double somme = 0.0;
		Map<AvantageType, List<AvantageValue>> avantageValuesMap = null;
		try {
			avantageValuesMap = this.avantageValueService.findActiveEmployeAvantageValueByType(employee);
		} catch (Exception e) {
			// TODO: handle exception
		}
		if (avantageValuesMap != null) {
			for (Map.Entry<AvantageType, List<AvantageValue>> entry : avantageValuesMap.entrySet()) {
				System.out.println("Key : " + entry.getKey() + " Value : " + entry.getValue());
				if (entry.getKey().getKey().equalsIgnoreCase("ADV")) {
					somme += Somme(entry.getValue());
				}
			}
			System.out.println("end calculate PayDay Advance " + somme);
		}

		return somme;
	}

	Double SommeSansTransport(List<AvantageValue> avantageValues) {
		Double total = 0.0;
		for (AvantageValue av : avantageValues) {
			if (av.getAvantage().getTaxable())
				total += av.getAmount();
		}
		return total;
	}

	Double SommeIndemniteNonImposable(List<AvantageValue> avantageValues) {
		Double total = 0.0;
		for (AvantageValue av : avantageValues) {
			if (!av.getAvantage().getTaxable()){
				if(av.getAmount()!= null)
					total += av.getAmount();
			}
				
		}
		return total;
	}

	Double Somme(List<AvantageValue> avantageValues) {
		Double total = 0.0;
		if (avantageValues != null && avantageValues.size() > 0) {
			for (AvantageValue av : avantageValues) {
				if (av != null) {
					if (av.getAmount() != null && av.getStatus()==1) {
						total += av.getAmount();
					} else {
						total += 0;
					}
				} else {
					total += 0;
				}
			}
		}
		return total;
	}

	Double calculateSeniorityPrime(Employee employee, Periode periode, Double baseSalary) {
		System.out.println("start calculate calculateSeniorityPrime ");
		Double seniorityPrimeValue = 0.0;
		Contract contract = null;
		try {
			contract = (Contract) baseService.findByParents(Contract.class, "employee", employee.getId(), null, null);
			if (contract != null) {
				seniorityPrimeValue = calculateSeniority(contract.getStartDate(), periode.getEndDate()) * baseSalary;
				System.out.println("end calculate calculateSeniorityPrime " + seniorityPrimeValue);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}

		// AvantageType avantageType = avantageTypeService.getAvantageTypeByCode("PRM");
		// Avantage avantage = new Avantage("Prime d\' ancienité", "PRM-A", "",
		// avantageType);
		// baseService.save(avantage);
		// AvantageValue avantageValue = new AvantageValue();
		// avantageValue.setPayDetail(payDetail);
		// avantageValue.setAmount(seniorityPrimeValue);
		// avantageValue.setAvantage(avantage);
		// avantageValue.setStatus(new Short("1"));
		// baseService.save(avantageValue);
		// Integer val=(int)seniorityPrimeValue.intValue();
		// return val.doubleValue();
		Long val = Math.round(seniorityPrimeValue);
		return val.doubleValue();
	}

	public static int calculateSeniority(Date date1, Date date2) {
		try {
			return (int) (Math.abs(date1.getTime() - date2.getTime()) / (60 * 60 * 1000 * 24) / 365) / 100;
		} catch (Exception e) {
			// TODO: handle exception
		}
		return 0;
	}

	// int calculateSeniority1(Date dateAvant, Date dateApres) {
	// SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
	// try {
	// dateAvant = sdf.parse(dateAvant.toString());
	// dateApres = sdf.parse(dateApres.toString());
	// long diff = dateApres.getTime() - dateAvant.getTime();
	// float res = (diff / (365));
	// return (int) res;
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// return 0;
	// }

	public static Double aroundDownToTheNearestThousand(Double amount) {
		Double result = 0.0;
		try {
			String chaine = ((Integer) amount.intValue()) + "";
			System.out.println("chaine= " + chaine);
			int nb = chaine.length();
			// System.out.println("lengh= "+nb);
			String split = chaine.substring(nb - 3, nb);
			// System.out.println("split= "+split);
			result = amount - Double.parseDouble(split);
			// System.out.println("result= "+result);
			return result;
		} catch (Exception e) {
			return amount;
		}

	}

	public List<EmployeeDocument> getAnotherEmployeeDocument(Long employeeId) {
		return this.employeeDao.getAnotherEmployeeDocument(employeeId);
	}

}
