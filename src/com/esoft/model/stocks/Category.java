package com.esoft.model.stocks;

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
@Table(name="CATEGORY")
public class Category extends BaseEntity {
	
	@Id
	@Column(name ="CATEGORY_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name ="NAME")
	private String name;

	@ManyToOne
	@JoinColumn(name = "PARENT_CATEGORY_ID", nullable = true)
	private Category parent;

	@Column(name ="FINE_PER_PERIOD")
	private Double finePerPeriod;
	
	@Column(name ="NBR_DAYS_PER_FINE")
	private Integer nbrDaysPerFine;
	
	@Column(name ="LOAN_PERIOD")
	private Integer loanPeriod;

	public Category(){}
	public Category(Long id, String name, Category parent, Double finePerPeriod, 
			Integer nbrDaysPerFine, Integer loanPeriod) {
		this.id = id;
		this.name = name;
		this.parent = parent;
		this.finePerPeriod = finePerPeriod;
		this.nbrDaysPerFine = nbrDaysPerFine;
		this.loanPeriod = loanPeriod;
	}
	
	@Override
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

	public Category getParent() {
		return parent;
	}

	public void setParent(Category parent) {
		this.parent = parent;
	}
	public Double getFinePerPeriod() {
		return finePerPeriod;
	}
	public void setFinePerPeriod(Double finePerPeriod) {
		this.finePerPeriod = finePerPeriod;
	}
	public Integer getNbrDaysPerFine() {
		return nbrDaysPerFine;
	}
	public void setNbrDaysPerFine(Integer nbrDaysPerFine) {
		this.nbrDaysPerFine = nbrDaysPerFine;
	}
	public Integer getLoanPeriod() {
		return loanPeriod;
	}
	public void setLoanPeriod(Integer loanPeriod) {
		this.loanPeriod = loanPeriod;
	}
}
