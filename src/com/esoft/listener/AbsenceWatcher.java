package com.esoft.listener;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;

import org.elasticsearch.index.mapper.internal.IdFieldMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseBody;

import com.esoft.dao.BaseDao;
import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
import com.esoft.model.Course;
import com.esoft.model.Currency;
import com.esoft.model.Level;
import com.esoft.model.Operation;
import com.esoft.model.Parent;
import com.esoft.model.SDMessage;
import com.esoft.model.Student;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Subject;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.service.TimeSheetService;
import com.esoft.util.Constants;
import com.esoft.util.SendSms;
import com.esoft.util.SimpleMail;
import com.esoft.util.Utils;
import com.esoft.vo.CourseVO;

@Component
public class AbsenceWatcher {

	@Autowired
	BaseService baseService;
	@Autowired
	TimeSheetService timeSheetService;
	
	@Autowired
	@Qualifier("baseDao")
	private BaseDao baseDao;

	private Currency baseCurrency;

	Map<String, List<StudentTuitionVO>> payInfoMap = new HashMap<>();
	
/*	@Scheduled(fixedDelay = 900000)
	public void playTeacherDelay() {
		System.out.println(">> RELANCE: Start enseignant RetardWatcher Job @" + new Date());
//		timeSheetService.getStudentHaveCourseToDay();
//		this.getTeacherDelay();
		System.out.println("--- debut de triatement des infornatiuoinn sus---------------");
//		this.timeSheetService.listeDayCourseNoteDone();
		System.out.println(">> RELANCE: End enseignant RetardWatcher Job @" + new Date());

	}

	@Scheduled(cron="30 20 1 * * *")
	public void playTeacherDelay() {
		System.out.println(">>RELANCE: Start enseignant RetardWatcher Job @" + new Date());
		getTimetableActifCourse();
		System.out.println(">>RELANCE: End enseignant RetardWatcher Job @" + new Date());

	} */
	
	
/*	@Scheduled(fixedDelay = 900000)
	public void playStudentDelay() {
		System.out.println(">>RELANCE: Start étudiant RetardWatcher Job @" + new Date());
		getStudentDelay();
		System.out.println(">>RELANCE: End étudiant RetardWatcher Job @" + new Date());

    }
	*/
	/*
	@Scheduled(cron = "0 0 3 * * ?")
	//@Scheduled(fixedDelay = 1500000)
	public void setTeacherDelayCheckToZero() {
		System.out.println(">>Debut remise à 0 enseignant" );
		cancelTeacherDelayCheck();
		System.out.println(">>Fin remise à 0 enseignant" );

	}*/
	
	//@Scheduled(cron = "0 */1 * ? * *")
	//@Scheduled(cron = "0 30 2 * * ?")
	//@Scheduled(fixedDelay = 1500000) 
	public void setStudentDelayCheckToZero() {
		System.out.println(">>Debut remise à 0 étudiant" );
		cancelStudentDelayCheck(); 
		System.out.println(">>Fin remise à 0 étudiant" );

	}
	
	public List<Attendance> getTimetableActifCourse() {		
		
		List<CourseVO> list = this.baseDao.getTodayCoursesFromTimeTable();
		List<Attendance> listAttendance = new ArrayList<>();
		if(!list.isEmpty()&&list !=null){
			for(CourseVO cours: list){
				Attendance at = this.baseService.courseVOToAttendance(cours);
				this.baseService.save(at);
				List<AttendanceDetails> ads = new ArrayList<>();
				// récupérer et enrégistrer les détailles de présences
				ads = this.baseService.loadAttendanceDetails(at);
				if(!ads.isEmpty()){
					for(AttendanceDetails a: ads){
						a.setAttendance(at);
						a.setEstPresent(0L);
						this.baseService.save(a);
					}
				}
				listAttendance.add(at);
			}
		}
		return listAttendance;
	}
	
