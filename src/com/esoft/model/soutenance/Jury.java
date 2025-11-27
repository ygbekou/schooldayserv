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

@Entity
@Table(name = "JURY")
public class Jury extends BaseEntity{

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "JURY_ID", unique = true)
	private Long id;
	
	@Column(name = "PV_MEMO")
	private String pvMemo;
	
	@Column(name = "NOTE")
	private double note;
	
    @ManyToOne
    @JoinColumn(name = "SOUTENANCE_ID", nullable = false)
	private Soutenance soutenance;
	
    
    @ManyToOne
    @JoinColumn(name = "TITRE_JURY_ID", nullable = false)
	private TitreJury titreJury;
	
	public Jury() {
		
	}

	public Jury(Long id, String pvMemo, double note, Soutenance soutenance, TitreJury titreJury) {
		super();
		this.id = id;
		this.pvMemo = pvMemo;
		this.note = note;
		this.soutenance = soutenance;
		this.titreJury = titreJury;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPvMemo() {
		return pvMemo;
	}

	public void setPvMemo(String pvMemo) {
		this.pvMemo = pvMemo;
	}

	public double getNote() {
		return note;
	}

	public void setNote(double note) {
		this.note = note;
	}

	public Soutenance getSoutenance() {
		return soutenance;
	}

	public void setSoutenance(Soutenance soutenance) {
		this.soutenance = soutenance;
	}

	public TitreJury getTitreJury() {
		return titreJury;
	}

	public void setTitreJury(TitreJury titreJury) {
		this.titreJury = titreJury;
	}

	
}
