package com.esoft.model.soutenance;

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
@Table(name = "EXAMINATEUR")
public class Examinateur extends BaseEntity{

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EXAMINATEUR_ID", unique = true)
	private Long id;
	
    @ManyToOne
    @JoinColumn(name = "USER_ID") 
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "DEMANDE_SOUTENANCE_ID", nullable = false)
	private DemandeSoutenance demandeSoutenance;
	
    @Column(name = "NIVEAU_EXAMINATEUR")
    private String niveauExaminateur;
    
	
	public Examinateur() {
		
	}


	public Examinateur(Long id, User user, DemandeSoutenance demandeSoutenance, String niveauExaminateur) {
		super();
		this.id = id;
		this.user = user;
		this.demandeSoutenance = demandeSoutenance;
		this.niveauExaminateur = niveauExaminateur;
	}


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


	public DemandeSoutenance getDemandeSoutenance() {
		return demandeSoutenance;
	}


	public void setDemandeSoutenance(DemandeSoutenance demandeSoutenance) {
		this.demandeSoutenance = demandeSoutenance;
	}


	public String getNiveauExaminateur() {
		return niveauExaminateur;
	}


	public void setNiveauExaminateur(String niveauExaminateur) {
		this.niveauExaminateur = niveauExaminateur;
	}



	
}
