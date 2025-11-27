package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author user
 */

@Entity
@Table(name = "CONTRAT_TYPE")
public class ContractType extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CONTRACT_TYPE_ID", unique = true, nullable = true)
    private Long id;
    
    @Column(name = "CODE", length = 3, unique = true, nullable = false)
    private String key;

    @Column(name = "WORDING")
    private String wording;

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

}
