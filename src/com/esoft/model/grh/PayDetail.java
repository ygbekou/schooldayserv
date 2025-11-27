package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

/**
 * @author user
 */
@Entity
@Table(name = "PAY_DETAIL")
public class PayDetail extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAY_DETAIL_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "BASE_SALARY")
    private Double baseSalary;

    @Column(name = "EXTRA_PAY")
    private Double extraPay;

    @OneToOne()
	@JoinColumn(name = "EMPLOYEE_ID", nullable = false)
    private Employee employee;
    
    @Column(name = "NB_PERSON_IN_CHARGE")
    private Integer nbPersonInCharge;
    
    @Column(name = "AMOUNT_OF_CHARGE")
    private Double amountOfSupport;
    
    @Column(name="STATUS")
	private Short status;
    
//    @JsonIgnore
//    @OneToMany(mappedBy = "payDetail")
//    private List<AvantageValue> avantageValues;
    
    
    public PayDetail() {
        //this.avantageValues= new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public Double getExtraPay() {
        return extraPay;
    }

    public void setExtraPay(Double extraPay) {
        this.extraPay = extraPay;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
    
    

    /*
    public List<AvantageValue> getAvantageValues() {
        return avantageValues;
    }

    public void setAvantageValues(List<AvantageValue> avantageValues) {
        this.avantageValues = avantageValues;
    }
    */
    
    

    public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public Integer getNbPersonInCharge() {
		return nbPersonInCharge;
	}

	public void setNbPersonInCharge(Integer nbPersonInCharge) {
		this.nbPersonInCharge = nbPersonInCharge;
	}
	
	

	public Double getAmountOfSupport() {
		return amountOfSupport;
	}

	public void setAmountOfSupport(Double amountOfSupport) {
		this.amountOfSupport = amountOfSupport;
	}

	@Override
	public String toString() {
		return "PayDetail [id=" + id + ", baseSalary=" + baseSalary + ", extraPay=" + extraPay + ", nbPersonInCharge="
				+ nbPersonInCharge + ", amountOfSupport=" + amountOfSupport + "]";
	}

	
}
