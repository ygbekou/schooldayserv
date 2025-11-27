package com.esoft.model.immo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "VENDOR")
public class Vendor extends BaseEntity{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VENDOR_ID", unique = true)
    private Long id;
	
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;

	public Long getId() {
		return id;
	}

	public Vendor setId(Long id) {
		this.id = id;
		return this;
	}


	public String getName() {
		return name;
	}

	public Vendor setName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public Vendor setDescription(String description) {
		this.description = description;
		return this;
	}
	
}
