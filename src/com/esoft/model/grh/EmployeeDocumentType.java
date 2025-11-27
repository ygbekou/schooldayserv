package com.esoft.model.grh;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import com.esoft.model.BaseEntity;
import com.esoft.model.Department;

@Entity
@Table(name="EMPLOYEE_DOCUMENT_TYPE")
public class EmployeeDocumentType extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EMPLOYEE_DOCUMENT_TYPE_ID")
	private Long id;
	
	@Column(name = "CODE")
	private String code;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;
    
    @Column(name="STATUS")
	private Short status;
    
    //autres types de documents
    
    @Column(name="ANOTHER_DOCUMENT_TYPE")
   	private Short anotherDocumentType; // 1 -> autres document 0 -> documents du contrat
    
    @ManyToOne
	@JoinColumn(name = "EMPLOYEE_ID", nullable = true)
	private Employee emp;

	
	public EmployeeDocumentType(){}
	
	public EmployeeDocumentType(Long id, String name) {
		this.id = id;
		this.name = name;
	}
	public EmployeeDocumentType(String name) {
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

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public Short getAnotherDocumentType() {
		return anotherDocumentType;
	}

	public void setAnotherDocumentType(Short anotherDocumentType) {
		this.anotherDocumentType = anotherDocumentType;
	}

	public Employee getEmp() {
		return emp;
	}

	public void setEmp(Employee emp) {
		this.emp = emp;
	}
	
}
