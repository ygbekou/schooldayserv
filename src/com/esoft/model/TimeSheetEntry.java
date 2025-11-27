package com.esoft.model;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="TIME_SHEET_ENTRY")
public class TimeSheetEntry extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TIME_SHEET_ENTRY_ID", unique = true, nullable = false)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "TEACHER_ID")
	private Teacher teacher;
	
	@ManyToOne
	@JoinColumn(name = "APPROVER_ID")
	private User approver;

	@ManyToOne
	@JoinColumn(name = "APPROVER_DCMC_ID")
	private User approverDCMC;
	
	@ManyToOne
	@JoinColumn(name = "APPROVER_SG_ID")
	private User approverSG;
		
	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_PERIOD_ID")
	private TimeSheetPeriod timeSheetPeriod;
	
	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_STATUS_ID")
	private TimeSheetStatus timeSheetStatus;
	
	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_STATUS_DCMC_ID")
	private TimeSheetStatus timeSheetStatusDCMC;
	 
	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_STATUS_SG_ID")
	private TimeSheetStatus timeSheetStatusSG;
	
	@Column(name="COMMENTS")
	private String comments;

	@Column(name = "HOURS")
	private Double hours;
	
	@ManyToOne()
	@JoinColumn(name = "COURSE_ID", nullable = false)
	private Course course;
	
	public TimeSheetEntry() {}
	public TimeSheetEntry(Long id) {
		super();
		this.id = id;
	}

	public TimeSheetEntry(Long id, Teacher teacher, User approver, TimeSheetPeriod timeSheetPeriod,
			String comments, Double hours, TimeSheetStatus timeSheetStatus,Course course) {
		super();
		this.id = id;
		this.teacher = teacher;
		this.approver = approver;
		this.timeSheetPeriod = timeSheetPeriod;
		this.comments = comments;
		this.hours = hours;
		this.timeSheetStatus = timeSheetStatus;
		this.course= course;
	}

	public TimeSheetEntry(Long id, Teacher teacher, User approver, TimeSheetPeriod timeSheetPeriod,
			String comments, Double hours, TimeSheetStatus timeSheetStatus,
			TimeSheetStatus timeSheetStatusDCMC,TimeSheetStatus timeSheetStatusSG,Course course) {
		super();
		this.id = id;
		this.teacher = teacher;
		this.approver = approver;
		this.timeSheetPeriod = timeSheetPeriod;
		this.comments = comments;
		this.hours = hours;
		this.timeSheetStatus = timeSheetStatus;
		this.timeSheetStatusDCMC = timeSheetStatusDCMC;
		this.timeSheetStatusSG = timeSheetStatusSG;
		this.course= course;
	}

	public TimeSheetEntry(Long id, Teacher teacher, User approver, User approverDCMC, User approverSG
			, TimeSheetPeriod timeSheetPeriod,
			String comments, Double hours, 
			TimeSheetStatus timeSheetStatus,TimeSheetStatus timeSheetStatusDCMC,TimeSheetStatus timeSheetStatusSG,
			Course course) {
		super();
		this.id = id;
		this.teacher = teacher;
		this.approver = approver;
		this.approverDCMC = approverDCMC;
		this.approverSG = approverSG;
		this.timeSheetPeriod = timeSheetPeriod;
		this.comments = comments;
		this.hours = hours;
		this.timeSheetStatus = timeSheetStatus;
		this.timeSheetStatusDCMC = timeSheetStatusDCMC;
		this.timeSheetStatusSG = timeSheetStatusSG;
		this.course= course;
	}
	
	public TimeSheetEntry(Long id, Teacher teacher, User approver, TimeSheetPeriod timeSheetPeriod,
			String comments, Double hours, TimeSheetStatus timeSheetStatus) {
		super();
		this.id = id;
		this.teacher = teacher;
		this.approver = approver;
		this.timeSheetPeriod = timeSheetPeriod;
		this.comments = comments;
		this.hours = hours;
		this.timeSheetStatus = timeSheetStatus;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}

	public User getApprover() {
		return approver;
	}
	
	public void setApprover(User approver) {
		this.approver = approver;
	}
	
	public TimeSheetPeriod getTimeSheetPeriod() {
		return timeSheetPeriod;
	}

	public void setTimeSheetPeriod(TimeSheetPeriod timeSheetPeriod) {
		this.timeSheetPeriod = timeSheetPeriod;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Double getHours() {
		return hours;
	}

	public void setHours(Double hours) {
		this.hours = hours;
	}

	public TimeSheetStatus getTimeSheetStatus() {
		return timeSheetStatus;
	}

	public void setTimeSheetStatus(TimeSheetStatus timeSheetStatus) {
		this.timeSheetStatus = timeSheetStatus;
	}
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public User getApproverDCMC() {
		return approverDCMC;
	}
	public void setApproverDCMC(User approverDCMC) {
		this.approverDCMC = approverDCMC;
	}
	public User getApproverSG() {
		return approverSG;
	}
	public void setApproverSG(User approverSG) {
		this.approverSG = approverSG;
	}
	public TimeSheetStatus getTimeSheetStatusDCMC() {
		return timeSheetStatusDCMC;
	}
	public void setTimeSheetStatusDCMC(TimeSheetStatus timeSheetStatusDCMC) {
		this.timeSheetStatusDCMC = timeSheetStatusDCMC;
	}
	public TimeSheetStatus getTimeSheetStatusSG() {
		return timeSheetStatusSG;
	}
	public void setTimeSheetStatusSG(TimeSheetStatus timeSheetStatusSG) {
		this.timeSheetStatusSG = timeSheetStatusSG;
	}
	
}
