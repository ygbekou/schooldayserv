package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import com.esoft.model.User;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * @author user
 */

@Entity
@Table(name = "SURVEILLANCE")
public class Surveillance extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SURVEILLANCE_ID", unique = true, nullable = true)
    private Long id;

    @Column(name = "TOTAL_HOURS")
    private Integer totalHours;
    
    @ManyToOne
    @JoinColumn(name = "EVALUATION_ID")
    private Evaluation evaluation;
	
	@Column(name = "STATUS")
	private Short status;
    
    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private User user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

	public Integer getTotalHours() {
		return totalHours;
	}

	public void setTotalHours(Integer totalHours) {
		this.totalHours = totalHours;
	}

	public Evaluation getEvaluation() {
		return evaluation;
	}

	public void setEvaluation(Evaluation evaluation) {
		this.evaluation = evaluation;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Surveillance [id=" + id + ", totalHours=" + totalHours + ", evaluation=" + evaluation + ", status="
				+ status + ", user=" + user + "]";
	}

}
