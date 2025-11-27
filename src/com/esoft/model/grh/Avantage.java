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
@Table(name = "AVANTAGE")
public class Avantage extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AVANTAGE_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "WORDING")
    private String wording;

    @Column(name = "CODE", length = 10, unique = true, nullable = false)
    private String key;
    
    @Column(name = "DESCRIPTION")
    private String description;

    @ManyToOne
    @JoinColumn(name = "AVANTAGE_TYPE_ID")
    private AvantageType avantageType;
    
    @Column(name = "RANK")
    private byte rank;
    
    @Column(name = "TAXABLE")
    private Boolean taxable=Boolean.TRUE;
    
    public Avantage() {
		super();
	}
    
    public Avantage(String wording, String key, String description, AvantageType avantageType) {
		super();
		this.wording = wording;
		this.key = key;
		this.description = description;
		this.avantageType = avantageType;
	}
    
	public Avantage(String wording, String key, String description,byte rank,AvantageType avantageType) {
		super();
		this.wording = wording;
		this.key = key;
		this.description = description;
		this.avantageType = avantageType;
		this.rank = rank;
	}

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
 
    public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public AvantageType getAvantageType() {
        return avantageType;
    }

    public void setAvantageType(AvantageType avantageType) {
        this.avantageType = avantageType;
    }

    @Override
    public String toString() {
        return "Avantage{" + "id=" + id + ", wording=" + wording + ", key=" + key + ", avantageType=" + avantageType + '}';
    }

	public byte getRank() {
		return rank;
	}

	public void setRank(byte rank) {
		this.rank = rank;
	}

	public Boolean getTaxable() {
		return taxable;
	}

	public void setTaxable(Boolean taxable) {
		this.taxable = taxable;
	}
    
}
