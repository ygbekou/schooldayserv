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
@Table(name = "MATERIAL")
public class Material extends BaseEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MATERIAL_ID", unique = true)
    private Long id;
	
	@Column(name = "CODE")
	private String code;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "LIFETIME")
	private Double lifetime;
	
	@Column(name = "RATE")
	private Double rate;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "NATURE_ID")
	private Nature nature;
	
	@ManyToOne
	@JoinColumn(name = "ACCOUNTING_ACCOUNT_ID")
	private AccountingAccount accountingAccount;
	
	@ManyToOne
	@JoinColumn(name = "CATEGORY_MATERIAL_ID")
	private CategoryMaterial categoryMaterial;
	

	public Long getId() {
		return id;
	}

	public Material setId(Long id) {
		this.id = id;
		return this;
	}

	public String getCode() {
		return code;
	}

	public Material setCode(String code) {
		this.code = code;
		return this;
	}

	public String getName() {
		return name;
	}

	public Material setName(String name) {
		this.name = name;
		return this;
	}

	public Double getLifetime() {
		return lifetime;
	}

	public Material setLifetime(Double lifetime) {
		this.lifetime = lifetime;
		return this;
	}
	

	public Double getRate() {
		return rate;
	}

	public Material setRate(Double rate) {
		this.rate = rate;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public Material setDescription(String description) {
		this.description = description;
		return this;
	}

	public AccountingAccount getAccountingAccount() {
		return accountingAccount;
	}

	public Material setAccountingAccount(AccountingAccount accountingAccount) {
		this.accountingAccount = accountingAccount;
		return this;
	}

	public CategoryMaterial getCategoryMaterial() {
		return categoryMaterial;
	}

	public Material setCategoryMaterial(CategoryMaterial categoryMaterial) {
		this.categoryMaterial = categoryMaterial;
		return this;
	}

	public Nature getNature() {
		return nature;
	}

	public Material setNature(Nature nature) {
		this.nature = nature;
		return this;
	}
	
	
	
}
