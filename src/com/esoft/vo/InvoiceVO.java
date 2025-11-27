package com.esoft.vo;

import java.util.Date;

public class InvoiceVO   {
	
	private Long id;
	private Long invoiceId;
	private Long companyId;
	private Long userId;
	private Long proformaId;
	private String description;
	private String ttcToLetter;
	private String number;
	private String reference;
	private Date invoiceDate;
	private String saleCond;
	private Double tax;
	private Double discountPerc;
	private Double costHt;
	private Double costTax;
	private Double costTtc;
	private Short status; //0= new, 1 = SENT to client, 2 = CLIENT Approved, 3= CLIENT Rejected
	private String error;
	private String statusDescription;
	private String customerName;
	private String vendeurName;
	private Long vendeurId;
	private Date paymentDate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(Long invoiceId) {
		this.invoiceId = invoiceId;
	}
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getProformaId() {
		return proformaId;
	}
	public void setProformaId(Long proformaId) {
		this.proformaId = proformaId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTtcToLetter() {
		return ttcToLetter;
	}
	public void setTtcToLetter(String ttcToLetter) {
		this.ttcToLetter = ttcToLetter;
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
	public String getStatusDescription() {
		return statusDescription;
	}
	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}
	public String getcustomerName() {
		return customerName;
	}
	public void setcustomerName(String customerName) {
		this.customerName = customerName;
	}
//	public String getCustomerName() {
//		return customerName;
//	}
//	public void setCustomerName(String customerName) {
//		this.customerName = customerName;
//	}
	public String getVendeurName() {
		return vendeurName;
	}
	public void setVendeurName(String vendeurName) {
		this.vendeurName = vendeurName;
	}
	public Date getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}
	public Long getVendeurId() {
		return vendeurId;
	}
	public void setVendeurId(Long vendeurId) {
		this.vendeurId = vendeurId;
	}
	
}
