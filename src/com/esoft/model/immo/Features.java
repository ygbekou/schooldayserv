package com.esoft.model.immo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "IMMOBILIZATION_FEATURES")
public class Features extends BaseEntity{

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IMMOBILIZATION_FEATURES_ID", unique = true)
    private Long id;
	
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "VALUE")
	private String value;

	public Long getId() {
		return id;
	}

	public Features setId(Long id) {
		this.id = id;
		return this;
	}


	public String getName() {
		return name;
	}

	public Features setName(String name) {
		this.name = name;
		return this;
	}

	public String getValue() {
		return value;
	}

	public Features setValue(String value) {
		this.value = value;
		return this;
	}
	
}
