package com.esoft.vo;

import java.util.List;

import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetEntryType;
import com.esoft.model.TimeSheetHourType;

public class TimeSheetEntryDto {
	
	private Long id;
	private Long teacherId;
	private Long timeSheetPeriodId;
	private TimeSheetEntryType timeSheetEntryType;
	private TimeSheetHourType timeSheetHourType; 
	private TimeSheetEntryDetail detail1;
	private TimeSheetEntryDetail detail2;
	private TimeSheetEntryDetail detail3;
	private TimeSheetEntryDetail detail4;
	private TimeSheetEntryDetail detail5;
	private TimeSheetEntryDetail detail6;
	private TimeSheetEntryDetail detail7;
	private Double totalHours;
	
	private List<TimeSheetEntryDetail> details;
	private Double totalHoursDetailsLists;
	private String weekDay;
	
	public TimeSheetEntryDto() {
		super();
	}

	public TimeSheetEntryDto(Long id, Long teacherId, Long timeSheetPeriodId, TimeSheetEntryType timeSheetEntryType, 
			TimeSheetHourType timeSheetHourType, TimeSheetEntryDetail detail1, TimeSheetEntryDetail detail2, 
			TimeSheetEntryDetail detail3, TimeSheetEntryDetail detail4, TimeSheetEntryDetail detail5, 
			TimeSheetEntryDetail detail6, TimeSheetEntryDetail detail7, Double totalHours) {
		super();
		this.id = id;
		this.teacherId = teacherId;
		this.timeSheetPeriodId = timeSheetPeriodId;
		this.timeSheetEntryType = timeSheetEntryType;
		this.timeSheetHourType = timeSheetHourType;
		this.detail1 = detail1;
		this.detail2 = detail2;
		this.detail3 = detail3;
		this.detail4 = detail4;
		this.detail5 = detail5;
		this.detail6 = detail6;
		this.detail7 = detail7;
		this.totalHours = totalHours;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}
	public Long getTimeSheetPeriodId() {
		return timeSheetPeriodId;
	}
	public void setTimeSheetPeriodId(Long timeSheetPeriodId) {
		this.timeSheetPeriodId = timeSheetPeriodId;
	}
	public TimeSheetEntryType getTimeSheetEntryType() {
		return timeSheetEntryType;
	}
	public void setTimeSheetEntryType(TimeSheetEntryType timeSheetEntryType) {
		this.timeSheetEntryType = timeSheetEntryType;
	}
	public TimeSheetHourType getTimeSheetHourType() {
		return timeSheetHourType;
	}
	public void setTimeSheetHourType(TimeSheetHourType timeSheetHourType) {
		this.timeSheetHourType = timeSheetHourType;
	}
	public TimeSheetEntryDetail getDetail1() {
		return detail1;
	}
	public void setDetail1(TimeSheetEntryDetail detail1) {
		this.detail1 = detail1;
	}
	public TimeSheetEntryDetail getDetail2() {
		return detail2;
	}
	public void setDetail2(TimeSheetEntryDetail detail2) {
		this.detail2 = detail2;
	}
	public TimeSheetEntryDetail getDetail3() {
		return detail3;
	}
	public void setDetail3(TimeSheetEntryDetail detail3) {
		this.detail3 = detail3;
	}
	public TimeSheetEntryDetail getDetail4() {
		return detail4;
	}
	public void setDetail4(TimeSheetEntryDetail detail4) {
		this.detail4 = detail4;
	}
	public TimeSheetEntryDetail getDetail5() {
		return detail5;
	}
	public void setDetail5(TimeSheetEntryDetail detail5) {
		this.detail5 = detail5;
	}
	public TimeSheetEntryDetail getDetail6() {
		return detail6;
	}
	public void setDetail6(TimeSheetEntryDetail detail6) {
		this.detail6 = detail6;
	}
	public TimeSheetEntryDetail getDetail7() {
		return detail7;
	}
	public void setDetail7(TimeSheetEntryDetail detail7) {
		this.detail7 = detail7;
	}
	public Double getTotalHours() {
		return totalHours;
	}
	public void setTotalHours(Double totalHours) {
		this.totalHours = totalHours;
	}


	public void setDetails(List<TimeSheetEntryDetail> details) {
		this.details = details;
	}

	public List<TimeSheetEntryDetail> getDetails() {
		return details;
	}



	public Double getTotalHoursDetailsLists() {
		return totalHoursDetailsLists;
	}

	public void setTotalHoursDetailsLists(Double totalHoursDetailsLists) {
		this.totalHoursDetailsLists = totalHoursDetailsLists;
	}

	public String getWeekDay() {
		return weekDay;
	}

	public void setWeekDay(String weekDay) {
		this.weekDay = weekDay;
	}
	
}
