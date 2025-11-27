package com.esoft.model;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
@Table(name="TIME_SHEET_ENTRY_DETAIL")
public class TimeSheetEntryDetail extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TIME_SHEET_ENTRY_DETAIL_ID", unique = true, nullable = false)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_ENTRY_ID")
	private TimeSheetEntry timeSheetEntry;

	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_ENTRY_TYPE_ID")
	private TimeSheetEntryType timeSheetEntryType;

	@ManyToOne
	@JoinColumn(name = "TIME_SHEET_HOUR_TYPE_ID")
	private TimeSheetHourType timeSheetHourType;

	@Column(name = "TIME_SHEET_DATE")
	private Date timeSheetDate;
	
	@Column(name = "HOURS")
	private Double hours;
	
	
	@ManyToOne
	@JoinColumn(name = "CICO_ID")
	private Cico cico;
	
	
	@Column(name = "START_TIME")
	private Date startTime;
	
	@Column(name = "END_TIME")
	private Date endTime;
	
	@Column(name = "BEGIN_NORMAL_HOURS_COURS")
	private Integer beginNormalHoursCours;
	
	@Column(name = "BEGIN_NORMAL_MINUTES_COURS")
	private Integer beginNormalMinutesCours;
	
	@Column(name = "END_NORMAL_HOURS_COURS")
	private Integer endNormalHoursCours;
	
	@Column(name = "END_NORMAL_MINUTES_COURS")
	private Integer endNormalMinutesCours;
	
	@Transient
	private Long timeSheetEntryId;
	
	public TimeSheetEntryDetail() {}
	public TimeSheetEntryDetail(Long id, TimeSheetEntry timeSheetEntry, TimeSheetEntryType timeSheetEntryType,
			TimeSheetHourType timeSheetHourType, Date timeSheetDate, Double hours) {
		super();
		this.id = id;
		this.timeSheetEntry = timeSheetEntry;
		this.timeSheetEntryType = timeSheetEntryType;
		this.timeSheetHourType = timeSheetHourType;
		this.timeSheetDate = timeSheetDate;
		this.hours = hours;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TimeSheetEntry getTimeSheetEntry() {
		return timeSheetEntry;
	}

	public void setTimeSheetEntry(TimeSheetEntry timeSheetEntry) {
		this.timeSheetEntry = timeSheetEntry;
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

	public Date getTimeSheetDate() {
		return timeSheetDate;
	}

	public void setTimeSheetDate(Date timeSheetDate) {
		this.timeSheetDate = timeSheetDate;
	}

	public Double getHours() {
		return hours;
	}

	public void setHours(Double hours) {
		this.hours = hours;
	}

	public Cico getCico() {
		return cico;
	}
	public void setCico(Cico cico) {
		this.cico = cico;
	}
	
	public List<Integer> getHourMinutesSecond(Date debut, Date fin){
		List<Integer> hm = new ArrayList<Integer>();
		if(fin != null && debut != null) {
			double diffDure = Math.round(fin.getTime() - debut.getTime()) / 1000.0;
			
			long longVal = Math.round(diffDure);
			int hours = (int) longVal / 3600;
			int remainder = (int) longVal - hours * 3600;
			int mins = remainder / 60;
			remainder = remainder - mins * 60;
			int secs = remainder;
			
			
			hm.add(hours);
			hm.add(mins);
			hm.add(secs);
		}else {
			hm.add(new Integer(0));
			hm.add(new Integer(0));
			hm.add(new Integer(0));
		}
		
		
		return hm;
	}
	
	public Date getStartTime() {
		return startTime;
	}
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}
	public Date getEndTime() {
		return endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
	public Integer getBeginNormalHoursCours() {
		return beginNormalHoursCours;
	}
	public void setBeginNormalHoursCours(Integer beginNormalHoursCours) {
		this.beginNormalHoursCours = beginNormalHoursCours;
	}
	public Integer getBeginNormalMinutesCours() {
		return beginNormalMinutesCours;
	}
	public void setBeginNormalMinutesCours(Integer beginNormalMinutesCours) {
		this.beginNormalMinutesCours = beginNormalMinutesCours;
	}
	public Integer getEndNormalHoursCours() {
		return endNormalHoursCours;
	}
	public void setEndNormalHoursCours(Integer endNormalHoursCours) {
		this.endNormalHoursCours = endNormalHoursCours;
	}
	public Integer getEndNormalMinutesCours() {
		return endNormalMinutesCours;
	}
	public void setEndNormalMinutesCours(Integer endNormalMinutesCours) {
		this.endNormalMinutesCours = endNormalMinutesCours;
	}
	public Long getTimeSheetEntryId() {
		return timeSheetEntryId;
	}
	public void setTimeSheetEntryId(Long timeSheetEntryId) {
		this.timeSheetEntryId = timeSheetEntryId;
	}
	
	
}
