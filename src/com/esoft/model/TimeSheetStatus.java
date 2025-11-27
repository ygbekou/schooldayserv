package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TIME_SHEET_STATUS")
public class TimeSheetStatus {
	
	@Id
	@Column(name ="TIME_SHEET_STATUS_ID")
	private Long id;
	
	@Column(name ="NAME")
	private String name;

	
	public Long getId() {
		return id;
	}

	public TimeSheetStatus() {}
	public TimeSheetStatus(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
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



}
