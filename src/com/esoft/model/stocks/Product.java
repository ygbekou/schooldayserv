package com.esoft.model.stocks;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.esoft.model.BaseEntity;
import com.esoft.model.Room;

@Entity
@Table(name="PRODUCT")
public class Product extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PRODUCT_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="ROOM_ID", nullable = true)
	private Room room;
	
	
	//@Length(max = 50)
	@Column(name = "PRODUCT_CODE")
	private String productCode;
	
	//@NotNull
	//@Length(max = 75)
	@Column(name = "NAME")
	private String name;

	@Column(name = "ISBN")
	private String isbn;
	
	@Column(name = "PAGES")
	private int pages;

	@Column(name = "PUBLICATION_YEAR")
	private int publicationYear;

	@Column(name = "EDITION")
	private String edition;
	
	@Column(name = "RETURNABLE")
	private Short returnable=0;

	@ManyToOne
	@JoinColumn(name = "AUTHOR_ID", nullable = true)
	private Author author;

	@ManyToOne
	@JoinColumn(name = "PUBLISHER_ID", nullable = true)
	private Publisher publisher;

	@ManyToOne
	@JoinColumn(name = "LANGUAGE_ID", nullable = true)
	private Language language;
	
	@ManyToOne
	@JoinColumn(name = "BRAND_ID", nullable = true)
	private Brand brand;
	
	@ManyToOne
	@JoinColumn(name = "CATEGORY_ID", nullable = true)
	private Category category;

	@Column(name = "PIC")
	private String pic;
	 
	@Column(name = "QTY")
	private Integer qty=0;
	 
	@Column(name = "QTY_IN_STOCK")
	private Integer qtyInStock=0;	
	 
	@Column(name = "MIN_QTY")
	private Integer minQty=0;
	
	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name="STATUS")
	private Short status = 1;
	

	@Transient
	private Integer quantityOrdered;
	
	@Transient
	private Double totalAmount;
	
	@Transient
	private Double discountAmount;
	
	

	public Integer getMinQty() {
		return minQty;
	}

	public void setMinQty(Integer minQty) {
		this.minQty = minQty;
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

 

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}

	public Publisher getPublisher() {
		return publisher;
	}

	public void setPublisher(Publisher publisher) {
		this.publisher = publisher;
	}

	public Language getLanguage() {
		return language;
	}

	public void setLanguage(Language language) {
		this.language = language;
	}

	public Brand getBrand() {
		return brand;
	}

	public void setBrand(Brand brand) {
		this.brand = brand;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean getStatus() {
		return status==1?true:false;
	}


	public void setStatus(boolean status) {
		this.status = (short) (status==true?1:0);
	}
	
	
	public boolean getReturnable() {
		return returnable==1?true:false;
	}


	public void setReturnable(boolean returna) {
		this.returnable = (short) (returna==true?1:0);
	}

	public Integer getQuantityOrdered() {
		return quantityOrdered;
	}

	public void setQuantityOrdered(Integer quantityOrdered) {
		this.quantityOrdered = quantityOrdered;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}
	
}
