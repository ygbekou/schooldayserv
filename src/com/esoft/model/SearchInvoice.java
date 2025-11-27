package com.esoft.model;

import java.util.Date;

public class SearchInvoice {
	private Long id;
	private String searchText;
	private Date beginDate;
	private Date endDate;

	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSearchText() {
		return searchText;
	}

	public void setSearchText(String searchText) {
		this.searchText = searchText;
	}

	public Date getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(Date beginDate) {
		this.beginDate = beginDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	
	public String getSearchString() {
		return this.searchText +" " +this.getBeginDate()+" " +this.endDate;
	}
	
	
}
