package com.esoft.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="TUITION")
public class Tuition extends BaseEntity implements Serializable {
	
	private static final long serialVersionUID = -586002799404191965L;

	@Id
	@Column(name = "TUITION_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="DUE_DATE")
	private Date dueDate;
	
	@Column(name="REMIND_DATE")
	private Date remindDate;
	
	// 0 = Tranche normale, 1 = Tranche générée lors de desactivation d'une tranche	
	@Column(name="DISABLE_TUITION_GENERATION")
	private Boolean disableTuitionGeneration = false;
	
	private Double amount=0.0; 
	
	@ManyToOne
	@JoinColumn(name = "SCHOOLYEAR_ID", nullable = true)
	private SchoolYear schoolYear; 
	
	@ManyToOne
	@JoinColumn(name = "TUITION_TYPE_ID", nullable = true)
	@NotFound(action = NotFoundAction.IGNORE)
	private TuitionType tuitionType;

	
	public Date getRemindDate() {
		return remindDate;
	}

	public void setRemindDate(Date remindDate) {
		this.remindDate = remindDate;
	}

	public TuitionType getTuitionType() {
		return tuitionType;
	}

	public void setTuitionType(TuitionType tuitionType) {
		this.tuitionType = tuitionType;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}
	
	@Override
	public String toString(){
		return  (schoolYear==null?"2014-2015":schoolYear.getYear())+"|"+ amount+"|"+id;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result
				+ ((schoolYear == null) ? 0 : schoolYear.hashCode());
		result = prime * result
				+ ((tuitionType == null) ? 0 : tuitionType.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Tuition))
			return false;
		Tuition other = (Tuition) obj;
			return getId().equals(other.getId());
		}

	public Boolean getDisableTuitionGeneration() {
		return disableTuitionGeneration;
	}

	public void setDisableTuitionGeneration(Boolean disableTuitionGeneration) {
		this.disableTuitionGeneration = disableTuitionGeneration;
	}
	
}
