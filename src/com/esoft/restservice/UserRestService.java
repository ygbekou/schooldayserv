package com.esoft.restservice;

import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.esoft.listener.MySessionListener;
import com.esoft.model.BaseEntity;
import com.esoft.model.CalculHoursParams;
import com.esoft.model.Cico;
import com.esoft.model.Classe;
import com.esoft.model.College;
import com.esoft.model.CollegeDocument;
import com.esoft.model.Country;
import com.esoft.model.DailyHours;
import com.esoft.model.Dcmc;
import com.esoft.model.Document;
import com.esoft.model.DocumentType;
import com.esoft.model.Event;
import com.esoft.model.HoursCourse;
import com.esoft.model.InformationChannel;
import com.esoft.model.Level;
import com.esoft.model.Mail;
import com.esoft.model.Mark;
import com.esoft.model.MonthlyHours;
import com.esoft.model.News;
import com.esoft.model.NewsLetter;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.Parent;
import com.esoft.model.SchoolYear;
import com.esoft.model.Search;
import com.esoft.model.SearchInvoice;
import com.esoft.model.SessionHistory;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentGlobalResultRequest;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Subject;
import com.esoft.model.Subscriber;
import com.esoft.model.Teacher;
import com.esoft.model.Transaction;
import com.esoft.model.User;
import com.esoft.model.UserLight;
import com.esoft.model.UserSubject;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeType;
import com.esoft.model.grh.TeacherType;
import com.esoft.model.kiosk.EmployeeKiosk;
import com.esoft.model.kiosk.StudentKiosk;
import com.esoft.model.statistiques.CountryStats;
import com.esoft.model.statistiques.FiliereStats;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;
import com.esoft.util.Utils;
import com.esoft.vo.CourseVO;
import com.esoft.vo.StudentCourseGlobalResult;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SubjectInvoiceVO;
import com.esoft.vo.TeacherOnlineRegistrationVo;
import com.esoft.vo.UserLeveVO;
import com.esoft.vo.UserOnlineRegistrationVO;
import com.esoft.vo.UserSubjectVO;
import com.google.common.eventbus.Subscribe;

@RestController
@RequestMapping("/service/user")

public class UserRestService {

	private static final Logger LOGGER = Logger.getLogger(UserRestService.class);

	@Autowired
	UserService userService;
	@Autowired
	BaseService baseService;
	@Autowired
	MySessionListener mySessionListener;
	@Autowired
	ServletContext context;
	@Autowired
	private HttpServletRequest request;
	
	@Autowired
	StudentRestService studentRestService;
	
	@Autowired
	CourseRestService courseRestService;

	@RequestMapping(value = "/user/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody User getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("User Requested for id: " + userId);
		User user = (User) userService.getById(User.class, userId);
		return user == null ? new User() : user;
	}
	
