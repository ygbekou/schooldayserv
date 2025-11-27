package com.esoft.vo;

public class ParentAssignmentVO  {
	
	private Long parentUserId;
	
	private Long studentUserId;

	private String parentType;
 
	public Long getParentUserId() {
		return parentUserId;
	}

	public void setParentUserId(Long parentUserId) {
		this.parentUserId = parentUserId;
	}

	public Long getStudentUserId() {
		return studentUserId;
	}

	public void setStudentUserId(Long studentUserId) {
		this.studentUserId = studentUserId;
	}

	public String getParentType() {
		return parentType;
	}

	public void setParentType(String parentType) {
		this.parentType = parentType;
	}
}
