package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENTS_PROJECTS_COLLEGE_PHASE")
public class StudentProjectCollegePhase extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_COLLEGE_PHASE_ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "STUDENT_PROJECT_COLLEGE_ID", nullable=false)
	private StudentProjectCollege studentProjectCollege;

	@ManyToOne
	@JoinColumn(name = "STUDENT_PROJECT_TOPIC_PHASE_ID", nullable=false)
	private StudentProjectTopicPhase studentProjectTopicPhase;
	
	public StudentProjectCollegePhase(){}
	
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	public StudentProjectCollege getStudentProjectCollege() {
		return studentProjectCollege;
	}
	public void setStudentProjectCollege(StudentProjectCollege studentProjectCollege) {
		this.studentProjectCollege = studentProjectCollege;
	}
	public StudentProjectTopicPhase getStudentProjectTopicPhase() {
		return studentProjectTopicPhase;
	}
	public void setStudentProjectTopicPhase(StudentProjectTopicPhase studentProjectTopicPhase) {
		this.studentProjectTopicPhase = studentProjectTopicPhase;
	}

	
}
