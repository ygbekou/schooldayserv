package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "CURRENCY")
public class Currency extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CURRENCY_ID")
	private Long id;

	@Column(name = "NAME")
	private String name;

	@Column(name = "CODE")
	private String code;

	@Column(name = "SYMBOL")
	private String symbol;

	@Column(name = "MAIN")
	private Short main;
	
	@Column(name = "SUPPORT_ONLINE_PAY")
	private Short supportOnlinePay;

	@Column(name = "FACTOR")
	private Double factor;

	public String getCode() {
		return code;
	}

	public Short getSupportOnlinePay() {
		return supportOnlinePay;
	}

	public void setSupportOnlinePay(Short supportOnlinePay) {
		this.supportOnlinePay = supportOnlinePay;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public Currency() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public Short getMain() {
		return main;
	}

	public void setMain(Short main) {
		this.main = main;
	}

	public Double getFactor() {
		return factor;
	}

	public void setFactor(Double factor) {
		this.factor = factor;
	}

}
