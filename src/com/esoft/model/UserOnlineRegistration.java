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

@Table(name="USER_SUBJECT")
public class UserOnlineRegistration extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="USER_SUBJECT_ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable=false)
	private User user;

	@ManyToOne
	@JoinColumn(name = "SUBJECT_ID", nullable=false)
	private Subject subject;
	
	@Column(name = "VISIT_DATE")
	private Date visitDate;

	@ManyToOne
	@JoinColumn(name = "INFORMATION_CHANNEL_ID", nullable=false)
	private InformationChannel informationChannel;
	
	public UserOnlineRegistration() {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public InformationChannel getInformationChannel() {
		return informationChannel;
	}

	public void setInformationChannel(InformationChannel informationChannel) {
		this.informationChannel = informationChannel;
	}

	public Date getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(Date visitDate) {
		this.visitDate = visitDate;
	}
	

}
