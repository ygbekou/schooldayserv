package com.esoft.vo.stocks;

import com.esoft.model.stocks.Product;

public class ProductVO {

	private Long id;
	private String productCode;
	private String name;
	private String isbn;
	private int pages;
	private int publicationYear;
	private String edition;
	private Short returnable;
	private Long authorId;
	private String authorName;
	private Long publisherId;
	private String publisherName;
	private Long languageId;
	private String languageName;
	private Long brandId;
	private String brandName;
	private String pic;
	private Integer qty;
	private Integer qtyInStock;
	private Integer minQty;
	private String description;
	private Short status;
	private Long categoryId;
	private String categoryName;
	
	
	
	public ProductVO(Long id, String productCode, String name, String isbn, int pages, int publicationYear,
			String edition, Short returnable, Long authorId, String authorName, Long publisherId, String publisherName,
			Long languageId, String languageName, Long brandId, String brandName, String pic, Integer qty,
			Integer qtyInStock, Integer minQty, String description, Short status, Long categoryId, String categoryName) {
		super();
		this.id = id;
		this.productCode = productCode;
		this.name = name;
		this.isbn = isbn;
		this.pages = pages;
		this.publicationYear = publicationYear;
		this.edition = edition;
		this.returnable = returnable;
		this.authorId = authorId;
		this.authorName = authorName;
		this.publisherId = publisherId;
		this.publisherName = publisherName;
		this.languageId = languageId;
		this.languageName = languageName;
		this.brandId = brandId;
		this.brandName = brandName;
		this.pic = pic;
		this.qty = qty;
		this.qtyInStock = qtyInStock;
		this.minQty = minQty;
		this.description = description;
		this.status = status;
		this.categoryId = categoryId;
		this.categoryName = categoryName;

	}
	
	public ProductVO(Product product) {
		// TODO Auto-generated constructor stub
		this.id = product.getId();
		this.productCode = product.getProductCode();
		this.name = product.getName();
		this.isbn = product.getIsbn();
		this.pages = product.getPages();
		this.publicationYear = product.getPublicationYear();
		this.edition = product.getEdition();
		this.returnable =product.getReturnable()?(short)1:0;
		this.authorId = product.getAuthor()==null?null: product.getAuthor().getId();
		this.authorName = product.getAuthor()==null?null: product.getAuthor().getFirstName()+" "+product.getAuthor().getLastName();
		this.publisherId = product.getPublisher()==null?null: product.getPublisher().getId();
		this.publisherName = product.getPublisher()==null?null: product.getPublisher().getName();
		this.languageId = product.getLanguage()==null?null:product.getLanguage().getId();
		this.languageName = product.getLanguage()==null?null:product.getLanguage().getName();
		this.brandId = product.getBrand()==null?null:product.getBrand().getId();
		this.brandName = product.getBrand()==null?null:product.getBrand().getName();
		this.pic = product.getPic();
		this.qty = product.getQty();
		this.qtyInStock = product.getQtyInStock(); 
		this.description = product.getDescription();
		this.status = product.getStatus()?(short)1:0;
		this.categoryId = product.getCategory()==null?null:product.getCategory().getId();
		this.categoryName = product.getCategory()==null?null:product.getCategory().getName();
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public int getPages() {
		return pages;
	}
	public void setPages(int pages) {
		this.pages = pages;
	}
	public int getPublicationYear() {
		return publicationYear;
	}
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	public String getEdition() {
		return edition;
	}
	public void setEdition(String edition) {
		this.edition = edition;
	}
	
	public Long getAuthorId() {
		return authorId;
	}
	public void setAuthorId(Long authorId) {
		this.authorId = authorId;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public Long getPublisherId() {
		return publisherId;
	}
	public void setPublisherId(Long publisherId) {
		this.publisherId = publisherId;
	}
	public String getPublisherName() {
		return publisherName;
	}
	public void setPublisherName(String publisherName) {
		this.publisherName = publisherName;
	}
	public Long getLanguageId() {
		return languageId;
	}
	public void setLanguageId(Long languageId) {
		this.languageId = languageId;
	}
	public String getLanguageName() {
		return languageName;
	}
	public void setLanguageName(String languageName) {
		this.languageName = languageName;
	}
	public Long getBrandId() {
		return brandId;
	}
	public void setBrandId(Long brandId) {
		this.brandId = brandId;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getPic() {
		return pic;
	}
	public void setPic(String pic) {
		this.pic = pic;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	public Integer getQtyInStock() {
		return qtyInStock;
	}
	public void setQtyInStock(Integer qtyInStock) {
		this.qtyInStock = qtyInStock;
	}
	public Integer getMinQty() {
		return minQty;
	}
	public void setMinQty(Integer minQty) {
		this.minQty = minQty;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Short getStatus() {
		return status;
	}
	public void setStatus(Short status) {
		this.status = status;
	}
	public Long getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	public boolean getReturnable() {
		return returnable==1?true:false;
	}
	public void setReturnable(boolean returna) {
		this.returnable = (short) (returna==true?1:0);
	}
}
