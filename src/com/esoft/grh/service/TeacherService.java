package com.esoft.grh.service;

import java.util.List;

import com.esoft.model.Teacher;

public interface TeacherService {
	List<Teacher> getTeacherByTypeAndLevel(String type,String level);
}
