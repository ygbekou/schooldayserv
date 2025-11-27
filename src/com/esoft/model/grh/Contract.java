package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.esoft.model.Document;
import com.esoft.model.Teacher;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author user
 */
@Entity
@Table(name = "CONTRACT")
public class Contract extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CONTRACT_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "NUMBER")
    private String number;

    @Column(name = "START_DATE")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "END_DATE")
    @Temporal(TemporalType.DATE)
    private Date endDate;
    
    @Column(name = "CNSS_NUMBER")
    private String cnssNumer;

    /*
    @OneToOne
    @JoinColumn(name = "PAY_DETAIL_ID")
    private PayDetail payDetail;
    */
    
    @OneToOne
	@JoinColumn(name = "EMPLOYEE_ID", nullable = true)
	private Employee employee;
    
    @OneToOne
	@JoinColumn(name = "TEACHER_ID", nullable = true)
	private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "CONTRACT_TYPE_ID")
    private ContractType contractType;
    
    @ManyToOne
    @JoinColumn(name = "PERSON_TYPE_ID")
    private PersonType personType;

    /*
    @OneToMany(mappedBy = "contract")
    private List<Document> documents;
    */

    public Contract() {
        //this.documents = new ArrayList<Document>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public ContractType getContractType() {
		return contractType;
	}

	public void setContractType(ContractType contractType) {
		this.contractType = contractType;
	}

	/*
	public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }
    */

   /*
    public PayDetail getPayDetail() {
        return payDetail;
    }

    public void setPayDetail(PayDetail payDetail) {
        this.payDetail = payDetail;
    }
    */

    public String getCnssNumer() {
		return cnssNumer;
	}

	public void setCnssNumer(String cnssNumer) {
		this.cnssNumer = cnssNumer;
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}

	public PersonType getPersonType() {
		return personType;
	}

	public void setPersonType(PersonType personType) {
		this.personType = personType;
	}

	@Override
    public String toString() {
        return "Contract [id=" + id + ", number=" + number + ", startDate=" + startDate + ", endDate=" + endDate + "]";
    }

}
