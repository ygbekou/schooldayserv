package com.esoft.model.grh;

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
@Table(name = "FISCAL_YEAR_AVANTAGE")
public class FiscalYearAvantage extends BaseEntity{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FISCAL_YEAR_AVANTAGE_ID", unique = true, nullable = true)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "FISCAL_YEAR_ID")
    private FiscalYear fiscalYear;
    
    @ManyToOne
    @JoinColumn(name = "AVANTAGE_ID")
    private Avantage avantage;
    
    @Column(name = "STATUS")
	private Short status = 0;
    
    public FiscalYearAvantage() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public FiscalYear getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(FiscalYear fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public Avantage getAvantage() {
		return avantage;
	}

	public void setAvantage(Avantage avantage) {
		this.avantage = avantage;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "FiscalYearAvantage [id=" + id + ", fiscalYear=" + fiscalYear.getId() + ", avantage=" + avantage.getId() + ", status="
				+ status + "]";
	}

	
    
}
