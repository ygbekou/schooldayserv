package com.esoft.model.soutenance;

import java.time.LocalDate;
import java.time.LocalTime;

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

@Entity
@Table(name = "SOUTENANCE")
public class Soutenance extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SOUTENANCE_ID", unique = true)
	private Long id;
	
	@Column(name = "DATE_SOUTENANCE")
	private LocalDate dateSoutenance;
	
	@Column(name = "THEME_RETENU")
	private String themeRetenu;
	
	@Column(name = "PV_MEMO")
	private String pvMemo;
	
	@ManyToOne
	@JoinColumn(name = "SALLE_ID")
	private Salle salle;
	
    @ManyToOne
    @JoinColumn(name = "DEMANDE_SOUTENANCE_ID", nullable = false)
	private DemandeSoutenance demandeSoutenance;
	
	
	@Column(name = "HEURE_DEBUT")
	private LocalTime heureDebut;
	
	@Column(name = "NOTE_PROVISOIR")
	private double noteProvisoir;
	
	@Column(name = "STATUT")
	@Enumerated(EnumType.STRING)
	private Statut statut;
		
	  
	public Soutenance() {
		
	}


	public Soutenance(Long id, LocalDate dateSoutenance, String themeRetenu, String pvMemo, Salle salle,
			DemandeSoutenance demandeSoutenance,  LocalTime heureDebut, double noteProvisoir,
			Statut statut) {
		super();
		this.id = id;
		this.dateSoutenance = dateSoutenance;
		this.themeRetenu = themeRetenu;
		this.pvMemo = pvMemo;
		this.salle = salle;
		this.demandeSoutenance = demandeSoutenance;
		this.heureDebut = heureDebut;
		this.noteProvisoir = noteProvisoir;
		this.statut = statut;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public LocalDate getDateSoutenance() {
		return dateSoutenance;
	}


	public void setDateSoutenance(LocalDate dateSoutenance) {
		this.dateSoutenance = dateSoutenance;
	}


	public String getThemeRetenu() {
		return themeRetenu;
	}


	public void setThemeRetenu(String themeRetenu) {
		this.themeRetenu = themeRetenu;
	}


	public String getPvMemo() {
		return pvMemo;
	}


	public void setPvMemo(String pvMemo) {
		this.pvMemo = pvMemo;
	}


	public Salle getSalle() {
		return salle;
	}


	public void setSalle(Salle salle) {
		this.salle = salle;
	}


	public DemandeSoutenance getDemandeSoutenance() {
		return demandeSoutenance;
	}


	public void setDemandeSoutenance(DemandeSoutenance demandeSoutenance) {
		this.demandeSoutenance = demandeSoutenance;
	}


	public LocalTime getHeureDebut() {
		return heureDebut;
	}


	public void setHeureDebut(LocalTime heureDebut) {
		this.heureDebut = heureDebut;
	}


	public double getNoteProvisoir() {
		return noteProvisoir;
	}


	public void setNoteProvisoir(double noteProvisoir) {
		this.noteProvisoir = noteProvisoir;
	}


	public Statut getStatut() {
		return statut;
	}


	public void setStatut(Statut statut) {
		this.statut = statut;
	}
	
	

}
