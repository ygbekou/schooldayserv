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
@Table(name = "PSM_DOCUMENT_RAPPORT_EVALUATION_PROJET_SOUTENANCE")
public class DocumentRapportEvaluationProjetSoutenance extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DOCUMENT_RAPPORT_EVALUATION_PROJET_SOUTENANCE_ID")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "DOCUMENT_ID", nullable = false)
	private Document document;
	
	@ManyToOne
	@JoinColumn(name = "RAPPORT_EVALUATION_PROJET_SOUTENANCE_ID", nullable = false)
	private RapportEvaluationProjetSoutenance rapportEvaluationProjetSoutenance;

	public DocumentRapportEvaluationProjetSoutenance() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public Document getDocument() {
		return document;
	}

	public void setDocument(Document document) {
		this.document = document;
	}

	public RapportEvaluationProjetSoutenance getRapportEvaluationProjetSoutenance() {
		return rapportEvaluationProjetSoutenance;
	}

	public void setRapportEvaluationProjetSoutenance(RapportEvaluationProjetSoutenance rapportEvaluationProjetSoutenance) {
		this.rapportEvaluationProjetSoutenance = rapportEvaluationProjetSoutenance;
	}

	@Override
	public String toString() {
		return "DocumentRapportEvaluationProjetSoutenance [id=" + id + ", document=" + document
				+ ", rapportEvaluationProjetSoutenance=" + rapportEvaluationProjetSoutenance + "]";
	}

}
