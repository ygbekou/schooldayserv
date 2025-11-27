package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="LEVEL_COLLEGE")
public class LevelCollege extends BaseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="LEVEL_COLLEGE_ID")
	private Long id; 
	
	@ManyToOne
	@JoinColumn(name = "COLLEGE_ID", nullable = true)
	private College college;

	@ManyToOne
	@JoinColumn(name = "LEVEL_ID", nullable = true)
	private Level level;
	
	public LevelCollege(){}
	
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

 

	public College getCollege() {
		return college;
	}

	public void setCollege(College college) {
		this.college = college;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}
 

}
