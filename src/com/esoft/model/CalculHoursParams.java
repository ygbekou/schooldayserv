package com.esoft.model;

public class CalculHoursParams {
	
	private int teacherId;
	
	private int schoolYearId; 
	
	private int month; 
	
	private int day;

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public int getSchoolYearId() {
		return schoolYearId;
	}

	public void setSchoolYearId(int schoolYearId) {
		this.schoolYearId = schoolYearId;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getDay() {
		return day;
	}

	public void setDay(int day) {
		this.day = day;
	}
	
	
}
