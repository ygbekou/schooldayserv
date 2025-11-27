package com.esoft.vo;

import java.util.List;

public class RelationAssignmentVO  {
	
	private List<LookUpTableVO> assignedItems;
	private List<LookUpTableVO> unAssignedItems;
	
	public List<LookUpTableVO> getAssignedItems() {
		return assignedItems;
	}
	public void setAssignedItems(List<LookUpTableVO> assignedItems) {
		this.assignedItems = assignedItems;
	}
	public List<LookUpTableVO> getUnAssignedItems() {
		return unAssignedItems;
	}
	public void setUnAssignedItems(List<LookUpTableVO> unAssignedItems) {
		this.unAssignedItems = unAssignedItems;
	}
	
	
}
