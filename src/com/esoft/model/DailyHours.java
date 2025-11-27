package com.esoft.model;

import java.util.Date;

public class DailyHours {
	
	private Date date;
	
	private int day;
	
	private double hours;
	
	public DailyHours() {}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public int getDay() {
		return day;
	}

	public void setDay(int day) {
		this.day = day;
	}

	public double getHours() {
		return hours;
	}

	public void setHours(double hours) {
		this.hours = hours;
	}
		

}
