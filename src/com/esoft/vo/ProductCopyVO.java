package com.esoft.vo;

public class ProductCopyVO {

	private Long id;
	private String code;
	private Short status;
	private Long productId;
	private String productName;
	
	public ProductCopyVO() {}
	
	public ProductCopyVO(Long id, String code, Short status, 
			Long productId, String productName) {
		this.id = id;
		this.code = code;
		this.status = status;
		this.productId = productId;
		this.productName = productName;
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

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	} 
	
}
