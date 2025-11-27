package com.esoft.vo;

import java.util.Date;

public class TeacherOnlineRegistrationVo {
	

	private String firstName;
	private String lastName;
	private String email;
	private String phone;
	private char sex;
	private Date visiteDate;
	private Long userId;
	private String event;
	private String currentDiploma;
	private String comments;
	
	
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public char getSex() {
		return sex;
	}
	public void setSex(char sex) {
		this.sex = sex;
	}
	public Date getVisiteDate() {
		return visiteDate;
	}
	public void setVisiteDate(Date visiteDate) {
		this.visiteDate = visiteDate;
	}
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getEvent() {
		return event;
	}
	public void setEvent(String event) {
		this.event = event;
	}
	public String getCurrentDiploma() {
		return currentDiploma;
	}
	public void setCurrentDiploma(String currentDiploma) {
		this.currentDiploma = currentDiploma;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	

}
