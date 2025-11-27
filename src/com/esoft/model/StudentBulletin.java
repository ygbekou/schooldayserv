package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENT_BULLETIN")
public class StudentBulletin extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENT_BULLETIN_ID", unique = true, nullable = false)
	private Long id;
	
	@Column(name="MATRICULE")
	private String matricule;
	
	
	@Column(name="BULLETIN_PDF_NAME")
	private String bulletinPdfName;
	

	@Column(name = "STUDENT_ID")
	private Long studentId;
	

	@Column(name = "CYCLE_ID")
	private Long cycleId;


	public StudentBulletin(Long id, String matricule, String bulletinPdfName, Long studentId, Long cycleId) {
		super();
		this.id = id;
		this.matricule = matricule;
		this.bulletinPdfName = bulletinPdfName;
		this.studentId = studentId;
		this.cycleId = cycleId;
	}
	
	public StudentBulletin () {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String getBulletinPdfName() {
		return bulletinPdfName;
	}

	public void setBulletinPdfName(String bulletinPdfName) {
		this.bulletinPdfName = bulletinPdfName;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Long getCycleId() {
		return cycleId;
	}

	public void setCycleId(Long cycleId) {
		this.cycleId = cycleId;
	}


}
