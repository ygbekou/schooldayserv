package com.esoft.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.esoft.model.BaseEntity;
import com.esoft.model.Course;
import com.esoft.model.TimeSheetEntry;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.vo.CourseVO;
import com.esoft.vo.TimeSheetEntryDto;

public interface TimeSheetDao {

	public List<TimeSheetEntry> getTimeSheetEntries(Long teacherId, Long timeSheetEntryId);
	public List<TimeSheetEntry> getCourseTimeSheetEntries(Long courseId, Long timeSheetEntryId);
	
	public List<TimeSheetEntryDetail> getTimeSheetEntryDetails(Long timeSheetEntryId);
	
	public BaseEntity findByDates(Class<? extends BaseEntity> c, Date startDate, Date endDate);
	
	public TimeSheetEntry getTimeSheetEntry(Long teacherId, Long timeSheetPeriodId);
	
	public TimeSheetEntry getCourseTimeSheetEntry(Long courseId, Long timeSheetPeriodId);
	
	public TimeSheetEntry getOne(Long timeSheetEntryId);
	
	public List<TimeSheetEntry> loadTimeSheetEntryToHaveDoVoPreview(Long courseId);
	
	//get all cours of teacher by cours and time sheet entry detail
	public List<CourseVO> getAllCoursesOfTeacherByCourseAndTimeSheetEntryDetail(Course course, TimeSheetEntryDetail detail);
	
	//save all time sheet entry detail
	public TimeSheetEntryDetail saveAllTimeSheetDetailByCourse(Long userId, String teacherMatricule, List<CourseVO> listeCoursesToDo) ;

	//get all cours of teacher by cours and time sheet entry detail
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail);
	
	//recuperer time sheet entry detail d'une matiere dans une journee d'une intervention
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail);
			
	//edit all time sheet entry detail
	public List<TimeSheetEntryDetail> editAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail);
	
	//delete all time sheet entry detail
	public String deleteAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail);
			
	//Add methods to manage the calculation salary billing
	public List<TimeSheetPeriod> getTimeSheetPeridByYearAndMonth(int year, int month);
	
	//Recuperer tous les courses en cours actuellement
	public List<CourseVO> getListCourseVOTeachersMustDoingNow();
	
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryByTSPAndIdTeacher(List<TimeSheetPeriod> timeSheetPeriods, int teachedId);
	
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryAndDetails(Map<TimeSheetPeriod, List<TimeSheetEntryDto>> tPandEntriesList);
	
}
