package com.esoft.grh.dao;

import java.util.List;

import com.esoft.model.Teacher;

public interface TeacherDao {
	List<Teacher> getTeacherByTypeAndLevel(String type,String level);
}
