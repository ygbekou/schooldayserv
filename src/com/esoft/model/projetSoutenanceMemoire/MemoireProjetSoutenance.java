package com.esoft.model.projetSoutenanceMemoire;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "PSM_MEMOIRE_PROJET_SOUTENANCE")
public class MemoireProjetSoutenance extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "MEMOIRE_PROJET_SOUTENANCE_ID")
	private Long id;
	
	@Column(name = "CODE", nullable = false, unique = true)
	private String code;
	
	@Column(name = "DATE_DEPOT", nullable = false)
	private Date dateDepot;
	
	@Column(name = "DESCRIPTION", nullable = true)
	private String description;
	
	@Column(name = "STATUT", nullable = false)
	private Boolean statut;
	
	@ManyToOne
	@JoinColumn(name = "PROJET_SOUTENANCE_ID", nullable = false)
	private ProjetSoutenance ProjetSoutenance;

	public MemoireProjetSoutenance() {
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

	public Date getDateDepot() {
		return dateDepot;
	}

	public void setDateDepot(Date dateDepot) {
		this.dateDepot = dateDepot;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Boolean getStatut() {
		return statut;
	}

	public void setStatut(Boolean statut) {
		this.statut = statut;
	}

	@Override
	public String toString() {
		return "MemoireProjetSoutenance [id=" + id + ", code=" + code + ", dateDepot=" + dateDepot + ", description="
				+ description + ", statut=" + statut + "]";
	}

}
