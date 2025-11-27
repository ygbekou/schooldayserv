package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity

@Table(name = "SUBJECT")
public class Subject extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SUBJECT_ID")
	private Long id;

	@Column(name = "CODE")
	private String code;

	@Column(name = "NAME")
	private String name;

	@Column(name = "EXAM")
	private String exam;

	@Column(name = "DURATION")
	private Short duration;

	@Column(name = "PIC")
	private String pic = "subject.jpg";

	@Column(name = "SYLLABUS")
	private String syllabus;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "OBJECTIF")
	private String objectif;
	
	@Column(name="CREDIT")
	private Integer credit;

	@Column(name="COST")
	private Double cost;
	
	@Column(name="COST_ENT")
	private Double costEnt;
	
	public Subject(Long id) {
		this.id = id;
	}
	
	public String getExam() {
		return exam;
	}

	public void setExam(String exam) {
		this.exam = exam;
	}

	public Short getDuration() {
		return duration;
	}

	public void setDuration(Short duration) {
		this.duration = duration;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getObjectif() {
		return objectif;
	}

	public void setObjectif(String objectif) {
		this.objectif = objectif;
	}

	public Subject() {
	}

	public Subject(Subject sub) {
		// TODO Auto-generated constructor stub
		this.name = sub.getName();
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCredit() {
		return credit;
	}

	public void setCredit(Integer credit) {
		this.credit = credit;
	}
	public Double getCost() {
		return cost;
	}

	public void setCost(Double cost) {
		this.cost = cost;
	}

	public Double getCostEnt() {
		return costEnt;
	}

	public void setCostEnt(Double costEnt) {
		this.costEnt = costEnt;
	}

	public String getSyllabus() {
		return syllabus;
	}

	public void setSyllabus(String syllabus) {
		this.syllabus = syllabus;
	}

	@Override
	public String toString() {
		return "Subject [name=" + name + ", subjectId=" + id + ", getCreateDate()=" + getCreateDate()
				+ ", getModDate()=" + getModDate() + ", getModifiedBy()=" + getModifiedBy() + "]";
	}

	

	
}
