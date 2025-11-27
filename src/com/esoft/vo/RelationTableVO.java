package com.esoft.vo;

import java.util.List;

public class RelationTableVO  {
	
	private Long id;
	
	private LookUpTableVO parent;
	
	private LookUpTableVO [] childs;

	public RelationTableVO() {}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LookUpTableVO getParent() {
		return parent;
	}

	public void setParent(LookUpTableVO parent) {
		this.parent = parent;
	}

	public LookUpTableVO[] getChilds() {
		return childs;
	}

	public void setChilds(LookUpTableVO[] childs) {
		this.childs = childs;
	
	}
}
