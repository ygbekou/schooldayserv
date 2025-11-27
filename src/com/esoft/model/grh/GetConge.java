/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.esoft.model.Teacher;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name = "GETCONGE")
public class GetConge extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GETCONGE_ID", unique = true)
    private Long id;

    
    @Column(name = "NUMBER_OF_DAY")
    private Double numberOfDay;
    
    @Column(name = "NUMBER_OF_DAY_EFFECTIVE")
    private Double numberOfDayEffective;
    
    @Column(name = "START_DATE")
    private Date startDate;
    
    @Column(name = "END_DATE")
    private Date endDate;


	@ManyToOne
	@JoinColumn(name = "EMPLOYEE_ID", nullable = false)
	private Employee employee;

	@Column(name = "STATUS")
	private Short status; //  0 => Demandé 1=> Accepté 2=> refusé
	
	@Column(name = "CLOSE")
	private Short close; // 1=> cloturé 0 => non cloturé
	
	@Column(name = "COMMENTAIRE")
	private String commentaire;
	
	@Transient
	private String statuDescription;
	
	@Transient
	private Boolean closeDescription;
	
	
	@Transient
	private Long empId;
	
	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Double getNumberOfDay() {
		return numberOfDay;
	}


	public void setNumberOfDay(Double numberOfDay) {
		this.numberOfDay = numberOfDay;
	}
	
	


	public Date getStartDate() {
		return startDate;
	}


	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}


	public Date getEndDate() {
		return endDate;
	}


	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}


	public Employee getEmployee() {
		return employee;
	}


	public void setEmployee(Employee employee) {
		this.employee = employee;
	}


	public Short getStatus() {
		return status;
	}


	public void setStatus(Short status) {
		this.status = status;
	}


	public String getCommentaire() {
		return commentaire;
	}


	public void setCommentaire(String commentaire) {
		this.commentaire = commentaire;
	}


	public String getStatuDescription() {
		return statuDescription;
	}


	public void setStatuDescription(String statuDescription) {
		this.statuDescription = statuDescription;
	}


	public Long getEmpId() {
		return empId;
	}


	public void setEmpId(Long empId) {
		this.empId = empId;
	}


	public Double getNumberOfDayEffective() {
		return numberOfDayEffective;
	}


	public void setNumberOfDayEffective(Double numberOfDayEffective) {
		this.numberOfDayEffective = numberOfDayEffective;
	}


	public Short getClose() {
		return close;
	}


	public void setClose(Short close) {
		this.close = close;
	}


	public Boolean getCloseDescription() {
		return closeDescription;
	}


	public void setCloseDescription(Boolean closeDescription) {
		this.closeDescription = closeDescription;
	}
    
	
}
