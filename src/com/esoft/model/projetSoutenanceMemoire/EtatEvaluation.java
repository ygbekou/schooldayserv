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
@Table(name = "PSM_ETAT_EVALUATION")
public class EtatEvaluation extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ETAT_EVALUATION_ID")
	protected Long id;
	
	@Column(name = "CODE", nullable = false, unique = true)
	protected String code;
	
	@Column(name = "NOM", nullable = false)
	protected String nom;
	
	@Column(name = "DESCRIPTION", nullable = true)
	protected String description;

	public EtatEvaluation() {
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

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "EtatEvaluation [id=" + id + ", code=" + code + ", nom=" + nom + ", description=" + description + "]";
	}

}
