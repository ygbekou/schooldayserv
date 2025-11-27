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
import javax.persistence.Transient;

@Entity
@Table(name="SENROLLMENT")
public class StudentEnrollment extends BaseEntity {
	
	@Id
	@Column(name="ENROLLMENT_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="COMMENTS")
	private String comments;

	@Column(name="ENROLLMENT_DATE")
	private Date enrollmentDate;

	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = true)
	private Student student;

	@ManyToOne
	@JoinColumn(name = "CLASS_ID", nullable = true)
	private Classe levelClass;
	
	@ManyToOne
	@JoinColumn(name = "TERM_ID", nullable = true)
	private Term term;

	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID", nullable = true)
	private SchoolYear schoolYear;
	
	@Column(name="HAS_SCHOLARSHIP")
	private boolean hasScholarship;
	
	@Transient
	private String error;
	
	//private SchoolYear schoolyear;
	
	public Term getTerm() {
		return term;
	}

	public void setTerm(Term term) {
		this.term = term;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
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

	public Classe getLevelClass() {
		return levelClass;
	}

	public void setLevelClass(Classe levelClass) {
		this.levelClass = levelClass;
	}

	public boolean isHasScholarship() {
		return hasScholarship;
	}

	public void setHasScholarship(boolean hasScholarship) {
		this.hasScholarship = hasScholarship;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}
	
	
	
	

}
