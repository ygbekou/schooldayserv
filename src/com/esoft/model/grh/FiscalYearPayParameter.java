/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 *
 * @author kpizia
 */
@Entity
@Table(name = "FISCAL_YEAR_PAY_PARAMETER")
public class FiscalYearPayParameter extends BaseEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FISCAL_YEAR_PAY_PARAMETER_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "VALUE")
    private Double value;
    
    @ManyToOne
    @JoinColumn(name = "FISCAL_YEAR_ID")
    private FiscalYear fiscalYear;
    
    @ManyToOne
    @JoinColumn(name = "PAY_PARAMETER_ID")
    private PayParameter payParameter;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getValue() {
		return value;
	}

	public void setValue(Double value) {
		this.value = value;
	}

	public FiscalYear getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(FiscalYear fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public PayParameter getPayParameter() {
        return payParameter;
    }

    public void setPayParameter(PayParameter payParameter) {
        this.payParameter = payParameter;
    }

    @Override
    public String toString() {
        return "FiscalYearPayParameter{" + "id=" + id + ", fiscalYear=" + fiscalYear + ", payParameter=" + payParameter + '}';
    }
  
}
