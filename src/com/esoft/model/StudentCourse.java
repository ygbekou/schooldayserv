package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="STUDENT_COURSE")
public class StudentCourse extends BaseEntity {
	
	@Id
	@Column(name="STUDENT_COURSE_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 

	@Column(name="ENROLLMENT_DATE")
	private Date enrollmentDate;

	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = true)
	private Student student;

	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID", nullable = true)
	private SchoolYear schoolYear;

	@ManyToOne
	@JoinColumn(name = "TERM_ID", nullable = true)
	private Term term;

	
	@ManyToOne
	@JoinColumn(name = "COURSE_ID", nullable = true)
	private Course course; 
	
	/**
	 * 0= new, 1 approved, 2 retracted
	 */
	@Column(name="STATUS")
	private Short status=0;
	
	
	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
 
	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public Term getTerm() {
		return term;
	}

	public void setTerm(Term term) {
		this.term = term;
	}

	public Date getEnrollmentDate() {
		return enrollmentDate;
	}

	public void setEnrollmentDate(Date enrollmentDate) {
		this.enrollmentDate = enrollmentDate;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

 
}
