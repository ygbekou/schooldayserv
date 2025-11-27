package com.esoft.vo;

import java.util.Date;

public class ProductCopyUserVO {

	private Long id;
	private String code;
	private Long productId;
	private String productName;
	private String isbn;
	private Long productCopyId;
	private String productCopyCode;
	private Long userId;
	private String userFirstName;
	private String userLastName;
	private String userMiddleName;
	private Date issueDate;
	private Date dueDate;
	private Boolean isOverDue;
	private Date returnDate;
	private Double fine;
	private Double waivedFine;
	private String userEmail;
	
	
	public ProductCopyUserVO() {}
	
	public ProductCopyUserVO(Long id, Long productCopyId, String productCopyCode, 
			Long productId, String productName, String isbn, Long userId, String userFirstName, 
			String userLastName, String userMiddleName, Date issueDate, Date dueDate,
			Boolean isOverDue, Date returnDate, Double fine, Double waivedFine, String userEmail) {
		
		this.id = id;
		this.code = productCopyCode;
		this.productId = productId;
		this.productName = productName;
		this.isbn = isbn;
		this.productCopyId = productCopyId;
		this.productCopyCode = productCopyCode;
		this.userId = userId;
		this.userFirstName = userFirstName;
		this.userLastName = userLastName;
		this.userMiddleName = userMiddleName;
		this.issueDate =issueDate;
		this.dueDate = dueDate;
		this.isOverDue = isOverDue;
		this.returnDate = returnDate;
		this.fine = fine;
		this.waivedFine = waivedFine;
		this.userEmail = userEmail;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public Long getProductCopyId() {
		return productCopyId;
	}
	public void setProductCopyId(Long productCopyId) {
		this.productCopyId = productCopyId;
	}
	public String getProductCopyCode() {
		return productCopyCode;
	}
	public void setProductCopyCode(String productCopyCode) {
		this.productCopyCode = productCopyCode;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getUserFirstName() {
		return userFirstName;
	}
	public void setUserFirstName(String userFirstName) {
		this.userFirstName = userFirstName;
	}
	public String getUserLastName() {
		return userLastName;
	}
	public void setUserLastName(String userLastName) {
		this.userLastName = userLastName;
	}
	public String getUserMiddleName() {
		return userMiddleName;
	}
	public void setUserMiddleName(String userMiddleName) {
		this.userMiddleName = userMiddleName;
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
	public Boolean getIsOverDue() {
		return isOverDue;
	}
	public void setIsOverDue(Boolean isOverDue) {
		this.isOverDue = isOverDue;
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
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
}
