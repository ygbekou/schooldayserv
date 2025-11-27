package com.esoft.model.projetSoutenanceMemoire;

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
@Table(name = "PSM_JURY_SOUTENANCE_MEMOIRE")
public class JurySoutenanceMemoire extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "JURY_SOUTENANCE_MEMOIRE_ID")
	private Long id;

	@OneToOne
	@JoinColumn(name = "SOUTENANCE_MEMOIRE_ID", nullable = false)
	private SoutenanceMemoire soutenanceMemoire;

	public JurySoutenanceMemoire() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public SoutenanceMemoire getSoutenanceMemoire() {
		return soutenanceMemoire;
	}

	public void setSoutenanceMemoire(SoutenanceMemoire soutenanceMemoire) {
		this.soutenanceMemoire = soutenanceMemoire;
	}

	@Override
	public String toString() {
		return "JurySoutenanceMemoire [id=" + id + ", soutenanceMemoire=" + soutenanceMemoire + "]";
	}

}
