package com.esoft.model.immo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;

@Entity
@Table(name = "CATEGORY_MATERIAL")
public class CategoryMaterial extends BaseEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CATEGORY_MATERIAL_ID", unique = true)
    private Long id;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;


	
	@ManyToOne
	@JoinColumn(name = "PARENT_CATEGORY_MATERIAL_ID")
	private CategoryMaterial parent;

	public Long getId() {
		return id;
	}

	public CategoryMaterial setId(Long id) {
		this.id = id;
		return this;
	}

	public String getName() {
		return name;
	}

	public CategoryMaterial setName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public CategoryMaterial setDescription(String description) {
		this.description = description;
		return this;
	}



	public CategoryMaterial getParent() {
		return parent;
	}

	public CategoryMaterial setParent(CategoryMaterial parent) {
		this.parent = parent;
		return this;
	}

	
	
}
