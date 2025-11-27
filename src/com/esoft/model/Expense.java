package com.esoft.model;

import java.util.Date;

import javax.persistence.*;
@Entity
@Table (name="EXPENSE")
public class Expense extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="EXPENSE_ID")
	private Long id;
	
	@Column(name="EXPENSE_DATE")
	private Date expenseDate;
	
	@Column(name="AMOUNT")
	private Double amount;
	
	@Column(name="CURRENCY")
	private String currency;
	 
	private String comment;
	
	@ManyToOne
	@JoinColumn(name = "COURSE_ID", nullable = true)
	private Course course;	
	
	@ManyToOne
	@JoinColumn(name = "EXPENSE_TYPE_ID", nullable = true)
	private ExpenseType expenseType;	

	
	public ExpenseType getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(ExpenseType expenseType) {
		this.expenseType = expenseType;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
 

	@Override
	public Long getId() {
		return id;
	}

 

	public void setId(Long id) {
		this.id = id;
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

	public Date getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(Date expenseDate) {
		this.expenseDate = expenseDate;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

}
