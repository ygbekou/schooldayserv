package com.esoft.model;

import java.util.Date;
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
@Table(name = "STUDENTS_PROJECTS_COLLEGE")
public class StudentProjectCollege extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_COLLEGE_ID", unique = true, nullable = false)
	private Long id;

	@Column(name = "NAME")
	private String name; 
	
	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "START_DATE")
	private Date startDate;

	@Column(name = "END_DATE")
	private Date endDate;
	
	@Column(name = "STATUS")
	private Boolean status;

	@ManyToOne
	@JoinColumn(name = "COLLEGE_ID", nullable=false)
	private College college;

	@ManyToOne
	@JoinColumn(name = "STUDENT_PROJECT_ID", nullable=false)
	private StudentProject studentProject;

	@ManyToOne
	@JoinColumn(name = "RESPONSABLE_ID", nullable=false)
	private Teacher responsable;

	@ManyToOne
	@JoinColumn(name = "BACKUP1_ID", nullable=true)
	private Teacher backup1;
	
	@ManyToOne
	@JoinColumn(name = "BACKUP2_ID", nullable=true)
	private Teacher backup2;
	
	@ManyToOne
	@JoinColumn(name = "STUDENTS_PROJECTS_PROMOTION_ID", nullable=true)
	private StudentProjectPromotion studentProjectPromotion;
	
	public StudentProjectCollege(){}
	public StudentProjectCollege(StudentProjectCollege sl) {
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
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	public College getCollege() {
		return college;
	}
	public void setCollege(College college) {
		this.college = college;
	}
	public Teacher getResponsable() {
		return responsable;
	}
	public void setResponsable(Teacher responsable) {
		this.responsable = responsable;
	}
	public Teacher getBackup1() {
		return backup1;
	}
	public void setBackup1(Teacher backup1) {
		this.backup1 = backup1;
	}
	public Teacher getBackup2() {
		return backup2;
	}
	public void setBackup2(Teacher backup2) {
		this.backup2 = backup2;
	}
	public StudentProject getStudentProject() {
		return studentProject;
	}
	public void setStudentProject(StudentProject studentProject) {
		this.studentProject = studentProject;
	}
	public StudentProjectPromotion getStudentProjectPromotion() {
		return studentProjectPromotion;
	}
	public void setStudentProjectPromotion(StudentProjectPromotion studentProjectPromotion) {
		this.studentProjectPromotion = studentProjectPromotion;
	}	
	
}
