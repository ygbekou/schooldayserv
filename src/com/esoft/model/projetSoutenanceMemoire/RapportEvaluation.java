package com.esoft.model.projetSoutenanceMemoire;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
//import javax.persistence.Inheritance;
//import javax.persistence.InheritanceType;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
//@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "PSM_RAPPORT_EVALUATION")
public class RapportEvaluation extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "RAPPORT_EVALUATION_ID")
	protected Long id;
	
	@Column(name = "CODE", nullable = false, unique = true)
	protected String code;
	
	@Column(name = "OBSERVATIONS", nullable = true)
	protected String observations;
	
	@Column(name = "DATE_RAPPORT", nullable = false)
	protected Date dateRapport;
	
	@Column(name = "STATUS", nullable = false)
	protected Boolean status;

	public RapportEvaluation() {
		super();
		// TODO Auto-generated constructor stub
	}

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

	public String getObservations() {
		return observations;
	}

	public void setObservations(String observations) {
		this.observations = observations;
	}

	public Date getDateRapport() {
		return dateRapport;
	}

	public void setDateRapport(Date dateRapport) {
		this.dateRapport = dateRapport;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "RapportEvaluation [id=" + id + ", code=" + code + ", observations=" + observations + ", dateRapport="
				+ dateRapport + ", status=" + status + "]";
	}

}
