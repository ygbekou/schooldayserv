package com.esoft.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

public class StudentProjectTopicStudentsPhasesVO {
	
	private List<StudentProjectStudentVO> projectUsers;
	
	private List<StudentProjectPhaseVO> projectPhases;
	
	private int totalPercentagePhaseOK;
	
	public StudentProjectTopicStudentsPhasesVO(){}

	public List<StudentProjectStudentVO> getProjectUsers() {
		return projectUsers;
	}

	public void setProjectUsers(List<StudentProjectStudentVO> projectUsers) {
		this.projectUsers = projectUsers;
	}

	public List<StudentProjectPhaseVO> getProjectPhases() {
		return projectPhases;
	}

	public void setProjectPhases(List<StudentProjectPhaseVO> projectPhases) {
		this.projectPhases = projectPhases;
	}

	public int getTotalPercentagePhaseOK() {
		return totalPercentagePhaseOK;
	}

	public void setTotalPercentagePhaseOK(int totalPercentagePhaseOK) {
		this.totalPercentagePhaseOK = totalPercentagePhaseOK;
	}	
	
}
