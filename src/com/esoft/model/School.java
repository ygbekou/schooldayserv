package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.ColumnTransformer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "SCHOOL")
public class School extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SCHOOL_ID")
	private Long id;

	@Column(name = "CITY")
	private String city;

	@ManyToOne
	@JoinColumn(name = "COUNTRY_ID")
	private Country country;

	private String email;

	@Column(name = "NAME")
	private String name;

	@Column(name = "ADDRESS")
	private String address;

	@Column(name = "SHORT_NAME")
	private String shortName;

	@Column(name = "PHONE")
	private String phone;

	@Column(name = "REPORT_HEADER")
	private String reportHeader;

	@Column(name = "DIRECTOR")
	private String director;

	@Column(name = "SLOGAN")
	private String slogan;

	@Column(name = "INSPECTOR")
	private String inspector;

	@Column(name = "SHOW_REPORT_HEADER")
	private Short showReportHeader = 1;

	@Column(name = "SHOW_DEFAULT_PASSWORD")
	private Short showDefaultPassword = 0;

	@Column(name = "GENERATE_RANDOM_PASSWORD")
	private Short generateRandomPassword = 0;

	@Column(name = "GENERATE_MATRICULE")
	private Short generateMatricule = 0;

	@Column(name = "DISPLAY_RANG")
	private Short displayRang = 0;

	@Column(name = "BAREM_PRIMAIRE")
	private Integer baremPrimaire = 10;

	@Column(name = "BAREM_COLLEGE")
	private Integer baremCollege = 20;
 
	@Column(name="BEGIN_TIME")
	private String beginTime;
	
	@Column(name="END_TIME")
	private String endTime;

	@Column(name = "LMD_USED")
	private Short lmdUsed = 1;
	
	@Column(name="DEP_GRADE")
	private String depGrade;
	
	private String code;
	
	@ColumnTransformer(
			   read="AES_DECRYPT(UNHEX(DEFAULT_PASSWORD), UNHEX(SHA2('The secret passphrase', 512)))",
			   write="HEX(AES_ENCRYPT(?, UNHEX(SHA2('The secret passphrase', 512))))"
			)
	@Column(name="DEFAULT_PASSWORD")
	private String defaultPassword;

	public String getBeginTime() {
		return beginTime;
	}

	public void setBeginTime(String beginTime) {
		this.beginTime = beginTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	@JsonIgnore
	public String getDefaultPassword() {
		return defaultPassword;
	}

	@JsonProperty
	public void setDefaultPassword(String defaultPassword) {
		this.defaultPassword = defaultPassword;
	}

	public String getSlogan() {
		return slogan;
	}

	public void setSlogan(String slogan) {
		this.slogan = slogan;
	}

	public boolean getDisplayRang() {
		return displayRang == 1 ? true : false;
	}

	public void setDisplayRang(boolean displayRang) {
		this.displayRang = displayRang == true ? (short) 1 : 0;
	}


	public boolean getLmdUsed() {
		return lmdUsed == 1 ? true : false;
	}

	public void setLmdUsed(boolean lmdUsed) {
		this.lmdUsed = lmdUsed == true ? (short) 1 : 0;
	}
	
	public Integer getBaremPrimaire() {
		return baremPrimaire;
	}

	public void setBaremPrimaire(Integer baremPrimaire) {
		this.baremPrimaire = baremPrimaire;
	}

	public Integer getBaremCollege() {
		return baremCollege;
	}

	public void setBaremCollege(Integer baremCollege) {
		this.baremCollege = baremCollege;
	}

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
 
	public String getReportHeader() {
		return reportHeader;
	}

	public void setReportHeader(String reportHeader) {
		this.reportHeader = reportHeader;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public String getInspector() {
		return inspector;
	}

	public void setInspector(String inspector) {
		this.inspector = inspector;
	}

	public boolean getShowReportHeader() {
		return showReportHeader == 1 ? true : false;
	}

	public void setShowReportHeader(boolean showReportHeader) {
		this.showReportHeader = showReportHeader == true ? (short) 1 : 0;
	}

	public boolean getGenerateMatricule() {
		return generateMatricule == 1 ? true : false;
	}

	public void setGenerateMatricule(boolean generateMat) {
		this.generateMatricule = generateMat == true ? (short) 1 : 0;
	}

	public boolean getShowDefaultPassword() {
		return showDefaultPassword == 1 ? true : false;
	}

	public void setShowDefaultPassword(boolean showDefaultPassword) {
		this.showDefaultPassword = showDefaultPassword == true ? (short) 1 : 0;
	}

	public boolean getGenerateRandomPassword() {
		return generateRandomPassword == 1 ? true : false;
	}

	public void setGenerateRandomPassword(boolean generateRandomPassword) {
		this.generateRandomPassword = generateRandomPassword == true ? (short) 1 : 0;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if (obj instanceof School) {
			return ((School) obj).getId().equals(id);
		}
		return false;
	}

	public String getDepGrade() {
		return depGrade;
	}

	public void setDepGrade(String depGrade) {
		this.depGrade = depGrade;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}
	
}
