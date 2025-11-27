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
@Table(name = "CLIENT")
public class Client extends BaseEntity implements Serializable, Comparable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CLIENT_ID", unique = true, nullable = false)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "COUNTRY_ID", nullable = true)
	private Country country;

	@Column(name = "E_MAIL")
	private String email;

	@Column(name = "NAME")
	private String name;

	@Column(name = "WEB_URL")
	private String webUrl;

	@Column(name = "REST_URL")
	private String restUrl;

	@Column(name = "ZIP_CODE")
	private String zipCode;

	@Column(name = "ADDRESS")
	private String address;

	@Column(name = "CITY")
	private String city;

	@Column(name = "PHONE")
	private String phone;

	@Column(name = "CELL_PHONE")
	private String cellPhone; 

	// '0-Pending Approval, 1- Approved/Active, 2- Rejected, 3-
	// Inactive/Deactivated';
	@Column(name = "STATUS")
	private short status;

	public String getCellPhone() {
		return cellPhone;
	}

	public void setCellPhone(String cellPhone) {
		this.cellPhone = cellPhone;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public Client() {
	}

	public Client(long id) {
		// TODO Auto-generated constructor stub
		this.id = id;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

 
	public short getStatus() {
		return this.status;
	}

	public void setStatus(short status) {
		this.status = status;
	}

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

	public void setName(String name) {
		this.name = name;
	}

	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	public String getWebUrl() {
		return webUrl;
	}

	public void setWebUrl(String webUrl) {
		this.webUrl = webUrl;
	}

	public String getRestUrl() {
		return restUrl;
	}

	public void setRestUrl(String restUrl) {
		this.restUrl = restUrl;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getName() {
		return name;
	}

	@Override
	public int compareTo(Object arg0) {
		if (name != null && ((Client) arg0).name != null) {
			return ((Client) arg0).name.compareTo(this.name);
		}
		return 0;
	}
}