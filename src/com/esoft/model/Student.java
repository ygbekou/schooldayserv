package com.esoft.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang.StringUtils;

@Entity
@Table(name = "STUDENT")
public class Student extends BaseEntity implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENT_ID", unique = true, nullable = false)
	private Long id;

	private String matricule;

	@OneToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;

	@Column(name="LAST_NAME")
	private String lastName; 
	
	@Column(name="FIRST_NAME")
	private String firstName;
	
	@Column(name="MIDDLE_NAME")
	private String middleName;
	
	@Column(name = "STATUS") // 0 -> inactif, 1 -> actif étudie à ipnet, 2 -> A fini les études à Ipnet, 3 -> Abandon, 
	private Short status = 0;

	@Column(name = "REGISTRATION_DATE")
	private Date registrationDate;

	@Column(name = "MOTHER_STATUS")
	private Short motherStatus = 0;

	@Column(name = "FATHER_STATUS")
	private Short fatherStatus = 0;

	@Column(name = "TUTOR_STATUS")
	private Short tutorStatus = 0;

	@OneToOne
	@JoinColumn(name = "ENROLLMENT_ID", nullable = true)
	private StudentEnrollment currentEnrollment;

	@Column(name = "ALLERGY")
	private String allergy;

	@ManyToOne
	@JoinColumn(name = "FATHER_ID", nullable = true)
	private User father;

	@ManyToOne
	@JoinColumn(name = "MOTHER_ID", nullable = true)
	private User mother;

	@ManyToOne
	@JoinColumn(name = "TUTOR_ID", nullable = true)
	private User tutor;
	
	@Column(name = "ABANDONMENT_DATE")
	private Date abandonmentDate;
	
	@Column(name = "ABANDONMENT_REASON")
	private String abandonmentReason;
	
	// 0 : Pas encore testé dans la journée, 1: Testé pour le retard, 2: Testé pour l'absence
	@Column(name = "CHECK_STUDENT_DELAY")
	private Short checkStudentDelay;
	
	
	@Column(name="SMS_STATUS")
	private boolean sms_status;
	
	
	@Column(name="BULLETIN_STATUS")
	private boolean bulletin_status;
	
	
	@Column(name="PRINT_DEGREE")
	private boolean printDegree;
	
	
	public Student() {
	}

	public Student(Long id) {
		this.id = id;
	}

	public Student(User user2) {
		this.user = user2;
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

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getAllergy() {
		return allergy;
	}

	public void setAllergy(String allergy) {
		this.allergy = allergy;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	/*
	 * public boolean getStatus() { return status==1?true:false; } public void
	 * setStatus(boolean status) { this.status = (short) (status==true?1:0); }
	 */
	
	public StudentEnrollment getCurrentEnrollment() {
		return currentEnrollment;
	}

	public User getFather() {
		return father;
	}

	public void setFather(User father) {
		this.father = father;
	}

	public User getMother() {
		return mother;
	}

	public void setMother(User mother) {
		this.mother = mother;
	}

	public User getTutor() {
		return tutor;
	}

	public void setTutor(User tutor) {
		this.tutor = tutor;
	}

	public void setCurrentEnrollment(StudentEnrollment currentEnrollment) {
		this.currentEnrollment = currentEnrollment;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(Date registrationDate) {
		this.registrationDate = registrationDate;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", matricule=" + matricule + ", user=" + user + ", lastName=" + lastName
				+ ", firstName=" + firstName + ", middleName=" + middleName + ", status=" + status
				+ ", registrationDate=" + registrationDate + ", motherStatus=" + motherStatus + ", fatherStatus="
				+ fatherStatus + ", tutorStatus=" + tutorStatus + ", currentEnrollment=" + currentEnrollment
				+ ", allergy=" + allergy + ", father=" + father + ", mother=" + mother + ", tutor=" + tutor + "]";
	}

	public Short getMotherStatus() {
		return motherStatus;
	}

	public void setMotherStatus(Short motherStatus) {
		this.motherStatus = motherStatus;
	}

	public Short getFatherStatus() {
		return fatherStatus;
	}

	public void setFatherStatus(Short fatherStatus) {
		this.fatherStatus = fatherStatus;
	}

	public Short getTutorStatus() {
		return tutorStatus;
	}

	public void setTutorStatus(Short tutorStatus) {
		this.tutorStatus = tutorStatus;
	}

	@Override
	public boolean equals(Object obj) {
		Student other = (Student) obj;
		if (this.getId() != null && other.getId() != null) {
			if (this.getId().equals(other.getId()))
				return true;
		} else {
			if (this.getMatricule() != null && other.getMatricule() != null)
				if (this.getMatricule().equals(other.getMatricule()))
					return true;
		}

		return false;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Date getAbandonmentDate() {
		return abandonmentDate;
	}

	public void setAbandonmentDate(Date abandonmentDate) {
		this.abandonmentDate = abandonmentDate;
	}

	public String getAbandonmentReason() {
		return abandonmentReason;
	}

	public void setAbandonmentReason(String abandonmentReason) {
		this.abandonmentReason = abandonmentReason;
	}

	public Short getCheckStudentDelay() {
		return checkStudentDelay;
	}

	public void setCheckStudentDelay(Short checkStudentDelay) {
		this.checkStudentDelay = checkStudentDelay;
	}

	public boolean isSms_status() {
		return sms_status;
	}

	public void setSms_status(boolean sms_status) {
		this.sms_status = sms_status;
	}

	public boolean isBulletin_status() {
		return bulletin_status;
	}

	public void setBulletin_status(boolean bulletin_status) {
		this.bulletin_status = bulletin_status;
	}

	public boolean isPrintDegree() {
		return printDegree;
	}

	public void setPrintDegree(boolean printDegree) {
		this.printDegree = printDegree;
	}
		
	
}
