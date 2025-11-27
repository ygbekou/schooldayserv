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
@Table(name = "PSM_ETAT_PROJET_SOUTENANCE")
public class EtatProjetSoutenance extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ETAT_PROJET_SOUTENANCE_ID")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "ETAT_EVALUATION_ID", nullable = false)
	private EtatEvaluation etatEvaluation;

	public EtatProjetSoutenance() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public EtatEvaluation getEtatEvaluation() {
		return etatEvaluation;
	}

	public void setEtatEvaluation(EtatEvaluation etatEvaluation) {
		this.etatEvaluation = etatEvaluation;
	}

	@Override
	public String toString() {
		return "EtatProjetSoutenance [id=" + id + ", etatEvaluation=" + etatEvaluation + "]";
	}
	
}
