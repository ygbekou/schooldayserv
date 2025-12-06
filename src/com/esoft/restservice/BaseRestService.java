package com.esoft.restservice;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.ChartData;
import com.esoft.model.Client;
import com.esoft.model.CollegeDocument;
import com.esoft.model.Company;
import com.esoft.model.Contact;
import com.esoft.model.Country;
import com.esoft.model.CourseGroupeCode;
import com.esoft.model.Currency;
import com.esoft.model.Cycle;
import com.esoft.model.Department;
import com.esoft.model.Document;
import com.esoft.model.EventType;
import com.esoft.model.ExamType;
import com.esoft.model.ExpenseType;
import com.esoft.model.Faq;
import com.esoft.model.InvoiceContact;
import com.esoft.model.Mail;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.PieChartData;
import com.esoft.model.InvoiceDetail;
import com.esoft.model.Level;
import com.esoft.model.LevelGlobal;
import com.esoft.model.Mail;
import com.esoft.model.News;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.Parameter;
import com.esoft.model.PieChartData;
import com.esoft.model.Position;
import com.esoft.model.SDMessage;
import com.esoft.model.SMPP;
import com.esoft.model.SMS;
import com.esoft.model.School;
import com.esoft.model.SchoolYear;
import com.esoft.model.Search;
import com.esoft.model.Student;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentProject;
import com.esoft.model.StudentProjectPromotion;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.TimePeriod;
import com.esoft.model.TimeSheetEntryType;
import com.esoft.model.TuitionType;
import com.esoft.model.TuitionView;
import com.esoft.model.User;
import com.esoft.model.UserJpope;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.util.BulkSMS;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;
import com.esoft.vo.DepartmentVO;
import com.esoft.vo.RunReportVO;
import com.esoft.model.Weekday;
import com.esoft.model.YearData;

@RestController
@RequestMapping("/service/base")

public class BaseRestService {
	@Autowired
	BaseService baseService;
	@Autowired
	UserService userService;

	private static final Logger LOGGER = Logger.getLogger(BaseRestService.class);

