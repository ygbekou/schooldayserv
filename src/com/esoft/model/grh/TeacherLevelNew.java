package com.esoft.model.grh;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "TEACHER_LEVEL")
public class TeacherLevelNew extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TEACHER_LEVEL_ID", unique = true, nullable = true)
    private Long id;
    
    @Column(name = "CODE", unique = true,nullable = false)
    private String key;
    
    @Column(name = "WORDING",nullable = false)
    private String wording;

    @Column(name = "DESCRIPTION")
    private String description;

	public TeacherLevelNew() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getWording() {
		return wording;
	}

	public void setWording(String wording) {
		this.wording = wording;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "TeacherLevelNew [id=" + id + ", key=" + key + ", wording=" + wording + ", description=" + description
				+ "]";
	}

}
