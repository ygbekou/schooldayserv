package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Table
@Entity(name = "CLOSE_SEMESTRE_GROUP")
public class CloseSemestreGroup extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CLOSE_SEMESTRE_GROUP_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "SEMESTRE_GROUP_ID")
	private SemestreGroup semestreGroup;
	
	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID")
	private SchoolYear schoolYear;
	
	@ManyToOne
	@JoinColumn(name = "CYCLE_ID")
	private Cycle cycle;
	
	@Transient
	private String error;

	public CloseSemestreGroup() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public SemestreGroup getSemestreGroup() {
		return semestreGroup;
	}

	public void setSemestreGroup(SemestreGroup semestreGroup) {
		this.semestreGroup = semestreGroup;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public Cycle getCycle() {
		return cycle;
	}

	public void setCycle(Cycle cycle) {
		this.cycle = cycle;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	@Override
	public String toString() {
		return "CloseSemestreGroup [id=" + id + ", semestreGroup=" + semestreGroup + ", schoolYear=" + schoolYear
				+ ", cycle=" + cycle + "]";
	}
}
