package com.esoft.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="AIREGISTER")
public class AiRegister extends BaseEntity {
	@Id
	@Column(name="AIREGISTER_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name="E_MAIL")
	private String email;
	
	@Column(name="LAST_NAME")
	private String lastName; 
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="CITY_RESIDENCE")
	private String cityResidence;
	
	@ManyToOne
	@JoinColumn(name = "COUNTRY_RESIDENCE", nullable = true)
	private Country countryResidence;
	
	@Column(name="PHONE")
	private String phone;

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return this.id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getEmail() {
		// TODO Auto-generated method stub
		return this.email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getFirstName() {
		// TODO Auto-generated method stub
		return this.firstName;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public String getLastName() {
		// TODO Auto-generated method stub
		return this.lastName;
	}
	
	public void setlastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getCityResidence() {
		// TODO Auto-generated method stub
		return this.cityResidence;
	}
	
	public void setCityResidence(String cityResidence) {
		this.cityResidence = cityResidence;
	}
	
	public Country getCountryResidence() {
		// TODO Auto-generated method stub
		return this.countryResidence;
	}
	
	public void setCountryResidence(Country countryResidence) {
		this.countryResidence = countryResidence;
	}
	
	public String getPhone() {
		// TODO Auto-generated method stub
		return this.phone;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
}
