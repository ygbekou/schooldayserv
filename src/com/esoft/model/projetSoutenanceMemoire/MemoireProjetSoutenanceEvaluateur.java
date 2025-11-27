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
@Table(name = "PSM_MEMOIRE_PROJET_SOUTENANCE_EVALUATEUR")
public class MemoireProjetSoutenanceEvaluateur extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "MEMOIRE_PROJET_SOUTENANCE_EVALUATEUR_ID")
	private Long id;
	
	@Column(name = "DATE_AFFECTATION", nullable = false)
	private Date dateAffectation;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = false)
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "MEMOIRE_PROJET_SOUTENANCE_ID", nullable = false)
	private MemoireProjetSoutenance memoireProjetSoutenanceMemoire;
	
	@Column(name = "STATUT", nullable = false)
	private Boolean statut;

	public MemoireProjetSoutenanceEvaluateur() {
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

	public MemoireProjetSoutenance getMemoireProjetSoutenanceMemoire() {
		return memoireProjetSoutenanceMemoire;
	}

	public void setMemoireProjetSoutenanceMemoire(MemoireProjetSoutenance memoireProjetSoutenanceMemoire) {
		this.memoireProjetSoutenanceMemoire = memoireProjetSoutenanceMemoire;
	}

	public Boolean getStatut() {
		return statut;
	}

	public void setStatut(Boolean statut) {
		this.statut = statut;
	}

	@Override
	public String toString() {
		return "MemoireProjetSoutenanceEvaluateur [id=" + id + ", dateAffectation=" + dateAffectation + ", user=" + user
				+ ", memoireProjetSoutenanceMemoire=" + memoireProjetSoutenanceMemoire + ", statut=" + statut + "]";
	}

}
