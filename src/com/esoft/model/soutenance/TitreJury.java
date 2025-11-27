package com.esoft.model.soutenance;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;


/**
 * @author davibil
 */

@Entity
@Table(name = "TITRE_JURY")
public class TitreJury extends BaseEntity {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TYPE_JURY_ID", unique = true, nullable = true)
	private Long id;
    
    @Column(name = "LIBELLE")
    private String libelle;
    
	public TitreJury() {
	}

	public TitreJury(String libelle) {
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
