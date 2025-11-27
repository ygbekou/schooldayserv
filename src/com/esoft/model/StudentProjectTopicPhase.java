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
@Table(name = "STUDENTS_PROJECTS_TOPICS_PHASES")
public class StudentProjectTopicPhase extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_TOPICS_PHASES_ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "STUDENT_PROJECT_ID", nullable=false)
	private StudentProject studentProject;

	@ManyToOne
	@JoinColumn(name = "STUDENT_PROJECT_PHASE_ID", nullable=false)
	private StudentProjectPhase studentProjectPhase;
	
	public StudentProjectTopicPhase(){}

 
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public StudentProject getStudentProject() {
		return studentProject;
	}


	public void setStudentProject(StudentProject studentProject) {
		this.studentProject = studentProject;
	}


	public StudentProjectPhase getStudentProjectPhase() {
		return studentProjectPhase;
	}


	public void setStudentProjectPhase(StudentProjectPhase studentProjectPhase) {
		this.studentProjectPhase = studentProjectPhase;
	}

}
