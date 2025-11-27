package com.esoft.model.soutenance;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;
import com.esoft.model.SchoolYear;
import com.esoft.model.User;

@Entity
@Table(name = "DEMANDE_SOUTENANCE")
public class DemandeSoutenance extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DEMANDE_SOUTENANCE_ID", unique = true)
	private Long id;
    
    @Column(name = "CODE")
    private String code;
     
    @Column(name = "THEME")
    private String theme;
    
    @Column(name = "LIEU_STAGE")
    private String lieuStage;
    
    @Column(name = "SUPERVISEUR")
    private String supervisseur;
    
    @Column(name = "PARCOURS")
    private String parcours;
    
    @Column(name = "DATE_DEMANDE")
    private LocalDate dateDemande;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "STATUT")
    private Statut statut;
    
    @ManyToOne
    @JoinColumn(name = "USER_ID") 
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "SCHOOL_YEAR_ID")
    private SchoolYear schoolYear;
    
	public DemandeSoutenance() {
		
	}




	public DemandeSoutenance(String code, String theme, String lieuStage, String supervisseur, String parcours,
			LocalDate dateDemande, Statut statut, User user, SchoolYear schoolYear) {
		super();
		this.code = code;
		this.theme = theme;
		this.lieuStage = lieuStage;
		this.supervisseur = supervisseur;
		this.parcours = parcours;
		this.dateDemande = dateDemande;
		this.statut = statut;
		this.user = user;
		this.schoolYear = schoolYear;
	}




	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Statut getStatut() {
		return statut;
	}

	public void setStatut(Statut statut) {
		this.statut = statut;
	}

	public String getLieuStage() {
		return lieuStage;
	}

	public void setLieuStage(String lieuStage) {
		this.lieuStage = lieuStage;
	}

	public String getSupervisseur() {
		return supervisseur;
	}

	public void setSupervisseur(String supervisseur) {
		this.supervisseur = supervisseur;
	}

	public LocalDate getDateDemande() {
		return dateDemande;
	}

	public void setDateDemande(LocalDate dateDemande) {
		this.dateDemande = dateDemande;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public SchoolYear getSchoolYear() {
		return schoolYear;
	}


	public String getParcours() {
		return parcours;
	}


	public void setParcours(String parcours) {
		this.parcours = parcours;
	}


	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}
	

}
