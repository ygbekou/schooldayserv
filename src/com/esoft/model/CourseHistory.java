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
@Table(name="COURSE_HISTORY")
public class CourseHistory extends BaseEntity {
	
	@Id
	@Column(name="COURSE_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;


	@ManyToOne
	@JoinColumn(name = "SUBJECT_ID", nullable = true)
	private Subject subject;


	@ManyToOne
	@JoinColumn(name = "TEACHER_ID", nullable = true)
	private Teacher teacher;


	@ManyToOne
	@JoinColumn(name = "CLASS_ID", nullable = true)
	private Classe levelClass;

	@Column(name = "BEGIN_DATE")
	private Date beginDate;
	
	@Column(name = "END_DATE")
	private Date endDate;
	

	@Column(name="MAX_MARK")
	private Double maxMark;
	
	public CourseHistory(){}
	public CourseHistory(Course course) {
		this.beginDate=course.getBeginDate();
		this.endDate=course.getEndDate();
		this.maxMark=course.getMaxMark();
		this.levelClass= course.getClasse();
		this.subject=course.getSubject();
		this.teacher=course.getTeacher();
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

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Classe getLevelClass() {
		return levelClass;
	}

	public void setLevelClass(Classe levelClass) {
		this.levelClass = levelClass;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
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
}
