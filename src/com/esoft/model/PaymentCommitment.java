package com.esoft.model;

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
@Table(name="PAYMENT_COMMITMENT")
public class PaymentCommitment extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="PAYMENT_COMMITMENT_ID")
	private Long id;
	
	@Column(name="AMOUNT", nullable = false)
	private Double amount;
	
	@Column(name="DUE_DATE", nullable = false)
	private Date dueDate;

	@Column(name="REMIND_DATE", nullable = false)
	private Date remindDate;

	@Column(name="COMMENT")
	private String comment;

	// Etat de payement de l'engagement : 0 (false) Si pas totalement payé et 1 (true) Si totalement payé
	@Column(name="STATUS")
	private boolean status;
	
	// Etat actif/inactif de l'engagement : 0 (false) Si inactif et 1 (true) si actif 
	@Column(name="ENABLE")
	private Boolean enable;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_TUITION_ID", nullable = false)
	private StudentTuition studentTuition;
	
	@Transient
	private long studentTuitionId;
	
	@Transient
	private String error;

	public PaymentCommitment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public Date getRemindDate() {
		return remindDate;
	}

	public void setRemindDate(Date remindDate) {
		this.remindDate = remindDate;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public StudentTuition getStudentTuition() {
		return studentTuition;
	}

	public void setStudentTuition(StudentTuition studentTuition) {
		this.studentTuition = studentTuition;
	}

	public long getStudentTuitionId() {
		return studentTuitionId;
	}

	public void setStudentTuitionId(long studentTuitionId) {
		this.studentTuitionId = studentTuitionId;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public Boolean getEnable() {
		return enable;
	}

	public void setEnable(Boolean enable) {
		this.enable = enable;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}
}
