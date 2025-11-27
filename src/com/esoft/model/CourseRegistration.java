package com.esoft.model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn; 
import javax.persistence.OneToOne;
import javax.persistence.Table; 

@Entity
@Table(name = "COURSE_REGISTRATION")
public class CourseRegistration extends BaseEntity implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "COURSE_REGISTRATION_ID", unique = true, nullable = false)
	private Long id;

	@Column(name = "COMMENTS")
	private String comments; 

	@OneToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;

	@OneToOne
	@JoinColumn(name = "COURSE_ID", nullable = true)
	private Course course;

	// 0-pending, 1-approved, 2-rejected
	@Column(name = "STATUS")
	private Short status = 0;

	public CourseRegistration() {
	}

	public CourseRegistration(Long id) {
		this.id = id;
	}

	public CourseRegistration(User user2) {
		this.user = user2;
	}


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

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

}
