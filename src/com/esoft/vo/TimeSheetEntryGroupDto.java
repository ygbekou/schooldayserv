package com.esoft.vo;

import java.util.List;

import com.esoft.model.Course;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.model.TimeSheetStatus;
import com.esoft.model.User;

public class TimeSheetEntryGroupDto {
	
	private Long id;
	private Long teacherId;
	private User approver;
	private User approverDCMC;
	private User approverSG;
	private String approverFirstName;
	private String approverLastName;
	private String approverMiddleName;
	private TimeSheetPeriod timeSheetPeriod;
	private TimeSheetStatus timeSheetStatus;
	private TimeSheetStatus timeSheetStatusDCMC;
	private TimeSheetStatus timeSheetStatusSG;
	private Long courseId;
	private Double hours;
	private String comments;
	
	List<TimeSheetEntryDto> timeSheetEntries;
	
	
	public TimeSheetEntryGroupDto() {}
	public TimeSheetEntryGroupDto(Long id, Long teacherId, User approver, TimeSheetPeriod timeSheetPeriod, 
			TimeSheetStatus timeSheetStatus, Double hours, String comments, List<TimeSheetEntryDto> timeSheetEntries,Long courseId) {
		super();
		this.id = id;
		this.teacherId = teacherId;
		this.approver = approver;
		this.timeSheetPeriod = timeSheetPeriod;
		this.timeSheetStatus = timeSheetStatus;
		this.hours = hours;
		this.comments = comments;
		this.timeSheetEntries = timeSheetEntries;
		this.courseId=courseId;
	}
	
	public TimeSheetEntryGroupDto(Long id, Long teacherId, 
			User approver, User approverDCMC, User approverSG, 
			TimeSheetPeriod timeSheetPeriod, 
			TimeSheetStatus timeSheetStatus, TimeSheetStatus timeSheetStatusDCMC,
			TimeSheetStatus timeSheetStatusSG,
			Double hours, String comments, List<TimeSheetEntryDto> timeSheetEntries,Long courseId) {
		super();
		this.id = id;
		this.teacherId = teacherId;
		this.approver = approver;
		this.approverDCMC = approverDCMC;
		this.approverSG = approverSG;
		this.timeSheetPeriod = timeSheetPeriod;
		this.timeSheetStatus = timeSheetStatus;
		this.timeSheetStatusDCMC = timeSheetStatusDCMC;
		this.timeSheetStatusSG = timeSheetStatusSG;
		this.hours = hours;
		this.comments = comments;
		this.timeSheetEntries = timeSheetEntries;
		this.courseId=courseId;
	}
	
	
	
	public TimeSheetEntryGroupDto(Long teacherId, User approver, User approverDCMC, User approverSG,
			TimeSheetPeriod timeSheetPeriod, TimeSheetStatus timeSheetStatus, TimeSheetStatus timeSheetStatusDCMC,
			TimeSheetStatus timeSheetStatusSG, Long courseId, Double hours, String comments,
			List<TimeSheetEntryDto> timeSheetEntries) {
		super();
		this.teacherId = teacherId;
		this.approver = approver;
		this.approverDCMC = approverDCMC;
		this.approverSG = approverSG;
		this.timeSheetPeriod = timeSheetPeriod;
		this.timeSheetStatus = timeSheetStatus;
		this.timeSheetStatusDCMC = timeSheetStatusDCMC;
		this.timeSheetStatusSG = timeSheetStatusSG;
		this.courseId = courseId;
		this.hours = hours;
		this.comments = comments;
		this.timeSheetEntries = timeSheetEntries;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public TimeSheetPeriod getTimeSheetPeriod() {
		return timeSheetPeriod;
	}
	public void setTimeSheetPeriod(TimeSheetPeriod timeSheetPeriod) {
		this.timeSheetPeriod = timeSheetPeriod;
	}
	public Double getHours() {
		return hours;
	}
	public void setHours(Double hours) {
		this.hours = hours;
	}
	public Long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}
	public User getApprover() {
		return approver;
	}
	public void setApprover(User approver) {
		this.approver = approver;
	}
	public String getApproverFirstName() {
		return approverFirstName;
	}
	public void setApproverFirstName(String approverFirstName) {
		this.approverFirstName = approverFirstName;
	}
	public String getApproverLastName() {
		return approverLastName;
	}
	public void setApproverLastName(String approverLastName) {
		this.approverLastName = approverLastName;
	}
	public String getApproverMiddleName() {
		return approverMiddleName;
	}
	public void setApproverMiddleName(String approverMiddleName) {
		this.approverMiddleName = approverMiddleName;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public TimeSheetStatus getTimeSheetStatus() {
		return timeSheetStatus;
	}
	public void setTimeSheetStatus(TimeSheetStatus timeSheetStatus) {
		this.timeSheetStatus = timeSheetStatus;
	}
	public List<TimeSheetEntryDto> getTimeSheetEntries() {
		return timeSheetEntries;
	}
	public void setTimeSheetEntries(List<TimeSheetEntryDto> timeSheetEntries) {
		this.timeSheetEntries = timeSheetEntries;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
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
	@Override
	public String toString() {
		return "TimeSheetEntryGroupDto [id=" + id + ", teacherId=" + teacherId + ", approver=" + approver
				+ ", approverDCMC=" + approverDCMC + ", approverSG=" + approverSG + ", timeSheetPeriod="
				+ timeSheetPeriod + ", timeSheetStatus=" + timeSheetStatus + ", timeSheetStatusDCMC="
				+ timeSheetStatusDCMC + ", timeSheetStatusSG=" + timeSheetStatusSG + ", courseId=" + courseId
				+ ", hours=" + hours + ", comments=" + comments + "]";
	}
			
}
