package com.esoft.model.immo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "YEAR")
public class Year extends BaseEntity{

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "YEAR_ID", unique = true)
    private Long id;
	
	
	@Column(name = "NAME")
	private String name;
	
	public Long getId() {
		return id;
	}

	public Year setId(Long id) {
		this.id = id;
		return this;
	}


	public String getName() {
		return name;
	}

	public Year setName(String name) {
		this.name = name;
		return this;
	}

	
}
