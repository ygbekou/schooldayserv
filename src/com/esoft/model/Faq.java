package com.esoft.model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.esoft.util.Utils;

@Table (name="FAQ")
@Entity
public class Faq extends BaseEntity implements Comparable<Object>, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "FAQ_ID")
	private Long id;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "MESSAGE")
	private String message; 

	@Column(name="STATUS")
	private Short status=1;
	
	@Column(name="RANK")
	private Long rank;
 
	public Long getRank() {
		return rank;
	}

	public void setRank(Long rank) {
		this.rank = rank;
	}

	public boolean getStatus() {
		return status==1?true:false;
	}

	public void setStatus(boolean status) {
		this.status = (short) (status==true?1:0);
	}
	
	@Override
	public int compareTo(Object obj) { 
		Faq aNews = (Faq)obj;
		return this.rank<aNews.getRank()?1:this.rank>aNews.getRank()?-1:0;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
 
	@Transient
	public String getShortMessage() {
		return message != null && message.length() > 100 ? Utils.truncateHTML(message,100,null) : message;
	}

	
}
