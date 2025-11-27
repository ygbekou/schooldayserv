package com.esoft.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.esoft.dao.BaseDaoImpl;
import com.esoft.dao.UserDaoImpl;
import com.esoft.model.BaseEntity;
import com.esoft.model.Transaction;
import com.esoft.model.User;
import com.esoft.vo.ScheduleEventVO;
import com.esoft.vo.SchoolingVO;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SyllabusVO;
import com.esoft.vo.TimeTableVO;

@Service("timeTableService")
public class TimeTableServiceImpl extends BaseServiceImpl implements TimeTableService {

	@Autowired
	@Qualifier("baseDao")
	private BaseDaoImpl baseDao;

	@Override
	public List<TimeTableVO> getTimeTables(Long courseId) {
		// TODO Auto-generated method stub
		return baseDao.getTimeTables(courseId);
	}

	@Override
	public List<ScheduleEventVO> getScheduleEvents(Long courseId) {
		// TODO Auto-generated method stub
		return baseDao.getScheduleEvents(courseId);
	}

	public List<ScheduleEventVO> getScheduleEventsByClass(Long classId) {
		return baseDao.getScheduleEventsByClass(classId);
	}

	public List<ScheduleEventVO> getFullScheduleEventsByClass(Long classId) {
		return baseDao.getFullScheduleEventsByClass(classId);
	}

	public List<ScheduleEventVO> getFullScheduleEventsByStudent(Long userId) {
		return baseDao.getFullScheduleEventsByStudent(userId);
	}

	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long termId) {
		return baseDao.getScheduleEventsByClassTerm(classId, termId);
	}

	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long schoolYearId, Long termId) {
		return baseDao.getScheduleEventsByClassTerm(classId, schoolYearId, termId);
	}

	@Override
	public List<ScheduleEventVO> getScheduleEventsByTerm(Long courseId, Long termId) {
		// TODO Auto-generated method stub
		return baseDao.getScheduleEventsByTerm(courseId, termId);
	}

	@Override
	public List<ScheduleEventVO> getFullScheduleEventsByTeacher(Long userId) {
		// TODO Auto-generated method stub
		return baseDao.getFullScheduleEventsByTeacher(userId);
	}
}
