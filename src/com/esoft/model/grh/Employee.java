package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.esoft.model.Department;
import com.esoft.model.Position;
import com.esoft.model.Teacher;
import com.esoft.model.User;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * @author user
 */

@Entity
@Table(name = "EMPLOYEE")
public class Employee extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EMPLOYEE_ID", unique = true, nullable = true)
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
	
	@Column(name = "EMPLOYEE_TYPE", nullable = true)
	@Enumerated(EnumType.STRING)
	private EmployeeType employeeType;

	@OneToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;

	@ManyToOne
	@JoinColumn(name = "POSITION_ID", nullable = true)
	private Position position;

	@ManyToOne
	@JoinColumn(name = "DEPARTMENT_ID", nullable = true)
	private Department department;
	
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
	 *
     *
	 *  @OneToOne(mappedBy = "employee")
	 * private PayDetail payDetail;
	 */
	
	// New Update 08/2022

	
	@ManyToOne
	@JoinColumn(name = "SALARY_TYPE_ID", nullable = true)
	private SalaryType salaryType;

	/*
	@ManyToOne
	@JoinColumn(name = "PERSONNEL_TYPE_ID", nullable = true)
	private PersonnelType personnelType;

	@ManyToOne
	@JoinColumn(name = "TEACHER_TYPE_ID", nullable = true)
	private TeacherTypeNew teacherTypeNew;

	@ManyToOne
	@JoinColumn(name = "TEACHER_LEVEL_ID", nullable = true)
	private TeacherLevelNew teacherLevelNew;
	*/

	public Employee() {
		super();
	}

	public Employee(Long id) {
		this.id = id;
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

	public EmployeeType getEmployeeType() {
		return employeeType;
	}

	public void setEmployeeType(EmployeeType employeeType) {
		this.employeeType = employeeType;
	}
	
	public TeacherLevel getLevel() {
		return level;
	}

	public void setLevel(TeacherLevel level) {
		this.level = level;
	}

	

	public SalaryType getSalaryType() {
		return salaryType;
	}

	public void setSalaryType(SalaryType salaryType) {
		this.salaryType = salaryType;
	}
	

	@Override
	public String toString() {
		return "Employee [id=" + id + ", matricule=" + matricule + ", lastName=" + lastName + ", firstName=" + firstName
				+ ", middleName=" + middleName + ", resume=" + resume + ", status=" + status + ", hiredDate="
				+ hiredDate + ", allergy=" + allergy + ", name=" + name + ", employeeType=" + employeeType + ", level="
				+ level + "]";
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

}