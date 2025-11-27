package com.esoft.model.immo;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.esoft.model.BaseEntity;
import com.esoft.model.grh.Employee;

@Entity
@Table(name = "IMMOBILIZATION_ASSIGNMENT")
public class Assignment extends BaseEntity{

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IMMOBILIZATION_ASSIGNMENT_ID", unique = true)
    private Long id;
	
	//@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ASSIGNMENT_DATE")
	private Date assignmentDate;
	
	@Column(name = "IS_UNASSIGN")
	private Boolean isUnassign;
	
	//@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "UNASSIGNMENT_DATE")
	private Date unassignmentDate;
	
	@Column(name = "REASON")
	private String reason;
	
	@ManyToOne
	@JoinColumn(name = "MATERIAL_ACQUIRED_ID")
	private MaterialAcquired materialAcquired;
	
	@ManyToOne
	@JoinColumn(name = "EMPLOYEE_ID")
	private Employee employee;
	
	@ManyToOne
	@JoinColumn(name = "PLACE_ID")
	private Place place;

	public Long getId() {
		return id;
	}

	public Assignment setId(Long id) {
		this.id = id;
		return this;
	}

	public Date getAssignmentDate() {
		return assignmentDate;
	}

	public Assignment setAssignmentDate(Date assignmentDate) {
		this.assignmentDate = assignmentDate;
		return this;
	}

	public Boolean getIsUnassign() {
		return isUnassign;
	}

	public Assignment setIsUnassign(Boolean isUnassign) {
		this.isUnassign = isUnassign;
		return this;
	}

	public Date getUnassignmentDate() {
		return unassignmentDate;
	}

	public Assignment setUnassignmentDate(Date unassignmentDate) {
		this.unassignmentDate = unassignmentDate;
		return this;
	}

	public String getReason() {
		return reason;
	}

	public Assignment setReason(String reason) {
		this.reason = reason;
		return this;
	}

	public MaterialAcquired getMaterialAcquired() {
		return materialAcquired;
	}

	public Assignment setMaterialAcquired(MaterialAcquired materialAcquired) {
		this.materialAcquired = materialAcquired;
		return this;
	}

	public Employee getEmployee() {
		return employee;
	}

	public Assignment setEmployee(Employee employee) {
		this.employee = employee;
		return this;
	}

	public Place getPlace() {
		return place;
	}

	public Assignment setPlace(Place place) {
		this.place = place;
		return this;
	}
	
	
}
