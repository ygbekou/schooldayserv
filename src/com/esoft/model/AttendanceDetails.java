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


@Entity
@Table(name="ATTENDANCE_DETAILS")
public class AttendanceDetails extends BaseEntity {
	
	@Id
	@Column(name="ATTENDANCE_DETAILS_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="TEACHER_ID")
	private Long teacherId;
	
	@Column(name="STUDENT_ID")
	private Long studentId;
	
	@Column(name="TIME_PERIOD_ID")
	private Long timePeriodeId;
	
	@Column(name="CLASS_ID")
	private Long classId;
	
	@Column(name="CYCLE_ID")
	private Long cycleId;
	
	@Column(name="COURSE_ID")
	private Long courseId;
	
	@Column(name="USER_ID")
	private Long userId;
	
	@Column(name="FATHER_ID")
	private Long fatherId;
	
	@Column(name="MOTHER_ID")
	private Long motherId;
	
	@Column(name="TUTOR_ID")
	private Long tutorId;
	
	@Column(name="EST_PRESENT")
	private Long estPresent; // 0 = absent, 1 = présent
	
	@ManyToOne
	@JoinColumn(name = "ATTENDANCE_ID")
	private Attendance attendance;
	
	
	@Column(name="LAST_NAME")
	private String lastName;
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="SEX")
	private String sex;

	@Column(name="CLASS_NAME")
	private String sclass;
	
	@Column(name="STATUS")
	private int status;
	
	@Transient
	private boolean isPresent;
	
	@Transient
	private String stContact;
	
	@Transient
	private String parContact;
	
	@Transient
	private Long attendanceId;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Long getTimePeriodeId() {
		return timePeriodeId;
	}

	public void setTimePeriodeId(Long timePeriodeId) {
		this.timePeriodeId = timePeriodeId;
	}

	public Long getClassId() {
		return classId;
	}

	public void setClassId(Long classId) {
		this.classId = classId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getEstPresent() {
		return estPresent;
	}

	public void setEstPresent(Long estPresent) {
		this.estPresent = estPresent;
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

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public Attendance getAttendance() {
		return attendance;
	}

	public void setAttendance(Attendance attendance) {
		this.attendance = attendance;
	}

	public String getSclass() {
		return sclass;
	}

	public void setSclass(String sclass) {
		this.sclass = sclass;
	}
	
	public Long getCycleId() {
		return cycleId;
	}

	public void setCycleId(Long cycleId) {
		this.cycleId = cycleId;
	}

	public boolean isPresent() {
		return isPresent;
	}

	public void setPresent(boolean isPresent) {
		this.isPresent = isPresent;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getFatherId() {
		return fatherId;
	}

	public void setFatherId(Long fatherId) {
		this.fatherId = fatherId;
	}

	public Long getMotherId() {
		return motherId;
	}

	public void setMotherId(Long motherId) {
		this.motherId = motherId;
	}

	public Long getAttendanceId() {
		return attendanceId;
	}

	public void setAttendanceId(Long attendanceId) {
		this.attendanceId = attendanceId;
	}

	public String getStContact() {
		return stContact;
	}

	public void setStContact(String stContact) {
		this.stContact = stContact;
	}

	public String getParContact() {
		return parContact;
	}

	public void setParContact(String parContact) {
		this.parContact = parContact;
	}
	

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
	

	public Long getTutorId() {
		return tutorId;
	}

	public void setTutorId(Long tutorId) {
		this.tutorId = tutorId;
	}

	@Override
	public String toString() {
		return "AttendanceDetails [id=" + id + ", teacherId=" + teacherId + ", studentId=" + studentId
				+ ", timePeriodeId=" + timePeriodeId + ", classId=" + classId + ", cycleId=" + cycleId + ", courseId="
				+ courseId + ", userId=" + userId + ", fatherId=" + fatherId + ", motherId=" + motherId + ", tutorId="
				+ tutorId + ", estPresent=" + estPresent + ", attendance=" + attendance + ", lastName=" + lastName
				+ ", firstName=" + firstName + ", sex=" + sex + ", sclass=" + sclass + ", status=" + status
				+ ", isPresent=" + isPresent + ", stContact=" + stContact + ", parContact=" + parContact
				+ ", attendanceId=" + attendanceId + "]";
	}

	
		
	
}
