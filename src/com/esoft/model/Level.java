package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table; 

@Entity
@Table(name = "LEVELS")
public class Level extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "LEVEL_ID")
	private Long id;

	@Column(name = "NAME")
	private String name;

	@Column(name = "DESCRIPTION")
	private String description;
	
	@Column(name = "OPEN_DATE")
	private Date openDate = new Date();

	@Column(name = "FEES")
	private String fees;

	@Column(name = "ADMISSION")
	private String admission;

	@Column(name = "DURATION")
	private Short duration;

	@Column(name = "CREDIT_UNIT_PRICE")
	private Integer creditUnitPrice;

	@Column(name = "PIC")
	private String pic = "level.jpg";

	@ManyToOne
	@JoinColumn(name = "COLLEGE_ID", nullable = true)
	private College college;
	
	@ManyToOne
	@JoinColumn(name = "LEVELGLOBAL_ID", nullable = true)
	private LevelGlobal levelGlobal;
	
	@Column(name = "STATUS")
	private Boolean status;
	
	public Level(){}
	
	public Level(Long id) {
		this.id = id;
	}
	public Level(Level sl) {
		// TODO Auto-generated constructor stub
		this.name=sl.getName();
	}
	
	public String getDescription() {
		return description;
	}

	public Date getOpenDate() {
		return openDate;
	}

	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	public String getFees() {
		return fees;
	}

	public void setFees(String fees) {
		this.fees = fees;
	}

	public String getAdmission() {
		return admission;
	}

	public void setAdmission(String admission) {
		this.admission = admission;
	}

	public Short getDuration() {
		return duration;
	}

	public void setDuration(Short duration) {
		this.duration = duration;
	}

	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}
 

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCreditUnitPrice() {
		return creditUnitPrice;
	}

	public void setCreditUnitPrice(Integer creditUnitPrice) {
		this.creditUnitPrice = creditUnitPrice;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Level [levelId=" + id + ", name=" + name + ", getCreateDate()=" + getCreateDate() + ", getModDate()="
				+ getModDate() + ", getModifiedBy()=" + getModifiedBy() + "]";
	}

	public LevelGlobal getLevelGlobal() {
		return levelGlobal;
	}

	public void setLevelGlobal(LevelGlobal levelGlobal) {
		this.levelGlobal = levelGlobal;
	}
	
	

}
