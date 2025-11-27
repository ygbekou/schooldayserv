package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="DEPARTMENT")
public class Department extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="DEPARTMENT_ID")
	private Long id;
	
	@Column(name="NAME")
	private String name;
	
	@Column(name="DISPLAY")
	private Short display;
	
	@Column(name="RANK")
	private Integer rank;

	public Department(){
		
	}
	public Department(Long id, String name, Short display, Integer rank) {
		super();
		this.id = id;
		this.name = name;
		this.display = display;
		this.rank=rank;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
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
	
 
	public Short getDisplay() {
		return display;
	}

	public void setDisplay(Short display) {
		this.display = display;
	}

	@Override
	public String toString() {
		return name;
	}
}
