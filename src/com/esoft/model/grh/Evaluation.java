package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.esoft.model.Cycle;
import com.esoft.model.ExamType;
import com.esoft.model.SchoolYear;
import com.esoft.model.SemestreGroup;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author user
 */

@Entity
@Table(name = "EVALUATION")
public class Evaluation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EVALUATION_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "WORDING")
    private String wording;

    @Column(name = "START_DATE")
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "END_DATE")
    @Temporal(TemporalType.DATE)
    private Date  endDate;

    @Column(name = "HOURLY_COST")
    private Float hourlyCost;
	
	@Column(name = "STATUS")
	private Short status;
    
    @ManyToOne
    @JoinColumn(name = "SCHOOLYEAR_ID", nullable = false)
    private SchoolYear schoolYear;
    
    @ManyToOne
    @JoinColumn(name = "EXAM_TYPE_ID", nullable = false)
    private ExamType examType;
    
    @ManyToOne
    @JoinColumn(name = "SEMESTRE_GROUP_ID", nullable = false)
    private SemestreGroup semestreGroup;
    
    @ManyToOne
    @JoinColumn(name = "CYCLE_ID", nullable = false)
    private Cycle cycle;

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

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Float getHourlyCost() {
		return hourlyCost;
	}

	public void setHourlyCost(Float hourlyCost) {
		this.hourlyCost = hourlyCost;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public ExamType getExamType() {
		return examType;
	}

	public void setExamType(ExamType examType) {
		this.examType = examType;
	}

	public SemestreGroup getSemestreGroup() {
		return semestreGroup;
	}

	public void setSemestreGroup(SemestreGroup semestreGroup) {
		this.semestreGroup = semestreGroup;
	}

	public Cycle getCycle() {
		return cycle;
	}

	public void setCycle(Cycle cycle) {
		this.cycle = cycle;
	}

	@Override
	public String toString() {
		return "Evaluation [id=" + id + ", wording=" + wording + ", startDate=" + startDate + ", endDate=" + endDate
				+ ", hourlyCost=" + hourlyCost + ", status=" + status + ", schoolYear=" + schoolYear + ", examType="
				+ examType + ", semestreGroup=" + semestreGroup + ", cycle=" + cycle + "]";
	}

}
