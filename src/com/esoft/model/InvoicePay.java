package com.esoft.model;

import java.util.Date;

import javax.persistence.*;
@Entity
@Table (name="INVOICE_PAY")
public class InvoicePay extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="INVOICE_PAY_ID")
	private Long id;
	
	@Column(name="PAYMENT_DATE")
	private Date paymentDate;
	
	@Column(name="BANK_PAYMENT_DATE")
	private Date bankPaymentDate;
	
	@Column(name="AMOUNT")
	private Double amount;
	
	@Column(name="CURRENCY")
	private String currency;
	
	@Column(name="COMMENT")
	private String comment;
	
	@ManyToOne
	@JoinColumn(name="BANK_ID", nullable = true)
	private Bank bank;
	
	
	@Column(name="SLIP_NUMBER", nullable = true)
	private String slipNumber;
	
	@ManyToOne
	@JoinColumn(name="USER_ID", nullable = true)
	private User caissier;
	
	@ManyToOne
	@JoinColumn(name = "INVOICE_ID", nullable = true)
	private Invoice invoice;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public Date getBankPaymentDate() {
		return bankPaymentDate;
	}

	public void setBankPaymentDate(Date bankPaymentDate) {
		this.bankPaymentDate = bankPaymentDate;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}

	public String getSlipNumber() {
		return slipNumber;
	}

	public void setSlipNumber(String slipNumber) {
		this.slipNumber = slipNumber;
	}


	public User getCaissier() {
		return caissier;
	}

	public void setCaissier(User caissier) {
		this.caissier = caissier;
	}

	public Invoice getInvoice() {
		return invoice;
	}

	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}


}
