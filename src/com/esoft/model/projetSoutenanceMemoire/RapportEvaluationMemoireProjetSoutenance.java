package com.esoft.model.projetSoutenanceMemoire;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "PSM_RAPPORT_EVALUATION_MEMOIRE_PROJET_SOUTENANCE")
public class RapportEvaluationMemoireProjetSoutenance extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "RAPPORT_EVALUATION_MEMOIRE_PROJET_SOUTENANCE_ID")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "RAPPORT_EVALUATION_ID", nullable = false)
	private RapportEvaluation rapportEvaluation;
	
	@ManyToOne
	@JoinColumn(name = "MEMOIRE_PROJET_SOUTENANCE_EVALUATEUR_ID", nullable = false)
	private MemoireProjetSoutenanceEvaluateur memoireProjetSoutenanceEvaluateur;

	public RapportEvaluationMemoireProjetSoutenance() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public RapportEvaluation getRapportEvaluation() {
		return rapportEvaluation;
	}

	public void setRapportEvaluation(RapportEvaluation rapportEvaluation) {
		this.rapportEvaluation = rapportEvaluation;
	}

	public MemoireProjetSoutenanceEvaluateur getMemoireProjetSoutenanceEvaluateur() {
		return memoireProjetSoutenanceEvaluateur;
	}

	public void setMemoireProjetSoutenanceEvaluateur(MemoireProjetSoutenanceEvaluateur memoireProjetSoutenanceEvaluateur) {
		this.memoireProjetSoutenanceEvaluateur = memoireProjetSoutenanceEvaluateur;
	}

	@Override
	public String toString() {
		return "RapportEvaluationMemoireProjetSoutenance [id=" + id + ", rapportEvaluation=" + rapportEvaluation
				+ ", memoireProjetSoutenanceEvaluateur=" + memoireProjetSoutenanceEvaluateur + "]";
	}

}
