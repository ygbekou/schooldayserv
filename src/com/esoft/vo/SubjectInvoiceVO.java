package com.esoft.vo;

import java.util.Date;

import com.esoft.model.Subject;

public class SubjectInvoiceVO {

	private Long id;
	private String code;
	private String name;
	private String exam;
	private Short duration;
	private Double cost;
	private Double costEnt;
	private Double discPerc;
	private Short qty;
	private Double totalCost;
	private Subject subject;
	private String informationChannel;
	private Date visitDate;
	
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getExam() {
		return exam;
	}
	public void setExam(String exam) {
		this.exam = exam;
	}
	public Short getDuration() {
		return duration;
	}
	public void setDuration(Short duration) {
		this.duration = duration;
	}
	public Double getCost() {
		return cost;
	}
	public void setCost(Double cost) {
		this.cost = cost;
	}
	public Double getCostEnt() {
		return costEnt;
	}
	public void setCostEnt(Double costEnt) {
		this.costEnt = costEnt;
	}
	public Double getDiscPerc() {
		return discPerc;
	}
	public void setDiscPerc(Double discPerc) {
		this.discPerc = discPerc;
	}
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
	public Subject getSubject() {
		return subject;
	}
	public void setSubject(Subject subject) {
		this.subject = subject;
	}
	public String getInformationChannel() {
		return informationChannel;
	}
	public void setInformationChannel(String informationChannel) {
		this.informationChannel = informationChannel;
	}
	public Date getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(Date visitDate) {
		this.visitDate = visitDate;
	}
	
	
}
