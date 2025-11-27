package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "TIME_SHEET_PERIOD")
public class TimeSheetPeriod extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TIME_SHEET_PERIOD_ID")
	private Long id;

	@JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT-6")
	@Column(name = "START_DATE")
	private Date startDate;

	@JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT-6")
	@Column(name = "END_DATE")
	private Date endDate;

	public TimeSheetPeriod() {}
	public TimeSheetPeriod(Long id, Date startDate, Date endDate) {
		super();
		this.id = id;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

}
