package com.esoft.model;
import javax.persistence.*;
@Entity

@Table(name="EXPENSE_TYPE")
public class ExpenseType extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="EXPENSE_TYPE_ID")
	private Long id;
	
	@Column(name="NAME")
	private String name;
	
	public ExpenseType() {}
	
	public ExpenseType(Long id, String name) {
		this.id = id;
		this.name = name;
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

 
	@Override
	public String toString() {
		return "Expense [name=" + name + ", Id=" + id
				+ ", getCreateDate()=" + getCreateDate() + ", getModDate()=" + getModDate()
				+ ", getModifiedBy()=" + getModifiedBy() + "]";
	}

}
