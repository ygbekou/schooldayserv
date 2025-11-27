package com.esoft.model.grh;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "PAY_SLIP_HISTORY", uniqueConstraints=@UniqueConstraint(columnNames = {"PERIODE_ID", "PAIEMENT_MODE_ID"}))
public class PaySlipHisory extends BaseEntity{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAY_SLIP_HISTORY_ID", unique = true, nullable = true)
    private Long id;
	
	@Column(name = "PAY_DATE")
	private Date payDate;
	
	@Column(name = "STATUS")
	private Short status;
	
	@OneToOne
	@JoinColumn(name = "PERIODE_ID")
	private Periode periode;
	
	@ManyToOne
    @JoinColumn(name = "PAIEMENT_MODE_ID")
    private PaiementMode paiementMode;
	
	public PaySlipHisory() {
		// TODO Auto-generated constructor stub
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

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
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

	@Override
	public String toString() {
		return "PaySlipHisory [id=" + id + ", payDate=" + payDate + ", status=" + status + ", periode=" + periode
				+ ", paiementMode=" + paiementMode + "]";
	}

	
}
