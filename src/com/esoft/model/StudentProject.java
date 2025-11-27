package com.esoft.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "STUDENTS_PROJECTS")
public class StudentProject extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_ID")
	private Long id;
	

	@Column(name = "NAME")
	private String name; 
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name = "DESCRIPTION_DOCUMENT")
	private String descriptionDocument;

	@ManyToOne
	@JoinColumn(name = "STUDENTS_PROJECTS_CATEGORIES_ID", nullable=false)
	private StudentProjectCategory studentProjectCategory;
	
	public StudentProject(){}
	public StudentProject(StudentProject sl) {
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
	public StudentProjectCategory getStudentProjectCategory() {
		return studentProjectCategory;
	}
	public void setStudentProjectCategory(StudentProjectCategory studentProjectCategory) {
		this.studentProjectCategory = studentProjectCategory;
	}
	public String getDescriptionDocument() {
		return descriptionDocument;
	}
	public void setDescriptionDocument(String descriptionDocument) {
		this.descriptionDocument = descriptionDocument;
	}
	
	
}
