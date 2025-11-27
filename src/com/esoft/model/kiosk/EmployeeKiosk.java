package com.esoft.model.kiosk;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;
import com.esoft.model.grh.Employee;

@Entity
@Table(name = "EMPLOYEE_KIOSK")
public class EmployeeKiosk extends BaseEntity {
	@Id
	@Column(name = "EMPLOYEE_KIOSK_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="KIOSK_CARD_NUMBER", nullable=false)
	private String kioskCardNumber;
	
	@Column(name="STATUS", nullable=false)
	private Short status;
	
	@ManyToOne
	@JoinColumn(name = "EMPLOYEE_ID", nullable=false)
	private Employee employee;

	public EmployeeKiosk() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getKioskCardNumber() {
		return kioskCardNumber;
	}

	public void setKioskCardNumber(String kioskCardNumber) {
		this.kioskCardNumber = kioskCardNumber;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
}
