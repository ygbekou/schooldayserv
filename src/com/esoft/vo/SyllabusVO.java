package com.esoft.vo;
import java.util.Date;

public class SyllabusVO {
	private Long id;
 	private Long courseId;
 	private Long courseTopicId; 
 	private String courseName;
 	private String courseTopicName;
 	private Date syllabusDate;
 	private String syllabusDateStr;
 	private boolean status;
 	private boolean delegStatus;
 	private String comments;  	
	
	public String getSyllabusDateStr() {
		return syllabusDateStr;
	}
	public void setSyllabusDateStr(String syllabusDateStr) {
		this.syllabusDateStr = syllabusDateStr;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	public Long getCourseTopicId() {
		return courseTopicId;
	}
	public void setCourseTopicId(Long courseTopicId) {
		this.courseTopicId = courseTopicId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getCourseTopicName() {
		return courseTopicName;
	}
	public void setCourseTopicName(String courseTopicName) {
		this.courseTopicName = courseTopicName;
	}
	public Date getSyllabusDate() {
		return syllabusDate;
	}
	public void setSyllabusDate(Date syllabusDate) {
		this.syllabusDate = syllabusDate;
	}
 
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public boolean isDelegStatus() {
		return delegStatus;
	}
	public void setDelegStatus(boolean delegStatus) {
		this.delegStatus = delegStatus;
	}
	
}
