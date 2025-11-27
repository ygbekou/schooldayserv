package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author user
 */
@Entity
@Table(name = "FISCAL_YEAR")
public class FiscalYear extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FISCAL_YEAR_ID", unique = true, nullable = true)
    private Long id;
    
    @Column(name = "CODE", length = 5, unique = true, nullable = false)
    private String key;

    @Column(name = "START_YEARD")
    @Temporal(TemporalType.DATE)
    private Date startYear;

    @Column(name = "END_YEARD")
    @Temporal(TemporalType.DATE)
    private Date endYear;
    
    @Column(name="STATUS")
   	private Short status;

    @JsonIgnore
    @OneToMany
    private List<PayParameter> payParameters;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getStartYear() {
        return startYear;
    }

    public void setStartYear(Date startYear) {
        this.startYear = startYear;
    }

    public Date getEndYear() {
        return endYear;
    }

    public void setEndYear(Date endYear) {
        this.endYear = endYear;
    }
    
    public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	

	public List<PayParameter> getPayParameters() {
		return payParameters;
	}

	public void setPayParameters(List<PayParameter> payParameters) {
		this.payParameters = payParameters;
	}

	@Override
	public String toString() {
		return "FiscalYear [id=" + id + ", key=" + key + ", startYear=" + startYear + ", endYear=" + endYear + "]";
	}

}
