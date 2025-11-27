package com.esoft.model;

import java.io.Serializable;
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
@Table(name="TESTIMONY")
public class Testimony extends BaseEntity implements Comparable<Object>, Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="TESTIMONY_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user ;
	
	@ManyToOne
	@JoinColumn(name = "TEACHER_ID", nullable = true)
	private Teacher teacher ;
	
	@ManyToOne
	@JoinColumn(name = "APPROVED_BY", nullable = true)
	private User approvedBy ;
	
	@Column(name="COMMENTS")
	private String comments;

	@Column(name="TESTIMONY_DATE")
	private Date testimonyDate;
		
	@Column(name="RANK")
	private Long rank;
	
	@Column(name="STATUS")
	private Short status=1;

	@Override
	public int compareTo(Object obj) { 
		Testimony aTesty = (Testimony)obj;
		return this.rank<aTesty.getRank()?1:this.rank>aTesty.getRank()?-1:0;
	}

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

	public Date getTestimonyDate() {
		return testimonyDate;
	}

	public void setTestimonyDate(Date testimonyDate) {
		this.testimonyDate = testimonyDate;
	}

	public Long getRank() {
		return rank;
	}

	public void setRank(Long rank) {
		this.rank = rank;
	}

	public boolean getStatus() {
		return status == 1 ? true : false;
	}

	public void setStatus(boolean status) {
		this.status = (short) (status == true ? 1 : 0);
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}

	public User getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(User approvedBy) {
		this.approvedBy = approvedBy;
	}
}
