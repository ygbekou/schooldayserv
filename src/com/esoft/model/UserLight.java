package com.esoft.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class UserLight implements Serializable {
	private static final long serialVersionUID = 1L;
	private Long id;
	private String userName;
	private String email;
	private String lastName;
	private String firstName;
	private String middleName;
	private String pic = "user.jpg";
	private String matricule;
	private Short role;
	private short status;
	private String name;
	private String token;
	private String sex;
	/**
	 * 0- User not found
	 * 1- User active
	 * 2- User Inactive
	 * 3- USer owe money
	 */
	private int cicoStatus;
	
	private String message;
	
	private int userAccess;
	
	private boolean isAllowedToConnect;
	private boolean isCurrentlyConnected;
	private Timestamp lastLoginDate;

	public UserLight(Long id, String userName, String email, String lastName, String firstName, String middleName,
			String pic, Short role, short status, String name, String token,int userAccess, boolean isAllowedToConnect,
			boolean isCurrentlyConnected, Timestamp lastLoginDate) {
		
		this.id = id;
		this.userName = userName;
		this.email = email;
		this.lastName = lastName;
		this.firstName = firstName;
		this.middleName = middleName;
		this.pic = pic;
		this.role = role;
		this.status = status;
		this.name = name;
		this.userAccess = userAccess;
		this.isAllowedToConnect = isAllowedToConnect;
		this.isCurrentlyConnected = isCurrentlyConnected;
		this.lastLoginDate = lastLoginDate;
	}

	public UserLight(User u) {
		super();
		if (u != null) {
			this.id = u.getId();
			this.userName = u.getUserName();
			this.email = u.getEmail();
			this.lastName = u.getLastName();
			this.firstName = u.getFirstName();
			this.middleName = u.getMiddleName();
			this.pic = u.getPic();
			this.role = u.getRole();
			this.status = u.getStatus();
			this.name = u.getName();
			this.sex=u.getSex();
		}
	}

	public UserLight() {
		// TODO Auto-generated constructor stub
	}

	public int getCicoStatus() {
		return cicoStatus;
	}

	public void setCicoStatus(int cicoStatus) {
		this.cicoStatus = cicoStatus;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Long getId() {
		return id;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}

	public Short getRole() {
		return role;
	}

	public void setRole(Short role) {
		this.role = role;
	}

	public short getStatus() {
		return status;
	}

	public void setStatus(short status) {
		this.status = status;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getUserAccess() {
		return userAccess;
	}

	public void setUserAccess(int userAccess) {
		this.userAccess = userAccess;
	}

	public boolean isAllowedToConnect() {
		return isAllowedToConnect;
	}

	public void setAllowedToConnect(boolean isAllowedToConnect) {
		this.isAllowedToConnect = isAllowedToConnect;
	}

	public boolean isCurrentlyConnected() {
		return isCurrentlyConnected;
	}

	public void setCurrentlyConnected(boolean isCurrentlyConnected) {
		this.isCurrentlyConnected = isCurrentlyConnected;
	}

	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}

	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
	
	
	
	

}