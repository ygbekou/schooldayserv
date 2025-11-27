package com.esoft.model;

public class PaymentCommitmentVO {
	
	private PaymentCommitment paymentCommitment;
	
	private Double paid;
	private Double rebate;
	private Double balance;
	
	public PaymentCommitmentVO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PaymentCommitment getPaymentCommitment() {
		return paymentCommitment;
	}
	public void setPaymentCommitment(PaymentCommitment paymentCommitment) {
		this.paymentCommitment = paymentCommitment;
	}
	public Double getPaid() {
		return paid;
	}
	public void setPaid(Double paid) {
		this.paid = paid;
	}
	public Double getRebate() {
		return rebate;
	}
	public void setRebate(Double rebate) {
		this.rebate = rebate;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	
}
