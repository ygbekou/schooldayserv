package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="DOCUMENT_TYPE")
public class DocumentType extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DOCUMENT_TYPE_ID")
	private Long id;
	
	@Column(name = "NAME")
	private String name;
	
	public DocumentType(){}
	public DocumentType(Long id, String name) {
		this.id = id;
		this.name = name;
	}
	public DocumentType(String name) {
		this.name=name;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
