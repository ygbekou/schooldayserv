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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "INVOICE")
public class Invoice extends BaseEntity  {

	@Id
	@Column(name = "INVOICE_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
//invoiceId companyId userId proformaId description ttcToLetter number reference invoiceDate saleCond tax discountPerc costHt costTax costTtc
	@ManyToOne
	@JoinColumn(name = "COMPANY_ID", nullable = true)
	private Company company;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "VENDEUR", nullable = true)
	private User vendeur;
	
	@ManyToOne
	@JoinColumn(name = "INVOICE_CONTACT_ID", nullable = true)
	private InvoiceContact invoiceContact;
	
	@OneToOne
	@JoinColumn(name = "PROFORMA_ID", nullable = true)
	private Proforma proforma;
	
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
	
	@Column(name = "PAYMENT_DATE")
	private Date paymentDate;
	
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
	public Invoice(Company company, User user, Proforma proforma, String description, String number,
			String reference, Date invoiceDate, String saleCond, Double tax, Double discountPerc, Double costHt,
			Double costTax, Double costTtc, Short status, String error) {
		super();
		this.company = company;
		this.user = user;
		this.proforma = proforma;
		this.description = description;
		this.number = number;
		this.reference = reference;
		this.invoiceDate = invoiceDate;
		this.saleCond = saleCond;
		this.tax = tax;
		this.discountPerc = discountPerc;
		this.costHt = costHt;
		this.costTax = costTax;
		this.costTtc = costTtc;
		this.status = status;
		this.error = error;
	}
	
	public Invoice(){
		
	}

	@Transient
	private String error;
	
	@Transient
	private String uiStatus;
	
	public String getUiStatus() {
		return uiStatus;
	}

	public InvoiceContact getInvoiceContact() {
		return invoiceContact;
	}

	public void setInvoiceContact(InvoiceContact invoiceContact) {
		this.invoiceContact = invoiceContact;
	}

	public void setUiStatus(String uiStatus) {
		this.uiStatus = uiStatus;
	}

	public Long getId() {
		return id;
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
		if (status == 0)
			uiStatus = "NOUVEAU";
		if (status == 1)
			uiStatus = "ENVOYE AU CLIENT";
		if (status == 2)
			uiStatus = "APPROUVE";
		if (status == 3)
			uiStatus = "REJETE";
		if(status == 4)
			uiStatus = "OUVERT";
		if(status == 5)
			uiStatus = "PAYE";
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

	public String getTtcToLetter() {
		return ttcToLetter;
	}

	public void setTtcToLetter(String ttcToLetter) {
		this.ttcToLetter = ttcToLetter;
	}

	public User getVendeur() {
		return vendeur;
	}

	public void setVendeur(User vendeur) {
		this.vendeur = vendeur;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}



	
}
