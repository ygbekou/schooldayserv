package com.esoft.restservice;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import javax.servlet.ServletContext;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.esoft.model.SMPP;
import com.esoft.model.SMS;
import com.esoft.model.Schooling;
import com.esoft.model.Student;
import com.esoft.model.User;
import com.esoft.service.UserService;
import com.esoft.util.BulkSMS;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;

@RestController
@RequestMapping("/service/schooling")
public class SchoolingRestService {

	private static final Logger LOGGER = Logger.getLogger(SchoolingRestService.class);

	@Autowired
	UserService userService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/schooling/{schoolingId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Schooling getById(@PathVariable("schoolingId") Long schoolingId) {
		LOGGER.info("Schooling Requested for id: " + schoolingId);
		Schooling schooling = (Schooling) userService.getById(Schooling.class, schoolingId);

		return schooling == null ? new Schooling() : schooling;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Schooling save(@RequestBody Schooling schooling) {
		LOGGER.info("Saving Schooling:" + schooling);
		try {
			Student student =null;
			if(schooling.getStudent()!=null)
			  student = (Student) userService.findByParents(Student.class, "user",
					schooling.getStudent().getUser().getId(), null, null);

			if (student != null) {
				schooling.setStudent(student);
				schooling.setTeacher(null);
			}

			if (schooling.getTimePeriod() != null && schooling.getTimePeriod().getId() == null) {
				schooling.setTimePeriod(null);
			}

			userService.save(schooling);

			// send e-mail.
			if (schooling.isSendEmail())
				try {

					User dad = student.getFather();
					User mum = student.getMother();
					User user = student.getUser();

					String eMail = null;

					eMail = (user.getEmail() == null ? null : user.getEmail());
					eMail = (mum != null && mum.getEmail() != null
							? (eMail == null ? mum.getEmail() : eMail + "," + mum.getEmail()) : eMail);
					eMail = (dad != null && dad.getEmail() != null
							? (eMail == null ? dad.getEmail() : eMail + "," + dad.getEmail()) : eMail);
					DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
					if (eMail != null) {
						StringBuffer content = new StringBuffer();
						content.append(
								"<blockquote>Bonjour, <br><br> L'evenement suivant a ete enregistre pour l'eleve: "
										+ user.getFirstName() + " " + user.getLastName() + "<br><br> Evenement: "
										+ schooling.getEventType().getName() + "<br> " + "Date: "
										+ dateFormat.format(schooling.getEventDate())
										+ (schooling.getDescription() != null
												? "<br> Commentaires: " + schooling.getDescription() : "")
										+ "</blockquote>");

						String mail = Constants.EMAIL_TEMPLATE_2;
						mail = mail.replace("AUTHOR", "L'administration");
						mail = mail.replace("EMAIL_BODY", content);
						mail = mail.replace("ORG_WEBSITE", userService.getConfig("ORG_WEBSITE").getValue());
						mail = mail.replaceAll("ORG_NAME", userService.getConfig("ORG_NAME").getValue());
						mail = mail.replaceAll("ORG_ADDRESS", userService.getConfig("ORG_ADDRESS").getValue());
						SimpleMail.sendMail(
								"Alert : " + schooling.getEventType().getName() + " : " + user.getFirstName() + " "
										+ user.getLastName(),
								mail, userService.getConfig("ORG_EMAIL").getValue(),
								userService.getConfig("ORG_EMAIL").getValue() + "," + eMail,
								userService.getConfig("ORG_SMTP").getValue(),
								userService.getConfig("ORG_EMAIL").getValue(),
								userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);
					}

				} catch (Exception e) {
					e.printStackTrace();
				}

			// send SMS
			if (schooling.isSendSMS() && student != null) {
				try {
					User dad = student.getFather();
					User mum = student.getMother();
					User user = student.getUser();
					DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
					StringBuffer content = new StringBuffer();
					content.append(
							"Alert: "+schooling.getEventType().getName() +"\n"
							+"Date: "+dateFormat.format(schooling.getEventDate())
							+ (schooling.getTimePeriod() != null ? " - " + schooling.getTimePeriod().getDescription()
									: "")+"\n"
							+"Etudiant: " + user.getFirstName() + " "+ user.getLastName() + "\n\n" 
							+ userService.getConfig("ORG_NAME").getValue()); 
					if (dad != null && dad.getCellPhone() != null) {
						SMS sms = new SMS();
						sms.setBody(content.toString());
						sms.setPhone(dad.getCellPhone());
						sms.setSmpp(dad.getSmpp());
						sms.setUser(dad);
						sms.setModifiedBy(schooling.getModifiedBy());
						SMPP smpp = (SMPP) userService.getById(SMPP.class, dad.getSmpp().getId());
						if (smpp.getId() == 1) {// BULK SMS
							sms.setResponse(BulkSMS.sendSMS(smpp.getUrl(), smpp.getUserName(), smpp.getPassword(),
									content.toString(), this.getFullPhone(dad)));
						}
						userService.save(sms);

					}

					if (mum != null && mum.getCellPhone() != null) {
						SMS sms = new SMS();
						sms.setBody(content.toString());
						sms.setPhone(mum.getCellPhone());
						sms.setSmpp(mum.getSmpp());
						sms.setUser(mum);
						sms.setModifiedBy(schooling.getModifiedBy());
						SMPP smpp = (SMPP) userService.getById(SMPP.class, mum.getSmpp().getId());
						if (smpp.getId() == 1) {// BULK SMS
							sms.setResponse(BulkSMS.sendSMS(smpp.getUrl(), smpp.getUserName(), smpp.getPassword(),
									content.toString(), this.getFullPhone(mum)));
						}
						userService.save(sms);
					}

				} catch (Exception e) {
					e.printStackTrace();
				}

			}

			LOGGER.info("Schooling saved:" + schooling);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return schooling;
		}
	}

	private String getFullPhone(User user) {
		if (user != null && user.getPhone() != null) {
			return user.getCountryResidence().getCode() + user.getCellPhone().replaceAll(" ", "");
		}
		return null;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Schooling schooling) {
		LOGGER.info("Deleting Schooling:" + schooling);
		String ret = "Success";
		try {
			userService.delete(schooling);
			LOGGER.info("Schooling deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Schooling> getAll() {
		LOGGER.info("Schooling list Requested");
		List<Schooling> retList = (List) userService.loadAll(Schooling.class);
		Collections.reverse(retList);
		return retList;
	}

	@RequestMapping(value = "student/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Schooling> getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Schooling list Requested for user id: " + userId);
		List<Schooling> schoolings = (List) userService.getSchoolings(userId);
		return schoolings;
	}
	
	@RequestMapping(value = "student/getByUser/{userId}/{yearId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Schooling> getByUserAndYear(@PathVariable("userId") Long userId, @PathVariable("yearId") Long yearId) {
		LOGGER.info("Schooling list Requested for user id: " + userId);
		List<Schooling> schoolings = (List) userService.getSchoolings(userId, yearId);
		return schoolings;
	}

}