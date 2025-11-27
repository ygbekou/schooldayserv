package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="PREREQUISIT")
public class Prerequisit extends BaseEntity {
	
	@Id
	@Column(name="PREREQUISIT_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	@ManyToOne
	@JoinColumn(name = "SUBJECT_ID", nullable = true)
	private Subject subject;
 
	
	@ManyToOne
	@JoinColumn(name = "REQ_SUBJECT_ID", nullable = true)
	private Subject reqSubject;
 

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}
 

	public Subject getReqSubject() {
		return reqSubject;
	}

	public void setReqSubject(Subject reqSubject) {
		this.reqSubject = reqSubject;
	}

	public Prerequisit(){}
 
	@Override
	public Long getId() {
		return id;
	}
 

	public void setId(Long id) {
		this.id = id;
	}
 
 
 
}
