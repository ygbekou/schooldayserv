package com.esoft.vo;

public class UserSubjectVO{

	private Long id;
	private String prospectName;
	private String prospectEmail;
	private String prospectPhone;
	private String vendeurtName;
	private Long status;
	private String statusDescription;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProspectName() {
		return prospectName;
	}
	public void setProspectName(String prospectName) {
		this.prospectName = prospectName;
	}
	public String getProspectEmail() {
		return prospectEmail;
	}
	public void setProspectEmail(String prospectEmail) {
		this.prospectEmail = prospectEmail;
	}
	public String getProspectPhone() {
		return prospectPhone;
	}
	public void setProspectPhone(String prospectPhone) {
		this.prospectPhone = prospectPhone;
	}
	public String getVendeurtName() {
		return vendeurtName;
	}
	public void setVendeurtName(String vendeurtName) {
		this.vendeurtName = vendeurtName;
	}
	public Long getStatus() {
		return status;
	}
	public void setStatus(Long status) {
		this.status = status;
	}
	public String getStatusDescription() {
		return statusDescription;
	}
	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}
	
	
}
