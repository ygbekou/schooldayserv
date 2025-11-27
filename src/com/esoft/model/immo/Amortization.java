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
@Table(name = "IMMOBILIZATION_AMORTIZATION")
public class Amortization  extends BaseEntity{

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IMMOBILIZATION_AMORTIZATION_ID", unique = true)
    private Long id;
	
	@Column(name = "NUMBER_MONTHS")
	private Integer numberMonths;
	
	@Column(name = "PREVIOUS_AMORTIZATIONS")
	private Double previousAmortization;
	
	@Column(name = "YEAR_AMORTIZATION_FINANCIAL")
	private Double yearAmortizationFinancial;
	
	@Column(name = "ACCUMULATED_AMORTIZATIONS")
	private Double accumulatedAmortization;
	
	@Column(name = "NET_BOOK_VALUE")
	private Double netBookValue;
	
	@ManyToOne
	@JoinColumn(name = "MATERIAL_ACQUIRED_ID")
	private MaterialAcquired materialAcquired;
	
	@ManyToOne
	@JoinColumn(name = "YEAR_ID")
	private Year year;

	public Long getId() {
		return id;
	}

	public Amortization setId(Long id) {
		this.id = id;
		return this;
	}

	public Integer getNumberMonths() {
		return numberMonths;
	}

	public Amortization setNumberMonths(Integer numberMonths) {
		this.numberMonths = numberMonths;
		return this;
	}

	public Double getPreviousAmortization() {
		return previousAmortization;
	}

	public Amortization setPreviousAmortization(Double previousAmortization) {
		this.previousAmortization = previousAmortization;
		return this;
	}

	public Double getYearAmortizationFinancial() {
		return yearAmortizationFinancial;
	}

	public Amortization setYearAmortizationFinancial(Double yearAmortizationFinancial) {
		this.yearAmortizationFinancial = yearAmortizationFinancial;
		return this;
	}

	public Double getAccumulatedAmortization() {
		return accumulatedAmortization;
	}

	public Amortization setAccumulatedAmortization(Double accumulatedAmortization) {
		this.accumulatedAmortization = accumulatedAmortization;
		return this;
	}

	public Double getNetBookValue() {
		return netBookValue;
	}

	public Amortization setNetBookValue(Double netBookValue) {
		this.netBookValue = netBookValue;
		return this;
	}

	public MaterialAcquired getMaterialAcquired() {
		return materialAcquired;
	}

	public Amortization setMaterialAcquired(MaterialAcquired materialAcquired) {
		this.materialAcquired = materialAcquired;
		return this;
	}

	public Year getYear() {
		return year;
	}

	public Amortization setYear(Year year) {
		this.year = year;
		return this;
	}
	
	
	
	
}
