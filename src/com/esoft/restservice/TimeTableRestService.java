package com.esoft.restservice;

import java.util.ArrayList;
import java.util.List;
 
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.CourseTopic;
import com.esoft.model.Syllabus;
import com.esoft.model.TimeTable;
import com.esoft.service.BaseService;
import com.esoft.service.SyllabusService;
import com.esoft.service.TimeTableService;
import com.esoft.vo.CourseVO;
import com.esoft.vo.ScheduleEventVO;
import com.esoft.vo.SyllabusVO;
import com.esoft.vo.TimeTableVO;

@RestController
@RequestMapping("/service/timeTable")

public class TimeTableRestService {

	private static final Logger LOGGER = Logger.getLogger(TimeTableRestService.class); 
	
	@Autowired
	TimeTableService timeTableService;


	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TimeTable createTimeTable(@RequestBody TimeTable timeTable) {

		LOGGER.info("Saving TimeTable:" + timeTable); 
		try {
			timeTableService.save(timeTable);
			LOGGER.info("TimeTable saved:" + timeTable);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return timeTable;
		}
	}
	
	//Active or desactive timetable of the teacher
	@RequestMapping(value = "/activeOrDesactive", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TimeTable activeOrDesactiveTimeTable(@RequestBody TimeTable timeTable) {

		LOGGER.info("activeOrDesactive TimeTable:" + timeTable); 
		try {
			//timeTable.setIsActive(!timeTable.getIsActive().booleanValue());
			timeTableService.save(timeTable);
			LOGGER.info("TimeTable activeOrDesactive:" + timeTable);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return timeTable;
		}
	}
	
	@RequestMapping(value = "/getTimeTable", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TimeTable getTimeTable(@RequestBody Long timeTableId) {

		LOGGER.info("Get TimeTable:" + timeTableId); 
		TimeTable timeTable = null;
		try {
			timeTable = (TimeTable)timeTableService.getById(TimeTable.class, timeTableId);
			LOGGER.info("TimeTable saved:" + timeTable);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return timeTable;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody TimeTable timeTable) {
		LOGGER.info("Deleting TimeTable:" + timeTable);
		String ret = "Success";
		try {
			timeTableService.delete(timeTable);
			LOGGER.info("TimeTable deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TimeTable> getAll() {
		LOGGER.info("TimeTable list Requested");
		List<TimeTable> retList =(List) timeTableService.loadAll(TimeTable.class);
		return retList;
	}
 
	@RequestMapping(value = "/list/{courseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TimeTableVO> getTimeTables(
			@PathVariable("courseId") String courseId) {
		
		LOGGER.info("TimeTable list Requested");
		List<TimeTableVO> retList = (List) timeTableService.getTimeTables(new Long(courseId));
		return retList == null ? new ArrayList<TimeTableVO>() : retList;
	}
	
	@RequestMapping(value = "/scheduleEvents/{courseId}/{termId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ScheduleEventVO> getCourseEvents(
			@PathVariable("courseId") String courseId,
			@PathVariable("termId") String termId) {		
		LOGGER.info("Course Event list Requested");
		List<ScheduleEventVO> retList = (List) timeTableService.getScheduleEventsByTerm(new Long(courseId), new Long(termId));
		return retList == null ? new ArrayList<ScheduleEventVO>() : retList;
	}
	
	@RequestMapping(value = "/scheduleEvents/class/{classId}/{termId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ScheduleEventVO> getClassEvents(
			@PathVariable("classId") String classId,@PathVariable("termId") String termId) {		
		LOGGER.info("Course Event list Requested");
		List<ScheduleEventVO> retList = (List) timeTableService.getScheduleEventsByClassTerm(new Long(classId), new Long(termId));
		return retList == null ? new ArrayList<ScheduleEventVO>() : retList;
	}
	
	@RequestMapping(value = "/scheduleEvents/class/{classId}/{schoolYearId}/{termId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ScheduleEventVO> getClassEvents(
			@PathVariable("classId") String classId, @PathVariable("schoolYearId") String schoolYearId
			,@PathVariable("termId") String termId) {		
		LOGGER.info("Course Event list Requested");
		List<ScheduleEventVO> retList = (List) timeTableService.getScheduleEventsByClassTerm(new Long(classId), new Long(schoolYearId), new Long(termId));
		return retList == null ? new ArrayList<ScheduleEventVO>() : retList;
	}
	
	@RequestMapping(value = "/fullScheduleEvents/class/{classId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ScheduleEventVO> getFullClassEvents(
			@PathVariable("classId") String classId) {
		
		LOGGER.info("Course Event list Requested");
		List<ScheduleEventVO> retList = (List) timeTableService.getFullScheduleEventsByClass(new Long(classId));
		return retList == null ? new ArrayList<ScheduleEventVO>() : retList;
	}
	
	@RequestMapping(value = "/fullScheduleEvents/student/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ScheduleEventVO> getFullStudentEvents(
			@PathVariable("userId") String userId) {
		
		LOGGER.info("Course Event list Requested");
		List<ScheduleEventVO> retList = (List) timeTableService.getFullScheduleEventsByStudent(new Long(userId));
		return retList == null ? new ArrayList<ScheduleEventVO>() : retList;
	}
	

	@RequestMapping(value = "/fullScheduleEvents/teacher/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ScheduleEventVO> getFullTeacherEvents(
			@PathVariable("userId") String userId) {		
		LOGGER.info("Course Event list Requested");
		List<ScheduleEventVO> retList = (List) timeTableService.getFullScheduleEventsByTeacher(new Long(userId));
		return retList == null ? new ArrayList<ScheduleEventVO>() : retList;
	}
	

	
}