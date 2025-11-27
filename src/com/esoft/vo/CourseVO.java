package com.esoft.vo;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

public class CourseVO  {
	
	private Long id;
	
	private Long teacherId;
	
	private Long userId;
	
	private Long studentId;

	private String subject;
	
	private String subjectCode;
	
	private Long subjectId;
	
	private String teacherFirstName;
	
	private String teacherLastName;

	private String className;

	private Date beginDate;
	
	private Date endDate;
	
	private String groupCode;

	private Double maxMark;
	
	private String courseGroupDesc;
	
	//Add the attributs to manage the timeTable of the teacher
	private String schoolYearName;
	
	private String WeekdayName;
	
	private Long timePeriodId;
	
	private Integer beginHourTimePeriod;
	
	private Integer beginMinuteTimePeriod;
	
	private Integer endHourTimePeriod;
	
	private Integer endMinuteTimePeriod;
	
	private String matricule;
	
	private Long classId;
	
	private Byte status;
	
	private String beginEndPeriod;
	
	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	
	public String getCourseGroupDesc() {
		return courseGroupDesc;
	}

	public void setCourseGroupDesc(String courseGroupDesc) {
		this.courseGroupDesc = courseGroupDesc;
	}

	public Long getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getTeacherFirstName() {
		return teacherFirstName;
	}

	public void setTeacherFirstName(String teacherFirstName) {
		this.teacherFirstName = teacherFirstName;
	}

	public String getTeacherLastName() {
		return teacherLastName;
	}

	public void setTeacherLastName(String teacherLastName) {
		this.teacherLastName = teacherLastName;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public Double getMaxMark() {
		return maxMark;
	}

	public void setMaxMark(Double maxMark) {
		this.maxMark = maxMark;
	}


	public Date getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(Date beginDate) {
		this.beginDate = beginDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getSchoolYearName() {
		return schoolYearName;
	}

	public void setSchoolYearName(String schoolYearName) {
		this.schoolYearName = schoolYearName;
	}

	public String getWeekdayName() {
		return WeekdayName;
	}

	public void setWeekdayName(String weekdayName) {
		WeekdayName = weekdayName;
	}

	public Long getTimePeriodId() {
		return timePeriodId;
	}

	public void setTimePeriodId(Long timePeriodId) {
		this.timePeriodId = timePeriodId;
	}

	public Integer getBeginHourTimePeriod() {
		return beginHourTimePeriod;
	}

	public void setBeginHourTimePeriod(Integer beginHourTimePeriod) {
		this.beginHourTimePeriod = beginHourTimePeriod;
	}

	public Integer getBeginMinuteTimePeriod() {
		return beginMinuteTimePeriod;
	}

	public void setBeginMinuteTimePeriod(Integer beginMinuteTimePeriod) {
		this.beginMinuteTimePeriod = beginMinuteTimePeriod;
	}

	public Integer getEndHourTimePeriod() {
		return endHourTimePeriod;
	}

	public void setEndHourTimePeriod(Integer endHourTimePeriod) {
		this.endHourTimePeriod = endHourTimePeriod;
	}

	public Integer getEndMinuteTimePeriod() {
		return endMinuteTimePeriod;
	}

	public void setEndMinuteTimePeriod(Integer endMinuteTimePeriod) {
		this.endMinuteTimePeriod = endMinuteTimePeriod;
	}

	public Long getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Long subjectId) {
		this.subjectId = subjectId;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public Long getClassId() {
		return classId;
	}

	public void setClassId(Long classId) {
		this.classId = classId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Byte getStatus() {
		return status;
	}

	public void setStatus(Byte status) {
		this.status = status;
	}

	public String getBeginEndPeriod() {
		return beginEndPeriod;
	}

	public void setBeginEndPeriod(String beginEndPeriod) {
		this.beginEndPeriod = beginEndPeriod;
	}

	public String getSubjectCode() {
		return subjectCode;
	}

	public void setSubjectCode(String subjectCode) {
		this.subjectCode = subjectCode;
	}
	
	

}
