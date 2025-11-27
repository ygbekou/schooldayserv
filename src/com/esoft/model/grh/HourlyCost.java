package com.esoft.model.grh;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;
import com.esoft.model.TimeSheetEntryType;

@Entity
@Table(name = "HOURLY_COST")
public class HourlyCost extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "HOURLY_COST_ID", unique = true, nullable = true)
	private Long id;
	
	@Column(name = "TEACHER_TYPE",nullable = false)
	@Enumerated(value = EnumType.STRING)
	private TeacherType teacherType;
	
	@Column(name = "LEVEL",nullable = false)
	@Enumerated(value = EnumType.STRING)
	private TeacherLevel level;
	
	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_ENTRY_TYPE_ID",nullable = false)
	private TimeSheetEntryType timeSheetEntryType;
	
	@Column(name = "AMOUNT",nullable = false)
	private Double amount;
	
	@Column(name = "STATUS")
	private Short status = 0;
	
	public HourlyCost() {
		super();
	}

	public HourlyCost(TeacherType teacherType, TeacherLevel level,Double amount, Short status) {
		super();
		this.amount = amount;
		this.status = status;
		this.teacherType = teacherType;
		this.level = level;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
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

	public TimeSheetEntryType getTimeSheetEntryType() {
		return timeSheetEntryType;
	}

	public void setTimeSheetEntryType(TimeSheetEntryType timeSheetEntryType) {
		this.timeSheetEntryType = timeSheetEntryType;
	}
		
}
