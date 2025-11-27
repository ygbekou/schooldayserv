package com.esoft.model.projetSoutenanceMemoire;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "PSM_SOUTENANCE_MEMOIRE")
public class SoutenanceMemoire extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SOUTENANCE_MEMOIRE_ID")
	private Long id;
	
	@Column(name = "CODE", nullable = false, unique = true)
	private String code;
	
	@Column(name = "NOTE", nullable = true)
	private Float note;
	
	@Column(name = "DATE_SOUTENANCE", nullable = false)
	private Date dateSoutenance;
	
	@Column(name = "DESCRIPTION", nullable = true)
	private String description;
	
	@OneToOne
	@JoinColumn(name = "MEMOIRE_PROJET_SOUTENANCE_ID", nullable = false)
	private MemoireProjetSoutenance memoireProjetSoutenance;

	public SoutenanceMemoire() {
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

	public Float getNote() {
		return note;
	}

	public void setNote(Float note) {
		this.note = note;
	}

	public Date getDateSoutenance() {
		return dateSoutenance;
	}

	public void setDateSoutenance(Date dateSoutenance) {
		this.dateSoutenance = dateSoutenance;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public MemoireProjetSoutenance getMemoireProjetSoutenance() {
		return memoireProjetSoutenance;
	}

	public void setMemoireProjetSoutenance(MemoireProjetSoutenance memoireProjetSoutenance) {
		this.memoireProjetSoutenance = memoireProjetSoutenance;
	}

	@Override
	public String toString() {
		return "SoutenanceMemoire [id=" + id + ", code=" + code + ", note=" + note + ", dateSoutenance="
				+ dateSoutenance + ", description=" + description + ", memoireProjetSoutenance="
				+ memoireProjetSoutenance + "]";
	}

}
