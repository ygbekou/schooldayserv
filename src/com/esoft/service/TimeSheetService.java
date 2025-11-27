package com.esoft.service;

import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;

import com.esoft.model.Course;
import com.esoft.model.Level;
import com.esoft.model.Student;
import com.esoft.model.Subject;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.vo.CourseVO;
import com.esoft.vo.TimeSheetEntryDto;
import com.esoft.vo.TimeSheetEntryGroupDto;

public interface TimeSheetService extends BaseService{

	public List<TimeSheetEntryGroupDto> getTimeSheetEntryGroupDtos(Long teacherId);
	public List<TimeSheetEntryGroupDto> getCourseTimeSheetEntryGroupDtos(Long courseId);
	public List<TimeSheetEntryGroupDto> getCourseTimeSheetEntryGroupDtos(Long courseId, Long timeSheetEntryId);
	public List<TimeSheetEntryDto> getCourseTimeSheetEntryDtos(Long timeSheetEntryId, Long courseId,
			TimeSheetPeriod timeSheetPeriod);
	public List<TimeSheetEntryDto> getTimeSheetEntryDtos(Long timeSheetEntryId, Long teacherId, TimeSheetPeriod timeSheetPeriod); 
	
	@Transactional(readOnly = false)
	public TimeSheetEntryGroupDto saveTimeSheetEntryWithDetails(TimeSheetEntryGroupDto timeSheetEntryGroup);
	
	@Transactional(readOnly = false)
	public void deleteTimeSheetEntry(Long timeSheetEntryId);
	
	@Transactional(readOnly = false)
	public List<TimeSheetEntryGroupDto> getTimeSheetEntryGroupDtos(Long teacherId, Long timeSheetEntryId);
	
	//get all cours of teacher by cours and time sheet entry detail
	public List<CourseVO> getAllCoursesOfTeacherByCourseAndTimeSheetEntryDetail(Course course, TimeSheetEntryDetail detail) ;
	
	//save all time sheet entry detail
	public TimeSheetEntryDetail saveAllTimeSheetDetailByCourse(Long userId, String teacherMatricule, List<CourseVO> listeCoursesToDo) ;
	
	//get all time sheet entry detail cours class of teacher by cours and time sheet entry detail
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail);
	
	//recuperer time sheet entry detail d'une matiere dans une journee d'une intervention
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail);
		
	//edit all time sheet entry detail
	public List<TimeSheetEntryDetail> editAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail);
	
	//delete all time sheet entry detail
	public String deleteAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail);
	
	//update all time sheet entry detail haven't the endtime date
	public void updateAllTimeSheetDetailAutomatic(Long courseId);
	
	//Service to check if the teacher has done course
	public boolean checkIfTeacherHasDoneCourse(String matricule);
	
	public Double getSecondsDelayOfTeacherWhitchMustDoingNowByTeacherMatricule( String matricule, short type);
	
	//Add methods to manage the calculation salary billing
	public List<TimeSheetPeriod> getTimeSheetPeridByYearAndMonth(int year, int month);
	
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryByTSPAndIdTeacher(List<TimeSheetPeriod> timeSheetPeriods, int teachedId);
	
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryAndDetails(Map<TimeSheetPeriod, List<TimeSheetEntryDto>> tPandEntriesList);
	
	public List<CourseVO> listeDayCourseNoteDone();
	
	public Map<StringBuilder, List<Level>> listeSubjectByMatriculeByPeriod(String matricule);
	public Map<Long, List<CourseVO>> getStudentHaveCourseToDay();
	
	
}
