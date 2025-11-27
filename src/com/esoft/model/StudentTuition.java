package com.esoft.model;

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

@Entity
@Table(name="STUDENT_TUITION")
public class StudentTuition extends BaseEntity {
	
	@Id
	@Column(name="STUDENT_TUITION_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = true)
	private Student student;


	@OneToOne
	@JoinColumn(name = "TUITION_ID", nullable = true)
	private Tuition tuition;

	@OneToOne
	@JoinColumn(name = "STUDENT_COURSE_ID", nullable = true)
	private StudentCourse studentCourse;
	
	@Column(name="LAST_REMIND_DATE")
	private Date lastRemindDate;
	
	@Column(name="KIOSK_REMIND_DATE")
	private Date kioskRemindDate;
	
	@Column(name="REMIND_COUNT")
	private Integer remondCount;
	
	@Column(name="REMIND_METHOD")
	private String remindMethod;
	
	@OneToOne
	@JoinColumn(name = "SENROLLMENT_ID", nullable = true)
	private StudentEnrollment sEnrollment;
	
	// Si la tranche de paiment est active ou pas
	@Column(name = "ENABLE")
	private Boolean enable;
	
	public Date getKioskRemindDate() {
		return kioskRemindDate;
	}

	public void setKioskRemindDate(Date kioskRemindDate) {
		this.kioskRemindDate = kioskRemindDate;
	}

	public Date getLastRemindDate() {
		return lastRemindDate;
	}

	public void setLastRemindDate(Date lastRemindDate) {
		this.lastRemindDate = lastRemindDate;
	}

	public Integer getRemondCount() {
		return remondCount;
	}

	public void setRemondCount(Integer remondCount) {
		this.remondCount = remondCount;
	}

	public String getRemindMethod() {
		return remindMethod;
	}

	public void setRemindMethod(String remindMethod) {
		this.remindMethod = remindMethod;
	}

	public StudentTuition() {}

	public StudentTuition(StudentCourse studentCourse) {
		this.setStudent(studentCourse.getStudent());
		this.setStudentCourse(studentCourse);
	}
	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Student getStudent() {
		return student;
	}


	public void setStudent(Student student) {
		this.student = student;
	}


	public Tuition getTuition() {
		return tuition;
	}


	public void setTuition(Tuition tuition) {
		this.tuition = tuition;
	}

	public StudentCourse getStudentCourse() {
		return studentCourse;
	}

	public void setStudentCourse(StudentCourse studentCourse) {
		this.studentCourse = studentCourse;
	}

	public StudentEnrollment getsEnrollment() {
		return sEnrollment;
	}

	public void setsEnrollment(StudentEnrollment sEnrollment) {
		this.sEnrollment = sEnrollment;
	}

	public Boolean getEnable() {
		return enable;
	}

	public void setEnable(Boolean enable) {
		this.enable = enable;
	}

}
