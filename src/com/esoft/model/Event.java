package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.esoft.util.Utils;
 

@Entity
@Table(name = "EVENT")
public class Event extends BaseEntity implements Comparable<Event> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EVENT_ID")
	private Long id;
	
	@Column(name = "TITLE")
	private String title;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "BEGIN_TIME")
	private Date startsAt;

	@Column(name = "END_TIME")
	private Date endsAt;

	@Column(name = "ADDRESS")
	private String address;

	@Column(name = "CITY")
	private String city; 
 
	@Column(name="STATUS")
	private Short status;

	@Column(name="PIC")
	private String pic="event.jpg";
	

	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}

	public boolean getStatus() {
		return status==1?true:false;
	}

	public void setStatus(boolean status) {
		this.status = (short)(status==true?1:0);
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Transient
	public String getShortDescription() {
		return description != null && description.length() > 170 ? Utils.truncateHTML(description, 170, null)
				: description;
	}
 

	public Date getStartsAt() {
		return startsAt;
	}

	public void setStartsAt(Date startsAt) {
		this.startsAt = startsAt;
	}

	public Date getEndsAt() {
		return endsAt;
	} 

	public void setEndsAt(Date endsAt) {
		this.endsAt = endsAt;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int compareTo(Event another) {
		if (this.getStartsAt().before(another.getStartsAt())) {
			return 1;
		} else {
			return -1;
		}
	}
}
