package com.esoft.model;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "COURSE")
public class Course extends BaseEntity implements Comparable<Object>, Serializable {

	@Id
	@Column(name = "COURSE_ID")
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
	private Classe classe;

	@ManyToOne
	@JoinColumn(name = "TERM_ID", nullable = true)
	private Term term;

	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID", nullable = true)
	private SchoolYear schoolYear;

	@Column(name = "BEGIN_DATE")
	private Date beginDate;

	@Column(name = "END_DATE")
	private Date endDate;
	
	@ManyToOne
	@JoinColumn(name = "COURSE_GROUPE_CODE_ID", nullable = true)
	private CourseGroupeCode courseGroupeCode;

	@Column(name = "CREDIT")
	private Integer credit;

	@Column(name = "CREDIT_UNIT_PRICE")
	private Integer creditUnitPrice;

	@Transient
	private String courseGroupDesc;

	@Column(name = "MAX_MARK")
	private Double maxMark;

	@Column(name = "DUE_DATE")
	private Date dueDate;

	@Column(name = "STATUS")
	private Short status = 0;
	
	@Column(name = "IS_SAISIE_HEURES_COURS")
	private Boolean isSaisieHeuresCours;

	@Column(name = "SESSION_TYPE")
	private Short sessionType = 0;
	
	// 1 : Vérifié pour le retard 2: Verifier pour absence
	@Column(name = "TEACHER_DELAY_CHECK")
	private Short teacherDelayCheck;
	
	public Short getSessionType() {
		return sessionType;
	}

	public void setSessionType(Short sessionType) {
		this.sessionType = sessionType;
	}

	@Transient
	public String getSessionTypeDesc() {
		if(this.sessionType == (short)0) {
			return "Normale";
		}else if (this.sessionType == (short)1) {
			return "Rattrapage";
		} else if (this.sessionType == (short)2) {
			return "Rattrapage spécial";
		}else {
			return "";
		}
		//return (this.sessionType == (short)0 ? "Normale" : "Rattrapage");
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public Course() {
	}

	public Course(Long id) {
		this.id = id;
	}

	public Term getTerm() {
		return term;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public void setTerm(Term term) {
		this.term = term;
	}

	public Integer getCredit() {
		return credit;
	}

	public void setCredit(Integer credit) {
		this.credit = credit;
	}

	@Column(name = "COST")
	private BigDecimal cost;

	@Column(name="COST_ENT")
	private Double costEnt;
	
	@Column(name = "DURATION")
	private Short duration;

	public Short getDuration() {
		return duration;
	}

	public void setDuration(Short duration) {
		this.duration = duration;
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

	public Classe getClasse() {
		return classe;
	}

	public void setClasse(Classe classe) {
		this.classe = classe;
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

	
	public CourseGroupeCode getCourseGroupeCode() {
		return courseGroupeCode;
	}

	public void setCourseGroupeCode(CourseGroupeCode courseGroupeCode) {
		this.courseGroupeCode = courseGroupeCode;
	}
	
	public String getCourseGroupDesc() {
		return courseGroupDesc;
	}

	public void setCourseGroupDesc(String courseGroupDesc) {
		this.courseGroupDesc = courseGroupDesc;
	}

	public BigDecimal getCost() {
		return cost;
	}

	public void setCost(BigDecimal cost) {
		this.cost = cost;
	}

	public Integer getCreditUnitPrice() {
		return creditUnitPrice;
	}

	public void setCreditUnitPrice(Integer creditUnitPrice) {
		this.creditUnitPrice = creditUnitPrice;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	
	

	public Double getCostEnt() {
		return costEnt;
	}

	public void setCostEnt(Double costEnt) {
		this.costEnt = costEnt;
	}

	public Boolean getIsSaisieHeuresCours() {
		return isSaisieHeuresCours;
	}

	public void setIsSaisieHeuresCours(Boolean isSaisieHeuresCours) {
		this.isSaisieHeuresCours = isSaisieHeuresCours;
	}

	@Override
	public int compareTo(Object obj) {
		Course aC = (Course) obj;
		return this.getBeginDate() != null && aC.getBeginDate() != null && this.getBeginDate().after(aC.getBeginDate())
				? 1
				: -1;
	}

	public Short getTeacherDelayCheck() {
		return teacherDelayCheck;
	}

	public void setTeacherDelayCheck(Short teacherDelayCheck) {
		this.teacherDelayCheck = teacherDelayCheck;
	}
	
}
