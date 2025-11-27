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
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name="TERM")
public class Term extends BaseEntity implements Comparable<Object>, Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TERM_ID") 
	private Long id;

	@ManyToOne
	@JoinColumn(name = "TERM_GROUP_ID")
	private TermGroup termGroup;
	
	@ManyToOne
	@JoinColumn(name = "SEMESTRE_GROUP_ID")
	private SemestreGroup semestreGroup;

	@Column(name = "NAME")
	private String name; 
	
	@Column(name = "SHOW_FINAL_RANK")
	private String showFinalRank;
	
	@Column(name = "START_DATE")
	private Date startDate;

	@Column(name = "END_DATE")
	private Date endDate;
	
	@Column(name="CODE")
	private String code;

	
	@Column(name="RANK")
	private Integer rank;
	
	@Column(name="DESCRIPTION")
	private String description;	
 
	public Integer getRank() {
		return rank;
	}
	public void setRank(Integer rank) {
		this.rank = rank;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public Term(){}
	public Term(Term term) {
		// TODO Auto-generated constructor stub
		this.name=term.getName();
	}

	public Term(Long id) {
		this.id = id;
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
	public boolean getShowFinalRank() {
		return "1".equals(showFinalRank) ? true : false;
	}
	public void setShowFinalRank(boolean showFinalRank) {
		this.showFinalRank = (showFinalRank == true ? "1" : "0");
	}
	public TermGroup getTermGroup() {
		return termGroup;
	}
	public void setTermGroup(TermGroup termGroup) {
		this.termGroup = termGroup;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	public SemestreGroup getSemestreGroup() {
		return semestreGroup;
	}
	public void setSemestreGroup(SemestreGroup semestreGroup) {
		this.semestreGroup = semestreGroup;
	}
	@Override
	public int compareTo(Object obj) { 
		Term aTerm = (Term) obj;
		return 0;
	}

}
