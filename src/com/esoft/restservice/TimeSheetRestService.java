package com.esoft.restservice;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.dao.BaseDao;
import com.esoft.dao.TimeSheetDao;
import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
import com.esoft.model.Cico;
import com.esoft.model.Course;
import com.esoft.model.Parameter;
import com.esoft.model.Student;
import com.esoft.model.TimeSheetEntry;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.model.TimeSheetStatus;
import com.esoft.model.User;
import com.esoft.model.grh.PaySlip;
import com.esoft.service.BaseService;
import com.esoft.service.TimeSheetService;
import com.esoft.service.UserService;
import com.esoft.vo.AnyVO;
import com.esoft.vo.CourseVO;
import com.esoft.vo.RunReportVO;
import com.esoft.vo.TimeSheetEntryDto;
import com.esoft.vo.TimeSheetEntryGroupDto;

@RestController
@RequestMapping("/service/timeSheetEntry")
public class TimeSheetRestService {

private static final Logger LOGGER = Logger.getLogger(TimeSheetRestService.class);
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	TimeSheetDao timeSheetDao;
	
	@Autowired
	TimeSheetService timeSheetService;
	
	@Autowired
	ServletContext context;
	

	@Autowired
	UserService userService;
	
	@Autowired
	BaseDao baseDao;
	
