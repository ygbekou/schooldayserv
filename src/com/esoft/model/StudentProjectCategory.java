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
@Table(name = "STUDENTS_PROJECTS_CATEGORIES")
public class StudentProjectCategory extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_CATEGORIES_ID")
	private Long id;
	
	@Column(name = "NAME")
	private String name; 
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name = "CATEGORY_ORDER")
	private int categoryOrder;
	
	@ManyToOne
	@JoinColumn(name = "COLLEGE_ID", nullable=true)
	private College college;
	
	@Transient
	private List<StudentProjectCategoryVO> projets;
	
	public StudentProjectCategory(){}
	public StudentProjectCategory(StudentProjectCategory sl) {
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
	
	public int getCategoryOrder() {
		return categoryOrder;
	}
	public void setCategoryOrder(int categoryOrder) {
		this.categoryOrder = categoryOrder;
	}
	public List<StudentProjectCategoryVO> getProjets() {
		return projets;
	}
	public void setProjets(List<StudentProjectCategoryVO> projets) {
		this.projets = projets;
	}
	public College getCollege() {
		return college;
	}
	public void setCollege(College college) {
		this.college = college;
	}
	

	
}
