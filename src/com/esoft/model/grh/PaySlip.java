package com.esoft.model.grh;

import com.esoft.model.BaseEntity;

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
import javax.persistence.Transient;

/**
 * @author user
 */
@Entity
@Table(name = "PAY_SLIP")
public class PaySlip extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAY_SLIP_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "BASE_SALARY")
    private Double baseSalary;

    @Column(name = "EXTRA_PAY")
    private Double extraPay;

    @Column(name = "GROSS_PAY")
    private Double grossSalary;

    @Column(name = "CNSS_TAX_BASE")
    private Double CNSSTaxBase;
    
    @Column(name = "SOCIAL_CHARGE")
    private Double socialCharge;

    @Column(name = "CNSS")
    private Double CNSS;

    @Column(name = "IRPP_TAX_BASE")
    private Double IRPPTaxBase;
    
    @Column(name = "IRPP")
    private Double IRPP;

    @Column(name = "PAY_ROLL_TAX")
    private Double payrollTax;

    @Column(name = "TOTAL_INSURENCE")
    private Double totalInsurence;
    
    @Column(name = "INSURENCE_TAX_BASE")
    private Double insurenceTaxBase;

    @Column(name = "PAY_DATE_ADVANCE")
    private Double payDateAdvance;

    @Column(name = "LOAN_REPAYMENT")
    private Double loanRepayment;
    
    @Column(name = "PAY_DATE")
    private Date payDate;
    
    @Column(name = "SENIORITY_PRIME_VALUE")
    private  Double seniorityPrimeValue;
    
    @Column(name = "NET_SALARY")
    private  Double netSalary;
    
    @Column(name = "TOTAL_SALARY")
    private  Double totalSalary;

    @OneToOne
    @JoinColumn(name = "PERIODE_ID")
    private Periode periode;
    
    @ManyToOne
    @JoinColumn(name = "PAIEMENT_MODE_ID")
    private PaiementMode paiementMode;

    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID")
    private Employee employee;
    
    @ManyToOne
    @JoinColumn(name = "PAY_DETAIL_ID")
    PayDetail payDetail;
    
    @Column(name="STATUS")
	private Short status;
    
    @ManyToOne
    @JoinColumn(name = "PAY_SLIP_HISTORY_ID",nullable = true)
    private PaySlipHisory paySlipHisory;
    
    @Transient
    private String ReportName;
     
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

    public Double getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(Double grossSalary) {
        this.grossSalary = grossSalary;
    }

    public Double getCNSSTaxBase() {
        return CNSSTaxBase;
    }

    public void setCNSSTaxBase(Double CNSSTaxBase) {
        this.CNSSTaxBase = CNSSTaxBase;
    }

    public Double getCNSS() {
        return CNSS;
    }

    public void setCNSS(Double CNSS) {
        this.CNSS = CNSS;
    }

    public Double getIRPP() {
        return IRPP;
    }

    public void setIRPP(Double IRPP) {
        this.IRPP = IRPP;
    }

    public Double getPayrollTax() {
        return payrollTax;
    }

    public void setPayrollTax(Double payrollTax) {
        this.payrollTax = payrollTax;
    }

    public Double getSocialCharge() {
        return socialCharge;
    }

    public void setSocialCharge(Double socialCharge) {
        this.socialCharge = socialCharge;
    }

    public Double getTotalInsurence() {
        return totalInsurence;
    }

    public void setTotalInsurence(Double totalInsurence) {
        this.totalInsurence = totalInsurence;
    }

    public Double getPayDateAdvance() {
        return payDateAdvance;
    }

    public void setPayDateAdvance(Double payDateAdvance) {
        this.payDateAdvance = payDateAdvance;
    }

    public Double getLoanRepayment() {
        return loanRepayment;
    }

    public void setLoanRepayment(Double loanRepayment) {
        this.loanRepayment = loanRepayment;
    }

    public Date getPayDate() {
		return payDate;
	}

	public void setPayDate(Date payDate) {
		this.payDate = payDate;
	}

	public PaiementMode getPaiementMode() {
		return paiementMode;
	}

	public void setPaiementMode(PaiementMode paiementMode) {
		this.paiementMode = paiementMode;
	}

	public Periode getPeriode() {
        return periode;
    }

    public void setPeriode(Periode periode) {
        this.periode = periode;
    }

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public PayDetail getPayDetail() {
		return payDetail;
	}

	public void setPayDetail(PayDetail payDetail) {
		this.payDetail = payDetail;
	}

	public Double getSeniorityPrimeValue() {
		return seniorityPrimeValue;
	}

	public void setSeniorityPrimeValue(Double seniorityPrimeValue) {
		this.seniorityPrimeValue = seniorityPrimeValue;
	}

	public Double getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(Double netSalary) {
		this.netSalary = netSalary;
	}

	public Double getIRPPTaxBase() {
		return IRPPTaxBase;
	}

	public void setIRPPTaxBase(Double iRPPTaxBase) {
		IRPPTaxBase = iRPPTaxBase;
	}

	public Double getTotalSalary() {
		return totalSalary;
	}

	public void setTotalSalary(Double totalSalary) {
		this.totalSalary = totalSalary;
	}

	public Double getInsurenceTaxBase() {
		return insurenceTaxBase;
	}

	public void setInsurenceTaxBase(Double insurenceTaxBase) {
		this.insurenceTaxBase = insurenceTaxBase;
	}
	
	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public PaySlipHisory getPaySlipHisory() {
		return paySlipHisory;
	}

	public void setPaySlipHisory(PaySlipHisory paySlipHisory) {
		this.paySlipHisory = paySlipHisory;
	}
	

	public String getReportName() {
		return ReportName;
	}

	public void setReportName(String reportName) {
		ReportName = reportName;
	}

	@Override
	public String toString() {
		return "PaySlip [id=" + id + ", baseSalary=" + baseSalary + ", extraPay=" + extraPay + ", grossSalary="
				+ grossSalary + ", CNSSTaxBase=" + CNSSTaxBase + ", socialCharge=" + socialCharge + ", CNSS=" + CNSS
				+ ", IRPPTaxBase=" + IRPPTaxBase + ", IRPP=" + IRPP + ", payrollTax=" + payrollTax + ", totalInsurence="
				+ totalInsurence + ", insurenceTaxBase=" + insurenceTaxBase + ", payDateAdvance=" + payDateAdvance
				+ ", loanRepayment=" + loanRepayment + ", payDate=" + payDate + ", seniorityPrimeValue="
				+ seniorityPrimeValue + ", netSalary=" + netSalary + ", totalSalary=" + totalSalary + ", periode="
				+ periode + ", paiementMode=" + paiementMode + ", employee=" + employee + ", status=" + status
				+ ", paySlipHisory=" + paySlipHisory + "]";
	}
	
}
