package com.esoft.model.projetSoutenanceMemoire;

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
@Table(name = "PSM_JURY_SOUTENANCE_MEMOIRE_USER")
public class JurySoutenanceMemoireUser extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "JURY_SOUTENANCE_MEMOIRE_USER_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "JURY_SOUTENANCE_MEMOIRE_ID", nullable = false)
	private JurySoutenanceMemoire jurySoutenanceMemoire;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = false)
	private User user;
	
	@Column(name = "STATUT", nullable = false)
	private Boolean statut;

	public JurySoutenanceMemoireUser() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public JurySoutenanceMemoire getJurySoutenanceMemoire() {
		return jurySoutenanceMemoire;
	}

	public void setJurySoutenanceMemoire(JurySoutenanceMemoire jurySoutenanceMemoire) {
		this.jurySoutenanceMemoire = jurySoutenanceMemoire;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Boolean getStatut() {
		return statut;
	}

	public void setStatut(Boolean statut) {
		this.statut = statut;
	}

	@Override
	public String toString() {
		return "JurySoutenanceMemoireUser [id=" + id + ", jurySoutenanceMemoire=" + jurySoutenanceMemoire + ", user="
				+ user + ", statut=" + statut + "]";
	}

}
