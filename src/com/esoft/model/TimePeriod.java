package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;

@Entity
@Table(name = "TIME_PERIOD")
public class TimePeriod extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TIME_PERIOD_ID")
	private Long id;

	@Column(name = "NAME", nullable = false)
	private String name;

	@Column(name = "BEGIN_HOUR")
	private Integer beginHour;

	@Column(name = "BEGIN_MINUTE")
	private Integer beginMinute;

	@Column(name = "END_HOUR")
	private Integer endHour;

	@Column(name = "END_MINUTE")
	private Integer endMinute;
	
	@Transient
	private String description;

	public TimePeriod() {};
	
	public TimePeriod(Long id, String name, Integer beginHour, Integer beginMinute, 
			Integer endHour, Integer endMinute) {
		this.id = id;
		this.name = name;
		this.beginHour = beginHour;
		this.beginMinute = beginMinute;
		this.endHour = endHour;
		this.endMinute = endMinute;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getBeginHour() {
		return beginHour;
	}

	public void setBeginHour(Integer beginHour) {
		this.beginHour = beginHour;
	}

	public Integer getBeginMinute() {
		return beginMinute;
	}

	public void setBeginMinute(Integer beginMinute) {
		this.beginMinute = beginMinute;
	}

	public Integer getEndHour() {
		return endHour;
	}

	public void setEndHour(Integer endHour) {
		this.endHour = endHour;
	}

	public Integer getEndMinute() {
		return endMinute;
	}

	public void setEndMinute(Integer endMinute) {
		this.endMinute = endMinute;
	}
	
	public String getDescription() {
		return this.name + "(" + StringUtils.leftPad(beginHour + "", 2, "0") 
		+ ":" + StringUtils.leftPad(beginMinute + "", 2, "0") + " - " + StringUtils.leftPad(endHour + "", 2, "0") 
		+ ":" + StringUtils.leftPad(endMinute + "", 2, "0") + ")";
	}

	public boolean equals(TimePeriod tp){
		if(!(tp instanceof TimePeriod)) return false;
		return tp.getId()== this.getId();
			
	}
	public int hashCode() {
		return this.getId().hashCode();
	}
}
