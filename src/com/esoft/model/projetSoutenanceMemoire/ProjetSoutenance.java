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
@Table(name = "PSM_PROJET_SOUTENANCE")
public class ProjetSoutenance extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PROJET_SOUTENANCE_ID")
	private Long id;
	
	@Column(name = "CODE", nullable = false, unique = true)
	private String code;
	
	@Column(name = "THEME", nullable = false)
	private String theme;
	
	@Column(name = "DATE_DEPOT", nullable = false)
	private Date dateDepot;
	
	@Column(name = "DESCRIPTION", nullable = true)
	private String description;
	
	@Column(name = "STATUS", nullable = false)
	private Boolean status;
	
	@ManyToOne
	@JoinColumn(name = "ETAT_PROJET_SOUTENANCE_ID", nullable = false)
	private EtatProjetSoutenance etatProjetSoutenance;

	public ProjetSoutenance() {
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

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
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

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "ProjetSoutenance [id=" + id + ", code=" + code + ", theme=" + theme + ", dateDepot=" + dateDepot
				+ ", description=" + description + ", status=" + status + "]";
	}

}
