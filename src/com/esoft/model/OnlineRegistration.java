package com.esoft.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient; 

@Entity
@Table(name = "ONLINE_REGISTRATION")

// public class OnlineRegistration extends BaseEntity implements Serializable {
	
	public class OnlineRegistration extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ONLINE_REGISTRATION_ID", unique = true, nullable = false)
	private Long id;

	@Column(name = "COMMENTS")
	private String comments;

	@Column(name = "NOTES")
	private String notes;
	
	@Column(name = "DECISION")
	private String decision;

	@Column(name = "CURRENT_DIPLOMA")
	private String currentDiploma;
	
	@Column(name="EVENT")
	private String event;

	@OneToOne
	@JoinColumn(name = "SCHOOLYEAR_ID", nullable = true)
	private SchoolYear schoolYear;

//	@OneToOne
//	@JoinColumn(name = "USER_ID", nullable = true)
//	private User user;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "SCHOOL_ID", nullable = true)
	private School school;

	@OneToOne
	@JoinColumn(name = "COLLEGE_ID", nullable = true)
	private College college;

	@OneToOne
	@JoinColumn(name = "LEVEL_ID", nullable = true)
	private Level level;
	
	@Column(name="TYPE_FORMATION")
	private String typeFormation;

	
	@Column(name="VISITE_DATE", nullable=true)
	private Date visiteDate;
	
	@ManyToOne
	@JoinColumn(name = "INFORMATION_CHANNEL_ID", nullable=true)
	private InformationChannel informationChannel;
	
	@Transient
	private boolean send;	
	
	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public boolean isSend() {
		return send;
	}

	public void setSend(boolean send) {
		this.send = send;
	}

	public String getEvent() {
		return event;
	}

	public void setEvent(String event) {
		this.event = event;
	}

	@Transient
	private String tempComments;

	
	public String getTempComments() {
		return tempComments;
	}

	public void setTempComments(String tempComments) {
		this.tempComments = tempComments;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	// 0-pending, 1-approved, 2-rejected, 3-inscrit
	//  0 - PROSPECT, 1-PRE-INSCRIPTION, 2-REJETE, 3- INSCRIT, 4- Archivé , 5- DEMANDE DE PRE-INSCRISPTION
	@Column(name = "STATUS")
	private Short status = 1;
	
	@Transient
	private String statusString;

	public String getStatusString() {
		if(status==0){
			statusString="En cours d'etude";
		}else if(status ==1){
			statusString="Approuve";
		}else if(status==2){
			statusString="Rejete";
		}
		return statusString;
	}

	public void setStatusString(String statusString) {
		this.statusString = statusString;
	}

	public OnlineRegistration() {
	}

	public OnlineRegistration(Long id) {
		this.id = id;
	}

	public OnlineRegistration(User user2) {
		this.user = user2;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
		if(status==0){
			statusString="En cours d'etude";
		}else if(status ==1){
			statusString="Approuve";
		}else if(status==2){
			statusString="Rejete";
		}
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public School getSchool() {
		return school;
	}

	public void setSchool(School school) {
		this.school = school;
	}

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}

	public String getCurrentDiploma() {
		return currentDiploma;
	}

	public void setCurrentDiploma(String currentDiploma) {
		this.currentDiploma = currentDiploma;
	}

	public String getTypeFormation() {
		return typeFormation;
	}

	public void setTypeFormation(String typeFormation) {
		this.typeFormation = typeFormation;
	}

	

	public InformationChannel getInformationChannel() {
		return informationChannel;
	}

	public void setInformationChannel(InformationChannel informationChannel) {
		this.informationChannel = informationChannel;
	}

	public Date getVisiteDate() {
		return visiteDate;
	}

	public void setVisiteDate(Date visiteDate) {
		this.visiteDate = visiteDate;
	}

}
