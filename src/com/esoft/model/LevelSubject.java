package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="LEVEL_SUBJECT")
public class LevelSubject extends BaseEntity {
	
	@Id
	@Column(name="LEVEL_SUBJECT_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "COURSE_NUMBER_HOURS")
	private Integer courseNumberHours;
	
	@Column(name = "TP_NUMBER_HOURS")
	private Integer tpNumberHours;
	
	@Column(name = "PERSONNAL_NUMBER_HOURS")
	private Integer personnalNumberHours;

	@ManyToOne
	@JoinColumn(name = "LEVEL_ID", nullable = true)
	private Level level;

	@ManyToOne
	@JoinColumn(name = "SUBJECT_ID", nullable = true)
	private Subject subject;

	@ManyToOne
	@JoinColumn(name = "TERM_ID", nullable = true)
	private Term term;	
	
	@Column(name = "STATUS") // 1 = activé, 0 = désactivé
	private Boolean status;
	
	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Term getTerm() {
		return term;
	}

	public void setTerm(Term term) {
		this.term = term;
	}

	public LevelSubject(){}
 
	@Override
	public Long getId() {
		return id;
	}
 

	public void setId(Long id) {
		this.id = id;
	}
 

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	public Integer getCourseNumberHours() {
		return courseNumberHours;
	}

	public void setCourseNumberHours(Integer courseNumberHours) {
		this.courseNumberHours = courseNumberHours;
	}

	public Integer getTpNumberHours() {
		return tpNumberHours;
	}

	public void setTpNumberHours(Integer tpNumberHours) {
		this.tpNumberHours = tpNumberHours;
	}

	public Integer getPersonnalNumberHours() {
		return personnalNumberHours;
	}

	public void setPersonnalNumberHours(Integer personnalNumberHours) {
		this.personnalNumberHours = personnalNumberHours;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}
	
	
 
}
