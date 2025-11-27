package com.esoft.model.immo;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "IMMOBILIZATION_RECEPTION")
public class Reception extends BaseEntity{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IMMOBILIZATION_RECEPTION_ID", unique = true)
    private Long id;
	
	
	@Column(name = "PURCHASE_ORDER_NUMBER")
	private String purchaseOrderNumber;
	
	@Column(name = "DOC_PURCHASE_ORDER")
	private String docPurchaseOrder;
	
	@Column(name = "ORDER_DATE")
	private Date orderDate;

	@Column(name = "AMOUNT_CUSTOMS")
	private Double amountCustoms;
	
	@Column(name = "AMOUNT_PURCHASE")
	private Double amountPurchase;
	
	@Column(name = "AMOUNT_TOTAL")
	private Double amountTotal;
	
	@Column(name = "SLIP_NUMBER")
	private String slipNumber;

	@Column(name = "SUPPLIER_INVOICE_NUMBER")
	private String supplierInvoiceNumber;
	
	@Column(name = "DOC_SUPPLIER_INVOICE")
	private String docSupplierInvoice;
	
	//@Temporal(TemporalType.DATE)
	@Column(name = "RECEPTION_DATE")
	private Date receptionDate;
	
	@Column(name = "PROCES_VERBAL_NUMBER")
	private String procesVerbaleNumber;

	public String getPurchaseOrderNumber() {
		return purchaseOrderNumber;
	}

	public Reception setPurchaseOrderNumber(String purchaseOrderNumber) {
		this.purchaseOrderNumber = purchaseOrderNumber;
		return this;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public Reception setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
		return this;
	}

	public Double getAmountCustoms() {
		return amountCustoms;
	}

	public Reception setAmountCustoms(Double amountCustoms) {
		this.amountCustoms = amountCustoms;
		return this;
	}

	public Double getAmountPurchase() {
		return amountPurchase;
	}

	public Reception setAmountPurchase(Double amountPurchase) {
		this.amountPurchase = amountPurchase;
		return this;
	}

	public Double getAmountTotal() {
		return amountTotal;
	}

	public Reception setAmountTotal(Double amountTotal) {
		this.amountTotal = amountTotal;
		return this;
	}

	public String getSlipNumber() {
		return slipNumber;
	}

	public Reception setSlipNumber(String slipNumber) {
		this.slipNumber = slipNumber;
		return this;
	}

	public String getSupplierInvoiceNumber() {
		return supplierInvoiceNumber;
	}

	public Reception setSupplierInvoiceNumber(String supplierInvoiceNumber) {
		this.supplierInvoiceNumber = supplierInvoiceNumber;
		return this;
	}

	public Date getReceptionDate() {
		return receptionDate;
	}

	public Reception setReceptionDate(Date receptionDate) {
		this.receptionDate = receptionDate;
		return this;
	}

	public String getProcesVerbaleNumber() {
		return procesVerbaleNumber;
	}

	public Reception setProcesVerbaleNumber(String procesVerbaleNumber) {
		this.procesVerbaleNumber = procesVerbaleNumber;
		return this;
	}

	public Long getId() {
		return id;
	}

	public Reception setId(Long id) {
		this.id = id;
		return this;
	}

	public String getDocPurchaseOrder() {
		return docPurchaseOrder;
	}

	public Reception setDocPurchaseOrder(String docPurchaseOrder) {
		this.docPurchaseOrder = docPurchaseOrder;
		return this;
	}

	public String getDocSupplierInvoice() {
		return docSupplierInvoice;
	}

	public Reception setDocSupplierInvoice(String docSupplierInvoice) {
		this.docSupplierInvoice = docSupplierInvoice;
		return this;
	}
	

}