	public void cancelTeacherDelayCheck(){
		List<CourseVO> listeCourseVO = this.timeSheetService.listeDayCourseNoteDone();
		List<CourseVO> liste = new ArrayList<>();
		
		if(!listeCourseVO.isEmpty()){
			for(CourseVO c: listeCourseVO){
				Course course = (Course) this.baseService.getById(Course.class, c.getId());
				if(course!=null){
					if(course.getTeacherDelayCheck() >0){
						System.out.println("Mise à jour "+course.getSubject()+" "+course.getTeacherDelayCheck());
						course.setTeacherDelayCheck((short)0);
						this.baseService.save(course);
						System.out.println("Mise à jour "+course.getSubject()+" "+course.getTeacherDelayCheck());
					}
				}
			}
		}
	}
	
	public void cancelStudentDelayCheck(){
		List<CourseVO> listeCourseVO = this.baseDao.getAllStudentTodayCourse();
		List<CourseVO> liste = new ArrayList<>();
		
		if(!listeCourseVO.isEmpty()){
			for(CourseVO c: listeCourseVO){
				Student st = (Student)this.baseService.getById(Student.class, c.getStudentId());
				
				if(st!=null){
					if(st.getCheckStudentDelay() >0){
						
						st.setCheckStudentDelay((short)0);
						this.baseService.save(st);
						System.out.println("Mise à jour "+st.getLastName()+" "+st.getFirstName());
					}
				}
			}
		}
	}

