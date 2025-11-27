package com.esoft.vo;

import java.util.Date;

import com.esoft.model.Subject;

public class UserLeveVO {

	private Long id;
	private Long levelId;
	private Long userId;
	private Long onlineregistrationId;
	private Long informationChannelId;
	private String levelName;
	private String informationChannel;
	private Date visitDate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getLevelId() {
		return levelId;
	}
	public void setLevelId(Long levelId) {
		this.levelId = levelId;
	}
	public String getLevelName() {
		return levelName;
	}
	public void setLevelName(String levelName) {
		this.levelName = levelName;
	}
	public String getInformationChannel() {
		return informationChannel;
	}
	public void setInformationChannel(String informationChannel) {
		this.informationChannel = informationChannel;
	}
	public Date getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(Date visitDate) {
		this.visitDate = visitDate;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getOnlineregistrationId() {
		return onlineregistrationId;
	}
	public void setOnlineregistrationId(Long onlineregistrationId) {
		this.onlineregistrationId = onlineregistrationId;
	}
	public Long getInformationChannelId() {
		return informationChannelId;
	}
	public void setInformationChannelId(Long informationChannelId) {
		this.informationChannelId = informationChannelId;
	}
	
	
	
}
