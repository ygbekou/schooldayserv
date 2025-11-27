package com.esoft.model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PREREQUISIT_WAIVER")
public class PrerequisitWaiver extends BaseEntity implements Serializable  {
	
	@Id
	@Column(name="PREREQUISIT_WAIVER_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "SUBJECT_ID", nullable = true)
	private Subject subject;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = true)
	private Student student;
		
	@ManyToOne
	@JoinColumn(name = "WAIVER_ID", nullable = true)
	private User waiver;

	@Column(name = "COMMENTS", nullable = true)
	private String comments;
	
	public PrerequisitWaiver() {}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public User getWaiver() {
		return waiver;
	}

	public void setWaiver(User waiver) {
		this.waiver = waiver;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}
}
