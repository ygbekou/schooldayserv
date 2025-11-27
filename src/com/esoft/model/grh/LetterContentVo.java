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


public class LetterContentVo {

    private Long id;
    private Long letterNumeroRefId;
    private Long letterObjectId;
    private Long accountNumberId;
    private Long civilityId;
    private String amountInLetter;
    private String letterNumeroRef;
    private String letterObject;
    private String accountNumber;
    private String civility;
    private String bank;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getAmountInLetter() {
		return amountInLetter;
	}
	public void setAmountInLetter(String amountInLetter) {
		this.amountInLetter = amountInLetter;
	}
	public String getLetterNumeroRef() {
		return letterNumeroRef;
	}
	public void setLetterNumeroRef(String letterNumeroRef) {
		this.letterNumeroRef = letterNumeroRef;
	}
	public String getLetterObject() {
		return letterObject;
	}
	public void setLetterObject(String letterObject) {
		this.letterObject = letterObject;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getCivility() {
		return civility;
	}
	public void setCivility(String civility) {
		this.civility = civility;
	}
	public Long getLetterNumeroRefId() {
		return letterNumeroRefId;
	}
	public void setLetterNumeroRefId(Long letterNumeroRefId) {
		this.letterNumeroRefId = letterNumeroRefId;
	}
	public Long getLetterObjectId() {
		return letterObjectId;
	}
	public void setLetterObjectId(Long letterObjectId) {
		this.letterObjectId = letterObjectId;
	}
	public Long getAccountNumberId() {
		return accountNumberId;
	}
	public void setAccountNumberId(Long accountNumberId) {
		this.accountNumberId = accountNumberId;
	}
	public Long getCivilityId() {
		return civilityId;
	}
	public void setCivilityId(Long civilityId) {
		this.civilityId = civilityId;
	}
	public String getBank() {
		return bank;
	}
	public void setBank(String bank) {
		this.bank = bank;
	}
    
    

	
}
