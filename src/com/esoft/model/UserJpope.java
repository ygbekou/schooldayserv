package com.esoft.model;

import java.io.Serializable;
import javax.persistence.*;

import org.hibernate.annotations.ColumnTransformer;

import java.sql.Timestamp;
import java.util.List;
import java.math.BigInteger;

/**
 * The persistent class for the users database table.
 * 
 */
@Entity
@Table(name="USERJPOPE")
public class UserJpope  extends BaseEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "USER_ID", unique = true, nullable = false)
	private Long id;

	@Column(name="LAST_NAME")
	private String lastName; 
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="E_MAIL")
	private String email;

	@Column(name="PHONE")
	private String phone;
	
	@Column(name="ADDRESS")
	private String address; 

	@Column(name="COMPANY")
	private String company;
	
	@Column(name="COMPANY_CONTACT")
	private String companyContact;

	@Column(name="POST")
	private String post;
	
	@Column(name="SEX")
	private String sex;
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getCompanyContact() {
		return companyContact;
	}

	public void setCompanyContact(String companyContact) {
		this.companyContact = companyContact;
	}

	public String getPost() {
		return post;
	}

	public void setPost(String post) {
		this.post = post;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

}