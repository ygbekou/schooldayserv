package com.esoft.model.immo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;
@Entity
@Table(name = "IMMOBILIZATION_NATURE")
public class Nature extends BaseEntity{


	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NATURE_ID", unique = true)
    private Long id;
	
	@Column(name = "CODE")
	private String code;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;

	public Long getId() {
		return id;
	}

	public Nature setId(Long id) {
		this.id = id;
		return this;
	}


	public String getCode() {
		return code;
	}

	public Nature setCode(String code) {
		this.code = code;
		return this;
	}
	
	public String getName() {
		return name;
	}

	public Nature setName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public Nature setDescription(String description) {
		this.description = description;
		return this;
	}
	
}
