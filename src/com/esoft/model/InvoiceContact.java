package com.esoft.model;

import java.io.Serializable;
import javax.persistence.*;

import org.hibernate.annotations.ColumnTransformer;

import java.sql.Timestamp;
import java.math.BigInteger;

/**
 * The persistent class for the users database table.
 * 
 */
@Entity
@Table(name="INVOICE_CONTACT")
public class InvoiceContact  extends BaseEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "INVOICE_CONTACT_ID", unique = true, nullable = false)
	private Long id;

	@Column(name="E_MAIL")
	private String email;
	
	@Column(name="LAST_NAME")
	private String lastName; 
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="PHONE")
	private String phone;
	
	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	@Transient
	private String error;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}