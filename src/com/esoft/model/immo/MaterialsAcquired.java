package com.esoft.model.immo;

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

@Entity
@Table(name = "MATERIALS_ACQUIRED")
public class MaterialsAcquired extends BaseEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MATERIALS_ACQUIRED_ID", unique = true)
    private Long id;

	@Column(name = "DATE_ENTRY_INTO_STORE")
	private Date dateEntryIntoStore;
	
	@Column(name = "QUANTITY")
	private Integer quantity;
	
	@Column(name = "UNIT_PRICE")
	private Double unitPrice;
	
	@Column(name = "AMOUNT_PURCHASE")
	private Double amountPurchase;
	
	@Column(name = "AMOUNT_TOTAL")
	private Double amountTotal;
	
	@Column(name = "AMOUNT_CUSTOMS")
	private Double amountCustoms;
	
	@Column(name = "REFERENCE")
	private String reference;
	
	@Column(name = "FEATURES")
	private String features;
	
	@ManyToOne
	@JoinColumn(name = "IMMOBILIZATION_RECEPTION_ID")
	private Reception reception;
	
	@ManyToOne
	@JoinColumn(name = "MATERIAL_ID")
	private Material material;
	
	@ManyToOne
	@JoinColumn(name = "VENDOR_ID")
	private Vendor vendor;
	
	@ManyToOne
	@JoinColumn(name = "MATERIAL_BRAND_ID")
	private MaterialBrand materialBrand;

	
	public Long getId() {
		return id;
	}

	public MaterialsAcquired setId(Long id) {
		this.id = id;
		return this;
	}

	public Date getDateEntryIntoStore() {
		return dateEntryIntoStore;
	}

	public MaterialsAcquired setDateEntryIntoStore(Date dateEntryIntoStore) {
		this.dateEntryIntoStore = dateEntryIntoStore;
		return this;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public MaterialsAcquired setQuantity(Integer quantity) {
		this.quantity = quantity;
		return this;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public MaterialsAcquired setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
		return this;
	}

	public Double getAmountPurchase() {
		return amountPurchase;
	}

	public MaterialsAcquired setAmountPurchase(Double amountPurchase) {
		this.amountPurchase = amountPurchase;
		return this;
	}

	public Double getAmountTotal() {
		return amountTotal;
	}

	public MaterialsAcquired setAmountTotal(Double amountTotal) {
		this.amountTotal = amountTotal;
		return this;
	}

	public Double getAmountCustoms() {
		return amountCustoms;
	}

	public MaterialsAcquired setAmountCustoms(Double amountCustoms) {
		this.amountCustoms = amountCustoms;
		return this;
	}

	public String getReference() {
		return reference;
	}

	public MaterialsAcquired setReference(String reference) {
		this.reference = reference;
		return this;
	}

	public String getFeatures() {
		return features;
	}

	public MaterialsAcquired setFeatures(String features) {
		this.features = features;
		return this;
	}
	

	public Reception getReception() {
		return reception;
	}

	public MaterialsAcquired setReception(Reception reception) {
		this.reception = reception;
		return this;
	}

	public Material getMaterial() {
		return material;
	}

	public MaterialsAcquired setMaterial(Material material) {
		this.material = material;
		return this;
	}

	public Vendor getVendor() {
		return vendor;
	}

	public MaterialsAcquired setVendor(Vendor vendor) {
		this.vendor = vendor;
		return this;
	}

	public MaterialBrand getMaterialBrand() {
		return materialBrand;
	}

	public MaterialsAcquired setMaterialBrand(MaterialBrand materialBrand) {
		this.materialBrand = materialBrand;
		return this;
	}
	
	
	
}
