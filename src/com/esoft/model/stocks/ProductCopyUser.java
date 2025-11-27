package com.esoft.model.stocks;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;
import com.esoft.model.User;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name="PRODUCT_COPY_USER")
public class ProductCopyUser extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PRODUCT_COPY_USER_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "PRODUCT_COPY_ID", nullable = false)
	private ProductCopy productCopy;
	
	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = false)
	private User user;

	@JsonFormat(pattern = "MM/dd/yyyy")
	@Column(name = "ISSUE_DATE")
	private Date issueDate;
	
	@JsonFormat(pattern = "MM/dd/yyyy")
	@Column(name = "DUE_DATE")
	private Date dueDate;
	
	@JsonFormat(pattern = "MM/dd/yyyy")
	@Column(name = "RETURN_DATE")
	private Date returnDate;
	
	@Column(name="FINE")
	private Double fine;
	
	@Column(name="WAIVED_FINE")
	private Double waivedFine;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProductCopy getProductCopy() {
		return productCopy;
	}

	public void setProductCopy(ProductCopy productCopy) {
		this.productCopy = productCopy;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public Date getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}

	public Double getFine() {
		return fine;
	}

	public void setFine(Double fine) {
		this.fine = fine;
	}

	public Double getWaivedFine() {
		return waivedFine;
	}

	public void setWaivedFine(Double waivedFine) {
		this.waivedFine = waivedFine;
	}
}
