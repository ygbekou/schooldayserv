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
import com.esoft.model.Student;

@Entity
@Table(name = "PSM_PROJET_SOUTENANCE_ETUDIANT")
public class ProjetSoutenanceEtudiant extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PROJET_SOUTENANCE_ETUDIANT_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = false)
	private Student student;
	
	@ManyToOne
	@JoinColumn(name = "PROJET_SOUTENANCE_ID", nullable = false)
	private ProjetSoutenance projetSoutenance;
	
	@Column(name = "STATUS", nullable = false)
	private Boolean status;

	public ProjetSoutenanceEtudiant() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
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
		return "ProjetSoutenanceEtudiant [id=" + id + ", student=" + student + ", projetSoutenance=" + projetSoutenance
				+ ", status=" + status + "]";
	}

}
