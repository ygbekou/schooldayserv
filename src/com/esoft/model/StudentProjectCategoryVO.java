package com.esoft.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

public class StudentProjectCategoryVO {

	private Long projectCategoryId;
	
	private String projectCategoryName;
	
	private int projectCategoryOrder;
	
	private Long projectId;
	
	private String projectName;
	
	private String projectDescription;
	
	private String projectDescriptionDocument;
	
	private Long collegeId;
	
	private String collegeName;
	
	public StudentProjectCategoryVO(){}

	public Long getProjectCategoryId() {
		return projectCategoryId;
	}

	public void setProjectCategoryId(Long projectCategoryId) {
		this.projectCategoryId = projectCategoryId;
	}

	public String getProjectCategoryName() {
		return projectCategoryName;
	}

	public void setProjectCategoryName(String projectCategoryName) {
		this.projectCategoryName = projectCategoryName;
	}

	public int getProjectCategoryOrder() {
		return projectCategoryOrder;
	}

	public void setProjectCategoryOrder(int projectCategoryOrder) {
		this.projectCategoryOrder = projectCategoryOrder;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getProjectDescription() {
		return projectDescription;
	}

	public void setProjectDescription(String projectDescription) {
		this.projectDescription = projectDescription;
	}

	public String getProjectDescriptionDocument() {
		return projectDescriptionDocument;
	}

	public void setProjectDescriptionDocument(String projectDescriptionDocument) {
		this.projectDescriptionDocument = projectDescriptionDocument;
	}

	public Long getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(Long collegeId) {
		this.collegeId = collegeId;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}
	

}
