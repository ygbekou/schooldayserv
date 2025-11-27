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
import com.esoft.model.User;

@Entity
@Table(name = "PSM_PROJET_SOUTENANCE_EVALUATEUR")
public class ProjetSoutenanceEvaluateur extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PROJET_SOUTENANCE_EVALUATEUR_ID")
	private Long id;
	
	@Column(name = "DATE_AFFECTATION", nullable = false)
	private Date dateAffectation;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = false)
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "PROJET_SOUTENANCE_ID", nullable = false)
	private ProjetSoutenance projetSoutenance;
	
	@Column(name = "STATUS", nullable = false)
	private Boolean status;

	public ProjetSoutenanceEvaluateur() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public Date getDateAffectation() {
		return dateAffectation;
	}

	public void setDateAffectation(Date dateAffectation) {
		this.dateAffectation = dateAffectation;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public ProjetSoutenance getProjetSoutenance() {
		return projetSoutenance;
	}

	public void setProjetSoutenance(ProjetSoutenance projetSoutenance) {
		this.projetSoutenance = projetSoutenance;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "ProjetSoutenanceEvaluateur [id=" + id + ", dateAffectation=" + dateAffectation + ", user=" + user
				+ ", projetSoutenance=" + projetSoutenance + ", status=" + status + "]";
	}

}
