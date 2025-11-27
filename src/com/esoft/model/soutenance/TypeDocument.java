package com.esoft.model.soutenance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;


@Entity
@Table(name = "TYPE_DOCUMENT")
public class TypeDocument extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TYPE_DOCUMENT_ID", unique = true)
	private Long id;
    
    @Column(name = "LIBELLE")
    private String libelle;
    
	public TypeDocument() {
	}

	public TypeDocument(String libelle) {
		super();
		this.libelle = libelle;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLibelle() {
		return libelle;
	}

	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	
	

}
