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

import com.esoft.vo.SyllabusVO; 

@Entity
@Table(name="SYLLABUS")
public class Syllabus extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SYLLABUS_ID")
	private Long id;
	
	@Column(name = "COMMENTS")
	private String comments;
	
	@Column(name = "SYLLABUS_DATE")
	private Date syllabusDate;

	@ManyToOne
	@JoinColumn(name = "COURSE_TOPIC_ID")
	private CourseTopic courseTopic;

	@ManyToOne
	@JoinColumn(name = "COURSE_ID")
	private Course course;
	
	@Column(name="STATUS")
	private Short status=1;
	
	@Column(name="DELEG_STATUS")
	private Short delegStatus=0;
	
	public Syllabus(){}
 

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

	public Date getSyllabusDate() {
		return syllabusDate;
	}

	public void setSyllabusDate(Date syllabusDate) {
		this.syllabusDate = syllabusDate;
	}

	public CourseTopic getCourseTopic() {
		return courseTopic;
	}

	public void setCourseTopic(CourseTopic courseTopic) {
		this.courseTopic = courseTopic;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}


	public Short getDelegStatus() {
		return delegStatus;
	}


	public void setDelegStatus(Short delegStatus) {
		this.delegStatus = delegStatus;
	}
	
}