	@RequestMapping(value = "/list/byteacher/{teacherId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TimeSheetEntryGroupDto> getTimeSheetEntries(@PathVariable("teacherId") Long teacherId) {
		System.out.println(".......................");
		List<TimeSheetEntryGroupDto> retList = (List) timeSheetService.getTimeSheetEntryGroupDtos(teacherId);		
		return retList;
	}
	
	
	@RequestMapping(value = "/getTimeSheetEntryDetailsDto", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<TimeSheetEntryDto> getTimeSheetEntryDetailsDto(@RequestBody TimeSheetEntryGroupDto timeSheetEntryGroup) {
		System.out.println(".......................1");
		//TimeSheetEntry timeSheetEntry = (TimeSheetEntry) baseService.getById(TimeSheetEntry.class, timeSheetEntryGroup.getId());
		List<TimeSheetEntryDto> retList = (List) timeSheetService.getTimeSheetEntryDtos(timeSheetEntryGroup.getId(), 
				timeSheetEntryGroup.getTeacherId(),	timeSheetEntryGroup.getTimeSheetPeriod());
		
		return retList;
	}
	
	
	@RequestMapping(value = "/list/bycourse/{courseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TimeSheetEntryGroupDto> getCourseTimeSheetEntries(@PathVariable("courseId") Long courseId) {
		System.out.println(".......................2");
		List<TimeSheetEntryGroupDto> retList = (List) timeSheetService.getCourseTimeSheetEntryGroupDtos(courseId);

		this.timeSheetService.updateAllTimeSheetDetailAutomatic(courseId);
		this.timeSheetService.checkIfTeacherHasDoneCourse("ALAK131200");
//		System.out.println(this.timeSheetService.getSecondsDelayOfTeacherWhitchMustDoingNowByTeacherMatricule(
//				this.timeSheetDao.getListCourseVOTeachersMustDoingNow()
//				, "ALAK131200"));
		return retList;
	}
	
	@RequestMapping(value = "/teacherDelayTime/{teacherMatricule}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Boolean checkIfTeacherHasDoneCourse(@PathVariable("teacherMatricule") String teacherMatricule) {
		System.out.println(".......................2");
		// List<TimeSheetEntryGroupDto> retList = (List) timeSheetService.getCourseTimeSheetEntryGroupDtos(courseId);

		// this.timeSheetService.updateAllTimeSheetDetailAutomatic(teacherId);
		// return this.timeSheetService.checkIfTeacherHasDoneCourse(teacherId);
//		System.out.println(this.timeSheetService.getSecondsDelayOfTeacherWhitchMustDoingNowByTeacherMatricule(
//				this.timeSheetService.listeDayCourseNoteDone()
//				, teacherId, (short)1));
		this.timeSheetService.listeSubjectByMatriculeByPeriod(teacherMatricule);
		return null;
	}
	
	@RequestMapping(value = "/getTodayTimeTableCourse", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  List<CourseVO> getTodayTimeTableCourse() {
		System.out.println(".......................2");
		// List<TimeSheetEntryGroupDto> retList = (List) timeSheetService.getCourseTimeSheetEntryGroupDtos(courseId);
//		List<User> users = this.baseService.loadAllUsers();
//		for(int i= 0; i<users.size();i++){
//			User user = users.get(i);
//			user.setEmail(i+users.get(i).getEmail());
//			this.baseService.save(user);
//		}
	//	List<AnyVO> list = this.baseService.getAllStudentHaveCourseToday("");
		
//		User user = (User)this.baseService.getById(User.class, 24l);
//		List<Cico> cicos = this.userService.getTodayUserCICO(user, new Date());
//		Collections.reverse(cicos);
//		
//			 System.out.println("Cico "+cicos.get(0).getStatus()+" "+cicos.get(0).getDuration());
//	
//	
//		 System.out.println("Return ");
//		System.out.println(new Date());
//		for(AnyVO c: list){
//			System.out.println(c.getString1()+" "+c.getString2());
//		}
		return null;
//		System.out.println(this.timeSheetService.getSecondsDelayOfTeacherWhitchMustDoingNowByTeacherMatricule(
//				this.timeSheetDao.getListCourseVOTeachersMustDoingNow()
//				, "ALAK131200"));
		
	}
	
	@RequestMapping(value = "/getTimeSheetEntryDetailsDtoByCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<TimeSheetEntryDto> getTimeSheetEntryDetailsDtoByCourse(@RequestBody TimeSheetEntryGroupDto timeSheetEntryGroup) {
		System.out.println(".......................3");
		List<TimeSheetEntryDto> retList = (List) timeSheetService.getCourseTimeSheetEntryDtos(timeSheetEntryGroup.getId(), 
				timeSheetEntryGroup.getCourseId(),	timeSheetEntryGroup.getTimeSheetPeriod());
		
		return retList;
	}
	//Fin Ajout KPIZIA
	
	
	@RequestMapping(value = "/details/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public TimeSheetEntryGroupDto save(@RequestBody TimeSheetEntryGroupDto timeSheetEntryGroup) {
		System.out.println(".......................4");
		System.out.println("Affiche : "+timeSheetEntryGroup.toString());
		return timeSheetService.saveTimeSheetEntryWithDetails(timeSheetEntryGroup);
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public TimeSheetEntryGroupDto delete(@RequestBody TimeSheetEntryGroupDto timeSheetEntryGroup) {
		System.out.println(".......................5");
		timeSheetService.deleteTimeSheetEntry(timeSheetEntryGroup.getId());
		
		TimeSheetEntryGroupDto timeSheetEntryGrp = this.timeSheetService.getTimeSheetEntryGroupDtos(
				timeSheetEntryGroup.getTeacherId(), timeSheetEntryGroup.getId()).get(0);
		return timeSheetEntryGrp;
	}
	
	@RequestMapping(value = "/approve", method = RequestMethod.POST, headers = "Accept=application/json")
	public TimeSheetEntryGroupDto approve(@RequestBody TimeSheetEntryGroupDto timeSheetEntryGroup) {
		TimeSheetEntry timeSheetEntry = (TimeSheetEntry) timeSheetService.getById(TimeSheetEntry.class, timeSheetEntryGroup.getId());
		System.out.println("TimeSheetEntry : "+timeSheetEntry);
		timeSheetEntry.setApprover(timeSheetEntryGroup.getApprover());
		timeSheetEntry.setApproverDCMC(timeSheetEntryGroup.getApproverDCMC());
		timeSheetEntry.setApproverSG(timeSheetEntryGroup.getApproverSG());
		timeSheetEntry.setTimeSheetStatus(timeSheetEntryGroup.getTimeSheetStatus());
		timeSheetEntry.setTimeSheetStatusDCMC(timeSheetEntryGroup.getTimeSheetStatusDCMC());
		timeSheetEntry.setTimeSheetStatusSG(timeSheetEntryGroup.getTimeSheetStatusSG());
		timeSheetService.save(timeSheetEntry);
		
//		TimeSheetEntryGroupDto timeSheetEntryGrp = this.timeSheetService.getTimeSheetEntryGroupDtos(
//				timeSheetEntryGroup.getTeacherId(), timeSheetEntryGroup.getId()).get(0);
		
		TimeSheetEntryGroupDto timeSheetEntryGrp= this.timeSheetService.getCourseTimeSheetEntryGroupDtos(timeSheetEntryGroup.getCourseId(), timeSheetEntryGroup.getId()).get(0);
		System.out.println("TimeSheetEntry Approved : "+timeSheetEntryGrp);
		return timeSheetEntryGrp;
	}
	
	@RequestMapping(value = "/reject", method = RequestMethod.POST, headers = "Accept=application/json")
	public TimeSheetEntryGroupDto reject(@RequestBody TimeSheetEntryGroupDto timeSheetEntryGroup) {
		TimeSheetEntry timeSheetEntry = (TimeSheetEntry) timeSheetService.getById(TimeSheetEntry.class, timeSheetEntryGroup.getId());
		timeSheetEntry.setApprover(timeSheetEntryGroup.getApprover());
		timeSheetEntry.setApproverDCMC(timeSheetEntryGroup.getApproverDCMC());
		timeSheetEntry.setApproverSG(timeSheetEntryGroup.getApproverSG());
		timeSheetEntry.setTimeSheetStatus(timeSheetEntryGroup.getTimeSheetStatus());
		timeSheetEntry.setTimeSheetStatusDCMC(timeSheetEntryGroup.getTimeSheetStatusDCMC());
		timeSheetEntry.setTimeSheetStatusSG(timeSheetEntryGroup.getTimeSheetStatusSG());
		timeSheetService.save(timeSheetEntry);
		
//		TimeSheetEntryGroupDto timeSheetEntryGrp = this.timeSheetService.getTimeSheetEntryGroupDtos(
//				timeSheetEntryGroup.getTeacherId(), timeSheetEntryGroup.getId()).get(0);
		
		TimeSheetEntryGroupDto timeSheetEntryGrp= this.timeSheetService.getCourseTimeSheetEntryGroupDtos(timeSheetEntryGroup.getCourseId(), timeSheetEntryGroup.getId()).get(0);
		System.out.println("TimeSheetEntry Approved : "+timeSheetEntryGrp);
		return timeSheetEntryGrp;
	}
	
	
	
		@RequestMapping(value = "/listDetails/by/{year}/{month}/{teacherId}", method = RequestMethod.GET, headers = "Accept=application/json")
		public @ResponseBody Map<TimeSheetPeriod, List<TimeSheetEntryDto>> 
			getListPeriodEntriesDetailsByYearMonthIdTeacher(
					@PathVariable("year") int year, 
					@PathVariable("month") int month, 
					@PathVariable("teacherId") int teacherId) {
			Map<TimeSheetPeriod, List<TimeSheetEntryDto>> mapDatas = timeSheetService.getTimeSheetPeridWithEntryAndDetails(
					timeSheetService.getTimeSheetPeridWithEntryByTSPAndIdTeacher(
							timeSheetService.getTimeSheetPeridByYearAndMonth(year, month),
							teacherId
					)
			);
			
			return mapDatas;
		}
		
	
	
		 @RequestMapping(value = "/saveTimeSheetEntryDetailsByCourseAndTimeSheetEntryDetail", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody TimeSheetEntryDetail 
			saveTimeSheetEntryDetailsByCourseAndTimeSheetEntryDetail(@RequestBody TimeSheetEntryDetail detail) {
			 List<CourseVO> listeCoursesToDo = this.timeSheetService.getAllCoursesOfTeacherByCourseAndTimeSheetEntryDetail(detail.getTimeSheetEntry().getCourse(), detail);
			
			detail = this.timeSheetService.saveAllTimeSheetDetailByCourse(
					detail.getTimeSheetEntry().getTeacher().getUser().getId(), 
					detail.getTimeSheetEntry().getTeacher().getMatricule(), 
					listeCoursesToDo
			);
			
			return detail;
		}
		 
		
		 @RequestMapping(value = "/editTimeSheetEntryDetailsByTimeSheetEntryDetail", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody List<TimeSheetEntryDetail> 
		 	editTimeSheetEntryDetailsByTimeSheetEntryDetail(@RequestBody TimeSheetEntryDetail detail) {
			 
			return this.timeSheetService.editAllTimeSheetDetail(
						this.timeSheetService.getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(detail)
					);
		}
		
		
		 @RequestMapping(value = "/deleteTimeSheetEntryDetailsByTimeSheetEntryDetail", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody String 
		 deleteTimeSheetEntryDetailsByTimeSheetEntryDetail(@RequestBody TimeSheetEntryDetail detail) {
			 
			return this.timeSheetService.deleteAllTimeSheetDetail(
						this.timeSheetService.getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(detail)
					);
		}
		 
		
		 @RequestMapping(value = "/getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail", method = RequestMethod.POST, headers = "Accept=application/json")
		public @ResponseBody List<TimeSheetEntryDetail> 
		getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(@RequestBody TimeSheetEntryDetail detail) {

			return this.timeSheetService.getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(detail);
		}
		 
		 @RequestMapping(value = "/timetableActif", method = RequestMethod.GET, headers = "Accept=application/json")
			public @ResponseBody List<Attendance> getTimetableActifCourse() {		
				LOGGER.info("getTimetableActifCourse");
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
	
}