package com.esoft.model;
import java.math.BigDecimal;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

public class CourseViewInvoice {
	

	private Long id;
	private Course course;
	private Double discPerc ;
	//private String description ;
	private Short qty ;
	private Double totalCost ;
	private BigDecimal cost;
	private Double costEnt;
	//private String classeName;
	//private String subjectCode;
	
	@ManyToOne
	@JoinColumn(name="FEE_ID")
	private Fee fee;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public Double getDiscPerc() {
		return discPerc;
	}
	public void setDiscPerc(Double discPerc) {
		this.discPerc = discPerc;
	}
	/*public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}*/
	public Short getQty() {
		return qty;
	}
	public void setQty(Short qty) {
		this.qty = qty;
	}
	public Double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(Double totalCost) {
		this.totalCost = totalCost;
	}
	public BigDecimal getCost() {
		return cost;
	}
	public void setCost(BigDecimal cost) {
		this.cost = cost;
	}
	public Double getCostEnt() {
		return costEnt;
	}
	public void setCostEnt(Double costEnt) {
		this.costEnt = costEnt;
	}
	public Fee getFee() {
		return fee;
	}
	public void setFee(Fee fee) {
		this.fee = fee;
	}
	
	/*public String getClasseName() {
		return classeName;
	}
	public void setClasseName(String classeName) {
		this.classeName = classeName;
	}
	public String getSubjectCode() {
		return subjectCode;
	}
	public void setSubjectCode(String subjectCode) {
		this.subjectCode = subjectCode;
	}*/
	
	
	
}
