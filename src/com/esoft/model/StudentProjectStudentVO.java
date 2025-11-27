package com.esoft.model;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

public class StudentProjectStudentVO {

	private Long projectCollegeId;
	
	private String projectCollegeName;
	
	private Date projectCollegeStartDate;
	
	private Date projectCollegeEndDate;
	
	private Long collegeId;
	
	private Long projectId;
	
	private Long userId;
	
	private String studentName;
	
	private String studentEmail;
	
	private Character studentSex;
	
	private String studentLevel;
	
	private String studentCurrentSchoolYear;
	
	private String studentPhone;
	
	private String studentProjectPromotion;
	
	public StudentProjectStudentVO(){}

	public Long getProjectCollegeId() {
		return projectCollegeId;
	}

	public void setProjectCollegeId(Long projectCollegeId) {
		this.projectCollegeId = projectCollegeId;
	}

	public String getProjectCollegeName() {
		return projectCollegeName;
	}

	public void setProjectCollegeName(String projectCollegeName) {
		this.projectCollegeName = projectCollegeName;
	}

	public Date getProjectCollegeStartDate() {
		return projectCollegeStartDate;
	}

	public void setProjectCollegeStartDate(Date projectCollegeStartDate) {
		this.projectCollegeStartDate = projectCollegeStartDate;
	}

	public Date getProjectCollegeEndDate() {
		return projectCollegeEndDate;
	}

	public void setProjectCollegeEndDate(Date projectCollegeEndDate) {
		this.projectCollegeEndDate = projectCollegeEndDate;
	}

	public Long getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(Long collegeId) {
		this.collegeId = collegeId;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStudentEmail() {
		return studentEmail;
	}

	public void setStudentEmail(String studentEmail) {
		this.studentEmail = studentEmail;
	}

	public Character getStudentSex() {
		return studentSex;
	}

	public void setStudentSex(Character studentSex) {
		this.studentSex = studentSex;
	}

	public String getStudentLevel() {
		return studentLevel;
	}

	public void setStudentLevel(String studentLevel) {
		this.studentLevel = studentLevel;
	}

	public String getStudentCurrentSchoolYear() {
		return studentCurrentSchoolYear;
	}

	public void setStudentCurrentSchoolYear(String studentCurrentSchoolYear) {
		this.studentCurrentSchoolYear = studentCurrentSchoolYear;
	}

	public String getStudentPhone() {
		return studentPhone;
	}

	public void setStudentPhone(String studentPhone) {
		this.studentPhone = studentPhone;
	}

	public String getStudentProjectPromotion() {
		return studentProjectPromotion;
	}

	public void setStudentProjectPromotion(String studentProjectPromotion) {
		this.studentProjectPromotion = studentProjectPromotion;
	}

	
	
}
