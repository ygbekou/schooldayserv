package com.esoft.service;

import java.util.List;

import com.esoft.vo.ScheduleEventVO;
import com.esoft.vo.TimeTableVO;

public interface TimeTableService extends BaseService {
	List<TimeTableVO> getTimeTables(Long courseId);
	
	List<ScheduleEventVO> getScheduleEvents(Long courseId);
	
	List<ScheduleEventVO> getScheduleEventsByClass(Long classId);

	List<ScheduleEventVO> getFullScheduleEventsByClass(Long classId);
	
	List<ScheduleEventVO> getFullScheduleEventsByStudent(Long studentId);
	
	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long termId) ;
	
	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long schoolYearId, Long termId) ;
	
	public List<ScheduleEventVO> getScheduleEventsByTerm(Long courseId, Long termId);
	
	public List<ScheduleEventVO> getFullScheduleEventsByTeacher(Long userId);
}
