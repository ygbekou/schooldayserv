package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "MARK")
public class Mark extends BaseEntity {

	@Id
	@Column(name = "MARK_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/**
	 * Start These fields are for formation professionnelle
	 */
	@ManyToOne
	@JoinColumn(name = "STUDENT_COURSE_ID", nullable = true)
	private StudentCourse studentCourse;

	@Column(name = "COMMENTS")
	private String comments;

	@Column(name = "MAX_MARK")
	private Double maxMark;

	/**
	 * End These fields are for formation professionnelle
	 */

	@ManyToOne
	@JoinColumn(name = "EXAM_ID")
	private Exam exam;

	@ManyToOne
	@JoinColumn(name = "ENROLLMENT_ID")
	private StudentEnrollment studentEnrollment;

	@Column(name = "MARK")
	private Double mark;

	@ManyToOne
	@JoinColumn(name = "GRADE_ID")
	private Grade grade;

	@Column(name = "APPROVED_BY")
	private Long approvedBy;
	
	@Column(name = "SESSION_TYPE")
	private Short sessionType = 0;

	@Column(name="SOURCE")
	private String source;

	
	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}
	
	public Short getSessionType() {
		return sessionType;
	}

	public void setSessionType(Short sessionType) {
		this.sessionType = sessionType;
	}

	

	public StudentCourse getStudentCourse() {
		return studentCourse;
	}

	public void setStudentCourse(StudentCourse studentCourse) {
		this.studentCourse = studentCourse;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Long getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}

	public Double getMaxMark() {
		return maxMark;
	}

	public void setMaxMark(Double maxMark) {
		this.maxMark = maxMark;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Exam getExam() {
		return exam;
	}

	public void setExam(Exam exam) {
		this.exam = exam;
	}

	public Double getMark() {
		return mark;
	}

	public void setMark(Double mark) {
		this.mark = mark;
	}

	public Grade getGrade() {
		return grade;
	}

	public void setGrade(Grade grade) {
		this.grade = grade;
	}

	public StudentEnrollment getStudentEnrollment() {
		return studentEnrollment;
	}

	public void setStudentEnrollment(StudentEnrollment studentEnrollment) {
		this.studentEnrollment = studentEnrollment;
	}

}
