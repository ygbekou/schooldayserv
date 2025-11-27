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


@Entity
@Table(name = "ACCOUNT_NUMBER")
public class AccountNumber extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACCOUNT_NUMBER_ID", unique = true)
    private Long id;

    @Column(name = "NUMBER")
    private String number;
    
    @ManyToOne
    @JoinColumn(name = "SOCIETY_BANK_ID")
    private SocietyBank societyBank;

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

	public SocietyBank getSocietyBank() {
		return societyBank;
	}

	public void setSocietyBank(SocietyBank societyBank) {
		this.societyBank = societyBank;
	}

	
	
}
