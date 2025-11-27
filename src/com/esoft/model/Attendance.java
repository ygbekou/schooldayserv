package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="ATTENDANCE")
public class Attendance extends BaseEntity {
	
	@Id
	@Column(name="ATTENDANCE_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="COURSE_ID")
	private Long courseId;
	
	@Column(name="SUBJECT_ID")
	private Long subjectId;
	
	@Column(name="TIME_PERIOD_ID")
	private Long timePeriodeId;

	@Column(name="SUBJECT_NAME")
	private String subjectName;
	
	@Column(name="SUBJECT_CODE")
	private String subjectCode;

	@Column(name="TEACHER_ID")
	private Long teacherId;
	
	@Column(name="BEGIN_HOUR")
	private Integer beginHour;
	
	@Column(name="BEGIN_MINUTE")
	private Integer beginMinute;
	
	@Column(name="END_HOUR")
	private Integer endHour;
	
	@Column(name="END_MINUTE")
	private Integer endMinute;
	
	@Column(name="ATTENDANCE_DONE") // O = appel non fait 1 = appel est fait
	private Byte attendanceDone;
	
	@Column(name="WEEKDAY_NAME")
	private String weekDayName;
	
	
	@Transient
	private String description;
	
	@Transient
	private String descBeginHour;
	
	@Transient
	private String descEndHour;
	
	@Transient
	private String lastName;
	
	@Transient
	private String firstName;
	
	@Transient
	private String descCreateDate;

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

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getSubjectCode() {
		return subjectCode;
	}

	public void setSubjectCode(String subjectCode) {
		this.subjectCode = subjectCode;
	}

	public Long getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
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

	public String getWeekDayName() {
		return weekDayName;
	}

	public void setWeekDayName(String weekDayName) {
		this.weekDayName = weekDayName;
	}

	public Long getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(Long subjectId) {
		this.subjectId = subjectId;
	}

	public Long getTimePeriodeId() {
		return timePeriodeId;
	}

	public void setTimePeriodeId(Long timePeriodeId) {
		this.timePeriodeId = timePeriodeId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Byte getAttendanceDone() {
		return attendanceDone;
	}

	public void setAttendanceDone(Byte attendanceDone) {
		this.attendanceDone = attendanceDone;
	}

	public String getDescBeginHour() {
		return descBeginHour;
	}

	public void setDescBeginHour(String descBeginHour) {
		this.descBeginHour = descBeginHour;
	}

	public String getDescEndHour() {
		return descEndHour;
	}

	public void setDescEndHour(String descEndHour) {
		this.descEndHour = descEndHour;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getDescCreateDate() {
		return descCreateDate;
	}

	public void setDescCreateDate(String descCreateDate) {
		this.descCreateDate = descCreateDate;
	}
	
	
}
