package com.esoft.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "CYCLE")
public class Cycle extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CYCLE_ID")
	private Long id;
	
	@Column(name = "CODE")
	private String code;

	@Column(name = "NAME")
	private String name; 
	

	@Column(name = "ORDRE_AFFICHAGE_MENU_SITE_WEB")
	private Integer ordreAffichageMenuSiteWeb; 
	
	@Column(name = "PUBLIER")
	private Boolean publier;
	
	@Transient
	private List<College> colleges;
	
	@Column(name = "CREDITS_PER_SEMESTER")
	private Integer creditsPerSemester; 
	
	@Column(name = "CYCLE_TYPE")
	private Integer cycleType; 
	
	public Cycle(){}
	public Cycle(Cycle sl) {
		// TODO Auto-generated constructor stub
		this.name=sl.getName();
	}
 
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public Integer getOrdreAffichageMenuSiteWeb() {
		return ordreAffichageMenuSiteWeb;
	}
	
	public void setOrdreAffichageMenuSiteWeb(Integer ordreAffichageMenuSiteWeb) {
		this.ordreAffichageMenuSiteWeb = ordreAffichageMenuSiteWeb;
	}
	
	public List<College> getColleges() {
		return colleges;
	}
	public void setColleges(List<College> colleges) {
		this.colleges = colleges;
	}
	public Boolean getPublier() {
		return publier;
	}
	public void setPublier(Boolean publier) {
		this.publier = publier;
	}
	
	
	public Integer getCreditsPerSemester() {
		return creditsPerSemester;
	}
	public void setCreditsPerSemester(Integer creditsPerSemester) {
		this.creditsPerSemester = creditsPerSemester;
	}
	public Integer getCycleType() {
		return cycleType;
	}
	public void setCycleType(Integer cycleType) {
		this.cycleType = cycleType;
	} 
	
	
	
}
