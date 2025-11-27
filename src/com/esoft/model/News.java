package com.esoft.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.esoft.util.Utils;

@Table (name="NEWS")
@Entity
public class News extends BaseEntity implements Comparable<Object>, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NEWS_ID")
	private Long id;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "MESSAGE")
	private String message;

	@Column(name = "NEWS_DATE")
	private Date newsDate = new Date();

	@Column(name = "AUTHOR")
	private String author;

	@Column(name="PIC")
	private String pic="news.jpg";
	
	
	@Column(name = "STATUS")
	private Boolean status = true;
	
	@Column(name="RANKING")
	private Long ranking;

	
	public Long getRanking() {
		return ranking;
	}


	public void setRanking(Long ranking) {
		this.ranking = ranking;
	}

	

	public Boolean getStatus() {
		return status;
	}


	public void setStatus(Boolean status) {
		this.status = status;
	}


	@Override
	public int compareTo(Object obj) { 
		News aNews = (News)obj;
		return this.ranking<aNews.getRanking()?1:this.ranking>aNews.getRanking()?-1:0;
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

	public Date getNewsDate() {
		return newsDate;
	}

	public void setNewsDate(Date newsDate) {
		this.newsDate = newsDate;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}
	
 
	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}

	@Transient
	public String getShortMessage() {
		return message != null && message.length() > 100 ? Utils.truncateHTML(message,100,null) : message;
	}

	@Transient
	public String getMediumMessage() {
		return message != null && message.length() > 200 ? Utils.truncateHTML(message,200,null) : message;
	}
	
}
