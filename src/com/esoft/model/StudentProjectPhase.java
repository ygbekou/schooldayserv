package com.esoft.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "STUDENTS_PROJECTS_PHASES")
public class StudentProjectPhase extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_PHASES_ID")
	private Long id;
	

	@Column(name = "NAME")
	private String name; 
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name = "PERCENTAGE")
	private int percentage;
	
	@Column(name = "ORDRE_EXECUTION")
	private int ordreExecution;
	
	public StudentProjectPhase(){}
	public StudentProjectPhase(StudentProjectPhase sl) {
		// TODO Auto-generated constructor stub
		this.name=sl.getName();
	}
 
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getPercentage() {
		return percentage;
	}
	public void setPercentage(int percentage) {
		this.percentage = percentage;
	}
	public int getOrdreExecution() {
		return ordreExecution;
	}
	public void setOrdreExecution(int ordreExecution) {
		this.ordreExecution = ordreExecution;
	}
	
}
