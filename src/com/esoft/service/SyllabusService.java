package com.esoft.service;

import java.util.List;

import com.esoft.model.BaseEntity;
import com.esoft.model.Transaction;
import com.esoft.model.User;
import com.esoft.vo.SchoolingVO;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SyllabusVO;

public interface SyllabusService extends BaseService {
	List<SyllabusVO> getSyllabuses(Long courseId, Long levelId, Long subjectId);

}
