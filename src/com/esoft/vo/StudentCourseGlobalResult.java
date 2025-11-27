package com.esoft.vo;

import java.util.List;

import com.esoft.model.CourseView;

public class StudentCourseGlobalResult {
	
	private Long id;
	private Long userId;
	private Long studentId;
	private String matricule;
	private String lastName;
	private String firstName;
	private int nbreCoursNv;
	private String etat;
	private boolean status;
	private List<CourseView> listCoursNv;
	
	public StudentCourseGlobalResult() {}
	
	public StudentCourseGlobalResult(Long id, Long userId, Long studentId, String matricule, String lastName,
			String firstName, int nbreCoursNv, String etat, boolean status, List<CourseView> listCoursNv) {
		super();
		this.id = id;
		this.userId = userId;
		this.studentId = studentId;
		this.matricule = matricule;
		this.lastName = lastName;
		this.firstName = firstName;
		this.nbreCoursNv = nbreCoursNv;
		this.etat = etat;
		this.status = status;
		this.listCoursNv = listCoursNv;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	public Long getStudentId() {
		return studentId;
	}


	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}


	public String getMatricule() {
		return matricule;
	}


	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public int getNbreCoursNv() {
		return nbreCoursNv;
	}


	public void setNbreCoursNv(int nbreCoursNv) {
		this.nbreCoursNv = nbreCoursNv;
	}


	public String getEtat() {
		return etat;
	}


	public void setEtat(String etat) {
		this.etat = etat;
	}


	public boolean isStatus() {
		return status;
	}


	public void setStatus(boolean status) {
		this.status = status;
	}


	public List<CourseView> getListCoursNv() {
		return listCoursNv;
	}


	public void setListCoursNv(List<CourseView> listCoursNv) {
		this.listCoursNv = listCoursNv;
	}
	
	


}
