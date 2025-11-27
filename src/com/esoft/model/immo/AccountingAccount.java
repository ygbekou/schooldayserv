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
@Table(name = "ACCOUNTING_ACCOUNT")
public class AccountingAccount extends BaseEntity{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACCOUNTING_ACCOUNT_ID", unique = true)
    private Long id;
	
	@Column(name = "ACCOUNT_NUMBER")
	private String accountNumber;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name = "LIFETIME")
	private Double lifetime;
	
	@ManyToOne
	@JoinColumn(name = "PARENT_ACCOUNTING_ACCOUNT_ID")
	private AccountingAccount parent;

	public Long getId() {
		return id;
	}

	public AccountingAccount setId(Long id) {
		this.id = id;
		return this;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public AccountingAccount setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
		return this;
	}

	public String getName() {
		return name;
	}

	public AccountingAccount setName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public AccountingAccount setDescription(String description) {
		this.description = description;
		return this;
	}

	public AccountingAccount getParent() {
		return parent;
	}

	public AccountingAccount setParent(AccountingAccount parent) {
		this.parent = parent;
		return this;
	}

	public Double getLifetime() {
		return lifetime;
	}

	public AccountingAccount setLifetime(Double lifetime) {
		this.lifetime = lifetime;
		return this;
	}
	
	

}
