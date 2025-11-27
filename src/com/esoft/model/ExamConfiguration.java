package com.esoft.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="EXAM_CONFIGURATION")
public class ExamConfiguration extends BaseEntity implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="EXAM_CONFIGURATION_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="SCHOOLYEAR_ID")
	private SchoolYear schoolYear;
	
	@ManyToOne
	@JoinColumn(name = "EXAM_TYPE_ID")
	private ExamType examType;
	
	@Column(name="NUMBER_OF_EXAMS")
	private int numberOfExams;

	public ExamConfiguration(Long id, SchoolYear schoolYear, ExamType examType, int numberOfExams) {
		super();
		this.id = id;
		this.schoolYear = schoolYear;
		this.examType = examType;
		this.numberOfExams = numberOfExams;
	}
	
	public ExamConfiguration() {}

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

	public ExamType getExamType() {
		return examType;
	}

	public void setExamType(ExamType examType) {
		this.examType = examType;
	}

	public int getNumberOfExams() {
		return numberOfExams;
	}

	public void setNumberOfExams(int numberOfExams) {
		this.numberOfExams = numberOfExams;
	}
	
}
