package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.esoft.model.grh.Contract;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "EMPLOYEE_DOCUMENT")
public class EmployeeDocument extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EMPLOYEE_DOCUMENT_ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_DOCUMENT_TYPE_ID")
    private EmployeeDocumentType employeeDocumentType;

    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID")
    private Employee employee;

    @Column(name = "FILE_NAME")
    private String fileName;
    
    @Column(name = "ANOTHER_DOCUMENT")
    private Long anotherDocument; // 1 -> autres documents, 0 -> document globale lié au contrat

    public EmployeeDocument() {
    }

    @Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EmployeeDocumentType getEmployeeDocumentType() {
		return employeeDocumentType;
	}

	public void setEmployeeDocumentType(EmployeeDocumentType employeeDocumentType) {
		this.employeeDocumentType = employeeDocumentType;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

	public Long getAnotherDocument() {
		return anotherDocument;
	}

	public void setAnotherDocument(Long anotherDocument) {
		this.anotherDocument = anotherDocument;
	}

}
