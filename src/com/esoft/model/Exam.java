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
@Table(name="EXAM")
public class Exam extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="EXAM_ID")
	private Long id;
	
	@Column(name="NAME")
	private String name;

	@Column(name="EXAM_DATE")
	private Date examDate;

	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID", nullable = true)
	private SchoolYear schoolYear ;

	@ManyToOne
	@JoinColumn(name = "EXAM_TYPE_ID")
	private ExamType examType;
	
	@Column(name="TP_TYPE")
	private String tpType;

	@ManyToOne
	@JoinColumn(name = "TERM_ID")
	private Term term;

	@ManyToOne
	@JoinColumn(name = "COURSE_ID", nullable = true)
	private Course course;


	@Column(name="RATIO")
	private Integer ratio;

	@Column(name ="EVALUATION_TYPE")
	private Short evaluationType=0;
	
	@Column(name ="PUBLISH_MARKS")
	private Short publishMarks=0;
	
	@Column(name ="PUBLISH_EXAM_MARKS")
	private Short publishExamMarks=0;
	

	@Column(name="MAX_MARK")
	private Double maxMark;
	
	@Transient
	private String error;
	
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

	
	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public Date getExamDate() {
		return examDate;
	}

	public void setExamDate(Date examDate) {
		this.examDate = examDate;
	}
	
	public Double getMaxMark() {
		return maxMark;
	}

	public void setMaxMark(Double maxMark) {
		this.maxMark = maxMark;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public Short getEvaluationType() {
		return evaluationType;
	}

	public void setEvaluationType(Short evaluationType) {
		this.evaluationType = evaluationType;
	}

	public boolean getPublishMarks() {
		return publishMarks==1?true:false;
	}

	public void setPublishMarks(boolean publishMark) {
		this.publishMarks =  (short) (publishMark==true?1:0);
	}
	
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	public void setExamType(ExamType examType) {
		this.examType = examType;
	}

	public void setTerm(Term term) {
		this.term = term;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Integer getRatio() {
		return ratio;
	}

	public void setRatio(Integer ratio) {
		this.ratio = ratio;
	}

	public ExamType getExamType() {
		return examType;
	}
	
	public String getTpType() {
		return tpType;
	}

	public void setTpType(String tpType) {
		this.tpType = tpType;
	}

	public Term getTerm() {
		return term;
	}

	public Course getCourse() {
		return course;
	}

	public Short getPublishExamMarks() {
		return publishExamMarks;
	}

	public void setPublishExamMarks(Short publishExamMarks) {
		this.publishExamMarks = publishExamMarks;
	}

	@Override
	public String toString() {
		return "Exam [course=" + course + ", examDate=" + examDate
				+ ", examType=" + examType + ", id=" + id + ", name=" + name
				+ ", ratio=" + ratio + ", term=" + term + "]";
	}
	
}
