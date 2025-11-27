package com.esoft.model.grh;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "PERSON_TYPE")
public class PersonType  extends BaseEntity{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PERSON_TYPE_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "NAME")
    private String name;
    
    @Column(name = "RATE")
    private Double rate;
    
    

	public PersonType() {
		super();
	}



	public PersonType(Long id, String name, Double rate) {
		super();
		this.id = id;
		this.name = name;
		this.rate = rate;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public Double getRate() {
		return rate;
	}



	public void setRate(Double rate) {
		this.rate = rate;
	}



	public void setId(Long id) {
		this.id = id;
	}



	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return this.id;
	}

}
