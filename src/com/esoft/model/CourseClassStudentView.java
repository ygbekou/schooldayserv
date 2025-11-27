package com.esoft.model;

import java.util.List;

public class CourseClassStudentView {
	private Student student;
	private List<CourseView> coursesView;
	private Integer numberCoursesClass = 0;
	private Integer numberCoursesAffected = 0;
	private Integer numberCoursesNotAffected = 0;
	private String error;
	
	public CourseClassStudentView() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public List<CourseView> getCoursesView() {
		return coursesView;
	}

	public void setCoursesView(List<CourseView> coursesView) {
		this.coursesView = coursesView;
	}

	public Integer getNumberCoursesClass() {
		return numberCoursesClass;
	}

	public void setNumberCoursesClass(Integer numberCoursesClass) {
		this.numberCoursesClass = numberCoursesClass;
	}

	public Integer getNumberCoursesAffected() {
		return numberCoursesAffected;
	}

	public void setNumberCoursesAffected(Integer numberCoursesAffected) {
		this.numberCoursesAffected = numberCoursesAffected;
	}

	public Integer getNumberCoursesNotAffected() {
		return numberCoursesNotAffected;
	}

	public void setNumberCoursesNotAffected(Integer numberCoursesNotAffected) {
		this.numberCoursesNotAffected = numberCoursesNotAffected;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	@Override
	public String toString() {
		return "CourseClassStudentView [student=" + student + ", coursesView=" + coursesView + ", numberCoursesClass="
				+ numberCoursesClass + ", numberCoursesAffected=" + numberCoursesAffected
				+ ", numberCoursesNotAffected=" + numberCoursesNotAffected + ", error=" + error + "]";
	}
}
