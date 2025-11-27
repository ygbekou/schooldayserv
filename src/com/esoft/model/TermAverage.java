package com.esoft.model;
import java.util.List;

public class TermAverage {
	private String termName;
	private Bulletin  bulletin;
	private String formattedMark;
	private List<Averages> averages;
	
	
	public String getTermName() {
		return termName;
	}
	public void setTermName(String termName) {
		this.termName = termName;
	}
	
	public Bulletin getBulletin() {
		return bulletin;
	}
	public void setBulletin(Bulletin bulletin) {
		this.bulletin = bulletin;
	}
	
	public void setFormattedMark(String formattedMark) {
		this.formattedMark = formattedMark;
	}
	public List<Averages> getAverages() {
		return averages;
	}
	public void setAverages(List<Averages> averages) {
		this.averages = averages;
	}
}
