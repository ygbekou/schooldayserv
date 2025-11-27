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
import com.esoft.vo.SchoolingVO;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SyllabusVO;

@Service("syllabusService")
public class SyllabusServiceImpl extends BaseServiceImpl implements SyllabusService {

	@Autowired
	@Qualifier("baseDao")
	private BaseDaoImpl baseDao;


	@Override
	public List<SyllabusVO> getSyllabuses(Long courseId, Long levelId, Long subjectId) {
		// TODO Auto-generated method stub
		return baseDao.getSyllabuses(courseId, levelId, subjectId);
	}
	
}
