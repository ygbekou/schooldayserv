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
@Table(name = "PLACE")
public class Place extends BaseEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PLACE_ID", unique = true)
    private Long id;
	
	@Column(name = "CODE")
	private String code;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "PARENT_PLACE_ID")
	private Place parent;

	public Long getId() {
		return id;
	}

	public Place setId(Long id) {
		this.id = id;
		return this;
	}

	public String getCode() {
		return code;
	}

	public Place setCode(String code) {
		this.code = code;
		return this;
	}

	public String getName() {
		return name;
	}

	public Place setName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public Place setDescription(String description) {
		this.description = description;
		return this;
	}

	public Place getParent() {
		return parent;
	}

	public Place setParent(Place parent) {
		this.parent = parent;
		return this;
	}
	
}
