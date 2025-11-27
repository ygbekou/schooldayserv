package com.esoft.vo;

import java.util.Date;

public class TimeTableVO {

	private Long id;
	private Integer timePeriodId;
	private String timePeriodDescription;
	private Integer weekdayId;
	private String weekdayName;
	private Integer beginHour;
	private Integer beginMinute;
	private String beginTime;
	private Integer endHour;
	private Integer endMinute;
	private String endTime;
	private Long courseId;
	private String courseName;
	private Long schoolYearId;
	private String schoolYearName;
	private Long termId;
	private String termName;
	private Long groupStudentsClassId;
	private String groupStudentsClassName;
	private Date dateCatchUpCourse;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getTimePeriodId() {
		return timePeriodId;
	}
	public void setTimePeriodId(Integer timePeriodId) {
		this.timePeriodId = timePeriodId;
	}
	public String getTimePeriodDescription() {
		return timePeriodDescription;
	}
	public void setTimePeriodDescription(String timePeriodDescription) {
		this.timePeriodDescription = timePeriodDescription;
	}
	public Integer getWeekdayId() {
		return weekdayId;
	}
	public void setWeekdayId(Integer weekdayId) {
		this.weekdayId = weekdayId;
	}
	public String getWeekdayName() {
		return weekdayName;
	}
	public void setWeekdayName(String weekdayName) {
		this.weekdayName = weekdayName;
	}
	public Integer getBeginHour() {
		return beginHour;
	}
	public void setBeginHour(Integer beginHour) {
		this.beginHour = beginHour;
	}
	public Integer getBeginMinute() {
		return beginMinute;
	}
	public void setBeginMinute(Integer beginMinute) {
		this.beginMinute = beginMinute;
	}
	public Integer getEndHour() {
		return endHour;
	}
	public void setEndHour(Integer endHour) {
		this.endHour = endHour;
	}
	public Integer getEndMinute() {
		return endMinute;
	}
	public void setEndMinute(Integer endMinute) {
		this.endMinute = endMinute;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public Long getSchoolYearId() {
		return schoolYearId;
	}
	public void setSchoolYearId(Long schoolYearId) {
		this.schoolYearId = schoolYearId;
	}
	public String getSchoolYearName() {
		return schoolYearName;
	}
	public void setSchoolYearName(String schoolYearName) {
		this.schoolYearName = schoolYearName;
	}
	public Long getTermId() {
		return termId;
	}
	public void setTermId(Long termId) {
		this.termId = termId;
	}
	public String getTermName() {
		return termName;
	}
	public void setTermName(String termName) {
		this.termName = termName;
	}
	public String getBeginTime() {
		return beginTime;
	}
	public void setBeginTime(String beginTime) {
		this.beginTime = beginTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	
	public Long getGroupStudentsClassId() {
		return groupStudentsClassId;
	}
	public void setGroupStudentsClassId(Long groupStudentsClassId) {
		this.groupStudentsClassId = groupStudentsClassId;
	}
	public String getGroupStudentsClassName() {
		return groupStudentsClassName;
	}
	public void setGroupStudentsClassName(String groupStudentsClassName) {
		this.groupStudentsClassName = groupStudentsClassName;
	}
	public Date getDateCatchUpCourse() {
		return dateCatchUpCourse;
	}
	public void setDateCatchUpCourse(Date dateCatchUpCourse) {
		this.dateCatchUpCourse = dateCatchUpCourse;
	}
	
	
	
}
