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
@Table(name = "PSM_DOCUMENT_PROJET_SOUTENANCE")
public class DocumentProjetSoutenance extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DOCUMENT_PROJET_SOUTENANCE_ID")
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "DOCUMENT_ID", nullable = false)
	private Document document;
	
	@ManyToOne
	@JoinColumn(name = "PROJET_SOUTENANCE_ID", nullable = false)
	private ProjetSoutenance projetSoutenance;

	public DocumentProjetSoutenance() {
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

	public ProjetSoutenance getProjetSoutenance() {
		return projetSoutenance;
	}

	public void setProjetSoutenance(ProjetSoutenance projetSoutenance) {
		this.projetSoutenance = projetSoutenance;
	}

	@Override
	public String toString() {
		return "DocumentProjetSoutenance [id=" + id + ", document=" + document + ", projetSoutenance="
				+ projetSoutenance + "]";
	}

}
