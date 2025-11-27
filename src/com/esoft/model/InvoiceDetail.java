package com.esoft.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.esoft.vo.InvoiceVO;

@Entity
@Table(name = "INVOICE_DETAIL")
public class InvoiceDetail extends BaseEntity  {

	@Id
	@Column(name = "INVOICE_DETAIL_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "INVOICE_ID", nullable = true)
	private Invoice invoice;
	
	@ManyToOne
	@JoinColumn(name = "FEE_ID", nullable = true)
	private Fee fee;
	
	@ManyToOne
	@JoinColumn(name = "PROFORMA_ID", nullable = true)
	private Proforma proforma;
	
	@ManyToOne
	@JoinColumn(name = "COURSE_ID", nullable = true)
	private Course course;
	
	@ManyToOne
	@JoinColumn(name = "SUBJECT_ID", nullable = true)
	private Subject subject;
	
	@Column(name = "DESCRIPTION")
	private String description ;
	
	@Column(name = "UNIT_PRICE")
	private Double unitPrice ;
	
	@Column(name = "DISC_PERC")
	private Double discPerc ;
	
	@Column(name = "QTY")
	private Short qty ;
	
	@Column(name = "TOTAL_COST")
	private Double totalCost ;
	
	@Transient
	private Long invoiceId;
	@Transient
	private Long ProformaId;
	
	
	public Long getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Long invoiceId) {
		this.invoiceId = invoiceId;
	}

	public Long getProformaId() {
		return ProformaId;
	}

	public void setProformaId(Long proformaId) {
		ProformaId = proformaId;
	}

	@Transient
	private String error;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Invoice getInvoice() {
		return invoice;
	}

	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}


	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPreice) {
		this.unitPrice = unitPreice;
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

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public Proforma getProforma() {
		return proforma;
	}

	public void setProforma(Proforma proforma) {
		this.proforma = proforma;
	}

	public Fee getFee() {
		return fee;
	}

	public void setFee(Fee fee) {
		this.fee = fee;
	}
	
	
}
