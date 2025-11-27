package com.esoft.model.grh;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "SALARY_PAYMENT")
public class SalaryPayement extends BaseEntity{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SALARY_PAYMENT_ID", unique = true, nullable = true)
    private Long id;
	
	@Column(name = "PAY_DATE")
	private Date payDate;
	
	@Column(name = "EFFECTIVE")
	private Boolean effective;
	
	@ManyToOne
	@JoinColumn(name = "PERIOD_ID")
	//@Column(name = "PERIOD_ID")
	private Periode periode;
	
	@ManyToOne
	@JoinColumn(name = "PAYMENT_MODE_ID")
	//@Column(name = "PAYMENT_MODE_ID")
	private PaiementMode paiementMode;

	public SalaryPayement(Long id, Date payDate, Boolean effective) {
		super();
		this.id = id;
		this.payDate = payDate;
		this.effective = effective;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getPayDate() {
		return payDate;
	}

	public void setPayDate(Date payDate) {
		this.payDate = payDate;
	}

	public Boolean getEffective() {
		return effective;
	}

	public void setEffective(Boolean effective) {
		this.effective = effective;
	}

	public Periode getPeriode() {
		return periode;
	}

	public void setPeriode(Periode periode) {
		this.periode = periode;
	}

	public PaiementMode getPaiementMode() {
		return paiementMode;
	}

	public void setPaiementMode(PaiementMode paiementMode) {
		this.paiementMode = paiementMode;
	}
	
}
