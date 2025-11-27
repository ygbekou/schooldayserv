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
 * @author user
 */


@Entity
@Table(name = "AVANTAGE_VALUE")
public class AvantageValue extends BaseEntity implements Comparable<AvantageValue>{ 

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AVANTAGE_VALUE_ID",unique = true,nullable = true)
    private Long id;

    @Column(name = "AMOUNT")
    private Double amount;

//    @Column(name = "ENABLE")
//    private Boolean enable;
    
    @Column(name="STATUS")
	private Short status;

    @ManyToOne
    @JoinColumn(name = "AVANTAGE_ID")
    private Avantage avantage;

    @ManyToOne
    @JoinColumn(name = "PAY_DETAIL_ID")
    private PayDetail payDetail;

    public Long getId()  {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public Double getAmount()  {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

//    public Boolean isEnable()  {
//        return enable;
//    }
//
//    public void setEnable(Boolean enable) {
//        this.enable = enable;
//    }

    public Avantage getAvantage() {
        return avantage;
    }

    public void setAvantage(Avantage avantage) {
        this.avantage = avantage;
    }
    
    

    public PayDetail getPayDetail()  {
        return payDetail;
    }

    public void setPayDetail(PayDetail payDetail) {
        this.payDetail = payDetail;
    }
    
	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "AvantageValue [id=" + id + ", amount=" + amount + ", status=" + status + "]";
	}

	@Override
	public int compareTo(AvantageValue o) {
		
		return 0;
	}
    
}