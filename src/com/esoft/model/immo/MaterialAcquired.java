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
@Table(name = "MATERIAL_ACQUIRED")
public class MaterialAcquired extends BaseEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MATERIAL_ACQUIRED_ID", unique = true)
    private Long id;
	
	@Column(name = "IDENTIFICATION_CODE")
	private String identificationCode;
	
	@Column(name = "SERIAL_NUMBER")
	private String serialNumber;
	
	@Column(name = "LAST_ASSIGNMENT_DATE")
	private Date lastAssignmentDate;
	
	@Column(name = "IS_AFFECTED")
	private Boolean isAffected;
	
	@Column(name = "FIRST_RELEASE_DATE_IN_STORE")
	private Date firstReleaseDateInStore;
	
	@Column(name = "ORIGIN_VALUE")
	private Double originValue;
	
	@Column(name = "AMOUNT_PURCHASE")
	private Double amountPurchase;
	
	@Column(name = "AMOUNT_CUSTOMS")
	private Double amountCustoms;
	
	@ManyToOne
	@JoinColumn(name = "MATERIALS_ACQUIRED_ID")
	private MaterialsAcquired materialsAcquired;

	public Long getId() {
		return id;
	}

	public MaterialAcquired setId(Long id) {
		this.id = id;
		return this;
	}

	public String getIdentificationCode() {
		return identificationCode;
	}

	public MaterialAcquired setIdentificationCode(String identificationCode) {
		this.identificationCode = identificationCode;
		return this;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public MaterialAcquired setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
		return this;
	}

	public Date getLastAssignmentDate() {
		return lastAssignmentDate;
	}

	public MaterialAcquired setLastAssignmentDate(Date lastAssignmentDate) {
		this.lastAssignmentDate = lastAssignmentDate;
		return this;
	}

	public Boolean getIsAffected() {
		return isAffected;
	}

	public MaterialAcquired setIsAffected(Boolean isAffected) {
		this.isAffected = isAffected;
		return this;
	}

	public Date getFirstReleaseDateInStore() {
		return firstReleaseDateInStore;
	}

	public MaterialAcquired setFirstReleaseDateInStore(Date firstReleaseDateInStore) {
		this.firstReleaseDateInStore = firstReleaseDateInStore;
		return this;
	}

	public Double getOriginValue() {
		return originValue;
	}

	public MaterialAcquired setOriginValue(Double originValue) {
		this.originValue = originValue;
		return this;
	}

	public Double getAmountPurchase() {
		return amountPurchase;
	}

	public MaterialAcquired setAmountPurchase(Double amountPurchase) {
		this.amountPurchase = amountPurchase;
		return this;
	}

	public Double getAmountCustoms() {
		return amountCustoms;
	}

	public MaterialAcquired setAmountCustoms(Double amountCustoms) {
		this.amountCustoms = amountCustoms;
		return this;
	}

	public MaterialsAcquired getMaterialsAcquired() {
		return materialsAcquired;
	}

	public MaterialAcquired setMaterialsAcquired(MaterialsAcquired materialsAcquired) {
		this.materialsAcquired = materialsAcquired;
		return this;
	}

	
	
	
}
