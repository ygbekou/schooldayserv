package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;;

@Entity
@Table(name="BUILDING")
public class Building extends BaseEntity {
	
	@Id
	@Column(name ="BUILDING_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name ="NAME")
	private String name;

	public Building(){}
	public Building(Long id, String name) {
		this.id = id;
		this.name = name;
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

}
