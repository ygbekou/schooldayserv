package com.esoft.vo;

import java.util.Date;

import com.esoft.model.Subject;

public class UserOnlineRegistrationVO {

	private Long id;
	private String levelName;
	private Long status1;
	private Long status2;
	private Long status3;
	private Long status4;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getLevelName() {
		return levelName;
	}
	public void setLevelName(String levelName) {
		this.levelName = levelName;
	}
	public Long getStatus1() {
		return status1;
	}
	public void setStatus1(Long status1) {
		this.status1 = status1;
	}
	public Long getStatus2() {
		return status2;
	}
	public void setStatus2(Long status2) {
		this.status2 = status2;
	}
	public Long getStatus3() {
		return status3;
	}
	public void setStatus3(Long status3) {
		this.status3 = status3;
	}
	public Long getStatus4() {
		return status4;
	}
	public void setStatus4(Long status4) {
		this.status4 = status4;
	}
	
}
