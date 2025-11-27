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

@Entity
@Table(name = "PROFORMA")
public class Proforma extends BaseEntity  {

	@Id
	@Column(name = "PROFORMA_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "COMPANY_ID", nullable = true)
	private Company company;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "PROFORMA_CONTACT_ID", nullable = true)
	private InvoiceContact invoiceContact;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name="TTC_TO_LETTER")
	private String ttcToLetter;
	
	@Column(name = "NUMBER")
	private String number;
	
	@Column(name = "REFERENCE")
	private String reference;
	
	@Column(name = "INVOICE_DATE")
	private Date invoiceDate;
	
	@Column(name = "SALE_COND")
	private String saleCond;
	
	@Column(name = "TAX")
	private Double tax;
	
	@Column(name = "DISCOUNT_PERC")
	private Double discountPerc;
	
	@Column(name = "COST_HT")
	private Double costHt;
	
	@Column(name = "COST_TAX")
	private Double costTax;
	
	@Column(name = "COST_TTC")
	private Double costTtc;
	
	@Column(name = "STATUS")
	private Short status; //0= new, 1 = SENT to client, 2 = CLIENT Approved, 3= CLIENT Rejected
	
	@Transient
	private String error;

	public Long getId() {
		return id;
	}


	public InvoiceContact getInvoiceContact() {
		return invoiceContact;
	}


	public void setInvoiceContact(InvoiceContact invoiceContact) {
		this.invoiceContact = invoiceContact;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Company getCompany() {
		return company;
	}


	public void setCompany(Company company) {
		this.company = company;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getNumber() {
		return number;
	}


	public void setNumber(String number) {
		this.number = number;
	}


	public String getReference() {
		return reference;
	}


	public void setReference(String reference) {
		this.reference = reference;
	}


	public Date getInvoiceDate() {
		return invoiceDate;
	}


	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}


	public String getSaleCond() {
		return saleCond;
	}


	public void setSaleCond(String saleCond) {
		this.saleCond = saleCond;
	}


	public Double getTax() {
		return tax;
	}


	public void setTax(Double tax) {
		this.tax = tax;
	}


	public Double getDiscountPerc() {
		return discountPerc;
	}


	public void setDiscountPerc(Double discountPerc) {
		this.discountPerc = discountPerc;
	}


	public Double getCostHt() {
		return costHt;
	}


	public void setCostHt(Double costHt) {
		this.costHt = costHt;
	}


	public Double getCostTax() {
		return costTax;
	}


	public void setCostTax(Double costTax) {
		this.costTax = costTax;
	}


	public Double getCostTtc() {
		return costTtc;
	}


	public void setCostTtc(Double costTtc) {
		this.costTtc = costTtc;
	}


	public Short getStatus() {
		return status;
	}


	public void setStatus(Short status) {
		this.status = status;
	}


	public String getError() {
		return error;
	}


	public void setError(String error) {
		this.error = error;
	}


	public String getTtcToLetter() {
		return ttcToLetter;
	}


	public void setTtcToLetter(String ttcToLetter) {
		this.ttcToLetter = ttcToLetter;
	}

	
}
