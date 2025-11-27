package com.esoft.listener;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseBody;

import com.esoft.dao.BaseDao;
import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
import com.esoft.model.Cico;
import com.esoft.model.Student;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.util.SendSms;
import com.esoft.util.Utils;
import com.esoft.vo.CourseVO;

import org.springframework.scheduling.annotation.Scheduled;

@Component
public class AttendanceWatcher {
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	BaseDao baseDao;
	
	@Autowired
	UserService userService;
	
	//@Scheduled(cron = "0 0 3 * * *", zone = "Africa/Lome")
	public void playTeacherDelay() {
		System.out.println(">> RELANCE: Start enseignant RetardWatcher Job @" + new Date());
//		timeSheetService.getStudentHaveCourseToDay();
		this.getTimetableActifCourse();
		System.out.println("--- debut de triatement des infornatiuoinn sus---------------");
//		this.timeSheetService.listeDayCourseNoteDone();
		System.out.println(">> RELANCE: End enseignant RetardWatcher Job @" + new Date());

	}
	
	
	 //@Scheduled(cron = "0/50 * * * * ?", zone = "Africa/Lome") //---> Exécution à chaque 50 sécondes (c'est pour le test)
	// @Scheduled(cron = "0 0 18 * * *",  zone = "Africa/Lome")
	 public void sendCoursDuJourSmsAutomatically() {
	        try {
	        
	            LocalDateTime maintenant = LocalDateTime.now();
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	            System.out.println("Tâche exécutée à : " + maintenant.format(formatter));
	            try {
	    			
	    			//this.sendCoursDuJourSMS();

	    		}catch(Exception e){
	    			System.out.println( "Erreur "+e.getMessage());
	    		}
	        } catch (Exception e) {
	            System.err.println("Erreur lors de l'exécution de la tâche : " + e.getMessage());
	        }
	    }
	 
	 
	 //@Scheduled(cron = "0 0 22 * * *", zone = "Africa/Lome")
	 public void sendCoursDuSoirSmsAutomatically() {
	        try {
	        
	            LocalDateTime maintenant = LocalDateTime.now();
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	            System.out.println("Tâche exécutée à : " + maintenant.format(formatter));
	            try {
	    			
	    			//this.sendCoursDuSoirSMS();

	    		}catch(Exception e){
	    			System.out.println( "Erreur "+e.getMessage());
	    		}
	        } catch (Exception e) {
	            System.err.println("Erreur lors de l'exécution de la tâche : " + e.getMessage());
	        }
	    }
	
	
	 public List<Attendance> getTimetableActifCourse() {		
		//LOGGER.info("getTimetableActifCourse");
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

	
	

	List <BigInteger> listIdAtds =  new ArrayList<BigInteger>();

	String infoStudentAttendance = "";
	
	String message = "";

	public void sendCoursDuJourSMS() {
		
		try {
			
			listIdAtds =  this.baseService.getAllTodayAbsentStudendIds();
			
			for ( BigInteger studentId : listIdAtds) {
				
				Student st = (Student) userService.getById(Student.class, studentId.longValue());
				
				if(!userService.oweMoney(st)) {
					
					this.infoStudentAttendance ="";
					
					List<AttendanceDetails> studentAds = this.baseService.getAllTodayAbsentAttendanceDetailsByStudentId(studentId);
					
					for(AttendanceDetails stAtd : studentAds) {
						
						Attendance atd = (Attendance) this.baseService.getById(Attendance.class, stAtd.getAttendanceId());
						
						stAtd.setAttendance(atd);
						stAtd.getAttendance().setDescBeginHour(stAtd.getAttendance().getBeginHour()+"H "+stAtd.getAttendance().getBeginMinute());
						stAtd.getAttendance().setDescEndHour(stAtd.getAttendance().getEndHour()+"H "+stAtd.getAttendance().getEndMinute());
						
						 this.infoStudentAttendance += "\n - " + stAtd.getAttendance().getSubjectCode() + " : qui s'est déroulé de " +
								 					stAtd.getAttendance().getDescBeginHour() + " à " + stAtd.getAttendance().getDescEndHour();
					}
					
					this.message = "Cher parent, \n" +
							"Au cours de cette journée, votre enfant : "+ studentAds.get(0).getLastName() + " " + studentAds.get(0).getFirstName() +
							" s'est absenté au(x) cours suivant(s) : "+
							this.infoStudentAttendance;
					
					StringBuffer content = new StringBuffer();
					
					content.append(
							
							 Utils.getConfig("ORG_NAME") + "\n"
							
							+ this.message  + "\n"

							+ Utils.getConfig("ORG_MOBILE"));
					
				

					String userName = Utils.getConfig("CLICK_SEND_USER");
					String pass = Utils.getConfig("CLICK_SEND_PASS");
					String senderPhone = Utils.getConfig("CLICK_SEND_FROM_PHONE");
					String sms = content.toString();
					
					System.out.println(sms);
					
					if(studentAds.get(0).getFatherId()!= null) {
						
						User father = (User) userService.getById(User.class, studentAds.get(0).getFatherId().longValue());
						
						//SendSms.sendClickSendSMS(sms, this.getPhone(father.getPhone()), userName, pass,
						//		senderPhone);
					}
					
					if(studentAds.get(0).getMotherId()!= null) {
						
						User mother = (User) userService.getById(User.class, studentAds.get(0).getMotherId().longValue());
						
						//SendSms.sendClickSendSMS(sms, this.getPhone(mother.getPhone()), userName, pass,
						//senderPhone);
					}
					
					if(studentAds.get(0).getFatherId() == null && studentAds.get(0).getMotherId() == null && 
							studentAds.get(0).getTutorId() != null) {
						
						User tutor = (User) userService.getById(User.class, studentAds.get(0).getTutorId().longValue());
						
						//SendSms.sendClickSendSMS(sms, this.getPhone(tutor.getPhone()), userName, pass,
						//	senderPhone);
						
					}
					
					
					System.out.println("\n\n j'ai fini d'envoyer .....");
										
				}else {
					System.out.println("\n"+st.getFirstName()+" doit de l'argent à Ipnet"+ "\n");
				}
				
				
			}
		
			
		} catch (Exception e) {
			e.printStackTrace();
		} 	
	}
	
	
	
	public void sendCoursDuSoirSMS() {
		
		try {
			
			listIdAtds =  this.baseService.getAllTodayCoursDuSoirAbsentStudendIds();
			
			for ( BigInteger studentId : listIdAtds) {
				
				Student st = (Student) userService.getById(Student.class, studentId.longValue());
				
				if(!userService.oweMoney(st)) {
					
					this.infoStudentAttendance ="";
					
					List<AttendanceDetails> studentAds = this.baseService.getAllTodayAbsentAttendanceDetailsByStudentId(studentId);
					
					for(AttendanceDetails stAtd : studentAds) {
						
						Attendance atd = (Attendance) this.baseService.getById(Attendance.class, stAtd.getAttendanceId());
						
						stAtd.setAttendance(atd);
						stAtd.getAttendance().setDescBeginHour(stAtd.getAttendance().getBeginHour()+"H "+stAtd.getAttendance().getBeginMinute());
						stAtd.getAttendance().setDescEndHour(stAtd.getAttendance().getEndHour()+"H "+stAtd.getAttendance().getEndMinute());
						
						 this.infoStudentAttendance += "\n - " + stAtd.getAttendance().getSubjectCode() + " : qui s'est déroulé de " +
								 					stAtd.getAttendance().getDescBeginHour() + " à " + stAtd.getAttendance().getDescEndHour();
					}
					
					this.message = "Cher parent, \n" +
							"Au cours de cette journée, votre enfant : "+ studentAds.get(0).getLastName() + " " + studentAds.get(0).getFirstName() +
							" s'est absenté au(x) cours suivant(s) : "+
							this.infoStudentAttendance;
					
					StringBuffer content = new StringBuffer();
					
					content.append(
							
							 Utils.getConfig("ORG_NAME") + "\n"
							
							+ this.message  + "\n"

							+ Utils.getConfig("ORG_MOBILE"));
					
				

					String userName = Utils.getConfig("CLICK_SEND_USER");
					String pass = Utils.getConfig("CLICK_SEND_PASS");
					String senderPhone = Utils.getConfig("CLICK_SEND_FROM_PHONE");
					String sms = content.toString();
					
					System.out.println(sms);
					
					if(studentAds.get(0).getFatherId()!= null) {
						
						User father = (User) userService.getById(User.class, studentAds.get(0).getFatherId().longValue());
						
						//SendSms.sendClickSendSMS(sms, this.getPhone(father.getPhone()), userName, pass,
						//	senderPhone);
					}
					
					if(studentAds.get(0).getMotherId()!= null) {
						
						User mother = (User) userService.getById(User.class, studentAds.get(0).getMotherId().longValue());
						
						//SendSms.sendClickSendSMS(sms, this.getPhone(mother.getPhone()), userName, pass,
						//senderPhone);
					}
					
					if(studentAds.get(0).getFatherId() == null && studentAds.get(0).getMotherId() == null && 
							studentAds.get(0).getTutorId() != null) {
						
						User tutor = (User) userService.getById(User.class, studentAds.get(0).getTutorId().longValue());
						
						//SendSms.sendClickSendSMS(sms, this.getPhone(tutor.getPhone()), userName, pass,
						//	senderPhone);
						
					}
					
					
					System.out.println("\n\n j'ai fini d'envoyer .....");
										
				}else {
					System.out.println("\n"+st.getFirstName()+" doit de l'argent à Ipnet"+ "\n");
				}
				
				
			}
		
			
		} catch (Exception e) {
			e.printStackTrace();
		} 	
	}
	
	public String getPhone(String str) {
		if (str != null && str.trim().length() > 0) {
			return str.startsWith("+") ? str.replaceAll(" ", "") : ("+228" + str.replaceAll(" ", ""));
		}
		return null;
	}


}
