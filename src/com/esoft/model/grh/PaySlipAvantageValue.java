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
@Table(name = "PAY_SLIP_AVANTAGE_VALUE")
public class PaySlipAvantageValue extends BaseEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAY_SLIP_AVANTAGE_VALUE_ID",unique = true,nullable = true)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "PAY_SLIP_ID")
    private PaySlip paySlip;
    
    @ManyToOne
    @JoinColumn(name = "AVANTAGE_VALUE_ID")
    private AvantageValue avantageValue;
    
    public PaySlipAvantageValue(PaySlip paySlip, AvantageValue avantageValue) {
		super();
		this.paySlip = paySlip;
		this.avantageValue = avantageValue;
	}

	public PaySlipAvantageValue() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PaySlip getPaySlip() {
        return paySlip;
    }

    public void setPaySlip(PaySlip paySlip) {
        this.paySlip = paySlip;
    }

    public AvantageValue getAvantageValue() {
        return avantageValue;
    }

    public void setAvantageValue(AvantageValue avantageValue) {
        this.avantageValue = avantageValue;
    }

    @Override
    public String toString() {
        return "PaySlipAvantageValue{" + "id=" + id + ", paySlip=" + paySlip.getId() + ", avantageValue=" + avantageValue.getId() + '}';
    }
    
    
}
