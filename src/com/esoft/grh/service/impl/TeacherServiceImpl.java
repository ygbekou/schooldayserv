package com.esoft.grh.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.grh.dao.impl.TeacherDaoImpl;
import com.esoft.grh.service.TeacherService;
import com.esoft.model.Teacher;

@Service(value = "teacherService")
public class TeacherServiceImpl implements TeacherService{
	@Autowired
	@Qualifier(value = "teacherDao")
	private TeacherDaoImpl dao;

	@Override
	public List<Teacher> getTeacherByTypeAndLevel(String type, String level) {
		return dao.getTeacherByTypeAndLevel(type, level);
	}

}
