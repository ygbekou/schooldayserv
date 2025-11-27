package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Table(name = "MAIL")
@Entity
public class Mail extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "MAIL_ID")
	private Long id;

	@Column(name = "SUBJECT")
	private String subject;

	@ManyToOne
	@JoinColumn(name = "USER_ID")
	private User sender;

	@ManyToOne
	@JoinColumn(name = "CLASS_ID")
	private Classe classe;

	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID")
	private SchoolYear schoolYear;
	
	@Column(name="MAIL_GRP")
	private  String mailGrp;
	
	@Column(name = "STATUS")
	private Short status;

	@Transient 
	private String[] mailGrps;
	
	@Transient
	private Long eventId;

	@Column(name = "BODY")
	private String body;

	public Classe getClasse() {
		return classe;
	}

 
	public SchoolYear getSchoolYear() {
		return schoolYear;
	}


	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}


	public void setClasse(Classe classe) {
		this.classe = classe;
	} 

	public String getMailGrp() {
		return mailGrp;
	}

	public void setMailGrp(String mailGrp) {
		this.mailGrp = mailGrp;
	}

	public String[] getMailGrps() {
		return mailGrps;
	}

	public void setMailGrps(String[] mailGrps) {
		this.mailGrps = mailGrps;
	}

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return id;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public User getSender() {
		return sender;
	}

	public void setSender(User sender) {
		this.sender = sender;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

}
