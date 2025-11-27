package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TIME_SHEET_ENTRY_TYPE")
public class TimeSheetEntryType extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TIME_SHEET_ENTRY_TYPE_ID")
	private Long id;
	
	@Column(name = "NAME")
	private String name;

	public TimeSheetEntryType() {}
	
	public TimeSheetEntryType(Long id) {
		this.id = id;
	}
	
	public TimeSheetEntryType(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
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
}
