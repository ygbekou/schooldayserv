package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.esoft.model.Weekday;

@Entity
@Table(name = "TIMETABLE")
public class TimeTable extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "TIMETABLE_ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "WEEKDAY_ID", nullable = false)
	private Weekday weekday;

	@ManyToOne
	@JoinColumn(name = "TIME_PERIOD_ID", nullable = false)
	private TimePeriod timePeriod;

	@ManyToOne
	@JoinColumn(name = "COURSE_ID", nullable = true)
	private Course course;

	@ManyToOne
	@JoinColumn(name = "TERM_ID", nullable = true)
	private Term term;
	
	@ManyToOne
	@JoinColumn(name = "BUILDING_ID", nullable = true)
	private Building building;
	
	@ManyToOne
	@JoinColumn(name = "ROOM_ID", nullable = true)
	private Room room;
	
	@ManyToOne
	@JoinColumn(name = "GROUP_STUDENTS_CLASS_ID", nullable = true)
	private GroupStudentsClass groupStudentsClass;
	
	//@Column(name = "IS_ACTIVE", columnDefinition="tinyint(1) default 1")
	//private Boolean isActive = true;
	
	@Column(name="CATCH_UP")
	private boolean catch_up;
	
	@Column(name = "DATE_CATCH_UP_COURSE", nullable = true)
	private Date dateCatchUpCourse;
	
	public Course getCourse() {
		return course;
	}

	public GroupStudentsClass getGroupStudentsClass() {
		return groupStudentsClass;
	}

	public void setGroupStudentsClass(GroupStudentsClass groupStudentsClass) {
		this.groupStudentsClass = groupStudentsClass;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public Weekday getWeekday() {
		return weekday;
	}

	public void setWeekday(Weekday weekday) {
		this.weekday = weekday;
	}

	public TimePeriod getTimePeriod() {
		return timePeriod;
	}

	public void setTimePeriod(TimePeriod timePeriod) {
		this.timePeriod = timePeriod;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Term getTerm() {
		return term;
	}

	public void setTerm(Term term) {
		this.term = term;
	}

	public Building getBuilding() {
		return building;
	}

	public void setBuilding(Building building) {
		this.building = building;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}

	public Date getDateCatchUpCourse() {
		return dateCatchUpCourse;
	}

	public void setDateCatchUpCourse(Date dateCatchUpCourse) {
		this.dateCatchUpCourse = dateCatchUpCourse;
	}

	public boolean isCatch_up() {
		return catch_up;
	}

	public void setCatch_up(boolean catch_up) {
		this.catch_up = catch_up;
	}

//	public Boolean getIsActive() {
//		return isActive;
//	}
//
//	public void setIsActive(Boolean isActive) {
//		this.isActive = isActive;
//	}
	
	
	
	
	
}
