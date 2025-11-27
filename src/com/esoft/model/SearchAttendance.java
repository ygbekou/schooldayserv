package com.esoft.model;

import java.util.Date;

public class SearchAttendance {
	
	
	private Long id;
	private Classe classe;
	private Term term;
	private SchoolYear schoolyear;
	private Subject subject;
	private Long status;
	private Date beginDate;
	private Date endDate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Classe getClasse() {
		return classe;
	}
	public void setClasse(Classe classe) {
		this.classe = classe;
	}
	public Term getTerm() {
		return term;
	}
	public void setTerm(Term term) {
		this.term = term;
	}
	public SchoolYear getSchoolyear() {
		return schoolyear;
	}
	public void setSchoolyear(SchoolYear schoolyear) {
		this.schoolyear = schoolyear;
	}
	public Subject getSubject() {
		return subject;
	}
	public void setSubject(Subject subject) {
		this.subject = subject;
	}
	public Long getStatus() {
		return status;
	}
	public void setStatus(Long status) {
		this.status = status;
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
	
	@Override
	public String toString() {
		return "SearchAttendance [id=" + id + ", classe=" + classe + ", term=" + term + ", schoolyear=" + schoolyear
				+ ", subject=" + subject + ", status=" + status + ", beginDate=" + beginDate + ", endDate=" + endDate
				+ "]";
	}
	
	
	
	
	
	
	
}
