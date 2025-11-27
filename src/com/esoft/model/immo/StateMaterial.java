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
@Table(name = "IMMOBILIZATION_STATE_MATERIAL")
public class StateMaterial extends BaseEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "STATE_MATERIAL_ID", unique = true)
    private Long id;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name = "IS_ACTIF")
	private Boolean isActif;
	
	@Column(name = "START_DATE")
	private Date startDate;
	
	@Column(name = "END_DATE")
	private Date endDate;
	
	@ManyToOne
	@JoinColumn(name = "IMMOBILIZATION_STATE_ID")
	private State state;
	
	@ManyToOne
	@JoinColumn(name = "MATERIAL_ACQUIRED_ID")
	private MaterialAcquired materialAcquired;
	

	public Long getId() {
		return id;
	}

	public StateMaterial setId(Long id) {
		this.id = id;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public StateMaterial setDescription(String description) {
		this.description = description;
		return this;
	}

	public Boolean getIsActif() {
		return isActif;
	}

	public StateMaterial setIsActif(Boolean isActif) {
		this.isActif = isActif;
		return this;
	}

	public Date getStartDate() {
		return startDate;
	}

	public StateMaterial setStartDate(Date startDate) {
		this.startDate = startDate;
		return this;
	}

	public Date getEndDate() {
		return endDate;
	}

	public StateMaterial setEndDate(Date endDate) {
		this.endDate = endDate;
		return this;
	}

	public State getState() {
		return state;
	}

	public StateMaterial setState(State state) {
		this.state = state;
		return this;
	}

	public MaterialAcquired getMaterialAcquired() {
		return materialAcquired;
	}

	public StateMaterial setMaterialAcquired(MaterialAcquired materialAcquired) {
		this.materialAcquired = materialAcquired;
		return this;
	}
	
	
}
