package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="USER_REGISTRATION_REQUEST")
public class UserRegistrationRequest extends BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "USER_REGISTRATION_REQUEST_ID", unique = true, nullable = false)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable=false)
	private User user;

	@ManyToOne
	@JoinColumn(name = "REGISTRATION_REQUEST_ID", nullable=false)
	private RegistrationRequest registrationRequest;
	
	@ManyToOne
	@JoinColumn(name = "COLLEGE_ID")
	private College college;
	
	@Column(name="ETAT", nullable = false) //1- depôt de dossier, 2- pré-inscrit, 3-inscrit
	private short etat;
	
	@Column(name="MONTANT")
	private Double montant;

	public UserRegistrationRequest(Long id, User user, RegistrationRequest registrationRequest, College college,
			short etat, Double montant) {
		super();
		this.id = id;
		this.user = user;
		this.registrationRequest = registrationRequest;
		this.college = college;
		this.etat = etat;
		this.montant = montant;
	}
	
	public UserRegistrationRequest() {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public RegistrationRequest getRegistrationRequest() {
		return registrationRequest;
	}

	public void setRegistrationRequest(RegistrationRequest registrationRequest) {
		this.registrationRequest = registrationRequest;
	}

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}

	public short getEtat() {
		return etat;
	}

	public void setEtat(short etat) {
		this.etat = etat;
	}

	public Double getMontant() {
		return montant;
	}

	public void setMontant(Double montant) {
		this.montant = montant;
	}
	
	
	
	

}
