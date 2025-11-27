package com.esoft.model;
import java.util.Date;

public class TuitionView {
	private Long paymentId;
 	private Long tuitionId;
 	private Long studentId; 
 	private Long studentTuitionId;
 	private Long studentCourseId;
 	private Long enrollmentId;
 	private Date dueDate;
	private String name;  
	private Double amount=0.0; 
	private Double paid=0.0;	
	private Double balance = 0.0;
	private Double rebate=0.0;
	private Long modBy; 
	private Double newPay=0.0;
	private Double newRebate=0.0;
	private String reference;
	
	/* Update 01/11/2019 */ 
	
	private Long bankId;
	private String slipNumber;
	private Long paymentCommitmentId;
	private boolean hasCommitment = false;
	private boolean paidComplete = false;
	
	
	/* END Update 01/11/2019 */
	
	//Add 23/01/2020
	private Date bankPaymentDate;
	
	private Boolean enable;
	
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	public Double getNewRebate() {
		return newRebate;
	}
	public void setNewRebate(Double newRebate) {
		this.newRebate = newRebate;
	}
	public Double getNewPay() {
		return newPay;
	}
	public void setNewPay(Double newPay) {
		this.newPay = newPay;
	}
	public Double getRebate() {
		return rebate;
	}
	public void setRebate(Double rebate) {
		this.rebate = rebate;
	}
	public Long getStudentTuitionId() {
		return studentTuitionId;
	}
	public void setStudentTuitionId(Long studentTuitionId) {
		this.studentTuitionId = studentTuitionId;
	}
	public Long getModBy() {
		return modBy;
	}
	public void setModBy(Long modBy) {
		this.modBy = modBy;
	}
	public Long getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(Long paymentId) {
		this.paymentId = paymentId;
	}
	public Long getTuitionId() {
		return tuitionId;
	}
	public void setTuitionId(Long tuitionId) {
		this.tuitionId = tuitionId;
	}
 
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public Date getDueDate() {
		return dueDate;
	}
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Double getPaid() {
		return paid;
	}
	public void setPaid(Double paid) {
		this.paid = paid;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public String getSlipNumber() {
		return slipNumber;
	}
	public void setSlipNumber(String slipNumber) {
		this.slipNumber = slipNumber;
	}
	public Long getBankId() {
		return bankId;
	}
	public void setBankId(Long bankId) {
		this.bankId = bankId;
	}
	public Long getPaymentCommitmentId() {
		return paymentCommitmentId;
	}
	public void setPaymentCommitmentId(Long paymentCommitmentId) {
		this.paymentCommitmentId = paymentCommitmentId;
	}
	public Date getBankPaymentDate() {
		return bankPaymentDate;
	}
	public void setBankPaymentDate(Date bankPaymentDate) {
		this.bankPaymentDate = bankPaymentDate;
	}
	public Long getStudentCourseId() {
		return studentCourseId;
	}
	public void setStudentCourseId(Long studentCourseId) {
		this.studentCourseId = studentCourseId;
	}
	public Long getEnrollmentId() {
		return enrollmentId;
	}
	public void setEnrollmentId(Long enrollmentId) {
		this.enrollmentId = enrollmentId;
	}
	public Boolean getEnable() {
		return enable;
	}
	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
	public boolean isHasCommitment() {
		return hasCommitment;
	}
	public void setHasCommitment(boolean hasCommitment) {
		this.hasCommitment = hasCommitment;
	}
	public boolean isPaidComplete() {
		return paidComplete;
	}
	public void setPaidComplete(boolean paidComplete) {
		this.paidComplete = paidComplete;
	}
	
	
}
