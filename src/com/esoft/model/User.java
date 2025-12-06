package com.esoft.model;

import java.io.Serializable;
import javax.persistence.*;

import org.hibernate.annotations.ColumnTransformer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.math.BigInteger;

/**
 * The persistent class for the users database table.
 * 
 */
@Entity
@Table(name="USERS")
@JsonIgnoreProperties(ignoreUnknown = true)
public class User  extends BaseEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "USER_ID", unique = true, nullable = false)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "COUNTRY_RESIDENCE", nullable = true)
	private Country countryResidence;
 
	@Column(name="CURRENT_LOCALE")
	private String currentLocale;

	@Column(name="USER_NAME")
	private String userName; 

	@Column(name="E_MAIL")
	private String email;
	
	@Column(name="LAST_NAME")
	private String lastName; 
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="MIDDLE_NAME")
	private String middleName;
	
	@Column(name="ZIP_CODE")
	private String zipCode;
	
	@Column(name="PIC")
	private String pic="user.jpg"; 
	
	@Column(name="ADDRESS")
	private String address; 

	@Column(name="BIRTH_DATE")
	private Timestamp birthDate;

	@Column(name="CITY_RESIDENCE")
	private String cityResidence;

	@Column(name="CITY_OF_BIRTH")
	private String cityOfBirth;
	
	@ColumnTransformer(
			   read="AES_DECRYPT(UNHEX(password), UNHEX(SHA2('The secret passphrase', 512)))",
			   write="HEX(AES_ENCRYPT(?, UNHEX(SHA2('The secret passphrase', 512))))"
			)
	@Column(name="PASSWORD")
	private String password;

	@Column(name="PHONE")
	private String phone;

	@Column(name="CELL_PHONE")
	private String cellPhone;
	
	// '1 - Admin, 2- Teacher, 3- Student, 4- Parent, 5-Employe, 7-AdminSchool'; 
	@Column(name="ROLE")
	private Short role;

	@Column(name="SEX")
	private String sex="F";

	// '0-Pending Approval, 1- Approved/Active, 2- Rejected, 3- Inactive/Deactivated';
	@Column(name="STATUS")
	private short status;
	
	@ManyToOne
	@JoinColumn(name = "COUNTRY_ORIGIN", nullable = true)
	private Country countryOrigin;
	

	@ManyToOne
	@JoinColumn(name = "COMPANY", nullable = true)
	private Company company;
	
	@ManyToOne
	@JoinColumn(name = "NATIONALITY", nullable = true)
	private Country nationality;
	
	@ManyToOne
	@JoinColumn(name = "SELLER", nullable = true)
	private User seller;
	
	@Column(name = "BOURSE_BCS", nullable = true)
	private String bourse_bcs;
	
	@Column(name = "BOURSE_MERITE", nullable = true)
	private String bourse_merite;
	
	@Column(name = "BOURSE_STUDYNOW", nullable = true)
	private String bourse_studynow;
	
	@Column(name = "BOURSE_JOB", nullable = true)
	private String bourse_job;
	
	@Column(name="NUM_PIECE_IDENTITE")
	private String numPieceIdentite;
	
	@Column(name = "lAST_DEGREE")
	private String lastDegree;
	
	@Column(name="NATURE_OF_HANDICAP")
	private String natureOfHandicap;
	
	@Column(name="SPECIFIC_NEEDS")
	private String specificNeeds;
	
	@Column(name="HAS_MEDICAL_CERTIFICATION")
	private boolean hasMedicalCertification;
	
	@Column(name="PROFESSIONAL_PROJECT")
	private String professionalProject;
	
	@Column(name="MOTIVATION")
	private String motivation;
	
	@Column(name="IS_ORPHANED_FROM_FATHER")
	private boolean isOrphanedFromFather;
	
	@Column(name="IS_ORPHANED_FROM_MOTHER")
	private boolean isOrphanedFromMother;
	
	@Column(name="IS_DISABLED")
	private boolean isDisabled;
	
	@Column(name="HAS_NEEDY_FAMILY")
	private boolean hasNeedyFamily;
	
	// 0 = Accès en lecture et écriture | 1 = Accès en lecture
	
	@Column(name="USER_ACCESS")
	private int userAccess;
	
	@Column(name="IS_ALLOWED_TO_CONNECT")
	private boolean isAllowedToConnect;
	
	@Column(name="IS_CURRENTLY_CONNECTED")
	private boolean isCurrentlyConnected;
	
	 @Column(name="LAST_LOGIN_DATE")
	 private Timestamp lastLoginDate;
	
	@Transient
	private Date someDate;

	public Company getCompany() {
		return company;
	}

	public void setCompany(Company company) {
		this.company = company;
	}

	@ManyToOne
	@JoinColumn(name = "SMPP_ID", nullable = true)
	private SMPP smpp;
	
	@Transient
	private boolean sendMail;
	
	@Transient
	private Long countryResidence1;
	
	@Transient
	private boolean isOnline;	

	@Transient
	private String token;
	
	@Transient
	private String comments;
	
	@Transient
	private String currentDiploma;
	
	@Transient
	private SchoolYear schoolYear;
	 
	@Transient
	private College college;
	
	@Transient
	private Level level;
	
	@Transient
	private Long level1;
	
	@Transient
	private String name;
	
	@Transient
	private String event;
	
	@Transient
	private String typeFormation;
	
	public String getCellPhone() {
		return cellPhone;
	}

	public void setCellPhone(String cellPhone) {
		this.cellPhone = cellPhone;
	}

	public SMPP getSmpp() {
		return smpp;
	}

	public void setSmpp(SMPP smpp) {
		this.smpp = smpp;
	}

	public boolean isSendMail() {
		return sendMail;
	}

	public void setSendMail(boolean sendMail) {
		this.sendMail = sendMail;
	}

	public String getEvent() {
		return event;
	}

	public void setEvent(String event) {
		this.event = event;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public String getCurrentDiploma() {
		return currentDiploma;
	}

	public void setCurrentDiploma(String currentDiploma) {
		this.currentDiploma = currentDiploma;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Country getCountryOrigin() {
		return countryOrigin;
	}

	public void setCountryOrigin(Country countryOrigin) {
		this.countryOrigin = countryOrigin;
	}
	
	public String getCityOfBirth() {
		return cityOfBirth;
	}

	public void setCityOfBirth(String cityOfBirth) {
		this.cityOfBirth = cityOfBirth;
	}

	public Country getCountryResidence() {
		return countryResidence;
	}

	public void setCountryResidence(Country countryResidence) {
		this.countryResidence = countryResidence;
	}

	public Country getNationality() {
		return nationality;
	}

	public void setNationality(Country nationality) {
		this.nationality = nationality;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	
	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}


	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public boolean isOnline() {
		return isOnline;
	}

	public void setOnline(boolean isOnline) {
		this.isOnline = isOnline;
	}

 	public User() {
	}
 
	public User(long id) {
		this.id = id;
	}
	
	public User(long id, String firstName, String lastName, String middleName) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.middleName = middleName;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Timestamp getBirthDate() {
		return this.birthDate;
	}

	public void setBirthDate(Timestamp birthDate) {
		this.birthDate = birthDate;
	}

	public String getCityResidence() {
		return this.cityResidence;
	}

	public void setCityResidence(String cityResidence) {
		this.cityResidence = cityResidence;
	}

 
	public String getCurrentLocale() {
		return this.currentLocale;
	}

	public void setCurrentLocale(String currentLocale) {
		this.currentLocale = currentLocale;
	}


	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	@JsonIgnore
 	public String getPassword() {
		return this.password;
	}

	@JsonProperty
	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Short getRole() {
		return this.role;
	}

	public void setRole(Short role) {
		this.role = role;
	}

	public String getSex() {
		return this.sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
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

	public String getName() {
		if (this.name == null) {
			this.name = getLastName() + " " + getFirstName();
		}

		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public UserLight minify() {
		return new UserLight(id, userName, email,lastName, firstName, middleName,
			pic,role, status,name,token,userAccess, isAllowedToConnect, isCurrentlyConnected, lastLoginDate);
	} 

	public Long getCountryResidence1() {
		return countryResidence1;
	}

	public void setCountryResidence1(Long countryResidence1) {
		this.countryResidence1 = countryResidence1;
	}

	public Long getLevel1() {
		return level1;
	}

	public void setLevel1(Long level1) {
		this.level1 = level1;
	}

	public String getTypeFormation() {
		return typeFormation;
	}

	public void setTypeFormation(String typeFormation) {
		this.typeFormation = typeFormation;
	}
	
	 @JsonIgnore
	public User getSeller() {
		return seller;
	}

	public void setSeller(User seller) {
		this.seller = seller;
	}

	public String getBourse_bcs() {
		return bourse_bcs;
	}

	public void setBourse_bcs(String bourse_bcs) {
		this.bourse_bcs = bourse_bcs;
	}

	public String getBourse_merite() {
		return bourse_merite;
	}

	public void setBourse_merite(String bourse_merite) {
		this.bourse_merite = bourse_merite;
	}

	public String getBourse_studynow() {
		return bourse_studynow;
	}

	public void setBourse_studynow(String bourse_studynow) {
		this.bourse_studynow = bourse_studynow;
	}

	public String getBourse_job() {
		return bourse_job;
	}

	public void setBourse_job(String bourse_job) {
		this.bourse_job = bourse_job;
	}

	public String getNumPieceIdentite() {
		return numPieceIdentite;
	}

	public void setNumPieceIdentite(String numPieceIdentite) {
		this.numPieceIdentite = numPieceIdentite;
	}

	public Date getSomeDate() {
		return someDate;
	}

	public void setSomeDate(Date someDate) {
		this.someDate = someDate;
	}
	
	public String getLastDegree() {
		return lastDegree;
	}

	public void setLastDegree(String lastDegree) {
		this.lastDegree = lastDegree;
	}

	public String getNatureOfHandicap() {
		return natureOfHandicap;
	}

	public void setNatureOfHandicap(String natureOfHandicap) {
		this.natureOfHandicap = natureOfHandicap;
	}

	public String getSpecificNeeds() {
		return specificNeeds;
	}

	public void setSpecificNeeds(String specificNeeds) {
		this.specificNeeds = specificNeeds;
	}

	public boolean getHasMedicalCertification() {
		return hasMedicalCertification;
	}

	public void setHasMedicalCertification(boolean hasMedicalCertification) {
		this.hasMedicalCertification = hasMedicalCertification;
	}

	public String getProfessionalProject() {
		return professionalProject;
	}

	public void setProfessionalProject(String professionalProject) {
		this.professionalProject = professionalProject;
	}

	public String getMotivation() {
		return motivation;
	}

	public void setMotivation(String motivation) {
		this.motivation = motivation;
	}

	public boolean isIsOrphanedFromFather() {
		return isOrphanedFromFather;
	}

	public void setIsOrphanedFromFather(boolean isOrphanedFromFather) {
		this.isOrphanedFromFather = isOrphanedFromFather;
	}

	public boolean isIsOrphanedFromMother() {
		return isOrphanedFromMother;
	}

	public void setIsOrphanedFromMother(boolean isOrphanedFromMother) {
		this.isOrphanedFromMother = isOrphanedFromMother;
	}

	public boolean isIsDisabled() {
		return isDisabled;
	}

	public void setIsDisabled(boolean isDisabled) {
		this.isDisabled = isDisabled;
	}

	public boolean isHasNeedyFamily() {
		return hasNeedyFamily;
	}

	public void setHasNeedyFamily(boolean hasNeedyFamily) {
		this.hasNeedyFamily = hasNeedyFamily;
	}
	
	public int getUserAccess() {
		return userAccess;
	}

	public void setUserAccess(int userAccess) {
		this.userAccess = userAccess;
	}

	public boolean isAllowedToConnect() {
		return isAllowedToConnect;
	}

	public void setAllowedToConnect(boolean isAllowedToConnect) {
		this.isAllowedToConnect = isAllowedToConnect;
	}

	public boolean isCurrentlyConnected() {
		return isCurrentlyConnected;
	}

	public void setCurrentlyConnected(boolean isCurrentlyConnected) {
		this.isCurrentlyConnected = isCurrentlyConnected;
	}
	
	public Timestamp getLastLoginDate() {
        return lastLoginDate;
    }

    public void setLastLoginDate(Timestamp lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public void updateLastLoginDate() {
        this.lastLoginDate = new Timestamp(System.currentTimeMillis());
    }
	
	

}