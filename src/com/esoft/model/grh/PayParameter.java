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
@Table(name = "PAY_PARAMETER")
public class PayParameter extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAY_PARAMETER_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "WORDING")
    private String wording;

    @Column(name = "CODE", length = 10, unique = true, nullable = false)
    private String key;

    /*
    @Column(name = "VALUE")
    private int value;
    */
    
    @Column(name="STATUS")
	private Short status;
    
    @ManyToOne
    @JoinColumn(name = "PAY_PARAMETER_TYPE")
    private PayParameterType parameterType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWording() {
        return wording;
    }

    public void setWording(String wording) {
        this.wording = wording;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    /*
    public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}
	*/

	public PayParameterType getParameterType() {
        return parameterType;
    }

    public void setParameterType(PayParameterType parameterType) {
        this.parameterType = parameterType;
    }
    
    public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "PayParameter [id=" + id + ", wording=" + wording + ", key=" + key + ", status=" + status + "]";
	}
        
}
