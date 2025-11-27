package com.esoft.model.immo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "IMMOBILIZATION_STATE")
public class State extends BaseEntity{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IMMOBILIZATION_STATE_ID", unique = true)
    private Long id;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	public State() {
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public State setId(Long id) {
		this.id = id;
		return this;
	}

	public String getName() {
		return name;
	}

	public State setName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public State setDescription(String description) {
		this.description = description;
		return this;
	}
	
}
