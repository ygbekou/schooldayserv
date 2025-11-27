package com.esoft.model.projetSoutenanceMemoire;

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
@Table(name = "PSM_DOCUMENT")
public class Document extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DOCUMENT_ID")
	protected Long id;
	
	@Column(name = "CODE", nullable = false, unique = true)
	protected String code;
	
	@Column(name = "NOM", nullable = false)
	protected String nom;
	
	@Column(name = "STATUS", nullable = false)
	protected Boolean status;

	public Document() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getNom() {
		return nom;
	}

	public void setLibelle(String nom) {
		this.nom = nom;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Document [id=" + id + ", code=" + code + ", nom=" + nom + ", status=" + status + "]";
	}

}
