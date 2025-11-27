package com.esoft.model.immo;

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
@Table(name = "MATERIALS_FEATURE")
public class MaterialsFeature  extends BaseEntity{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MATERIALS_FEATURE_ID", unique = true)
    private Long id;
	
	public Long getId() {
		return id;
	}

	@ManyToOne
	@JoinColumn(name = "MATERIALS_ACQUIRED_ID")
	private MaterialsAcquired materialsAcquired;
	
	@ManyToOne
	@JoinColumn(name = "IMMOBILIZATION_FEATURES_ID")
	private Features features;
	
	
	public MaterialsFeature setId(Long id) {
		this.id = id;
		return this;
	}


	public MaterialsAcquired getMaterialsAcquired() {
		return materialsAcquired;
	}


	public MaterialsFeature setMaterialsAcquired(MaterialsAcquired materialsAcquired) {
		this.materialsAcquired = materialsAcquired;
		return this;
	}


	public Features getFeatures() {
		return features;
	}


	public MaterialsFeature setFeatures(Features features) {
		this.features = features;
		return this;
	}

	
}
