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
@Table(name = "LETTER_CONTENT")
public class LetterContent extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LETTER_CONTENT_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "AMOUNT_IN_LETTER")
    private String amountInLetter;

    @ManyToOne
    @JoinColumn(name = "LETTER_NUMERO_REF_ID")
    private LetterNumeroRef letterNumeroRef;
    
    @ManyToOne
    @JoinColumn(name = "LETTER_OBJECT_ID")
    private LetterObject letterObject;
    
    @ManyToOne
    @JoinColumn(name = "ACCOUNT_NUMBER_ID")
    private AccountNumber accountNumber;
    
    @ManyToOne
    @JoinColumn(name = "CIVILITY_ID")
    private Civility civility;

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

	public LetterNumeroRef getLetterNumeroRef() {
		return letterNumeroRef;
	}

	public void setLetterNumeroRef(LetterNumeroRef letterNumeroRef) {
		this.letterNumeroRef = letterNumeroRef;
	}

	public LetterObject getLetterObject() {
		return letterObject;
	}

	public void setLetterObject(LetterObject letterObject) {
		this.letterObject = letterObject;
	}

	

	public AccountNumber getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(AccountNumber accountNumber) {
		this.accountNumber = accountNumber;
	}

	public Civility getCivility() {
		return civility;
	}

	public void setCivility(Civility civility) {
		this.civility = civility;
	}
    
  
}