	@RequestMapping(value = "/getActiveClients", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Client> getActiveClients() {
		LOGGER.info("getActiveClients list Requested");
		List<Client> retList = (List) baseService.findByColumn(Client.class, "status", (short) 1);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/saveSDMessage", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveSDMessage(@RequestBody SDMessage sdMessage) {
		LOGGER.info("Saving sdMessage:" + sdMessage);
		try {
			if (sdMessage.getRecipients() == null || sdMessage.getRecipients().length == 0) {
				baseService.save(sdMessage);
			} else {// multiple recipients
				Mail mail = new Mail();
				mail.setBody(sdMessage.getBody());
				mail.setSubject(sdMessage.getSubject());
				mail.setSender(sdMessage.getSender());
				baseService.save(mail);
				for (User u : sdMessage.getRecipients()) {
					SDMessage sdm = new SDMessage();
					sdm.setMail(mail);
					sdm.setMsgType((short) 2);
					sdm.setStatus((short) 0);
					sdm.setSender(sdMessage.getSender());
					sdm.setRecipient(u);
					baseService.save(sdm);
				}
			}
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Echec d'envoi du message: " + e.getMessage();
		}
	}

	@RequestMapping(value = "/sendSDMessage", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String sendSDMessage(@RequestBody SDMessage sdMessage) {
		LOGGER.info("sendSDMessage  :" + sdMessage);
		try {
			if (sdMessage.getRecipients() != null || sdMessage.getRecipients().length > 0) {

				for (User u : sdMessage.getRecipients()) {
					SDMessage sdm = new SDMessage();
					sdm.setBody(sdMessage.getBody());
					sdm.setMsgType((short) 2);
					sdm.setStatus((short) 0);
					sdm.setSender(sdMessage.getSender());
					sdm.setRecipient(u);
					baseService.save(sdm);
				}

				if (sdMessage.isSendMail()) {
					StringBuffer eMails = new StringBuffer();
					int i = 1;
					for (User u : sdMessage.getRecipients()) {
						if (i++ < sdMessage.getRecipients().length) {
							eMails.append(u.getEmail() + ",");
						} else {
							eMails.append(u.getEmail());
						}
					}
					String mail = Constants.EMAIL_TEMPLATE_2;
					mail = mail.replace("AUTHOR",
							sdMessage.getSender().getFirstName() + " " + sdMessage.getSender().getLastName());
					mail = mail.replace("EMAIL_BODY", sdMessage.getBody());
					mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
					mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
					mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
					try {
						SimpleMail.sendMail(sdMessage.getSubject(), mail, baseService.getConfig("ORG_EMAIL").getValue(),
								eMails.toString(), baseService.getConfig("ORG_SMTP").getValue(),
								baseService.getConfig("ORG_EMAIL").getValue(),
								baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(), true);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Echec d'envoi du message: " + e.getMessage();
		}
	}

	@RequestMapping(value = "/saveInvoiceContact", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceContact saveInvoiceConctact(@RequestBody InvoiceContact invoinceContact) {
		LOGGER.info("Saving invoinceContact:" + invoinceContact);
		InvoiceContact invoiceC = new InvoiceContact();
		try {
			if (invoinceContact.getLastName() != null || invoinceContact.getFirstName() != null) {
				if (invoinceContact.getPhone() != null || invoinceContact.getEmail() != null) {

					invoiceC.setLastName(invoinceContact.getLastName());
					invoiceC.setFirstName(invoinceContact.getFirstName());
					invoiceC.setEmail(invoinceContact.getEmail());
					invoiceC.setPhone(invoinceContact.getPhone());
					baseService.save(invoiceC);
					LOGGER.info("InvoiceContact saved:" + invoiceC);
				} else {// il manque le mail ou le phone
					invoiceC.setError("Il manque le numero de telephone ou le mail");
				}

			} else {// il manque le nom ou le prenom
				invoiceC.setError("Il manque le nom ou le prenom");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceC;
		}
	}

	@RequestMapping(value = "/getTuitions", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getTuitions(@RequestBody SchoolYear sy) {
		LOGGER.info("Saving enrollment:" + sy);
		try {
			return baseService.getTuitions(sy.getId(), 0L,null);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/getYearTuition/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<YearData> getYearTuition(@PathVariable("id") Long id) {
		LOGGER.info(" getYearTuition:" + id);
		try {
			return baseService.getYearTuition(id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/getYearMarks/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<YearData> getYearMarks(@PathVariable("id") Long id) {
		LOGGER.info(" getYearMarks:" + id);
		try {
			return baseService.getYearMarks(id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/getYearAttendance/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<YearData> getYearAttendance(@PathVariable("id") Long id) {
		LOGGER.info(" getYearAttendance:" + id);
		try {
			return baseService.getYearAttendance(id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/getClassTuitions", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<TuitionView> getClassTuitions(@RequestBody TuitionView tv) {
		LOGGER.info("Saving enrollment:" + tv);
		try {
			return baseService.getClassTuitions(tv.getStudentId(), tv.getTuitionId());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/markSDMessageAsRead", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String markSDMessageAsRead(@RequestBody SDMessage sdMessage) {
		LOGGER.info("Saving school:" + sdMessage);
		try {
			sdMessage.setModDate(new Date());
			baseService.save(sdMessage);
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		}
	}

	@RequestMapping(value = "/deleteSDMessage", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteSDMessage(@RequestBody SDMessage sdMessage) {
		LOGGER.info("deleteSDMessage :" + sdMessage);
		try {
			baseService.delete(sdMessage);
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		}
	}

	@RequestMapping(value = "/getUserSDMessages/{userId}/{period}/{msgType}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SDMessage> getUserSDMessages(@PathVariable("userId") Long userId,
			@PathVariable("period") Integer period, @PathVariable("msgType") Integer msgType) {
		LOGGER.info("getUserSDMessages user/period: " + userId + "/" + period + "/" + msgType);
		return baseService.getSDMessages(userId, period, msgType);
	}

	@RequestMapping(value = "/getSentSDMessages/{userId}/{period}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SDMessage> getSentSDMessages(@PathVariable("userId") Long userId,
			@PathVariable("period") Integer period) {
		LOGGER.info("getSentSDMessages user/period: " + userId + "/" + period);
		return baseService.getSentSDMessages(userId, period);
	}

	@RequestMapping(value = "/countSDMessages/{userId}/{period}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Integer countSDMessages(@PathVariable("userId") Long userId,
			@PathVariable("period") Integer period) {
		LOGGER.info("countSDMessages user/period: " + userId + "/" + period);
		return baseService.countSDMessages(userId, period);
	}

	@RequestMapping(value = "/countSDMessagesByType/{userId}/{period}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Integer[] countSDMessagesByType(@PathVariable("userId") Long userId,
			@PathVariable("period") Integer period) {
		LOGGER.info("countSDMessagesByType user/period: " + userId + "/" + period);
		String ct = baseService.countSDMessagesByType(userId, period);
		Integer ctN[] = new Integer[] { 0, 0 };
		if (ct == null || ct.trim().equals("")) {
			return ctN;
		}
		String[] cts = ct.split(",");
		int i = 0;
		for (String s : cts) {
			ctN[i++] = Integer.parseInt(s);
		}
		System.out.println(ct);
		return ctN;
	}

	@RequestMapping(value = "/getCurrentSchoolYear", method = RequestMethod.GET, headers = "Accept=application/json")
	public SchoolYear getCurrentSchoolYear() {
		return baseService.getCurrentSchoolYear();
	}

	@RequestMapping(value = "/getAllCountries", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Country> getAllCountries() {
		List<Country> baseEntities = (List) baseService.loadAll(Country.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllCurrencies", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Currency> getAllCurrencies() {
		List<Currency> ccc = (List) baseService.loadAll(Currency.class);
		return ccc;
	}

	@RequestMapping(value = "/getAllExpenseTypes", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ExpenseType> getAllExpenseTypes() {
		List<ExpenseType> ccc = (List) baseService.loadAll(ExpenseType.class);
		return ccc;
	}

	@RequestMapping(value = "/getAllWeekdays", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Weekday> getAllWeekdays() {
		List<Weekday> baseEntities = (List) baseService.loadAll(Weekday.class);
		return baseEntities;
	}

	@RequestMapping(value = "/ping", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody String ping() {
		System.out.println("ping called");
		return "Success";
	}

	@RequestMapping(value = "/getAllTimePeriods", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TimePeriod> getAllTimePeriods() {
		List<TimePeriod> baseEntities = (List) baseService.loadAll(TimePeriod.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllTerms", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Term> getAllTerms() {
		List<Term> baseEntities = (List) baseService.loadAll(Term.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllTermGroups", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TermGroup> getAllTermGroups() {
		List<TermGroup> baseEntities = (List) baseService.loadAll(TermGroup.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllExamTypes", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ExamType> getAllExamTypes() {
		List<ExamType> baseEntities = (List) baseService.loadAll(ExamType.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getSchool", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody School getSchool() {
		List<School> baseEntities = (List) baseService.loadAll(School.class);
		return baseEntities.get(0);
	}
	
	@RequestMapping(value = "/getAllSchools", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<School> getAllSchools() {
		List<School> schools = (List) baseService.loadAll(School.class);
		    return schools;
	}

	@RequestMapping(value = "/getAllSchoolYears", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SchoolYear> getAllSchoolYears() {
		List<SchoolYear> baseEntities = (List) baseService.loadAll(SchoolYear.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllEventTypes", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<EventType> getAllEventTypes() {
		List<EventType> baseEntities = (List) baseService.loadAll(EventType.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllTuitionTypes", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TuitionType> getAllTuitionTypes() {
		List<TuitionType> baseEntities = (List) baseService.loadAll(TuitionType.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllDepartments", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Department> getAllDepartments() {
		List<Department> baseEntities = (List) baseService.loadAll(Department.class);
		return baseEntities;
	}
	
	@RequestMapping(value = "/getActiveDepartments", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<DepartmentVO> getActiveDepartments() {
		List<DepartmentVO> baseEntities = (List) baseService.getActiveDepartment();
		return baseEntities;
	}

	@RequestMapping(value = "/getOnlineRegistrations/{status}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<OnlineRegistration> getOnlineRegistrations(@PathVariable("status") Short status) {
		LOGGER.info("Registration list Requested for status: " + status);
		List<OnlineRegistration> tmps = (List) baseService.findByColumn(OnlineRegistration.class, "status", status);
		return tmps;
	}

	@RequestMapping(value = "/getOnlineRegistrations/getByUser/{userId}/{status}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<OnlineRegistration> getRegistrations(@PathVariable("userId") Long userId,
			@PathVariable("status") Short status) {
		LOGGER.info("Registration list Requested for user/status: " + userId + "/" + status);

		List<OnlineRegistration> tmps = (List) baseService.loadAllByColumn(OnlineRegistration.class, "user.id", userId);
		return tmps;
	}

	@RequestMapping(value = "/saveFaq", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Faq createFaq(@RequestBody Faq faq) {

		LOGGER.info("Saving faq:" + faq);
		try {
			baseService.save(faq);
			if (faq.getRank() == null) {
				faq.setRank(faq.getId());
				baseService.save(faq);
			}
			LOGGER.info("News saved:" + faq);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return faq;
		}
	}

	@RequestMapping(value = "/saveSchool", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveSchool(@RequestBody School school) {
		LOGGER.info("Saving school:" + school);
		try {
			baseService.save(school);
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		}
	}

	@RequestMapping(value = "/saveCompany", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveSchool(@RequestBody Company company) {
		LOGGER.info("Saving school:" + company);
		try {
			baseService.save(company);
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		}
	}
	
	@RequestMapping(value = "/saveLevelGlobal", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody LevelGlobal saveLevelGlobal(@RequestBody LevelGlobal level) {
		LOGGER.info("Saving Level:" + level); 
		try {
			baseService.save(level);
			LOGGER.info("Level saved:" + level);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return level;
		}
	}

	@RequestMapping(value = "/getAllLevelGlobal", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<LevelGlobal> getAllLevelGlobal() {
		List<LevelGlobal> baseEntities = (List) baseService.loadAll(LevelGlobal.class);
		return baseEntities;
	}
	
	@RequestMapping(value = "/deleteLevelGlobal", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteLevelGlobal(@RequestBody LevelGlobal lv) {
		LOGGER.info("Deleting Company:" + lv);
		String ret = "Success";
		try {
			baseService.delete(lv);
			LOGGER.info("LevelGlobal deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAllCompanies", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Company> getAllCompanies() {
		List<Company> baseEntities = (List) baseService.loadAll(Company.class);
		return baseEntities;
	}
	
	

	@RequestMapping(value = "/deleteCompany", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Company company) {
		LOGGER.info("Deleting Company:" + company);
		String ret = "Success";
		try {
			baseService.delete(company);
			LOGGER.info("Company deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/sendMail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String sendMail(@RequestBody Contact contact) {

		try {

			StringBuffer content = new StringBuffer();
			content.append(" <tr><td   class=\"data-heading\">Nom:</td><td class=\"data-value\"> "
					+ contact.getLastName() + "   </td> </tr>");
			content.append(" <tr><td   class=\"data-heading\">Prenom:</td><td class=\"data-value\"> "
					+ contact.getFirstName() + "   </td> </tr>");
			content.append(" <tr><td   class=\"data-heading\">E-mail:</td><td class=\"data-value\"> "
					+ contact.getEmail() + "   </td> </tr>");

			content.append(" <tr><td   class=\"data-heading\">Tel:</td><td class=\"data-value\"> "
					+ (contact.getPhone() == null ? "" : contact.getPhone()) + "   </td> </tr>");

			if (contact.getProgram() != null) {
				content.append(" <tr><td   class=\"data-heading\">Formation:</td><td class=\"data-value\"> "
						+ contact.getProgram() + "   </td> </tr>");
			}

			content.append(" <tr><td  class=\"data-heading\">Message</td><td class=\"data-value\"></td></tr>");

			content.append(" <tr><td   colspan=\"2\">" + contact.getMessage() + "</td></tr>");

			String mail = Constants.EMAIL_TEMPLATE_1;

			mail = mail.replace("EMAILHEADER", "Bonjour " + contact.getFirstName()
					+ " <br/>Nous avons bien recu votre message. Nous vous repondrons au besoins d'ici peu.");
			mail = mail.replace("CONTENTHEADER", "Votre Contact et Message");
			mail = mail.replace("CONTENTBODY", content);
			mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
			mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
			mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
			SimpleMail.sendMail(
					"Message de   " + contact.getFirstName() + " " + contact.getLastName() + " sur le site de "
							+ baseService.getConfig("ORG_NAME").getValue(),
					mail, baseService.getConfig("ORG_EMAIL").getValue(),
					baseService.getConfig("ORG_EMAIL").getValue() + "," + contact.getEmail()
							+ ((baseService.getConfig("CC_EMAIL").getValue() == null ? ""
									: "," + baseService.getConfig("CC_EMAIL").getValue())),
					baseService.getConfig("ORG_SMTP").getValue(), baseService.getConfig("ORG_EMAIL").getValue(),
					baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

			return "Success";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Failure";
		}

	}

	@RequestMapping(value = "/getSessionChart", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody ChartData getSessionChart() {
		return baseService.getSessionChart();
	}

	@RequestMapping(value = "/getMarkProgress", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ChartData getMarkProgress(@RequestBody String param) {
		LOGGER.info("getMarkProgress:" + param);
		try {
			String[] params = param.split(",");
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[0]));
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", Integer.parseInt(params[1]));
			if (schoolYear != null && student != null) {
				return baseService.getMarkProgress(schoolYear, student.getId());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@RequestMapping(value = "/getAvgProgress", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ChartData getAvgProgress(@RequestBody String param) {
		LOGGER.info("getMarkProgress:" + param);
		try {
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", Integer.parseInt(param));
			if (student != null) {
				return baseService.getAvgProgress(student.getId());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@RequestMapping(value = "/getPaymentGraph", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ChartData getPaymentGraph(@RequestBody String param) {
		LOGGER.info("getMarkProgress:" + param);
		try {
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(param));
			if (schoolYear != null) {
				return baseService.getPaymentGraph(schoolYear);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@RequestMapping(value = "/getPaymentGraphTotal", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ChartData getPaymentGraphTotal(@RequestBody String param) {
		LOGGER.info("getPaymentGraphTotal:" + param);
		try {
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(param));
			if (schoolYear != null) {
				return baseService.getPaymentGraphTotal(schoolYear);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@RequestMapping(value = "/getDocuments/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Document> getDocuments(@PathVariable("userId") Long userId) {
		LOGGER.info("Registration list Requested for user/status: " + userId);
		System.out.println(userId);
		User user = (User)this.baseService.getById(User.class, userId);
		Student st = (Student)baseService.findByColumn(Student.class,"user.id", userId);
		Long colId = 0l;
		List<Document> newStDocs = null;
		List<CollegeDocument> colDocs = new ArrayList<>();
		List<CollegeDocument> enrolDocs = new ArrayList<>();
		List<StudentEnrollment> stenrols  = null;
		if(st != null){
			 stenrols =  (List) baseService.loadAllByColumn(StudentEnrollment.class, "student.id", st.getId());
		}else{
			
		}
		if(stenrols!=null && !stenrols.isEmpty()){
			colId = stenrols.get(0).getLevelClass().getLevel().getCollege().getId();
			 colDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college", colId, null, null);
			if(stenrols.size()>1){
				// System.out.println("bcp d'inscription");
				
				for(int j = 0; j<stenrols.size();++j){
					
					enrolDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college",
							stenrols.get(j).getLevelClass().getLevel().getCollege().getId(), null, null);
					// System.out.println("Taille inscription "+j+ " "+enrolDocs.size());
					if(enrolDocs.size()>colDocs.size()|| enrolDocs.size()<colDocs.size()){
						 for(CollegeDocument c  :enrolDocs){
							 if(!colDocs.contains(c)){
								System.out.println("Ajout de "+c.getDocumentType().getName());
								 colDocs.add(c);
							 }
						 }
					}
					 
					 enrolDocs.clear();
				}
			}
			//System.out.println("Taille finale "+colDocs.size());
			
		}
		
		List<Document> studentDocs = (List) baseService.loadAllByColumn(Document.class, "user.id", userId);
		// colDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college", colId, null, null);
//		System.out.println("Taille doc étudiant"+studentDocs.size());
//		System.out.println("Taille college doc"+colDocs.size());
		
		if(studentDocs.isEmpty()){
			//System.out.println("Doc étudiants vide");
			
			for (CollegeDocument colDoc : colDocs) {
							Document doc = new Document();
							doc.setUser(user);
							doc.setDocumentType(colDoc.getDocumentType());
							userService.save(doc);
							
			}
			
		}else if(studentDocs.size()<colDocs.size()){
			//System.out.println("Docs étudiants inférieur");
			List<CollegeDocument> colDocToRomove =  new ArrayList<>();
			for(CollegeDocument cd:colDocs){
				for(Document doc:studentDocs){
					if(cd.getDocumentType().getName().equals(doc.getDocumentType().getName())){
						
						colDocToRomove.add(cd);
					}
				}
			}
			colDocs.removeAll(colDocToRomove);
			if(!colDocs.isEmpty()){
				for(CollegeDocument colDoc: colDocs){
					Document doc = new Document();
					doc.setUser(user);
					doc.setDocumentType(colDoc.getDocumentType());
					userService.save(doc);
				}
				//System.out.println(colDocs.size());
			}
		}else if(studentDocs.size()>colDocs.size()){
			
			List<CollegeDocument> colDocToRomove =  new ArrayList<>();
			for(CollegeDocument cd:colDocs){
				for(Document doc:studentDocs){
					if(cd.getDocumentType().getName().equals(doc.getDocumentType().getName())){
						//System.out.println("Docs a enlever");
						colDocToRomove.add(cd);
					}
				}
			}
			colDocs.removeAll(colDocToRomove);
			//System.out.println("Taille restant"+colDocs.size());
			if(!colDocs.isEmpty()){
				for(CollegeDocument colDoc: colDocs){
				//	System.out.println("Insertion du doc "+colDoc.getDocumentType().getName());
					Document doc = new Document();
					doc.setUser(user);
					doc.setDocumentType(colDoc.getDocumentType());
					userService.save(doc);
				}
				// System.out.println(colDocs.size());
			}
		}
		
		studentDocs = (List) baseService.loadAllByColumn(Document.class, "user.id", userId);
		return studentDocs;
	}

	@RequestMapping(value = "/deleteDocument/{docId}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteDocument(@PathVariable("docId") Long docId) {
		LOGGER.info("deleteDocument: " + docId);
		try {
			Document doc = (Document) baseService.getById(Document.class, docId);
			new File(Constants.PIC_FOLDER + File.separator + doc.getFileName()).delete();
			doc.setFileName(null);
			baseService.save(doc);
			return "Success";
		} catch (Exception e) {
			return "Failure";
		}
	}

	@RequestMapping(value = "/getInscriptionChart/{cycleId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody PieChartData getInscriptionChart(@PathVariable("cycleId") Long cycleId) {
		return baseService.getInscriptionChart(cycleId);
	}

	@RequestMapping(value = "/getInscriptioLevelChart/{cycleId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody PieChartData getInscriptioLevelChart(@PathVariable("cycleId") Long cycleId) {
		return baseService.getInscriptioLevelChart(cycleId);
	}

	@RequestMapping(value = "/getInscriptionCountryChart/{cycleId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody PieChartData getInscriptionCountryChart(@PathVariable("cycleId") Long cycleId) {
		return baseService.getInscriptionCountryChart(cycleId);
	}
	
	
	@RequestMapping(value = "/getOnlineRegistrationsByType/{theType}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<OnlineRegistration> getOnlineRegistrationsByType(
			@PathVariable("theType") String theType) {
		LOGGER.info("Registration list Requested for type: " + theType);
		String types[] = theType.split("\\|");
		List<OnlineRegistration> tmps = (List) baseService.getOnlineRegistrationsByType(types[0], types[1],
				Long.parseLong(types[2]));
		return tmps;
	}

	@RequestMapping(value = "/sendMassMail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String sendMassMail(@RequestBody Mail amail) {

		try {
			if (amail.getSubject() != null) {// e-mail

				String eMails = baseService.getEMails(amail, 1);

				if (!StringUtils.isEmpty(eMails)) {
					String mail = Constants.EMAIL_TEMPLATE_2;
					mail = mail.replace("AUTHOR",
							amail.getSender().getFirstName() + " " + amail.getSender().getLastName());
					mail = mail.replace("EMAIL_BODY", amail.getBody());
					mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
					mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
					mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
					try {
						SimpleMail.sendMail(amail.getSubject(), mail, baseService.getConfig("ORG_EMAIL").getValue(),
								eMails, baseService.getConfig("ORG_SMTP").getValue(),
								baseService.getConfig("ORG_EMAIL").getValue(),
								baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(), true);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				// save mail.
				amail.setMailGrp(getMailGrps(amail));
				baseService.save(amail);
				// Save SD MAIL
				String userIds = baseService.getEMails(amail, 3);
				if (userIds != null) {
					String[] ids = userIds.split(",");
					for (String userId : ids) {
						// Save Message
						User recipient = (User) baseService.getById(User.class, new Long(userId));
						SDMessage sdm = new SDMessage();
						sdm.setMail(amail);
						sdm.setMsgType((short) 2);
						sdm.setStatus((short) 0);
						sdm.setSender(amail.getSender());
						sdm.setRecipient(recipient);
						baseService.save(sdm);
					}
				}

			} else {// SMS
				String userIds = baseService.getEMails(amail, 2);
				if (userIds != null) {

					String[] ids = userIds.split(",");
					for (String userId : ids) {

						User u = (User) baseService.getById(User.class, new Long(userId));
						SMS sms = new SMS();
						sms.setBody(amail.getBody());
						sms.setPhone(u.getPhone());
						sms.setSmpp(u.getSmpp());
						sms.setUser(u);
						sms.setModifiedBy(amail.getModifiedBy());
						SMPP smpp = (SMPP) baseService.getById(SMPP.class, u.getSmpp().getId());
						if (smpp.getId() == 1) {// BULK SMS
							sms.setResponse(BulkSMS.sendSMS(smpp.getUrl(), smpp.getUserName(), smpp.getPassword(),
									amail.getBody(), this.getFullPhone(u)));
						}
						baseService.save(sms);
					}
				}

			}
			return "Success";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Failure";
		}

	}

	private String getFullPhone(User user) {
		if (user != null && user.getPhone() != null) {
			return user.getCountryResidence().getCode() + user.getCellPhone().replaceAll(" ", "");
		}
		return null;
	}

	private String getMailGrps(Mail mail) {
		StringBuffer sb = new StringBuffer();
		boolean added = false;
		for (String agrp : mail.getMailGrps()) {
			if (agrp.equals("1")) {// student
				if (!added) {
					sb.append("ELEVE");
				} else {
					sb.append(", ELEVE");
				}
				added = true;
			} else if (agrp.equals("2")) {// parent
				if (!added) {
					sb.append("PARENT");
				} else {
					sb.append(", PARENT");
				}
				added = true;
			} else if (agrp.equals("3")) {// teacher
				if (!added) {
					sb.append("ENSEIGNANT");
				} else {
					sb.append(", ENSEIGNANT");
				}
				added = true;
			} else if (agrp.equals("4")) {// teacher
				if (!added) {
					sb.append("ALUMNI");
				} else {
					sb.append(", ALUMNI");
				}
				added = true;
			} else if (agrp.equals("5")) {// teacher
				if (!added) {
					sb.append("CLASSE");
				} else {
					sb.append(", CLASSE");
				}
				added = true;
			}
		}

		return sb.toString();
	}

	@RequestMapping(value = "/getAllCompany", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Company> getAllCompany() {
		LOGGER.info("Company list Requested");
		List<Company> retList = (List) baseService.loadAll(Company.class);
		return retList;
	}

	@RequestMapping(value = "/getCompany", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Company> getCompany(@RequestBody Search searchText) {
		LOGGER.info("Companies in list ");
		List<Company> retList = (List) baseService.getCompany(searchText.getSearchText());
		return retList;
	}

	@RequestMapping(value = "/getInvoiceContacts", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceContact> getInvoiceContact(@RequestBody Search searchText) {
		LOGGER.info("InvoiceContacts in list ");
		List<InvoiceContact> retList = (List) baseService.getInvoiceContact(searchText.getSearchText());
		return retList;
	}
	
	@RequestMapping(value = "/saveCourseGroupeCode", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveCourseGroupeCode(@RequestBody CourseGroupeCode groupeCode) {
		LOGGER.info("Saving groupeCode:" + groupeCode);
		try {
			baseService.save(groupeCode);
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		}
	}
	
	@RequestMapping(value = "/deleteCourseGroupeCode", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteCourseGroupeCode(@RequestBody CourseGroupeCode groupeCode) {
		LOGGER.info("deleting groupeCode :" + groupeCode);
		try {
			baseService.delete(groupeCode);
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		}
	}
	
	@RequestMapping(value = "/getAllCourseGrouepCode", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseGroupeCode> getAllCourseGrouepCode() {
		List<CourseGroupeCode> baseEntities = (List) baseService.loadAll(CourseGroupeCode.class);
		return baseEntities;
	}
	
	@RequestMapping(value = "/getAllStudentProjectPromotion", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectPromotion> getAllStudentProjectPromotion() {
		List<StudentProjectPromotion> baseEntities = (List) baseService.loadAll(StudentProjectPromotion.class);
		return baseEntities;
	}

	@RequestMapping(value = "/getAllTimeSheetEntryTypes", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TimeSheetEntryType> getAllTimeSheetEntryTypes() {
		LOGGER.info("TimeSheetEntryType list Requested");
		List<TimeSheetEntryType> retList = (List) baseService.loadAll(TimeSheetEntryType.class);
		return retList;
	}
	
	
	
	@RequestMapping(value = "/saveJpopeUser", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveJpopeUser(@RequestBody UserJpope userJpope) {
		String ret = "";
		List<StudentProject> listP = new ArrayList<>();
		LOGGER.info("Saving userJpope:" + userJpope);
		try {
			if(userJpope != null){
				baseService.save(userJpope);
			}
			ret = "Success";
			LOGGER.info("userJpope saved:" + userJpope);
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getInscriptionCountry", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody PieChartData getInscriptionCountry(@PathVariable("cycleId") Long cycleId) {
		return baseService.getInscriptionCountryChart(cycleId);
	}
}