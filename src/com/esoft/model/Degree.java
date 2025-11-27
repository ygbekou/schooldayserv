package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "DEGREE")
public class Degree extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DEGREE_ID", unique = true, nullable = false)
	private Long id;
	
	@Column(name="MATRICULE")
	private String matricule;
	
	@Column(name = "STUDENT_ID")
	private Long studentId;
	
	@Column(name = "CYCLE_ID")
	private Long cycleId;
	
	@Column(name="DEGREE_PDF_NAME")
	private String degreePdfName;
	
	@Column(name="DEGREE_NUMBER")
	private String degreeNumber;
	
	@Column(name="BULLETIN_AVERAGE")
	private double bulletinAverage;
	
	@Column(name="MENTION")
	private String mention;
	
	@Column(name="ORDER_NUMBER")
	private int orderNumber;
	
	public Degree(Long id, String matricule, Long studentId, Long cycleId, String degreePdfName, String degreeNumber,
			double bulletinAverage, String mention, int orderNumber) {
		super();
		this.id = id;
		this.matricule = matricule;
		this.studentId = studentId;
		this.cycleId = cycleId;
		this.degreePdfName = degreePdfName;
		this.degreeNumber = degreeNumber;
		this.bulletinAverage = bulletinAverage;
		this.mention = mention;
		this.orderNumber = orderNumber;
	}


	public Degree() {}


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


	public String getDegreePdfName() {
		return degreePdfName;
	}


	public void setDegreePdfName(String degreePdfName) {
		this.degreePdfName = degreePdfName;
	}


	public String getDegreeNumber() {
		return degreeNumber;
	}


	public void setDegreeNumber(String degreeNumber) {
		this.degreeNumber = degreeNumber;
	}


	public double getBulletinAverage() {
		return bulletinAverage;
	}


	public void setBulletinAverage(double bulletinAverage) {
		this.bulletinAverage = bulletinAverage;
	}


	public String getMention() {
		return mention;
	}


	public void setMention(String mention) {
		this.mention = mention;
	}


	public int getOrderNumber() {
		return orderNumber;
	}


	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}
	
	
	

}
