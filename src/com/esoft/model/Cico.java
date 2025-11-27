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
import javax.persistence.Transient;

@Entity
@Table(name = "CICO")
public class Cico extends BaseEntity implements Comparable<Cico> {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CICO_ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "USER_ID", nullable = true)
	private User user;

	@Column(name = "CI")
	private Date ci;

	@Column(name = "CO")
	private Date co;

	@Column(name = "MATRICULE")
	private String matricule;
	
	/* Adébayor 27052020 */
	@Column(name="KIOSK_CARD_NUMBER", nullable=true)
	private String kioskCardNumber;

	@Column(name = "STATUS")
	private short status;

	@Column(name = "NAME")
	private String name;

	@Column(name = "PHONE")
	private String phone;

	@Column(name = "REASON")
	private String reason;

	@Column(name = "VISITEE")
	private String visitee;

	@Column(name = "DURATION")
	private Double duration;
	
	@Transient
	private short type; // 0 = arrivé et 1 = départ
	
	@Transient
	private Date currentDate;

	public Double getDuration() {
		return duration;
	}

	public void setDuration(Double duration) {
		this.duration = duration;
	}

	public String getName() {
		return name;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String getKioskCardNumber() {
		return kioskCardNumber;
	}

	public void setKioskCardNumber(String kioskCardNumber) {
		this.kioskCardNumber = kioskCardNumber;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getVisitee() {
		return visitee;
	}

	public void setVisitee(String visitee) {
		this.visitee = visitee;
	}

	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Date getCi() {
		return ci;
	}

	public void setCi(Date ci) {
		this.ci = ci;
	}

	public Date getCo() {
		return co;
	}

	public void setCo(Date co) {
		this.co = co;
	}

	public short getStatus() {
		return status;
	}

	public void setStatus(short status) {
		this.status = status;
	}
	

	public short getType() {
		return type;
	}

	public void setType(short type) {
		this.type = type;
	}
	
	public Date getCurrentDate() {
		return currentDate;
	}

	public void setCurrentDate(Date currentDate) {
		this.currentDate = currentDate;
	}

	@Override
	public int compareTo(Cico o) {
		// TODO Auto-generated method stub
		return this.ci.compareTo(o.ci);
	}

	public String getTime() {
		if(this.duration==null) {
			return "";
		}
		long longVal = Math.round(this.duration);
		int hours = (int) longVal / 3600;
		int remainder = (int) longVal - hours * 3600;
		int mins = remainder / 60;
		remainder = remainder - mins * 60;
		int secs = remainder;
		return (hours < 10 ? "0" + hours : hours) + ":" + (mins < 10 ? "0" + mins : mins) + ":"
				+ (secs < 10 ? "0" + secs : secs);
	}

	@Override
	public String toString() {
		return "Cico [id=" + id + ", user=" + user + ", ci=" + ci + ", co=" + co + ", matricule=" + matricule
				+ ", kioskCardNumber=" + kioskCardNumber + ", status=" + status + ", name=" + name + ", phone=" + phone
				+ ", reason=" + reason + ", visitee=" + visitee + ", duration=" + duration + "]";
	}
	
	

}
