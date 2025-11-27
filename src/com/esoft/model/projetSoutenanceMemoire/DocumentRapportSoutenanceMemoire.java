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
@Table(name = "PSM_DOCUMENT_RAPPORT_SOUTENANCE_MEMOIRE")
public class DocumentRapportSoutenanceMemoire extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DOCUMENT_RAPPORT_SOUTENANCE_MEMOIRE_ID")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "DOCUMENT_ID", nullable = false)
	private Document document;
	
	@OneToOne
	@JoinColumn(name = "RAPPORT_SOUTENANCE_MEMOIRE_ID", nullable = false)
	private RapportSoutenanceMemoire rapportSoutenanceMemoire;

	public DocumentRapportSoutenanceMemoire() {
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

	public RapportSoutenanceMemoire getRapportSoutenanceMemoire() {
		return rapportSoutenanceMemoire;
	}

	public void setRapportSoutenanceMemoire(RapportSoutenanceMemoire rapportSoutenanceMemoire) {
		this.rapportSoutenanceMemoire = rapportSoutenanceMemoire;
	}

	@Override
	public String toString() {
		return "DocumentRapportSoutenanceMemoire [id=" + id + ", document=" + document + ", rapportSoutenanceMemoire="
				+ rapportSoutenanceMemoire + "]";
	}

}