	public void sendRetardMail(Transport transport, Session session, String name, String course, String period,
			List<Level> levels, String phone) {
		StringBuffer content = new StringBuffer();
		// StringBuffer sdMess = new StringBuffer();
		try {
			content.append("<div class=\"row\">                                                 "
					+ "		<div class=\"col-xs-12\">                                                        "
					+ "			<h3 class=\"fa fa-thumbs-up fa-5x text-green-300\"> Bonjour, <br/><br/>M./Mme " + name +" Contact: "+phone
					+ " devrait commencer le cours " + course + " de " + period + " avec les filières </h3> <br/>"
					+ " <ul> ");

			for (Level l : levels) {
				content.append(
						"<li>" + l.getName() + " </li> </ul> ");
			}
			content.append("<h3> Mais il n'est pas encore arrivé </h3> </div></div>");
// à changer par une configuration
			String recipients = "ferdinand.batana@ipnetinstitute.com";
			String mail = Constants.EMAIL_TEMPLATE_2;
			mail = mail.replace("AUTHOR", "Service scolarité");
			mail = mail.replace("EMAIL_BODY", content.toString());
			mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
			mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
			mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS") + "<br>" + Utils.getConfig("ORG_PHONE")
			+ "<br>" + Utils.getConfig("ORG_MOBILE"));
			SimpleMail.sendMail(transport, session, Utils.getConfig("ORG_NAME") + " : Retard au cours", mail,
					Utils.getConfig("ORG_EMAIL"), recipients, false);
		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	
	public void sendAbsenceMail(Transport transport, Session session, String name, String course, String period,
			List<Level> levels, String phone) {
		StringBuffer content = new StringBuffer();
		// StringBuffer sdMess = new StringBuffer();
		try {
			content.append("<div class=\"row\">                                                 "
					+ "		<div class=\"col-xs-12\">                                                        "
					+ "			<h3 class=\"fa fa-thumbs-up fa-5x text-green-300\"> Bonjour ,<br/><br/> M./Mme " + name+" Contact: "+phone
					+ " est absent aux cours " + course + " de " + period + " avec les filières </h3> <br/>"
					+ " <ul> ");

			for (Level l : levels) {
				content.append(
						"<li>" + l.getName() + " </li> </ul> ");
			}
			content.append("</div></div>");

			String recipients = Utils.getConfig("ORG_TCH_DELAY_MAIL");
			String mail = Constants.EMAIL_TEMPLATE_2;
			mail = mail.replace("AUTHOR", "Service scolarité");
			mail = mail.replace("EMAIL_BODY", content.toString());
			mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
			mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
			mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS") + "<br>" + Utils.getConfig("ORG_PHONE")
			+ "<br>" + Utils.getConfig("ORG_MOBILE"));
			SimpleMail.sendMail(transport, session, Utils.getConfig("ORG_NAME") + " : Absence au cours", mail,
					Utils.getConfig("ORG_EMAIL"), recipients, false);
		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	
	public void sendStudentretardMail(Transport transport, Session session, StringBuilder infos) {
		StringBuffer content = new StringBuffer();
		String[] infosTab = infos.toString().split("\\|");
		// StringBuffer sdMess = new StringBuffer();
		try {
			String sexe = "";
			content.append("<div class=\"row\">                                                 "
					+ "		<div class=\"col-xs-12\">                                                        "
					+ "			<h3 class=\"fa fa-thumbs-up fa-5x text-green-300\"> Bonjour SEXE "+ infosTab[1]+ ",<br/><br/>  "
					+ " Votre enfant " + infosTab[2] + " n'est pas encore arrivé à l'école, les cours ont commencé depuis " + infosTab[3] +
					" </h3> <br/> </div></div>");
			if(infosTab[0].toString().equalsIgnoreCase("M")){
				sexe = "M.";
			}
			else if(infosTab[0].toString().equalsIgnoreCase("F")){
				sexe = "Mme";
			}else{
				
					sexe = "Cher.e";
				
			}
			String cont = content.toString().replace("SEXE", sexe);
			String recipients = infosTab[4];
			System.out.println("Receptions :"+ infosTab[4]);
			// String recipients = Utils.getConfig("ORG_ST_DELAY_MAIL");
			String mail = Constants.EMAIL_TEMPLATE_2;
			mail = mail.replace("AUTHOR", "Service scolarité");
			mail = mail.replace("EMAIL_BODY", cont.toString());
			mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
			mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
			mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS") + "<br>" + Utils.getConfig("ORG_PHONE")
			+ "<br>" + Utils.getConfig("ORG_MOBILE"));
			SimpleMail.sendMail(transport, session, Utils.getConfig("ORG_NAME") + " : RETARD A L'ECOLE", mail,
					Utils.getConfig("ORG_EMAIL"), recipients, false);
		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	public void sendStudentAbsencerdMail(Transport transport, Session session, StringBuilder infos) {
		StringBuffer content = new StringBuffer();
		String[] infosTab = infos.toString().split("\\|");
		System.out.println("Taille tab "+ infosTab.length);
		for(String s: infosTab){
			System.out.println("Info: "+s);
		}
		// StringBuffer sdMess = new StringBuffer();
		try {
			String sexe = "";
			content.append("<div class=\"row\">                                                 "
					+ "		<div class=\"col-xs-12\">                                                        "
					+ "			<h3 class=\"fa fa-thumbs-up fa-5x text-green-300\"> Bonjour SEXE "+ infosTab[1] +", <br/><br/>  "
					+ " Votre enfant " + infosTab[2] + " n'est pas venu à l'école aujourd'hui. Les cours ont pris fin à " + infosTab[3] +
					" </h3> <br/> </div></div>");
			if(infosTab[0].toString().equalsIgnoreCase("M")){
				sexe = "M.";
			}
			else if(infosTab[0].toString().equalsIgnoreCase("F")){
				sexe = "Mme";
			}else{
				
					sexe = "Cher.e";
				
			}
			String cont = content.toString().replace("SEXE", sexe);
			String recipients = infosTab[4];
			//String recipients = Utils.getConfig("ORG_ST_DELAY_MAIL");
			String mail = Constants.EMAIL_TEMPLATE_2;
			mail = mail.replace("AUTHOR", "Service scolarité");
			mail = mail.replace("EMAIL_BODY", cont.toString());
			mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
			mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
			mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS") + "<br>" + Utils.getConfig("ORG_PHONE")
			+ "<br>" + Utils.getConfig("ORG_MOBILE"));
			SimpleMail.sendMail(transport, session, Utils.getConfig("ORG_NAME") + " : ABSENCE A L'ECOLE", mail,
					Utils.getConfig("ORG_EMAIL"), recipients, false);
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void getTeacherDelay() {
		Map<StringBuilder, List<Level>> teacherLevelByPeriod = new HashMap<>();
		
		List<CourseVO> listeCourseVO = this.timeSheetService.listeDayCourseNoteDone();
		System.out.println("Debut teacgerDelay ");
		List<String> matriculs = new ArrayList<>();
		double secondes = 0;
		String mailHost = Utils.getConfig("ORG_SMTP");
		String mailUser = Utils.getConfig("ORG_EMAIL");
		String mailPassword = Utils.getConfig("ORG_EMAIL_PASSWORD");
		
		if (!listeCourseVO.isEmpty()) {
			System.out.println("Enseignant non badgé " + listeCourseVO.size());
			for (CourseVO c : listeCourseVO) {
				if (!matriculs.contains(c.getMatricule())) {
					matriculs.add(c.getMatricule());
				}
			}
			System.out.println("SIZE ==== "+matriculs.size());
			if (!matriculs.isEmpty()) 
			{
				
				Date date = new Date();
				for (String s : matriculs) {
					System.out.println("Nombre matricule ==== "+s);
					teacherLevelByPeriod = this.timeSheetService.listeSubjectByMatriculeByPeriod(s);
					System.out.println("Dans matricule sb "+teacherLevelByPeriod.size());
					
					for (StringBuilder sb : teacherLevelByPeriod.keySet()) {
						System.out.println("Dedans ");
						
						StringBuilder sgb = sb;
						//System.out.println(sgb);
						String info = sgb.toString();
						String[] tab = info.split(":");
						String[] courseId = tab[8].split("\\|");
						//System.out.println("Premier cours " +courseId.length);
						
						
						java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now()
								.withHour(Integer.parseInt(tab[1])).withMinute(Integer.parseInt(tab[2]));
						
						java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now()
								.withHour(Integer.parseInt(tab[3])).withMinute(Integer.parseInt(tab[4]));
						
						java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault())
								.toLocalDateTime();
						//System.out.println("Nombre Enseignant non badgé " + matriculs.size());
//						for(String m: matriculs){
//							System.out.println(m);
//						}
						//System.out.println("Heure début " + lDTBegin);
						//System.out.println("Heure fin " + lDTEnd);
						System.out.println("DEbut "+lDTBegin+" Fin "+lDTEnd);
						System.out.println("Debut tests ");
						if (lDTBegin.isBefore(lDTENow) && lDTEnd.isAfter(lDTENow)) {
							// message de retard
							System.out.println("Debut tests lDTBegin.isBefore(lDTENow) && lDTEnd.isAfter(lDTENow");
							java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
							secondes = duration.getSeconds();
							//System.out.println("Non ");
							if (secondes >= 900) {
								//System.out.println("Oui ");
//								Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
//								Transport transport = null;
								//try {
//									transport = session.getTransport("smtp");
//									transport.connect();
								//	System.out.println("Transport " + transport.getURLName());
//									this.sendRetardMail(transport, session, tab[0], tab[6], tab[5],
//											teacherLevelByPeriod.get(sb), tab[7]);
									for(String id: courseId){
										Course course = (Course)this.baseService.getById(Course.class, Long.parseLong(id));
										if(course!=null && course.getTeacherDelayCheck()==null){
											System.out.println("looolollooooolo null ");
//											course.setTeacherDelayCheck((short)1);
											this.baseService.save(course);
										}
										
										else if(course!=null && course.getTeacherDelayCheck()==0){
											System.out.println("looolollooooolo ");
//											course.setTeacherDelayCheck((short)1);
											this.baseService.save(course);
										}
									}
									System.out.println("Mail retard enseignant envoyé ");
//								} catch (NoSuchProviderException e) {
//									// TODO Auto-generated catch block
//									e.printStackTrace();
//								} catch (MessagingException e) {
//									// TODO Auto-generated catch block
//									e.printStackTrace();
//								} finally {
//									try {
//										if (transport != null)
//											transport.close();
//									} catch (MessagingException e) {
//										// TODO Auto-generated catch block
//										// e.printStackTrace();
//									}
//								}
							}
						}
						
						else if (lDTBegin.isBefore(lDTENow) && lDTEnd.isBefore(lDTENow)) {
							System.out.println("Absence détectée");
							// message de retard
							java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
							secondes = duration.getSeconds();
							//System.out.println("Non ");
							// if (secondes >= 900) {
							//	System.out.println("Oui ");
//								Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
//								Transport transport = null;
//								try {
//									transport = session.getTransport("smtp");
//									transport.connect();
								//	System.out.println("Transport " + transport.getURLName());
//									this.sendAbsenceMail(transport, session, tab[0], tab[6], tab[5],
//											teacherLevelByPeriod.get(sb), tab[7]);
									for(String id: courseId){
										Course course = (Course)this.baseService.getById(Course.class, Long.parseLong(id));
										if(course!=null ){
											
											course.setTeacherDelayCheck((short)2);
											this.baseService.save(course);
										//	System.out.println("Transport " + transport.getURLName());
										}
									}
									System.out.println("Mail absence enseignant envoyé ");
//								} catch (NoSuchProviderException e) {
//									// TODO Auto-generated catch block
//									e.printStackTrace();
//								} catch (MessagingException e) {
//									// TODO Auto-generated catch block
//									e.printStackTrace();
//								} finally {
//									try {
//										if (transport != null)
//											transport.close();
//									} catch (MessagingException e) {
//										// TODO Auto-generated catch block
//										// e.printStackTrace();
//									}
//								}
							// }
							
						}
					}
					System.out.println("Hor for");
				}
			}
		}

	}
	
	
//	Operation a executer DE 7H 30 A 23H
	public void getStudentDelay() {
		Map<Long, List<CourseVO>> allStudentTodayCourse = this.timeSheetService.getStudentHaveCourseToDay();
		
		List<CourseVO> studentListeCourseVO = new ArrayList<>();
		List<String> matriculs = new ArrayList<>();
		double secondes = 0;
//		String mailHost = Utils.getConfig("ORG_SMTP");
//		String mailUser = Utils.getConfig("ORG_EMAIL");
//		String mailPassword = Utils.getConfig("ORG_EMAIL_PASSWORD");
		int bgHr = 0, bgMn = 0, endHr = 0,endMn = 0,cpt = 0;
		
		
		if (!allStudentTodayCourse.isEmpty()) {
			System.out.println("Il y a des étudiants qui sont en retard "+allStudentTodayCourse.keySet().size());
			// System.out.println("Enseignant non badgé " + listeCourseVO.size());
		
		
				Date date = new Date();
				for (Long stId: allStudentTodayCourse.keySet()) {
					studentListeCourseVO = allStudentTodayCourse.get(stId);
					System.out.println("Liste des cours pour l'etudiant ==== "+stId+" "+studentListeCourseVO.size(
							)+" "+studentListeCourseVO.isEmpty());
					
					if(!studentListeCourseVO.isEmpty()) {
						
						StringBuilder infos = new StringBuilder();
						Student st = (Student)this.baseService.getById(Student.class, stId);
						System.out.println("Nombre cours de létudiant "+st.getLastName()+" "+studentListeCourseVO.size()
						+"st.getCheckStudentDelay() "+st.getCheckStudentDelay());
						
						if(st!=null && st.getCheckStudentDelay()==null )
						{
							System.out.println("L'étudiant "+ st.getLastName()+" Est en retard");
//							User parent =null;
//							parent = st.getFather();
//							if(parent==null){
//								System.out.println("Parent null 1");
//								parent = st.getMother();
//							}
//								
//							if(parent==null){
//								parent = st.getTutor();
//								System.out.println("Parent null 2");
//							}if(parent==null){
//								parent = new User();
//								parent.setSex("F");
//								parent.setLastName("Service");
//								parent.setFirstName("Scolarité");
//								parent.setEmail(Utils.getConfig("ORG_ST_DELAY_MAIL"));
//								
//								System.out.println("Papa "+parent.getLastName());
//							}
//							System.out.println("Parent null ");
//							if(parent!=null){
//								System.out.println("Cool");
//								infos.append(parent.getSex()+"|");
//								infos.append(parent.getLastName()+" "+parent.getFirstName()+"|");
//								infos.append(st.getLastName()+" "+st.getFirstName()+"|");
//								infos.append(studentListeCourseVO.get(0).getBeginHourTimePeriod()+"H"+studentListeCourseVO.get(0).getBeginMinuteTimePeriod()+"|");
//								infos.append(parent.getEmail());
//							}
//							System.out.println("Fin ici");
//							System.out.println("Info parents: "+infos.toString().split("\\|")[0]+" "+infos.toString().split("\\|")[1]+" "
//									+infos.toString().split("\\|")[2]+" "+infos.toString().split("\\|")[3]+" "+infos.toString().split("\\|")[4]);		
//						
						
						 bgHr = studentListeCourseVO.get(0).getBeginHourTimePeriod();
						 bgMn = studentListeCourseVO.get(0).getBeginMinuteTimePeriod();
						 endHr = studentListeCourseVO.get(0).getEndHourTimePeriod();
						 endMn = studentListeCourseVO.get(0).getEndMinuteTimePeriod();
						
						java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now()
								.withHour(bgHr).withMinute(bgMn);
						
						java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now()
								.withHour(endHr).withMinute(endMn);
						
						// Obtention de l'heure actuelle
						LocalDateTime heureActuelle = LocalDateTime.now();

						// Création de l'objet LocalDateTime pour le début et la fin du cours
						LocalDateTime heureDebutCours = LocalDateTime.of(heureActuelle.getYear(), heureActuelle.getMonth(),
								                        heureActuelle.getDayOfMonth(), bgHr, bgMn);
						
						LocalDateTime heureFinCours = LocalDateTime.of(heureActuelle.getYear(), heureActuelle.getMonth(),
								                      heureActuelle.getDayOfMonth(), endHr, endMn);

						boolean estAbsent = heureActuelle.isBefore(heureFinCours) || heureActuelle.isAfter(heureDebutCours);

						if (estAbsent) {
						    System.out.println("L'étudiant est absent."+heureActuelle+" "+heureDebutCours);
						} else {
						    System.out.println("L'étudiant est présent."+heureActuelle+" "+heureDebutCours);
						    System.out.println("comment controler ");
						}
				
						java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault())
								.toLocalDateTime();
						
						System.out.println("-------------------------------------------------------- "+allStudentTodayCourse.keySet().size());
						
						
							System.out.println("Retard confirmé pour "+st.getLastName());
							// message de retard
							java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
							secondes = duration.getSeconds();
							// secondes>=1800
							
							if (estAbsent) 
							{
								System.out.println("Oui...................;; ");
								
//								Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
//								Transport transport = null;
//								try {
//									transport = session.getTransport("smtp");
//									transport.connect();
//								//	System.out.println("Transport " + transport.getURLName());
//									this.sendStudentretardMail(transport, session,  infos);
									st.setCheckStudentDelay((short)1);
 								    this.baseService.save(st);
//									System.out.println("Mail retard étudiant envoyé ");
//								} catch (NoSuchProviderException e) {
//									System.out.println(infos.toString().split("|")[4]);
//									e.printStackTrace();
//								} catch (MessagingException e) {
//									System.out.println(infos.toString().split("|")[4]);
//									e.printStackTrace();
//								} finally {
//									try {
//										if (transport != null)
//											transport.close();
//									} catch (MessagingException e) {
//										// TODO Auto-generated catch block
//										// e.printStackTrace();
//									}
//								}
								
								  System.out.println("L'étudiant est absent. DONC O LUI MET A TRUE POUR ");
							}
						
						
					}
						
						
					else if(st!=null && st.getCheckStudentDelay()==(short)0 )
					{
							System.out.println("L'étudiant "+ st.getLastName()+" Est en retard");
//							User parent =null;
//							parent = st.getFather();
//							if(parent==null){
//								System.out.println("Parent null 1");
//								parent = st.getMother();
//							}
//								
//							if(parent==null){
//								parent = st.getTutor();
//								System.out.println("Parent null 2");
//							}if(parent==null){
//								parent = new User();
//								parent.setSex("F");
//								parent.setLastName("Service");
//								parent.setFirstName("Scolarité");
//								parent.setEmail(Utils.getConfig("ORG_ST_DELAY_MAIL"));
//								
//								System.out.println("Papa "+parent.getLastName());
//							}
//							System.out.println("Parent null ");
//							if(parent!=null){
//								System.out.println("Cool");
//								infos.append(parent.getSex()+"|");
//								infos.append(parent.getLastName()+" "+parent.getFirstName()+"|");
//								infos.append(st.getLastName()+" "+st.getFirstName()+"|");
//								infos.append(studentListeCourseVO.get(0).getBeginHourTimePeriod()+"H"+studentListeCourseVO.get(0).getBeginMinuteTimePeriod()+"|");
//								infos.append(parent.getEmail());
//							}
//							System.out.println("Fin ici");
//							System.out.println("Info parents: "+infos.toString().split("\\|")[0]+" "+infos.toString().split("\\|")[1]+" "
//									+infos.toString().split("\\|")[2]+" "+infos.toString().split("\\|")[3]+" "+infos.toString().split("\\|")[4]);		
//						
						
						 bgHr = studentListeCourseVO.get(0).getBeginHourTimePeriod();
						 bgMn = studentListeCourseVO.get(0).getBeginMinuteTimePeriod();
						 endHr = studentListeCourseVO.get(0).getEndHourTimePeriod();
						 endMn = studentListeCourseVO.get(0).getEndMinuteTimePeriod();
						
						java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now()
								.withHour(bgHr).withMinute(bgMn);
						
						java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now()
								.withHour(endHr).withMinute(endMn);
						
						// Obtention de l'heure actuelle
						LocalDateTime heureActuelle = LocalDateTime.now();

						// Création de l'objet LocalDateTime pour le début et la fin du cours
						LocalDateTime heureDebutCours = LocalDateTime.of(heureActuelle.getYear(), heureActuelle.getMonth(),
								                        heureActuelle.getDayOfMonth(), bgHr, bgMn);
						
						LocalDateTime heureFinCours = LocalDateTime.of(heureActuelle.getYear(), heureActuelle.getMonth(),
								                      heureActuelle.getDayOfMonth(), endHr, endMn);

						//Cette function doit s'executer uniquement a partire de 7h30
						boolean estAbsent = heureActuelle.isBefore(heureFinCours) || heureActuelle.isAfter(heureDebutCours);

						
						if (estAbsent) {
						    System.out.println("L'étudiant est absent."+heureActuelle+" "+heureDebutCours);
						} else {
						    System.out.println("L'étudiant est présent."+heureActuelle+" "+heureDebutCours);
						}
				
						
						java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault())
								.toLocalDateTime();
						
						System.out.println("-------------------------------------------------------- ");
						
						
							System.out.println("Retard confirmé pour "+st.getLastName());
							// message de retard
							java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
							secondes = duration.getSeconds();
							// secondes>=1800
							
							if (estAbsent) 
							{
								System.out.println("Oui...................;; ");
								
//								Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
//								Transport transport = null;
//								try {
//									transport = session.getTransport("smtp");
//									transport.connect();
//								//	System.out.println("Transport " + transport.getURLName());
//									this.sendStudentretardMail(transport, session,  infos);
									st.setCheckStudentDelay((short)1);
 								    this.baseService.save(st);
//									System.out.println("Mail retard étudiant envoyé ");
//								} catch (NoSuchProviderException e) {
//									System.out.println(infos.toString().split("|")[4]);
//									e.printStackTrace();
//								} catch (MessagingException e) {
//									System.out.println(infos.toString().split("|")[4]);
//									e.printStackTrace();
//								} finally {
//									try {
//										if (transport != null)
//											transport.close();
//									} catch (MessagingException e) {
//										// TODO Auto-generated catch block
//										// e.printStackTrace();
//									}
//								}
								
								  System.out.println("L'étudiant est absent.");
							}
						
						
					}
						
						
					else if(st!=null && st.getCheckStudentDelay()==(short)1)
					{
							System.out.println("--------------------------CONDI TION 2------------------------------ ");
//							User parent =null;
//							parent = st.getFather();
//							if(parent==null)
//								parent = st.getMother();
//							if(parent==null)
//								parent = st.getTutor();
//							if(parent==null){
//								parent = new User();
//								parent.setSex("F");
//								parent.setLastName("Service");
//								parent.setFirstName("Scolarité");
//								parent.setEmail(Utils.getConfig("ORG_ST_DELAY_MAIL"));
//								
//								System.out.println("Papa "+parent.getLastName());
//							}
							
//							if(parent!=null){
//								
//								infos.append(parent.getSex()+"|");
//								infos.append(parent.getLastName()+" "+parent.getFirstName()+"|");
//								infos.append(st.getLastName()+" "+st.getFirstName()+"|");
//								infos.append(studentListeCourseVO.get(studentListeCourseVO.size()-1).getEndHourTimePeriod()
//										+"H"+studentListeCourseVO.get(studentListeCourseVO.size()-1).getEndMinuteTimePeriod()+"|");
//								infos.append(parent.getEmail());
//							}
								
						 bgHr = studentListeCourseVO.get(studentListeCourseVO.size()-1).getBeginHourTimePeriod();
						 bgMn = studentListeCourseVO.get(studentListeCourseVO.size()-1).getBeginMinuteTimePeriod();
						 endHr = studentListeCourseVO.get(studentListeCourseVO.size()-1).getEndHourTimePeriod();
						 endMn = studentListeCourseVO.get(studentListeCourseVO.size()-1).getEndMinuteTimePeriod();
						 System.out.println("bgHr: "+bgHr+" bgMn: "+bgMn);
							System.out.println("endHr: "+endHr+" endMn: "+endMn);
						java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now()
								.withHour(bgHr).withMinute(bgMn);
						
						java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now()
								.withHour(endHr).withMinute(endMn);
						
						java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault())
								.toLocalDateTime();

						if ( lDTBegin.isBefore(lDTENow) && lDTEnd.isBefore(lDTENow) ) {
							// message de retard 
							java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
							secondes = duration.getSeconds();
							
							System.out.println("etudiant est Abscentir");
						
//								//System.out.println("Oui ");
//								Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
//								Transport transport = null;
//								try {
//									transport = session.getTransport("smtp");
//									transport.connect();
//								//	System.out.println("Transport " + transport.getURLName());
//									this.sendStudentAbsencerdMail(transport, session,  infos);
//									st.setCheckStudentDelay((short)2);
//									this.baseService.save(st);
//									System.out.println("Mail absence étudiant envoyé a "+parent.getEmail());
//								} catch (NoSuchProviderException e) {
//									
//									e.printStackTrace();
//									System.out.println(infos.toString().split("|")[4]);
//								} catch (MessagingException e) {
//									System.out.println(infos.toString().split("|")[4]);
//									e.printStackTrace();
//								} finally {
//									try {
//										if (transport != null)
//											transport.close();
//									} catch (MessagingException e) {
//										// TODO Auto-generated catch block
//										// e.printStackTrace();
//									}
//								}
							
						}
						
					}
						
					}
					System.out.println("Fin parcours pour l'etudiant "+stId);
				}
			
		}

	}
	
	

}
