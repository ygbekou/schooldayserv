package com.esoft.service;

import java.io.File;

import org.springframework.transaction.annotation.Transactional;

import com.esoft.model.Classe;
import com.esoft.model.Course;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
import com.esoft.model.SchoolYear;
import com.esoft.model.Term;
import com.esoft.model.User;

public interface LoadDataService {
	
	@Transactional(readOnly = false)
	public String uploadStudentData(File tempFile) throws Exception;

	@Transactional(readOnly = false)
	public String uploadTeacherData(File tempFile) throws Exception;

	@Transactional(readOnly = false)
	public String uploadExamData(File tempFile) throws Exception;

	//public Course getCourse(String className, String subjectName);
	
	public Exam getExam(ExamType examType, Term term, SchoolYear schoolYear, Course course, Classe levelClass);
}
