package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;

import com.esoft.model.grh.Employee;
import com.esoft.model.grh.TeacherLevel;
import com.esoft.model.grh.TeacherType;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * @author user
 */
@Table(name = "TEACHER")
@Entity()
public class Teacher extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TEACHER_ID", unique = true, nullable = true)
	private Long id;

	@Column(name = "MATRICULE")
	private String matricule;

	@Column(name = "LAST_NAME")
	private String lastName;

	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "MIDDLE_NAME")
	private String middleName;

	@Column(name = "RESUME")
	private String resume;

	@Column(name = "STATUS")
	private Short status = 0;

	@Column(name = "HIRED_DATE")
	private Date hiredDate;

	@Column(name = "ALLERGY")
	private String allergy;

	@Transient
	private String name;

	@OneToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;

	@OneToOne
	@JoinColumn(name = "SCHOOL_ID", nullable = true)
	private School school;
	
	@ManyToOne
	@JoinColumn(name = "POSITION_ID", nullable = true)
	private Position position;

	@ManyToOne
	@JoinColumn(name = "DEPARTMENT_ID", nullable = true)
	private Department department;
	
	@Column(name = "TEACHER_TYPE")
	@Enumerated(EnumType.STRING)
	private TeacherType teacherType;

	@Column(name = "LEVEL")
	@Enumerated(EnumType.STRING)
	private TeacherLevel level;
	
	/*
	 * @ManyToOne
	 * 
	 * @JoinColumn(name = "CONTRACT_ID") private Contract contract;
	 */

	/*
	 * @OneToMany(mappedBy = "employee") private List<PaySlip> paySlips;
	 */

	/*
	 * @OneToOne()
	 * 
	 * @JoinColumn(name = "PAY_DETAIL_ID") private PayDetail payDetail;
	 */

	public Teacher() {
		super();
	}

	public Teacher(Long id) {
		super();
		this.id = id;
	}

	public Teacher(Long id, String matricule, String lastName, String firstName, String middleName, String resume,
			Short status, Date hiredDate, String allergy, String name) {
		super();
		this.id = id;
		this.matricule = matricule;
		this.lastName = lastName;
		this.firstName = firstName;
		this.middleName = middleName;
		this.resume = resume;
		this.status = status;
		this.hiredDate = hiredDate;
		this.allergy = allergy;
		this.name = name;
	}
	
	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the matricule
	 */
	public String getMatricule() {
		return matricule;
	}

	/**
	 * @param matricule the matricule to set
	 */
	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * @return the middleName
	 */
	public String getMiddleName() {
		return middleName;
	}

	/**
	 * @param middleName the middleName to set
	 */
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	/**
	 * @return the resume
	 */
	public String getResume() {
		return resume;
	}

	/**
	 * @param resume the resume to set
	 */
	public void setResume(String resume) {
		this.resume = resume;
	}

	/**
	 * @return the status
	 */
	public Short getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(Short status) {
		this.status = status;
	}

	/**
	 * @return the hiredDate
	 */
	public Date getHiredDate() {
		return hiredDate;
	}

	/**
	 * @param hiredDate the hiredDate to set
	 */
	public void setHiredDate(Date hiredDate) {
		this.hiredDate = hiredDate;
	}

	/**
	 * @return the allergy
	 */
	public String getAllergy() {
		return allergy;
	}

	/**
	 * @param allergy the allergy to set
	 */
	public void setAllergy(String allergy) {
		this.allergy = allergy;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		if (this.name == null) {
			this.name = getLastName() + " " + getFirstName();
		}

		return this.name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the user
	 */
	public User getUser() {
		return user;
	}

	/**
	 * @param user the user to set
	 */
	public void setUser(User user) {
		this.user = user;
	}

	public School getSchool() {
		return school;
	}

	public void setSchool(School school) {
		this.school = school;
	}

	/**
	 * @return the position
	 */
	public Position getPosition() {
		return position;
	}

	/**
	 * @param position the position to set
	 */
	public void setPosition(Position position) {
		this.position = position;
	}

	/**
	 * @return the department
	 */
	public Department getDepartment() {
		return department;
	}

	/**
	 * @param department the department to set
	 */
	public void setDepartment(Department department) {
		this.department = department;
	}

	/*
	 * public Contract getContract() { return contract; }
	 * 
	 * public void setContract(Contract contract) { this.contract = contract; }
	 */

	/*
	 * public PayDetail getPayDetail() { return payDetail; }
	 * 
	 * public void setPayDetail(PayDetail payDetail) { this.payDetail = payDetail; }
	 */

	/*
	 * public List<PaySlip> getPaySlips() { if (paySlips == null) { paySlips = new
	 * ArrayList<>(); } return paySlips; }
	 * 
	 * public void setPaySlips(List<PaySlip> paySlips) { this.paySlips = paySlips; }
	 * 
	 * public void addPaySlip(PaySlip paySlip) { getPaySlips().add(paySlip); }
	 * 
	 * public void removePaySlip(PaySlip paySlip) { getPaySlips().remove(paySlip); }
	 */

	@Override
	public String toString() {
		return "Employee [id=" + id + ", matricule=" + matricule + ", lastName=" + lastName + ", firstName=" + firstName
				+ ", middleName=" + middleName + ", resume=" + resume + ", status=" + status + ", hiredDate="
				+ hiredDate + ", allergy=" + allergy + ", name=" + name + "]";
	}

	@Override
	public boolean equals(Object obj) {
		Teacher other = (Teacher) obj;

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

	

	public TeacherType getTeacherType() {
		return teacherType;
	}

	public void setTeacherType(TeacherType teacherType) {
		this.teacherType = teacherType;
	}

	public TeacherLevel getLevel() {
		return level;
	}

	public void setLevel(TeacherLevel level) {
		this.level = level;
	}

}
