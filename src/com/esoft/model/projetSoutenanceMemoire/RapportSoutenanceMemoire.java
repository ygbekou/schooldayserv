package com.esoft.model.projetSoutenanceMemoire;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "PSM_RAPPORT_SOUTENANCE_MEMOIRE")
public class RapportSoutenanceMemoire extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "RAPPORT_EVALUATION_PROJET_SOUTENANCE_ID")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "RAPPORT_EVALUATION_ID", nullable = false)
	private RapportEvaluation rapportEvaluation;
	
	@OneToOne
	@JoinColumn(name = "SOUTENANCE_MEMOIRE_ID", nullable = false)
	private SoutenanceMemoire soutenanceMemoire;

	public RapportSoutenanceMemoire() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public SoutenanceMemoire getSoutenanceMemoire() {
		return soutenanceMemoire;
	}

	public void setSoutenanceMemoire(SoutenanceMemoire soutenanceMemoire) {
		this.soutenanceMemoire = soutenanceMemoire;
	}

	public RapportEvaluation getRapportEvaluation() {
		return rapportEvaluation;
	}

	public void setRapportEvaluation(RapportEvaluation rapportEvaluation) {
		this.rapportEvaluation = rapportEvaluation;
	}

	@Override
	public String toString() {
		return "RapportSoutenanceMemoire [id=" + id + ", rapportEvaluation=" + rapportEvaluation
				+ ", soutenanceMemoire=" + soutenanceMemoire + "]";
	}

}