	@RequestMapping(value = "/allNewsLetterEmail", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<NewsLetter> allNewsLetterEmail() {
	
		List<NewsLetter> emails = (List) userService.loadAll(NewsLetter.class);
		return emails;
	}
	
	@RequestMapping(value = "/saveNewsLetter", method = RequestMethod.POST, headers = "Accept=application/json")
	public int save(@RequestBody NewsLetter newsLetter) {
		

			NewsLetter email = (NewsLetter) userService.findByColumn(NewsLetter.class, "email", newsLetter.getEmail());
			
			if(email != null) {
				return 0;
		
			}else {
				baseService.save(newsLetter);
				return 1;
			}
				
		
	}

	@RequestMapping(value = "/login", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight login(@RequestBody User user) {
		LOGGER.info("User Login :" + user);
		if (user.getEmail() != null && !user.getEmail().contains("@")) {
			user.setUserName(user.getEmail());
		}

		user = userService.getUser(user.getEmail(), user.getUserName(), user.getPassword());

		if (user != null) {
			Long sessionHistoryId = (Long) request.getSession().getAttribute("sessionHistoryId");
			if (sessionHistoryId == null)
				addGuestCount();
			sessionHistoryId = (Long) request.getSession().getAttribute("sessionHistoryId");

			request.getSession().setAttribute("userId", user.getId());
			if (sessionHistoryId != null) {
				SessionHistory sh = (SessionHistory) userService.getById(SessionHistory.class, sessionHistoryId);
				sh.setUser(user);
				userService.update(sh, user);
			}
			SecureRandom random = new SecureRandom();
			byte bytes[] = new byte[20];
			random.nextBytes(bytes);
			String token = bytes.toString();
			try {
				user= this.updateUserConnexionInfos(user);
			} catch (Exception e) {
				
				e.printStackTrace();
			}
			user.setToken(token);
			UserLight ulight = user.minify();
			ulight.setToken(token);
			return ulight;
		}
		return new UserLight();

	}

	@RequestMapping(value = "/addGuestCount", method = RequestMethod.POST, headers = "Accept=application/json")
	public void addGuestCount() {
		MySessionListener.sessions.add(request.getSession().getId());

		SessionHistory sessionHistory = new SessionHistory();
		sessionHistory.setBeginDate(new Date());
		sessionHistory.setUser(null);
		sessionHistory.setSessionId(request.getSession().getId());
		sessionHistory.setHostIp(request.getRemoteAddr());
		sessionHistory.setHostName(request.getRemoteHost());
		sessionHistory.setLanguage(request.getLocalName());
		sessionHistory.setOsuser(request.getRemoteUser());
		sessionHistory.setBrowser(request.getHeader("User-Agent"));
		userService.save(sessionHistory);

		request.getSession().setAttribute("sessionHistoryId", sessionHistory.getId());
	}

	@RequestMapping(value = "/getGuestCount", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Long getGuestCount() {
		return (long) MySessionListener.sessions.size();
	}

	@RequestMapping(value = "/logout", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Boolean logout() {
		System.out.println("User Logout :" + request.getSession().getAttribute("userId"));

		mySessionListener.sessionDestroyed(request);

		request.getSession().setAttribute("userId", null);
		request.getSession().setAttribute("sessionHistoryId", null);

		return true;
	}

	@RequestMapping(value = "/getMessagingUsers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getMessagingUsers() {

		List<User> members = userService.loadAllMembersWithOnlineStatus();

		return members;
	}

	@RequestMapping(value = "/createUser", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight createUser(@RequestBody User user) {
		System.out.println("User save");
		try {
			User users = (User) userService.findByColumn(User.class, "email", user.getEmail());
			if (users == null) {
				users = (User) userService.findByColumn(User.class, "userName", user.getUserName());
			}
			if (users != null) {
				return new UserLight();
			}

			if (user.getUserName() == null) {
				user.setUserName(user.getEmail());
			}

			userService.add(user);
			LOGGER.info("User Created:" + user);

			if (user.getRole() == (short) 3 && user.getCollege() != null) {// this
																			// is
																			// a
																			// student
				OnlineRegistration st = new OnlineRegistration(user);
				st.setStatus((short) 0);
				st.setComments(user.getComments());
				st.setCurrentDiploma(user.getCurrentDiploma());
				st.setSchoolYear(user.getSchoolYear());
				st.setCollege(user.getCollege());
				st.setLevel(user.getLevel());
			}
			/*else if(user.getRole() == (short) 5 || user.getRole() == (short) 2) { // Personnel ou Enseignant
				System.out.println("Personnel ou Enseignant");
				if(user.getRole() == (short) 5 && user.getRole() == (short) 2) {
					Employee emp = new Employee();
					String matricule = userService.generateMatricule(Employee.class, user.getFirstName(),
							user.getLastName(), user.getBirthDate(), user.getRole());
					emp.setMatricule(matricule);
					emp.setFirstName(user.getFirstName());
					emp.setLastName(user.getLastName());
					emp.setMiddleName(user.getMiddleName());
					emp.setUser(user);
					emp.setHiredDate(new Date());
					emp.setStatus((short) 1);
					emp.setEmployeeType(EmployeeType.INTERNE);
					userService.save(emp);
					
					
					Teacher teacher = new Teacher(); 
					teacher.setMatricule(matricule);
					teacher.setFirstName(user.getFirstName());
					teacher.setLastName(user.getLastName());
					teacher.setMiddleName(user.getMiddleName());
					teacher.setUser(user);
					teacher.setHiredDate(new Date());
					teacher.setStatus((short) 1);
					teacher.setTeacherType(TeacherType.INTERNE);
					userService.save(teacher);
					
				}else if(user.getRole() == (short) 5) {
					Employee emp = new Employee();
					
					emp.setMatricule(userService.generateMatricule(Employee.class, user.getFirstName(),
							user.getLastName(), user.getBirthDate(), user.getRole()));
					emp.setFirstName(user.getFirstName());
					emp.setLastName(user.getLastName());
					emp.setMiddleName(user.getMiddleName());
					emp.setUser(user);
					emp.setHiredDate(new Date());
					emp.setStatus((short) 1);
					emp.setEmployeeType(EmployeeType.INTERNE);
					userService.save(emp);
					
				}else {
					Teacher teacher = new Teacher(); 
					teacher.setMatricule(userService.generateMatricule(Teacher.class, user.getFirstName(),
							user.getLastName(), user.getBirthDate(), user.getRole()));
					teacher.setFirstName(user.getFirstName());
					teacher.setLastName(user.getLastName());
					teacher.setMiddleName(user.getMiddleName());
					teacher.setUser(user);
					teacher.setHiredDate(new Date());
					teacher.setStatus((short) 1);
					teacher.setTeacherType(TeacherType.EXTERNE);
					userService.save(teacher);
				}
			}*/
			
			

			try {

				StringBuffer content = new StringBuffer();
				content.append(" <tr><td   class=\"data-heading\">Nom:</td><td class=\"data-value\"> "
						+ user.getLastName() + "   </td> </tr>");
				content.append(" <tr><td   class=\"data-heading\">Prenom:</td><td class=\"data-value\"> "
						+ user.getFirstName() + "   </td> </tr>");
				content.append(" <tr><td   class=\"data-heading\">E-mail:</td><td class=\"data-value\"> "
						+ user.getEmail() + "   </td> </tr>");

				content.append(" <tr><td   class=\"data-heading\">Tel:</td><td class=\"data-value\"> "
						+ (user.getPhone() == null ? "" : user.getPhone()) + "   </td> </tr>");

				String mail = Constants.EMAIL_TEMPLATE_1;

				mail = mail.replace("EMAILHEADER", "Bonjour " + user.getFirstName()
						+ " <br/>Nous vous remercions de votre enregistrement sur notre site.<br/> Nous allons vous contacter au besoins.");
				mail = mail.replace("CONTENTHEADER", "Votre Contact");
				mail = mail.replace("CONTENTBODY", content);
				mail = mail.replace("ORG_WEBSITE", userService.getConfig("ORG_WEBSITE").getValue());
				mail = mail.replaceAll("ORG_NAME", userService.getConfig("ORG_NAME").getValue());
				mail = mail.replaceAll("ORG_ADDRESS", userService.getConfig("ORG_ADDRESS").getValue());
				SimpleMail.sendMail(
						"Enregistrement de  " + user.getFirstName() + " " + user.getLastName() + " sur le site de "
								+ userService.getConfig("ORG_NAME").getValue(),
						mail, userService.getConfig("ORG_EMAIL").getValue(),
						userService.getConfig("ORG_EMAIL").getValue() + "," + user.getEmail()
								+ ((userService.getConfig("CC_EMAIL").getValue() == null ? ""
										: "," + userService.getConfig("CC_EMAIL").getValue())),
						userService.getConfig("ORG_SMTP").getValue(), userService.getConfig("ORG_EMAIL").getValue(),
						userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			user = userService.getUser(user.getEmail(), user.getUserName(), user.getPassword());
			SecureRandom random = new SecureRandom();
			byte bytes[] = new byte[20];
			random.nextBytes(bytes);
			String token = bytes.toString();
			UserLight ulight = user.minify();
			ulight.setToken(token);
			return ulight;
		} catch (Exception e) {
			e.printStackTrace();
			return new UserLight();
		}
	}

	@RequestMapping(value = "/registerOnline", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight registerOnline(@RequestBody User user) {

		try {
			System.out.println(user +"enregistrement encours .............");
			boolean sendMail = user.isSendMail();
			User users = (User) userService.findByColumn(User.class, "email", user.getEmail());
			if (users == null) {
				users = (User) userService.findByColumn(User.class, "userName", user.getUserName());
			}
			if (users == null) {
				
			     List<String> listElmt = new ArrayList<>();
			        
			     listElmt.add("lastName");
			     listElmt.add("firstName");
			     
			     List<String> listVlues = new ArrayList<>();
			      
			     listVlues.add(user.getLastName());
			     listVlues.add(user.getFirstName());
			     List<BaseEntity> userss =  userService.findByColumns(User.class,listElmt,listVlues);
			      
				if(!userss.isEmpty()) {
					
					return new UserLight();
				}else {
					
				}
			}
			if (users != null) {
				return new UserLight();
			}

			if (user.getUserName() == null) {
				user.setUserName(user.getEmail());
			}
			System.out.println("Avant ajout");
			userService.add(user);
			//System.out.println(user.getBourseSifaW3()+"..................................");
			LOGGER.info("User Created:" + user);
			boolean appendDocs = false;
			StringBuffer docs = null;
			if (user.getRole() == (short) 3) {// this is a student

				OnlineRegistration st = new OnlineRegistration(user);

				st.setStatus((short) 0);
				st.setComments(user.getComments());
				st.setCurrentDiploma(user.getCurrentDiploma());
				st.setSchoolYear(user.getSchoolYear());
				st.setCollege(user.getCollege());
				st.setLevel(user.getLevel());
				st.setEvent(user.getEvent());
				st.setTypeFormation(user.getTypeFormation());
				st.setVisiteDate(new Date());
				
				if (st.getLevel() != null) {
					if (user.getCollege() == null) {
						user.setCollege(st.getLevel().getCollege());
						st.setCollege(user.getCollege());
					}
				}

				userService.save(st);
				List<CollegeDocument> colDocs = null;
				if (user.getCollege() != null) {
					colDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college",
							user.getCollege().getId(), null, null);
				} else {
					colDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college", 1L, null, null);
				}

				docs = new StringBuffer();
				docs.append("Veuillez scanner et enregistrer les documents suivants en vous rendant sur notre site web:"
						+ " <a href=\"" + userService.getConfig("ORG_WEBSITE").getValue()
						+ "/#/student/studentDemandFormation?studentDemandFormation=active\">"
						+ userService.getConfig("ORG_NAME").getValue() + "</a>" + "<ul>");

				for (CollegeDocument colDoc : colDocs) {
					Document doc = new Document();
					doc.setUser(user);
					doc.setDocumentType(colDoc.getDocumentType());
					userService.save(doc);
					docs.append("<li>" + colDoc.getDocumentType().getName() + "</li>");
					appendDocs = true;
				}
				docs.append("</ul>");
				LOGGER.info("Student Created:" + st);
			} else if (user.getRole() == (short) 4) {// parent
				Parent p = new Parent();
				p.setUser(user);
				p.setStatus((short) 1);
				userService.save(p);
 
			}else if(user.getRole() == (short) 2) { // Enseignant
				
				OnlineRegistration st = new OnlineRegistration(user);

				st.setStatus((short) 0);
				st.setComments(user.getComments());
				st.setCurrentDiploma(user.getCurrentDiploma());
				st.setSchoolYear(user.getSchoolYear());
				st.setEvent(user.getEvent());
				st.setVisiteDate(new Date());
			
				userService.save(st);
				
			}
			
			else if(user.getRole() == (short) 15 || user.getRole() == (short) 2) { // Personnel ou Enseignant
				/*
				Employee emp = new Employee();
				emp.setUser(user);
				emp.setStatus((short) 1);
				userService.save(emp);
				*/
				/*if(user.getRole() == (short) 5 && user.getRole() == (short) 2) {
					Employee emp = new Employee();
					String matricule = userService.generateMatricule(Employee.class, user.getFirstName(),
							user.getLastName(), user.getBirthDate(), user.getRole());
					emp.setMatricule(matricule);
					emp.setFirstName(user.getFirstName());
					emp.setLastName(user.getLastName());
					emp.setMiddleName(user.getMiddleName());
					emp.setUser(user);
					emp.setHiredDate(new Date());
					emp.setStatus((short) 1);
					emp.setEmployeeType(EmployeeType.INTERNE);
					userService.save(emp);
					
					
					Teacher teacher = new Teacher(); 
					teacher.setMatricule(matricule);
					teacher.setFirstName(user.getFirstName());
					teacher.setLastName(user.getLastName());
					teacher.setMiddleName(user.getMiddleName());
					teacher.setUser(user);
					teacher.setHiredDate(new Date());
					teacher.setStatus((short) 1);
					teacher.setTeacherType(TeacherType.INTERNE);
					userService.save(teacher);
					
				}else if(user.getRole() == (short) 5) {
					Employee emp = new Employee();
					
					emp.setMatricule(userService.generateMatricule(Employee.class, user.getFirstName(),
							user.getLastName(), user.getBirthDate(), user.getRole()));
					emp.setFirstName(user.getFirstName());
					emp.setLastName(user.getLastName());
					emp.setMiddleName(user.getMiddleName());
					emp.setUser(user);
					emp.setHiredDate(new Date());
					emp.setStatus((short) 1);
					emp.setEmployeeType(EmployeeType.INTERNE);
					userService.save(emp);
					
				}else {
					Teacher teacher = new Teacher(); 
					teacher.setMatricule(userService.generateMatricule(Teacher.class, user.getFirstName(),
							user.getLastName(), user.getBirthDate(), user.getRole()));
					teacher.setFirstName(user.getFirstName());
					teacher.setLastName(user.getLastName());
					teacher.setMiddleName(user.getMiddleName());
					teacher.setUser(user);
					teacher.setHiredDate(new Date());
					teacher.setStatus((short) 1);
					teacher.setTeacherType(TeacherType.EXTERNE);
					userService.save(teacher);
				}*/
			}else if(user.getRole() == (short) 8) { //DEP
				/* Traitement DEP */
			}else if(user.getRole() == (short) 9) { //DCMC
				/*
				Dcmc dcmc = new Dcmc();
				dcmc.setUser(user);
				dcmc.setStatus((short) 1);
				userService.save(dcmc);
				*/
			}else if(user.getRole() == (short) 10) { //GRH
				/* Traitement GRH */
			}else if(user.getRole() == (short) 11) { //NOUVEAU SECRETAIRE 09062020
				/* Traitement SECRETAIRE */
			}else if(user.getRole() == (short) 12) { //SURVEILLANT
				/* Traitement SURVEILLANT */
			}else {// 
//				Teacher teacher = new Teacher(); 
//				teacher.setMatricule(userService.generateMatricule(Teacher.class, user.getFirstName(),
//						user.getLastName(), user.getBirthDate(), user.getRole()));
//				teacher.setFirstName(user.getFirstName());
//				teacher.setLastName(user.getLastName());
//				teacher.setMiddleName(user.getMiddleName());
//				teacher.setUser(user);
//				teacher.setHiredDate(new Date());
//				teacher.setStatus((short) 1);
//				userService.save(teacher);

			}

			if (sendMail)
				try {

					StringBuffer content = new StringBuffer();
					content.append(" <tr><td   class=\"data-heading\">Nom:</td><td class=\"data-value\"> "
							+ user.getLastName() + "   </td> </tr>");
					content.append(" <tr><td   class=\"data-heading\">Prenom:</td><td class=\"data-value\"> "
							+ user.getFirstName() + "   </td> </tr>");
					content.append(" <tr><td   class=\"data-heading\">E-mail:</td><td class=\"data-value\"> "
							+ user.getEmail() + "   </td> </tr>");

					content.append(" <tr><td   class=\"data-heading\">Tel:</td><td class=\"data-value\"> "
							+ (user.getPhone() == null ? "" : user.getPhone()) + "   </td> </tr>");

					String mail = Constants.EMAIL_TEMPLATE_1;

					mail = mail.replace("EMAILHEADER",
							"Bonjour " + user.getFirstName()
									+ " <br/>Nous vous remercions de votre enregistrement sur notre site.<br/>"
									+ (appendDocs ? docs.toString() : "") + " Nous allons vous contacter au besoins.");
					mail = mail.replace("CONTENTHEADER", "Votre Contact");
					mail = mail.replace("CONTENTBODY", content);
					mail = mail.replace("ORG_WEBSITE", userService.getConfig("ORG_WEBSITE").getValue());
					mail = mail.replaceAll("ORG_NAME", userService.getConfig("ORG_NAME").getValue());
					mail = mail.replaceAll("ORG_ADDRESS", userService.getConfig("ORG_ADDRESS").getValue());
					SimpleMail.sendMail(
							"Enregistrement de  " + user.getFirstName() + " " + user.getLastName() + " sur le site de "
									+ userService.getConfig("ORG_NAME").getValue(),
							mail, userService.getConfig("ORG_EMAIL").getValue(),
							userService.getConfig("ORG_EMAIL").getValue() + "," + user.getEmail()
									+ ((userService.getConfig("CC_EMAIL").getValue() == null ? ""
											: "," + userService.getConfig("CC_EMAIL").getValue())),
							userService.getConfig("ORG_SMTP").getValue(), userService.getConfig("ORG_EMAIL").getValue(),
							userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			// user = userService.getUser(user.getEmail(), user.getPassword());
			SecureRandom random = new SecureRandom();
			byte bytes[] = new byte[20];
			random.nextBytes(bytes);
			String token = bytes.toString();
			UserLight ulight = user.minify();
			ulight.setToken(token);
			System.out.println("Info " + user.getEvent()+ " "+ user.getRole());
			if(user.getEvent().equals("INSCRIPTION") && user.getRole()==3){
				System.out.println(" DOit envoyé un mail ");
				String mailHost = Utils.getConfig("ORG_SMTP");
				String mailUser = Utils.getConfig("ORG_EMAIL");
				String mailPassword = Utils.getConfig("ORG_EMAIL_PASSWORD");
				String salutation = user.getSex().equals("F")? " Mme ": " M. ";
				String phone = user.getPhone()!=null ? user.getPhone():user.getCellPhone();
				Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
				Transport transport = null;
				try {
					transport = session.getTransport("smtp");
					transport.connect();
				StringBuffer content = new StringBuffer();
				content.append("<div class=\"row\"> "
						+ "	<div class=\"col-xs-12\"> "
						+ " <h3> "+salutation +" " + user.getLastName() +" "+ user.getFirstName() + "</h3>"
						+  " <p> <strong>Email : </strong> "+user.getEmail()+" <br/> <strong>Telephone: </strong> "+phone+" <br/> <strong>Pays d'origine: </strong> "+ user.getCountryOrigin().getName()   + " </p> "
						+ "	<h3><font size=\"3\" color=\"red\">Filière choisie: " + user.getLevel().getName()
						+ " </font></h3> "
						+ " <strong>Année Scolaire </strong> " + user.getSchoolYear().getCode()
								+ "</div> </div>");
				String mail = Constants.EMAIL_TEMPLATE_3;
				System.out.println(content.toString());
				System.out.println(user.getLastName());
				mail = mail.replace("EMAIL_BODY", content.toString());
				mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
				mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
				mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS") + "<br>" + Utils.getConfig("ORG_PHONE")
						+ "<br>" + Utils.getConfig("ORG_MOBILE"));
				SimpleMail.sendMail(transport, session, Utils.getConfig("ORG_NAME") + " : INSCRITPION EN LIGNE ", mail,
						Utils.getConfig("ORG_EMAIL"), "contact@ipnetinstitute.com" , false);
				System.out.println(" Mail envoyé ");
				}catch (NoSuchProviderException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (MessagingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} finally {
					try {
						if (transport != null)
							transport.close();
					} catch (MessagingException e) {
						// TODO Auto-generated catch block
						// e.printStackTrace();
					}
				}
				
			}
			return ulight;
		} catch (Exception e) {
			e.printStackTrace();
			return new UserLight();
		}
	}
	
	//Enrégistrement simple des enseignants pour la formation
	
	@RequestMapping(value = "/registerOnlineEnseignant", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight registerOnlineEnseignant(@RequestBody User user) {

		try {
			boolean sendMail = user.isSendMail();
			Country countryResidence = (Country) userService.getById(Country.class, user.getCountryResidence1());
			Level level = (Level) userService.getById(Level.class, user.getLevel1());
			User users = (User) userService.findByColumn(User.class, "email", user.getEmail());
			if (users == null) {
				users = (User) userService.findByColumn(User.class, "userName", user.getUserName());
			}
			if (users != null) {
				return new UserLight();
			}

			if (user.getUserName() == null) {
				user.setUserName(user.getEmail());
			}
			user.setCountryResidence(countryResidence);
			user.setLevel(level);
			user.setStatus((short)1);
			userService.add(user);
			 
			 
			LOGGER.info("User Created:" + user);
			boolean appendDocs = false;
			StringBuffer docs = null;

			OnlineRegistration st = new OnlineRegistration(user);

			st.setStatus((short) 0);
			st.setComments(user.getComments());
			st.setCurrentDiploma(user.getCurrentDiploma());
			st.setSchoolYear(user.getSchoolYear());
			st.setCollege(user.getCollege());
			st.setLevel(user.getLevel());
			st.setEvent(user.getEvent());
			if (st.getLevel() != null) {
				if (user.getCollege() == null) {
					user.setCollege(st.getLevel().getCollege());
						st.setCollege(user.getCollege());
				}
			}

			userService.save(st);
			List<CollegeDocument> colDocs = null;
			if (user.getCollege() != null) {
				colDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college",
								user.getCollege().getId(), null, null);
			} else {
				colDocs = (List) userService.loadByParentsIds(CollegeDocument.class, "college", 1L, null, null);
			}

			docs = new StringBuffer();
			docs.append("Veuillez scanner et enregistrer les documents suivants en vous rendant sur notre site web:"
							+ " <a href=\"" + userService.getConfig("ORG_WEBSITE").getValue()
							+ "/#/student/studentDemandFormation?studentDemandFormation=active\">"
							+ userService.getConfig("ORG_NAME").getValue() + "</a>" + "<ul>");

			for (CollegeDocument colDoc : colDocs) {
				Document doc = new Document();
				doc.setUser(user);
				doc.setDocumentType(colDoc.getDocumentType());
				userService.save(doc);
				docs.append("<li>" + colDoc.getDocumentType().getName() + "</li>");
				appendDocs = true;
			}
			docs.append("</ul>");
			LOGGER.info("Student Created:" + st);
			
			
			/*** Traitement spécial pour créer l'étudiant, l'activer, l'inscrire dans une classe, lui affecter un cours ***/
					
					
			/* Création de l'étudiant + Activation + Génération du numéro matricule */
			Student student = new  Student();
					
			student.setUser(user);
					
			student = this.studentRestService.save(student);
					
			/* Inscription de l'étudiant dans une classe */
			Long studentClassId = new Long(3);
			Long studentSchoolYearId = new Long(9);
			Long courseId = new Long(1957);
			Long termId = new Long(1);
					
			Classe studentClass = (Classe) userService.getById(Classe.class, studentClassId);
			SchoolYear studentSchoolYear = (SchoolYear) userService.getById(SchoolYear.class, studentSchoolYearId);
					
			StudentEnrollment ste = new StudentEnrollment();
			ste.setStudent(student);
			ste.setLevelClass(studentClass);
			ste.setSchoolYear(studentSchoolYear);
			ste.setEnrollmentDate(new Date());
					
			ste = this.studentRestService.saveEnrollment(ste);
					
			/* Affectation d'un cours à l'étudiant */
					
			String str = courseId + "," + user.getId() + "," + user.getId() + "," + studentSchoolYearId + "," + termId;
					
			courseRestService.signup(str);
			
					
			if (sendMail)
				try {

					StringBuffer content = new StringBuffer();
					content.append(" <tr><td   class=\"data-heading\">Nom:</td><td class=\"data-value\"> "
							+ user.getLastName() + "   </td> </tr>");
					content.append(" <tr><td   class=\"data-heading\">Prenom:</td><td class=\"data-value\"> "
							+ user.getFirstName() + "   </td> </tr>");
					content.append(" <tr><td   class=\"data-heading\">E-mail:</td><td class=\"data-value\"> "
							+ user.getEmail() + "   </td> </tr>");

					content.append(" <tr><td   class=\"data-heading\">Tel:</td><td class=\"data-value\"> "
							+ (user.getPhone() == null ? "" : user.getPhone()) + "   </td> </tr>");

					String mail = Constants.EMAIL_TEMPLATE_1;

					mail = mail.replace("EMAILHEADER",
							"Bonjour " + user.getFirstName()
									+ " <br/>Nous vous remercions de votre enregistrement sur notre site.<br/>"
									+ (appendDocs ? docs.toString() : "") + " Nous allons vous contacter au besoins.");
					mail = mail.replace("CONTENTHEADER", "Votre Contact");
					mail = mail.replace("CONTENTBODY", content);
					mail = mail.replace("ORG_WEBSITE", userService.getConfig("ORG_WEBSITE").getValue());
					mail = mail.replaceAll("ORG_NAME", userService.getConfig("ORG_NAME").getValue());
					mail = mail.replaceAll("ORG_ADDRESS", userService.getConfig("ORG_ADDRESS").getValue());
					SimpleMail.sendMail(
							"Enregistrement de  " + user.getFirstName() + " " + user.getLastName() + " sur le site de "
									+ userService.getConfig("ORG_NAME").getValue(),
							mail, userService.getConfig("ORG_EMAIL").getValue(),
							userService.getConfig("ORG_EMAIL").getValue() + "," + user.getEmail()
									+ ((userService.getConfig("CC_EMAIL").getValue() == null ? ""
											: "," + userService.getConfig("CC_EMAIL").getValue())),
							userService.getConfig("ORG_SMTP").getValue(), userService.getConfig("ORG_EMAIL").getValue(),
							userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			// user = userService.getUser(user.getEmail(), user.getPassword());
			SecureRandom random = new SecureRandom();
			byte bytes[] = new byte[20];
			random.nextBytes(bytes);
			String token = bytes.toString();
			UserLight ulight = user.minify();
			ulight.setToken(token);
			return ulight;
		} catch (Exception e) {
			e.printStackTrace();
			return new UserLight();
		}
	}

	@RequestMapping(value = "/sendPassword", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String sendPassword(@RequestBody User user) {

		if (user == null || (user.getEmail() == null && user.getUserName() == null)) {
			return "Failure";
		}

		if (user.getEmail() != null) {
			user = (User) userService.findByColumn(User.class, "email", user.getEmail());
		} else {
			user = (User) userService.findByColumn(User.class, "userName", user.getUserName());
		}

		if (user == null) {
			return "Failure";
		}

		try {

			String mail = "<blockquote><h2><b>Bonjour "
					+ (user.getSex() != null && user.getSex().equals("M") ? "Madame" : "Monsieur")
					+ "</b></h2><h2>Votre Mot de passe est:" + user.getPassword()
					+ "  </h2><h2>Veuillez le garder secret en supprimant cet e-mail.</h2><h2>Encore une fois, merci de votre interet en notre organisation.</h2><h2><b>Le Directeur.</b></h2></blockquote>";
			SimpleMail.sendMail("Votre Mot de passe sur le site de   " + userService.getConfig("ORG_NAME").getValue(),
					mail, userService.getConfig("ORG_EMAIL").getValue(), user.getEmail(),
					userService.getConfig("ORG_SMTP").getValue(), userService.getConfig("ORG_EMAIL").getValue(),
					userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Failure";
		}

		return "Success";
	}

	@RequestMapping(value = "/makePayment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String makePayment(@RequestBody Transaction tran) {
		LOGGER.info("makePayment called:" + tran);

		try {
			userService.save(tran);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Failure";
		}

		return "Success";
	}

	@RequestMapping(value = "/saveExpense", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveExpense(@RequestBody Transaction tran) {
		LOGGER.info("saveExpense called:" + tran);

		try {
			userService.save(tran);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Failure";
		}

		return "Success";
	}

	@RequestMapping(value = "/saveUser", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveUser(@RequestBody User user) throws Exception {

		try {
			
			userService.add(user);
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", user.getId().intValue());
			if(student != null){
				student.setLastName(user.getLastName());
				student.setFirstName(user.getFirstName());
				baseService.save(student);
			}
		} catch (Exception e) {
			e.printStackTrace();
			if (e.getMessage().contains("UNIQUE_USER_NAME")) {
				return "Le nom d'utilisateur  " + user.getUserName() + " est deja utilise";
			}
			return "Erreur: " + e.getMessage();
		}
		return "Success";
		// return userService.getUser(user.getUserName(), user.getPassword());
	}

	@RequestMapping(value = "/receiveFile", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String receiveFile(@RequestParam("file") MultipartFile file,
			@RequestParam("userId") String userId) {
		if (!file.isEmpty()) {
			try {
				String originalFileExtension = file.getOriginalFilename()
						.substring(file.getOriginalFilename().lastIndexOf("."));

				// transfer to upload folder
				String storageDirectory = null;
				if (context != null) {

					storageDirectory = context.getRealPath("/") + File.separator + "images" + File.separator
							+ "members";
					File dir = new File(storageDirectory);
					if (!dir.exists()) {
						dir.mkdirs();
					}

				} else {
					return "Failure";

				}
				String newFilename = userId + ".jpg";

				File newFile = new File(storageDirectory + File.separator + newFilename);
				file.transferTo(newFile);

			} catch (Exception e) {
				e.printStackTrace();
				return "Failure";
			}
		} else {
			return "Failure";
		}

		return "Success";
	}

	@RequestMapping(value = "/getUsers", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<User> getUsers() {
		LOGGER.info("User list Requested - getUsers");
		return userService.loadAllUsers();
	}

	@RequestMapping(value = "/findMembers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> findMembers(@RequestBody String searchText) {
		LOGGER.info("User list Requested - findMembers" + searchText);
		return userService.findMembers(searchText);
	}
	
	@RequestMapping(value = "/getNewUserAdd", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> findTeacherMembers(@RequestBody String searchText) {
		LOGGER.info("User list Requested - findMembers" + searchText);
		return userService.getNewUserAdd(searchText);
	}

	@RequestMapping(value = "/getPendingMembers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getPending() {
		LOGGER.info("User list Requested -getPending ");
		return userService.loadAllMembersPending();
	}

	@RequestMapping(value = "/getLeaders", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getLeaders() {
		LOGGER.info("User list Requested -getPending ");
		return userService.getLeaders();
	}

	@RequestMapping(value = "/getAllMembers", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getAllMembers() {
		LOGGER.info("User list Requested - getAllMembers");
		return userService.loadAllMembers();
	}

	@RequestMapping(value = "/approveMember", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String approveMember(@RequestBody User user) {
		LOGGER.info("Member Approval" + user);
		user.setStatus((short) 1);
		userService.update(user, user);
		try {
			String mail = "<blockquote><h2><b>Cher Membre</b></h2><h2><span style=\"color: inherit;\">Nous somme "
					+ "heureux de vous annoncer que votre demande d'adhesion a ete acceptee. Restez aux nouvelles de l'association en visitant"
					+ " <a href=\"" + userService.getConfig("ORG_WEBSITE").getValue() + "\" target=\"\">"
					+ userService.getConfig("ORG_WEBSITE").getValue()
					+ "</a> </span><br/></h2><h2>Encore une fois, merci de votre interet en notre association.</h2><h2><b>Le President.</b></h2></blockquote>";
			SimpleMail.sendMail(
					"Votre demande d'adhesion a " + userService.getConfig("ORG_NAME").getValue() + " Approvee", mail,
					userService.getConfig("ORG_EMAIL").getValue(), user.getEmail(),
					userService.getConfig("ORG_SMTP").getValue(), userService.getConfig("ORG_EMAIL").getValue(),
					userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "success";
	}

	@RequestMapping(value = "/rejectMember", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String rejectMember(@RequestBody User user) {
		LOGGER.info("rejectMember" + user);
		user.setStatus((short) 1);
		userService.update(user, user);
		try {
			String mail = "<blockquote><h2><b>Cher Membre</b></h2><h2><span style=\"color: inherit;\">Nous somme desole de vous annoncer que "
					+ "votre demande d'adhesion a ete rejetee. Restez aux nouvelles de l'association en visitant"
					+ " <a href=\"" + userService.getConfig("ORG_WEBSITE").getValue() + "\" target=\"\">"
					+ userService.getConfig("ORG_WEBSITE").getValue() + "</a> </span><br/></h2><h2>Encore une fois, "
					+ "merci de votre interet en notre association.</h2><h2><b>Le President.</b></h2></blockquote>";
			SimpleMail.sendMail("Votre demande d'adhesion a UKAD eV Rejetee", mail,
					userService.getConfig("ORG_EMAI").getValue(), user.getEmail(),
					userService.getConfig("ORG_SMTP").getValue(), userService.getConfig("ORG_EMAIL").getValue(),
					userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "success";
	}

	@RequestMapping(value = "/sendMail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String sendMail(@RequestBody Mail mail) {
		LOGGER.info("Mail Being sent");
		if (mail == null || mail.getBody() == null || mail.getSubject() == null || mail.getSender() == null) {
			return "Failure";
		}
		List<User> users = userService.loadAllMembers();
		StringBuffer sb = new StringBuffer();

		for (User user : users) {
			sb.append(user.getEmail() + ",");
		}

		try {
			SimpleMail.sendMail(mail.getSubject(), mail.getBody(), mail.getSender().getEmail(),
					sb.substring(0, sb.length() - 1), userService.getConfig("ORG_SMTP").getValue(),
					userService.getConfig("ORG_EMAIL").getValue()
							+ ((userService.getConfig("CC_EMAIL").getValue() == null ? ""
									: "," + userService.getConfig("CC_EMAIL").getValue())),
					userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

			mail.setStatus((short) 1);
			userService.save(mail, mail.getSender());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "Success";
	}

	@RequestMapping(value = "/saveReportAndMail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveReportAndMail(@RequestBody Mail mail) {
		LOGGER.info("Mail Being sent");
		if (mail == null || mail.getBody() == null || mail.getSubject() == null || mail.getSender() == null
				|| mail.getEventId() == null) {
			return "Failure";
		}

		Event event = (Event) userService.getById(Event.class, mail.getEventId());

		// event.setReport(mail.getBody());

		List<User> users = userService.loadAllMembers();
		StringBuffer sb = new StringBuffer();

		for (User user : users) {
			sb.append(user.getEmail() + ",");
		}

		try {
			SimpleMail.sendMail(mail.getSubject(), mail.getBody(), mail.getSender().getEmail(),
					sb.substring(0, sb.length() - 1), userService.getConfig("ORG_SMTP").getValue(),
					userService.getConfig("ORG_EMAIL").getValue(),
					userService.getConfig("ORG_EMAIL_PASSWORD").getValue(), false);

			mail.setStatus((short) 1);
			userService.save(mail, mail.getSender());
			userService.update(event, mail.getSender());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return "Success";
	}

	@RequestMapping(value = "/getAllExpenses", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Transaction> getAllExpenses() {
		LOGGER.info("YearlySummary list Requested - getAllExpenses");
		return userService.getAllExpenses();
	}

	@RequestMapping(value = "/deleteExpense", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteExpense(@RequestBody Transaction exp) {
		LOGGER.info("delete deleteExpense:" + exp);
		userService.delete(exp);
		return "Success";
	}

	@RequestMapping(value = "/getUsersForRole", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getUsersForRole(@RequestBody Long role) {

		LOGGER.info("Get Users for role:" + role);
		List<User> users = null;
		try {
			users = (List) userService.findByColumn(User.class, "role", role.shortValue());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return users;
		}
	}

	@RequestMapping(value = "/getUsersByParentId", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getUsersByParentId(@RequestBody Long parentId) {

		LOGGER.info("Get Users for parent id:" + parentId);
		List<User> child = null;
		try {
			child = (List) userService.findUserByParent(parentId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return child;
		}
	}

	@RequestMapping(value = "/getUsersLightByParentId", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserLight> getUsersLightByParentId(@RequestBody Long parentId) {

		LOGGER.info("Get Users for parent id:" + parentId);
		List<User> child = null;
		List<UserLight> childLight = new ArrayList<UserLight>();
		try {
			child = (List) userService.findUserByParent(parentId);
			if (child != null && child.size() > 0) {
				for (User u : child) {
					childLight.add(u.minify());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return childLight;
		}
	}

	@RequestMapping(value = "/getStudentsByParentId", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentVO> getStudentsByParentId(@RequestBody Long parentId) {

		LOGGER.info("Get Students for parent id:" + parentId);
		List<StudentVO> child = null;
		try {
			child = (List) userService.findStudentByParent(parentId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return child;
		}
	}

	@RequestMapping(value = "/getStudentsByProject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<User> getUsersByProject(@RequestBody Long studentProjectCollegeId) {

		LOGGER.info("Get Users for student project:" + studentProjectCollegeId);
		List<User> usersProject = null;
		try {
			usersProject = (List) userService.findUsersByProject(studentProjectCollegeId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return usersProject;
		}

	}
	
	@RequestMapping(value = "/getBourseSifaUsers", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<User> loadAllBourseSifaUsers() {

		List<User> bourseSifaUsers = null;
		try {
			bourseSifaUsers = (List) userService.loadAllBourseSifaUsers();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return bourseSifaUsers;
		}

	}
	
	@RequestMapping(value = "/getBourse1SifaUsers", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<User> loadAllBourse1SifaUsers() {

		List<User> bourseSifaUsers = null;
		try {
			bourseSifaUsers = (List) userService.loadAllBourse1SifaUsers();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return bourseSifaUsers;
		}

	}
	
	@RequestMapping(value = "/getBourse2SifaUsers", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<User> loadAllBourse2SifaUsers() {

		List<User> bourseSifaUsers = null;
		try {
			bourseSifaUsers = (List) userService.loadAllBourse2SifaUsers();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return bourseSifaUsers;
		}

	}

	@RequestMapping(value = "/saveUserSubject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserSubject saveUserSubject(@RequestBody UserSubject userSubject) {

		LOGGER.info("Saving UserSubject : " + userSubject);
		try {
			userSubject.setVisitDate(userSubject.getVisitDate());
			userService.save(userSubject);
			LOGGER.info("UserSubject saved:" + userSubject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userSubject;
		}

	}

	@RequestMapping(value = "/cico", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight getUsersLightByParentId(@RequestBody Cico aCico) {
		System.out.println("Cico");
		LOGGER.info("Get Users for cico:" + aCico);
		UserLight userL = new UserLight();
		String matricule = aCico.getMatricule();

		try {
			// try student
			Student st = (Student) userService.findByColumn(Student.class, "matricule", matricule);
			if (st != null) {
				userL = new UserLight(st.getUser());
				if (st.getStatus() == 1) {// User active

					List<Cico> cicos = userService.getTodayUserCICO(st.getUser(), aCico.getCi());
					if (cicos != null && cicos.size() > 0) {
						Collections.reverse(cicos);
						Cico ci = cicos.get(0);
						// double punch-- within the same minute
						if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
								&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
							userL.setCicoStatus(4);
						} else if (ci.getCo() == null) {// Clock out
							ci.setCo(aCico.getCi());
							ci.setStatus((short) 1);
							ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
							userService.save(ci);
							userL.setCicoStatus(5);
						} else { // clock in
							aCico.setUser(st.getUser());
							aCico.setStatus((short) 0);
							userService.save(aCico);
							userL.setCicoStatus(1);
						}
					} else {// new Clock in
						aCico.setUser(st.getUser());
						aCico.setStatus((short) 0);
						userService.save(aCico);
						userL.setCicoStatus(1);
					}

				} else {// User inactive
					userL.setCicoStatus(2);
				}
				
				if (userService.oweMoney(st)) {
					
					userL.setCicoStatus(3);
				}
			} else {
				Teacher tea = (Teacher) userService.findByColumn(Teacher.class, "matricule", matricule);

				if (tea == null) {
					userL.setPic(null);
					userL.setCicoStatus(0);// user not found
				} else {
					userL = new UserLight(tea.getUser());
					if (tea.getStatus() == 1) {// User active

						userL.setCicoStatus(1);

						List<Cico> cicos = userService.getTodayUserCICO(tea.getUser(), aCico.getCi());
						if (cicos != null && cicos.size() > 0) {
							Collections.reverse(cicos);
							Cico ci = cicos.get(0);
							// double punch-- within the same minute
							if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
									&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
								userL.setCicoStatus(4);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
							} else if (ci.getCo() == null) {// Clock out
								ci.setCo(aCico.getCi());
								ci.setStatus((short) 1);
								ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
								userService.save(ci);
								userL.setCicoStatus(5);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
							} else {// new clock in

								// validate bad usage of bade
								if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() == 7 && aCico.getName() == null) {
									userL.setCicoStatus(6);
								} else if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
									userL.setCicoStatus(7);
								} else {
									// Clock in
									aCico.setUser(tea.getUser());
									aCico.setStatus((short) 0);
									userService.save(aCico);
									userL.setCicoStatus(1);
								}
							}
						} else {// new Clock in
								// validate bad usage of bade
							if (tea.getUser() != null && tea.getUser().getRole() != null && tea.getUser().getRole() == 7
									&& aCico.getName() == null) {
								userL.setCicoStatus(6);
							} else if (tea.getUser() != null && tea.getUser().getRole() != null
									&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
								userL.setCicoStatus(7);
							} else {
								aCico.setUser(tea.getUser());
								aCico.setStatus((short) 0);
								userService.save(aCico);
								userL.setCicoStatus(1);
							}
						}
					} else {// User inactive
						userL.setCicoStatus(2);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userL;
		}
	}

	/* New cico 24/08/2021 - Prise en compte de la table EMPLOYEE aussi */
	@RequestMapping(value = "/cicoWithEmployeeTableChecking", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight getUsersLightByParentIdNewCicoWithEmployeeTableChecking(@RequestBody Cico aCico) {
		System.out.println("CicoWith");
		LOGGER.info("Get Users for cico:" + aCico);
		UserLight userL = new UserLight();
		String matricule = aCico.getMatricule();

		try {
			// try student
			Student st = (Student) userService.findByColumn(Student.class, "matricule", matricule);
			if (st != null) {
				
				System.out.println("DEBUT ETUDIANT........");
				userL = new UserLight(st.getUser());
				if (st.getStatus() == 1) {// User active
							System.out.println("st.getStatus() == 1........");
					List<Cico> cicos = userService.getTodayUserCICO(st.getUser(), aCico.getCi());
					if (cicos != null && cicos.size() > 0) {
						Collections.reverse(cicos); 
						Cico ci = cicos.get(0);
						// double punch-- within the same minute
						if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
								&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
							
							if(userService.checkIfStudentHasScholarship(st)) {	
								userL.setCicoStatus(4);
							}else {
								
								if (userService.oweMoney(st)) {						
									userL.setCicoStatus(3);
									System.out.println("ETU DOIT ");
								}else {
									userL.setCicoStatus(4);
								}	
							}
						} else if (ci.getCo() == null) {// Clock out
							ci.setCo(aCico.getCi());
							ci.setStatus((short) 1);
							ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
							userService.save(ci);
							if(userService.checkIfStudentHasScholarship(st)) {	
								userL.setCicoStatus(11);
							}else {
								
								if (userService.oweMoney(st)) {
									userL.setCicoStatus(3);
									System.out.println("ETU DOIT ");
								}else {
									userL.setCicoStatus(5);
								}	
							}
							
						} else { // clock in
							aCico.setUser(st.getUser());
							aCico.setStatus((short) 0);
							userService.save(aCico);
							if(userService.checkIfStudentHasScholarship(st)) {	
								userL.setCicoStatus(10);
							}else {
								
								if (userService.oweMoney(st)) {						
									userL.setCicoStatus(3);
									System.out.println("ETU DOIT ");
								}else {
									userL.setCicoStatus(1);
									List<CourseVO> listCourseHaveVo = this.userService.getListCourseVOStudentToHaveNowByMatricule(matricule);
									String message = this.userService.getMessageArrive(listCourseHaveVo);
									userL.setMessage(message);
								}	
							}
						}
					} else {// new Clock in
						aCico.setUser(st.getUser());
						aCico.setStatus((short) 0);
						userService.save(aCico);
						if(userService.checkIfStudentHasScholarship(st)) {	
							userL.setCicoStatus(10);
						}else {
							
							if (userService.oweMoney(st)) {						
								userL.setCicoStatus(3);
								System.out.println("ETU DOIT ");
							}else {
								userL.setCicoStatus(1);
								List<CourseVO> listCourseHaveVo = this.userService.getListCourseVOStudentToHaveNowByMatricule(matricule);
								String message = this.userService.getMessageArrive(listCourseHaveVo);
								userL.setMessage(message);
							}	
						}
					}

					System.out.println("FIN IF cicos != null && cicos.size() > 0 ");
				} else {// User inactive
					userL.setCicoStatus(2);
				}
				
				/*
				if (userService.oweMoney(st)) {
					System.out.println("rentre dans le else");
					userL.setCicoStatus(3);
					System.out.println("ETU DOIT ");
				}	*/
				
			} else {
				Teacher tea = (Teacher) userService.findByColumn(Teacher.class, "matricule", matricule);
				System.out.println("CicoWith 0000");
				if (tea == null) {
					/* Si l'utilisateur n'est ni dans STUDENT ni dans TEACHER */
					Employee employee = (Employee) userService.findByColumn(Employee.class, "matricule", matricule);
					if (employee == null) {
						userL.setPic(null);
						userL.setCicoStatus(0);// user not found
					}
					
					else {
						userL = new UserLight(employee.getUser());
						if (employee.getStatus() == 1) {// User active

							userL.setCicoStatus(1);

							List<Cico> cicos = userService.getTodayUserCICO(employee.getUser(), aCico.getCi());
							if (cicos != null && cicos.size() > 0) {
								Collections.reverse(cicos);
								Cico ci = cicos.get(0);
								// double punch-- within the same minute
								if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
										&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
									userL.setCicoStatus(4);
									if (ci.getName() != null) {
										userL.setName(ci.getName());
										userL.setSex("I");
									}
								} else if (ci.getCo() == null) {// Clock out
									ci.setCo(aCico.getCi());
									ci.setStatus((short) 1);
									ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
									userService.save(ci);
									userL.setCicoStatus(5);
									if (ci.getName() != null) {
										userL.setName(ci.getName());
										userL.setSex("I");
									}
									
								} else {// new clock in

									// validate bad usage of bade
									if (employee.getUser() != null && employee.getUser().getRole() != null
											&& employee.getUser().getRole() == 7 && aCico.getName() == null) {
										userL.setCicoStatus(6);
									} else if (employee.getUser() != null && employee.getUser().getRole() != null
											&& employee.getUser().getRole() != 7 && aCico.getName() != null) {
										userL.setCicoStatus(7);
									} else {
										// Clock in
										aCico.setUser(employee.getUser());
										aCico.setStatus((short) 0);
										userService.save(aCico);
										userL.setCicoStatus(1);
									}
								}
							} else {// new Clock in
									// validate bad usage of bade
								if (employee.getUser() != null && employee.getUser().getRole() != null && employee.getUser().getRole() == 7
										&& aCico.getName() == null) {
									userL.setCicoStatus(6);
								} else if (employee.getUser() != null && employee.getUser().getRole() != null
										&& employee.getUser().getRole() != 7 && aCico.getName() != null) {
									userL.setCicoStatus(7);
								} else {
									aCico.setUser(employee.getUser());
									aCico.setStatus((short) 0);
									userService.save(aCico);
									userL.setCicoStatus(1);
								}
							}
						} else {// User inactive
							userL.setCicoStatus(2);
						}
					}
					
				} else {
					System.out.println("CicoWith teacher act");
					userL = new UserLight(tea.getUser());
					if (tea.getStatus() == 1) {// User active

						userL.setCicoStatus(1);

						List<Cico> cicos = userService.getTodayUserCICO(tea.getUser(), aCico.getCi());
						if (cicos != null && cicos.size() > 0) {
							Collections.reverse(cicos);
							Cico ci = cicos.get(0);
							// double punch-- within the same minute
							if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
									&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
								userL.setCicoStatus(4);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
							} else if (ci.getCo() == null) {// Clock out
								System.out.println("CicoWith teacher act out");
								ci.setCo(aCico.getCi());
								ci.setStatus((short) 1);
								ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
								userService.save(ci);
								userL.setCicoStatus(5);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
								
								if(ci.getUser().getRole() == 2) {
									Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(ci);
									Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
									userL.setMessage((String) infos.get("message"));
									LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
									System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
								}
								
							} else {// new clock in
								System.out.println("CicoWith teacher act in");
								// validate bad usage of bade
								if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() == 7 && aCico.getName() == null) {
									userL.setCicoStatus(6);
								} else if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
									userL.setCicoStatus(7);
								} else {
									// Clock in
									aCico.setUser(tea.getUser());
									aCico.setStatus((short) 0);
									userService.save(aCico);
									userL.setCicoStatus(1);
									
									if(aCico.getUser().getRole() == 2) {
										Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(aCico);
										Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
										userL.setMessage((String) infos.get("message"));
										LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
										System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
									}
								}
							}
						} else {// new Clock in
								// validate bad usage of bade
							System.out.println("CicoWith teacher act in 1");
							if (tea.getUser() != null && tea.getUser().getRole() != null && tea.getUser().getRole() == 7
									&& aCico.getName() == null) {
								userL.setCicoStatus(6);
							} else if (tea.getUser() != null && tea.getUser().getRole() != null
									&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
								userL.setCicoStatus(7);
							} else {
								aCico.setUser(tea.getUser());
								aCico.setStatus((short) 0);
								userService.save(aCico);
								userL.setCicoStatus(1);
								System.out.println("CicoWith teacher act pass 001");
								if(aCico.getUser().getRole() == 2) {
									Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(aCico);
									Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
									userL.setMessage((String) infos.get("message"));
									LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
									System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
								}
							}
						}
					} else {// User inactive
						userL.setCicoStatus(2);
					}
				}
			}
			System.out.println("retrurn "+userL.getCicoStatus());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userL;
		}
	}
	
	/*  01/07/2024 - saisie manuelle des heures d'arrivé et de départ des profs */
	@RequestMapping(value = "/teacherCicoTableChecking", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight getTeachersCicoTableChecking(@RequestBody Cico aCico) {
		
		System.out.println("CicoWith");
		LOGGER.info("Get Users for cico:" + aCico);
		UserLight userL = new UserLight();
		String matricule = aCico.getMatricule();
		
		try {
						
			Teacher tea = (Teacher) userService.findByColumn(Teacher.class, "matricule", matricule);
			
				if(tea == null) {
					userL.setCicoStatus(0);
					System.out.println("Aucun prof retrouvé avec ce matricule");
				}else {
					System.out.println("CicoWith teacher act");
					userL = new UserLight(tea.getUser());
					if (tea.getStatus() == 1) {// User active
		
						userL.setCicoStatus(1);
		
						Cico ci = userService.getLastTeacherCicoByDate(tea.getUser(), aCico.getCi());
						
						//System.out.println("\n\n le dernier cico est :  "+ ci +"\n");
						if (ci != null) {
							 if (ci.getCo() == null) {// Clock out
								 																		
								 if(aCico.getType() != 0 ) {
									 									 
									 if(aCico.getCi().after(ci.getCi())) {										 
										 
										 Cico ci2nd = userService.getSecondTeacherCicoByDate(tea.getUser(), aCico.getCi());
										 
										 System.out.println("\n"+ci2nd+"\n");
										 
										 if (ci2nd != null) {							 
											 
											 if(!((ci.getCi().before(ci2nd.getCi()) && aCico.getCi().before(ci2nd.getCi())) || 
													 (ci.getCi().after(ci2nd.getCo())))) {
												 
												 userL.setCicoStatus(104); // l'heure de depard est entre l'intervalle (entrée-sortie) du précédent 
												 							// ou soit l'intervalle (entrée-sortie) du précédent est compris entre le nouveau cico
												 
											 }else {
												 
												 ci.setCo(aCico.getCi());
													ci.setStatus((short) 1);
													ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
													userService.save(ci);
													userL.setCicoStatus(5);
													if (ci.getName() != null) {
														userL.setName(ci.getName());
														userL.setSex("I");
													}
													
													if(ci.getUser().getRole() == 2) {
														Map<String, Object> mapData = baseService.getTeacherInfosCourseNowManually(ci);
														Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomaticManually(mapData,aCico.getCi());
														userL.setMessage((String) infos.get("message"));
														LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
														System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
												}
												 
											 }
											 
										 }else {
											 
											 ci.setCo(aCico.getCi());
												ci.setStatus((short) 1);
												ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
												userService.save(ci);
												userL.setCicoStatus(5);
												if (ci.getName() != null) {
													userL.setName(ci.getName());
													userL.setSex("I");
												}
												
												if(ci.getUser().getRole() == 2) {
													Map<String, Object> mapData = baseService.getTeacherInfosCourseNowManually(ci);
													Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomaticManually(mapData,aCico.getCi());
													userL.setMessage((String) infos.get("message"));
													LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
													System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
											}
											 
										 }
																			 																				 																										 
									 }else {
										 																
										 userL.setCicoStatus(100); // statut 100 = heure de sortie inférieure à celle d'entrée
									 }	
									 
								 }else {
									 									 
									 userL.setCicoStatus(101); // statut 101 = il y avait dejà une heure d'arrivée sans heure de sortie et vous 
									 							// voulez encore saisir une autre heure d'arrivée
								 }
		
							} else {// new clock in
								
								if(aCico.getType() != 1) {
									
									if ((aCico.getCi().equals(ci.getCi()) || aCico.getCi().after(ci.getCi())) &&
								            (aCico.getCi().equals(ci.getCo()) || aCico.getCi().before(ci.getCo()))) {
										
										 userL.setCicoStatus(103); // l'heure d'arrivé est entre l'intervalle (entrée-sortie) du précédent 
										 									
									}else {
																									
										System.out.println("CicoWith teacher act in");
										// validate bad usage of bade
										if (tea.getUser() != null && tea.getUser().getRole() != null
												&& tea.getUser().getRole() == 7 && aCico.getName() == null) {
											userL.setCicoStatus(6);
										} else if (tea.getUser() != null && tea.getUser().getRole() != null
												&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
											userL.setCicoStatus(7);
										} else {
											// Clock in
											aCico.setUser(tea.getUser());
											aCico.setStatus((short) 0);
											userService.save(aCico);
											userL.setCicoStatus(1);
											
											if(aCico.getUser().getRole() == 2) {
												Map<String, Object> mapData = baseService.getTeacherInfosCourseNowManually(aCico);
												Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomaticManually(mapData,aCico.getCi());
												userL.setMessage((String) infos.get("message"));
												LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
												System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
											}
										}
									}
										
								}else {
									userL.setCicoStatus(102); // statut 102 = il y avait pas une heure d'arrivée et vous voulez saisir une heure de sortie
								}	
							}
						} else {// new Clock in
								// validate bad usage of bade
							
							if(aCico.getType() != 1) {
								
								if (tea.getUser() != null && tea.getUser().getRole() != null && tea.getUser().getRole() == 7
										&& aCico.getName() == null) {
									userL.setCicoStatus(6);
								} else if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
									userL.setCicoStatus(7);
								} else {
									aCico.setUser(tea.getUser());
									aCico.setStatus((short) 0);
									userService.save(aCico);
									userL.setCicoStatus(1);
									System.out.println("CicoWith teacher act pass 001");
									if(aCico.getUser().getRole() == 2) {
										Map<String, Object> mapData = baseService.getTeacherInfosCourseNowManually(aCico);
										Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomaticManually(mapData,aCico.getCi());
										userL.setMessage((String) infos.get("message"));
										LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
										System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
									}
								}
								
							}else {
								userL.setCicoStatus(102);
							}							
							
						}
					} else {// User inactive
						userL.setCicoStatus(2);
					}
				}
				
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userL;
		}
							
	}
	
	/*  Cico 14/07/2022 - Pour les cours - par adabounou k.v */
	@RequestMapping(value = "/cicoForTeacherTimeTableChecking", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight cicoForTeacherTimeTableChecking(@RequestBody Cico aCico) {
		System.out.println("cicoForTeacherTimeTableChecking");
		LOGGER.info("Get Users for cico:" + aCico);
		UserLight userL = new UserLight();
		String matricule = aCico.getMatricule();

		try {
				userL.setCicoStatus(0);
				Teacher tea = (Teacher) userService.findByColumn(Teacher.class, "matricule", matricule);
				System.out.println("CicoWith 0000");
				if(tea != null) {
					System.out.println("CicoWith teacher act");
					userL = new UserLight(tea.getUser());
					if (tea.getStatus() == 1) {// User active

						userL.setCicoStatus(1);

						List<Cico> cicos = userService.getTodayUserCICO(tea.getUser(), aCico.getCi());
						if (cicos != null && cicos.size() > 0) {
							Collections.reverse(cicos);
							Cico ci = cicos.get(0);
							// double punch-- within the same minute
							if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
									&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
								userL.setCicoStatus(4);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
							} else if (ci.getCo() == null) {// Clock out
								System.out.println("CicoWith teacher act out");
								ci.setCo(aCico.getCi());
								ci.setStatus((short) 1);
								ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
								userService.save(ci);
								userL.setCicoStatus(5);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
								
//								if(ci.getUser().getRole() == 2) {
//									Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(ci);
//									Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
//                                    userL.setMessage((String) infos.get("message"));
//									LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
//									System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
//								}
								
							} else {// new clock in
								System.out.println("CicoWith teacher act in");
								// validate bad usage of bade
								if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() == 7 && aCico.getName() == null) {
									userL.setCicoStatus(6);
								} else if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
									userL.setCicoStatus(7);
								} else {
									// Clock in
									aCico.setUser(tea.getUser());
									aCico.setStatus((short) 0);
									userService.save(aCico);
									userL.setCicoStatus(1);
									
//									if(aCico.getUser().getRole() == 2) {
//										Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(aCico);
//										Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
//                                        userL.setMessage((String) infos.get("message"));
//										LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
//										System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
//									}
								}
							}
						} else {// new Clock in
								// validate bad usage of bade
							System.out.println("CicoWith teacher act in 1");
							if (tea.getUser() != null && tea.getUser().getRole() != null && tea.getUser().getRole() == 7
									&& aCico.getName() == null) {
								userL.setCicoStatus(6);
							} else if (tea.getUser() != null && tea.getUser().getRole() != null
									&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
								userL.setCicoStatus(7);
							} else {
								aCico.setUser(tea.getUser());
								aCico.setStatus((short) 0);
								userService.save(aCico);
								userL.setCicoStatus(1);
								System.out.println("CicoWith teacher act pass 001");
//								if(aCico.getUser().getRole() == 2) {
//									Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(aCico);
//									Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
//                                    userL.setMessage((String) infos.get("message"));
//									LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
//									System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
//								}
							}
						}
					} else {// User inactive
						userL.setCicoStatus(2);
					}
				}else{
                    userL.setMessage("Badge invalide! Peut-etre que vous n'etes pas un enseignant.");
                }
                
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userL;
		}
	}
	
	
	/* Adébayor 27052020 */
	@RequestMapping(value = "/cicoNew", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserLight getUsersLightByParentIdNew(@RequestBody Cico aCico) {
		System.out.println("Cico New");
		LOGGER.info("Get Users for cico:" + aCico);
		UserLight userL = new UserLight();
		String kioskCardNumber = aCico.getKioskCardNumber();

		try {
			// try student
			//Student st = (Student) userService.findByColumn(Student.class, "kioskCardNumber", kioskCardNumber);
			Student st = null;
			StudentKiosk sk = (StudentKiosk) userService.findByColumn(StudentKiosk.class, "kioskCardNumber", kioskCardNumber);
			
			if (sk != null) {
				st = sk.getStudent();
			}

			if (st != null) {
				userL = new UserLight(st.getUser());
				if (st.getStatus() == 1) {// User active

					List<Cico> cicos = userService.getTodayUserCICO(st.getUser(), aCico.getCi());
					if (cicos != null && cicos.size() > 0) {
						Collections.reverse(cicos);
						Cico ci = cicos.get(0);
						// double punch-- within the same minute
						if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
								&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
							userL.setCicoStatus(4);
						} else if (ci.getCo() == null) {// Clock out
							ci.setCo(aCico.getCi());
							ci.setStatus((short) 1);
							ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
							userService.save(ci);
							userL.setCicoStatus(5);
						} else { // clock in
							aCico.setUser(st.getUser());
							aCico.setStatus((short) 0);
							userService.save(aCico);
							userL.setCicoStatus(1);
						}
					} else {// new Clock in
						aCico.setUser(st.getUser());
						aCico.setStatus((short) 0);
						userService.save(aCico);
						userL.setCicoStatus(1);
					}

				} else {// User inactive
					userL.setCicoStatus(2);
				}
				if (userService.oweMoney(st)) {
					userL.setCicoStatus(3);
				}
			} else {
				//EmployeeKiosk employeeKiosk = (EmployeeKiosk) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(EmployeeKiosk.class, "employee", employee.getId());

				Employee tea = null;
				
				EmployeeKiosk ek = (EmployeeKiosk) userService.findByColumn(EmployeeKiosk.class, "kioskCardNumber", kioskCardNumber);

				if(ek != null) {
					tea = ek.getEmployee();
				}

				if (tea == null) {
					userL.setPic(null);
					userL.setCicoStatus(0);// user not found
				} else {
					userL = new UserLight(tea.getUser());
					if (tea.getStatus() == 1) {// User active

						userL.setCicoStatus(1);

						List<Cico> cicos = userService.getTodayUserCICO(tea.getUser(), aCico.getCi());
						if (cicos != null && cicos.size() > 0) {
							Collections.reverse(cicos);
							Cico ci = cicos.get(0);
							// double punch-- within the same minute
							if (Math.abs(aCico.getCi().getTime() - ci.getCi().getTime()) < 60000 || (ci.getCo() != null
									&& Math.abs(aCico.getCi().getTime() - ci.getCo().getTime()) < 60000)) {
								userL.setCicoStatus(4);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
							} else if (ci.getCo() == null) {// Clock out
								ci.setCo(aCico.getCi());
								ci.setStatus((short) 1);
								ci.setDuration(Math.round(aCico.getCi().getTime() - ci.getCi().getTime()) / 1000.0);
								userService.save(ci);
								userL.setCicoStatus(5);
								if (ci.getName() != null) {
									userL.setName(ci.getName());
									userL.setSex("I");
								}
							} else {// new clock in

								// validate bad usage of bade
								if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() == 7 && aCico.getName() == null) {
									userL.setCicoStatus(6);
								} else if (tea.getUser() != null && tea.getUser().getRole() != null
										&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
									userL.setCicoStatus(7);
								} else {
									// Clock in
									aCico.setUser(tea.getUser());
									aCico.setStatus((short) 0);
									userService.save(aCico);
									userL.setCicoStatus(1);
								}
							}
						} else {// new Clock in
								// validate bad usage of bade
							if (tea.getUser() != null && tea.getUser().getRole() != null && tea.getUser().getRole() == 7
									&& aCico.getName() == null) {
								userL.setCicoStatus(6);
							} else if (tea.getUser() != null && tea.getUser().getRole() != null
									&& tea.getUser().getRole() != 7 && aCico.getName() != null) {
								userL.setCicoStatus(7);
							} else {
								aCico.setUser(tea.getUser());
								aCico.setStatus((short) 0);
								userService.save(aCico);
								userL.setCicoStatus(1);
							}
						}
					} else {// User inactive
						userL.setCicoStatus(2);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userL;
		}
	}

	@RequestMapping(value = "/getLatePayments", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentTuitionVO> getLatePayments() {
		LOGGER.info("StudentTuitionVO list Requested - StudentTuitionVO");
		return userService.getPaymentDue();
	}

	@RequestMapping(value = "/getLatePaymentsBySchoolYear", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentTuitionVO> getLatePaymentsBySchoolYear(@RequestBody SchoolYear schoolYear) {
		LOGGER.info("StudentTuitionVO list Requested - StudentTuitionVO");
		return userService.getLatePaymentsBySchoolYear(schoolYear);
	}
	

	
	@RequestMapping(value = "/searchLevelView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserLeveVO> searchLevelView(@RequestBody String searchText) {
		System.out.println(searchText);
		List<Level> levels = new ArrayList<Level>();
		List<UserLeveVO> userLevelViews = new ArrayList<UserLeveVO>();
		LOGGER.info("levels list Requested : " + searchText);
		System.out.println(levels.isEmpty());

		levels= baseService.searchLevel(searchText);
		System.out.println(levels.get(0));
		if(levels!=null && levels.size()>0){
			 for(Level lv:levels){
				 UserLeveVO uv = new UserLeveVO();
				 uv.setId(lv.getId());
				 uv.setLevelId(lv.getId());
				 uv.setLevelName(lv.getName());
				 userLevelViews.add(uv);
			 }
		}
		else userLevelViews.add(new UserLeveVO());
		 return userLevelViews;
	}
	
	@RequestMapping(value = "/saveUserLevelOnlineRegistration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserLeveVO> saveUserLevelOnlineRegistration(@RequestBody UserLeveVO userLV) {
		LOGGER.info("save userlevel called:" + userLV);
		OnlineRegistration ol = new OnlineRegistration();
		User user = new User();
		Level level = new Level();
		College col = new College();
		InformationChannel ic = new InformationChannel();
		UserLeveVO savedUserLeveVO = null;
		try {
			if(userLV != null){
				user = (User) baseService.getById(User.class, userLV.getUserId());
				
				level = (Level) baseService.getById(Level.class, userLV.getLevelId());
				try{
					
						  col = level.getCollege();
				}catch(Exception e){
					col = null;
				}
				ic = (InformationChannel) baseService.getById(InformationChannel.class, userLV.getInformationChannelId());
				ol.setUser(user);
				ol.setCollege(col);
				ol.setLevel(level);
				ol.setInformationChannel(ic);
				
				ol.setVisiteDate(userLV.getVisitDate());
				ol.setStatus((short)0);
			}
			userService.save(ol);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return userOlineRegistrationView(userLV.getUserId());
	}
	//public  List<OnlineRegistration> searchUserOnlineRegistration(Long userId)
	
	@RequestMapping(value = "/searchUserOnlineRegistration/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<UserLeveVO> searchUserOnlineRegistration(@PathVariable("userId") Long userId) {
		return userOlineRegistrationView(userId);
	}
	
	private List<UserLeveVO> userOlineRegistrationView(Long userId){
		List<OnlineRegistration> levels = new ArrayList<OnlineRegistration>();
		List<UserLeveVO> userLevelViews = new ArrayList<UserLeveVO>();
		LOGGER.info("levels list Requested : " + userId);
		levels= baseService.searchUserOnlineRegistration(userId);
		if(levels!=null && levels.size()>0){
			 for(OnlineRegistration lv:levels){
				 UserLeveVO uv = new UserLeveVO();
				 uv.setId(lv.getId());
				 uv.setLevelId(lv.getId());
				 uv.setLevelName(lv.getLevel().getName());
				 uv.setVisitDate(lv.getVisiteDate());
				 uv.setInformationChannel(lv.getInformationChannel()==null?null:lv.getInformationChannel().getName());
				 userLevelViews.add(uv);
			 }
		}
		 return userLevelViews;
	}
	
	@RequestMapping(value = "/deleteUserOnlineregistration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteUserOnlineregistration(@RequestBody UserLeveVO userLV) {
		LOGGER.info("delete deleteUserLeveVO:" + userLV);
		OnlineRegistration del = (OnlineRegistration)baseService.getById(OnlineRegistration.class, userLV.getId());
		userService.delete(del);
		return "Success";
	}
	
	@RequestMapping(value = "/getOlineUserRegistrationVO", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<UserOnlineRegistrationVO> getOlineUserRegistrationVO(@RequestBody SearchInvoice searchInvoice){
		List<UserOnlineRegistrationVO> list = null;
		try{
			list = baseService.getOlineUserRegistrationVO(searchInvoice);
		}catch(Exception e){
			e.getMessage();
		}finally {
			return list;
		}
	}
	
	@RequestMapping(value = "/getOlineRegistrationUsers", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<UserSubjectVO> getOlineRegistrationUsers(@RequestBody SearchInvoice searchInvoice){
		List<UserSubjectVO> list = null;
		try{
			list = baseService.getOlineRegistrationUsers(searchInvoice);
		}catch(Exception e){
			e.getMessage();
		}finally {
			return list;
		}
	}
	
	@RequestMapping(value = "/updateUsersMail", method = RequestMethod.GET, headers = "Accept=application/json")
	public void updateUsersMail(){
		List<User> retList =(List) baseService.loadAll(User.class);
		int i = 0;
		for(User user: retList){
			if(user.getEmail()!=null){
				user.setEmail(user.getEmail()+i);
				baseService.save(user);
			}else {user.setEmail(""+i);}
			i++;
		}
		System.out.println(i);
	}
	
	@RequestMapping(value = "/getMonthlyHoursByTeacherAndYear", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<MonthlyHours> getMonthlyHoursByTeacherAndYear(@RequestBody CalculHoursParams hoursParams){
		List<MonthlyHours> list = null;
		try{
			list = baseService.getMonthlyHoursByTeacherAndYear(hoursParams);
		}catch(Exception e){
			e.getMessage();
		}finally {
			return list;
		}
	}
	
	@RequestMapping(value = "/getDailyHoursByTeacherAndMonth", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<DailyHours> getDailyHoursByTeacherAndMonth(@RequestBody CalculHoursParams hoursParams){
		List<DailyHours> list = null;
		try{
			list = baseService.getDailyHoursByTeacherAndMonth(hoursParams);
		}catch(Exception e){
			e.getMessage();
		}finally {
			return list;
		}
	}
	
	@RequestMapping(value = "/getCourseHoursByTeacherAndDay", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<HoursCourse> getCourseHoursByTeacherAndDay(@RequestBody CalculHoursParams hoursParams){
		List<HoursCourse> list = null;
		try{
			list = baseService.getCourseHoursByTeacherAndDay(hoursParams);
		}catch(Exception e){
			e.getMessage();
		}finally {
			return list;
		}
	}
	
	@RequestMapping(value = "/findTeacherOnlineRegistrationBySchoolYear/{schoolYearId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TeacherOnlineRegistrationVo> findTeacherOnlineRegistrationBySchoolYear(@PathVariable("schoolYearId") Long schoolYearId) {
		List<TeacherOnlineRegistrationVo> list = null;
		try{
			list = userService.findTeacherOnlineRegistrationBySchoolYear(schoolYearId);
		}catch(Exception e){
			e.getMessage();
		}finally {
			return list;
		}
	}
	
	
	@RequestMapping(value = "/loadAllMarksForCourses", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Mark> loadAllMarksForCourses() {
	    List<Mark> list = null;
	    try {
	        list = userService.loadAllMarksForCourses();
	        
	        for(Mark m : list) {
	        	
	        	
	        	  Long courseId = m.getExam().getCourse().getId();
	                Long stId = m.getStudentEnrollment().getStudent().getId();
	                
	                //System.out.println(courseId + " cccc");
	                //System.out.println(stId + " ssss");
	                
	                StudentCourse res = userService.loadStudentCourseByStudentIdAndCourseId(stId,courseId);
	                
	                m.setStudentCourse(res);
	                
	                baseService.save(m);
	                
	                //System.out.println(res.getId()+" stCours ID");
	        }
	        System.out.println((list != null ? list.size() : 0) + " lllllllla ");
	        
	    } catch (Exception e) {
	      
	        System.err.println("Erreur dans loadAllMarksForCourses : " + e.getMessage());
	        e.printStackTrace();
	    }
	    return list;
	}
	
	
	@RequestMapping(value = "/saveSubscriber", method = RequestMethod.POST, headers = "Accept=application/json")
	public int saveSubscriber(@RequestBody Subscriber subscriber) {
	    try {
	        baseService.save(subscriber);
	       return 1;
	    } catch (Exception e) {
	        System.err.println("Erreur lors du save du subscriber: " + e.getMessage());
	        return 0;
	    }
	}
	
	@RequestMapping(value = "/tchekSubscriber", method = RequestMethod.POST, headers = "Accept=application/json")
	public int tchekSubscriber(@RequestBody Subscriber subscriber) {
	    try {
	    	Subscriber abonne = (Subscriber) userService.findByColumn(Subscriber.class, "email", subscriber.getEmail());
	        if(abonne == null) {
	        	return 0;
	        }else {
	        	return 1;
	        }
	    } catch (Exception e) {
	        System.err.println("Erreur lors du save du subscriber: " + e.getMessage());
	        return 0;
	    }
	}
	
	@RequestMapping(value = "/updateUserConnexionInfos", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody User updateUserConnexionInfos(@RequestBody User user) throws Exception {

		try {

			User userC = (User) baseService.findByColumn(User.class, "id", user.getId().longValue());
			
			if(userC != null) {
				userC.setAllowedToConnect(true);
				userC.setCurrentlyConnected(true);
				userC.setLastLoginDate(Timestamp.from(Instant.now()));
				
				baseService.save(userC);
				
				return userC;
			}else {
				return null;
			}

		} catch (Exception e) {
			e.printStackTrace();
			
			return null;
		}
		
	}
		
		@RequestMapping(value = "/deconnexion", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody String deconnexion(@RequestBody User user) throws Exception {

			try {

				User userC = (User) baseService.findByColumn(User.class, "id", user.getId().longValue());
				
				if(userC != null) {
				
					userC.setCurrentlyConnected(false);
		
					baseService.save(userC);	
					
					return "Ok";
				}else {
					return "aucun user";
				}

			} catch (Exception e) {
				e.printStackTrace();
				
				return "erreur interne";
			}

	}
		
		@RequestMapping(value = "/getFiliereStats/{schoolYearId}", method = RequestMethod.GET, headers = "Accept=application/json")
		 public FiliereStats getFiliereStats(@PathVariable("schoolYearId") Long schoolYearId) {
			
			 return this.baseService.getFilieresStat(schoolYearId);
		 }
		
		@RequestMapping(value = "/getCountriesStat/{schoolYearId}", method = RequestMethod.GET, headers = "Accept=application/json")
		public CountryStats getCountriesStat(@PathVariable("schoolYearId") Long schoolYearId) {
			
			 return this.baseService.getCountriesStat(schoolYearId);
		 }
		
		@RequestMapping(value = "/getGlobalFilieresStat", method = RequestMethod.GET, headers = "Accept=application/json")
		 public FiliereStats getGlobalFilieresStat() {
			
			 return this.baseService.getGlobalFilieresStat();
		 }
		
		


}