/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author kpizia
 */
@Entity
@Table(name = "AVANTAGE_TYPE")
public class AvantageType extends BaseEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AVANTAGE_TYPE_ID", unique = true, nullable = true)
    private Long id;
    
    @Column(name = "WORDING", length = 30)
    private String wording;
    
    @Column(name = "CODE", length = 5, unique = true,nullable = false)
    private String key;
    
    @Column(name = "DESCRIPTION")
    private String description;
    
    @JsonIgnore
    @OneToMany(mappedBy = "avantageType",fetch = FetchType.LAZY)
    private List<Avantage> avantages;

    public AvantageType() {
        this.avantages=new ArrayList<>();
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

    public List<Avantage> getAvantages() {
        return avantages;
    }

    public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setAvantages(List<Avantage> avantages) {
        for (Avantage avantage : avantages) {
            avantage.setAvantageType(this);
        }
        this.avantages = avantages;
    }
    
    @Override
    public String toString() {
        return "AvantageType{" + "id=" + id + ", wording=" + wording + ", key=" + key + '}';
    }
      
}
