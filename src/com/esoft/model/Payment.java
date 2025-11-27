package com.esoft.model;

import java.util.Date;

import javax.persistence.*;
@Entity
@Table (name="PAYMENT")
public class Payment extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="PAYMENT_ID")
	private Long id;
	
	@Column(name="PAYMENT_DATE")
	private Date paymentDate;
	
	// Add 23012020
	@Column(name="BANK_PAYMENT_DATE")
	private Date bankPaymentDate;
	
	@Column(name="AMOUNT")
	private Double amount;
	
	@Column(name="CURRENCY")
	private String currency;
	
	@Column (name ="REBATE")
	private Double rebate=0D;
	
	private String comment;
	
	private String reference; 
	
	@Transient
	private UserLight caissier;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_TUITION_ID", nullable = true)
	private StudentTuition studentTuition;
	
	/* Update 01/11/2019 */
	
	@ManyToOne
	@JoinColumn(name="BANK_ID", nullable = true)
	private Bank bank;
	
	@Column(name="SLIP_NUMBER", nullable = true)
	private String slipNumber;
	
	@ManyToOne
	@JoinColumn(name="PAYMENT_COMMITMENT_ID", nullable = true)
	private PaymentCommitment paymentCommitment;
	
	/* END Update 01/11/2019 */	
	
	// Etat actif/inactif du paiement : 0 (false) Si inactif et 1 (true) si actif 
	@Column(name="ENABLE")
	private Boolean enable;
	
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Payment(Payment payment) {
		this.paymentDate = payment.getPaymentDate();
		this.bankPaymentDate = payment.getBankPaymentDate();
		this.amount = payment.getAmount();
		this.currency = payment.getCurrency();
		this.rebate = payment.getRebate();
		this.comment = payment.getComment();
		this.reference = payment.getReference();
		this.caissier = payment.getCaissier();
		this.studentTuition = payment.getStudentTuition();
		this.bank = payment.getBank();
		this.slipNumber = payment.getSlipNumber();
		this.paymentCommitment = payment.getPaymentCommitment();
		this.enable = payment.getEnable();
	}

	public UserLight getCaissier() {
		return caissier;
	}

	public void setCaissier(UserLight caissier) {
		this.caissier = caissier;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public StudentTuition getStudentTuition() {
		return studentTuition;
	}

	public void setStudentTuition(StudentTuition studentTuition) {
		this.studentTuition = studentTuition;
	}

	@Override
	public Long getId() {
		return id;
	}

	public Double getRebate() {
		return rebate;
	}

	public void setRebate(Double rebate) {
		this.rebate = rebate;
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

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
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

	public PaymentCommitment getPaymentCommitment() {
		return paymentCommitment;
	}

	public void setPaymentCommitment(PaymentCommitment paymentCommitment) {
		this.paymentCommitment = paymentCommitment;
	}

	public Date getBankPaymentDate() {
		return bankPaymentDate;
	}

	public void setBankPaymentDate(Date bankPaymentDate) {
		this.bankPaymentDate = bankPaymentDate;
	}

	public Boolean getEnable() {
		return enable;
	}

	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
}
