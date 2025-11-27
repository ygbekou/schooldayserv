package com.esoft.vo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.esoft.model.Parameter;
import com.esoft.model.Report;
import com.esoft.model.TermResultSummary;

public class TermResultVO  {
	
	private String termName;
	private String yearName;
	private String className;
	private Integer termId;
	private Integer nbrOfStudent;
	private Double moyenne = 0.0;
	private Double minMoyenne = 0.0;
	private Double maxMoyenne = 0.0;
	
	private List<ResultSummaryVO> resultSummaries = new ArrayList<ResultSummaryVO>();
	
	public String getTermName() {
		return termName;
	}
	public void setTermName(String termName) {
		this.termName = termName;
	}
	public String getYearName() {
		return yearName;
	}
	public void setYearName(String yearName) {
		this.yearName = yearName;
	}
	public String getClassName() {
		return className;
	}
	public void setClassName(String className) {
		this.className = className;
	}
	public Integer getTermId() {
		return termId;
	}
	public void setTermId(Integer termId) {
		this.termId = termId;
	}
	public Integer getNbrOfStudent() {
		return nbrOfStudent;
	}
	public void setNbrOfStudent(Integer nbrOfStudent) {
		this.nbrOfStudent = nbrOfStudent;
	}
	public Double getMoyenne() {
		return moyenne;
	}
	public void setMoyenne(Double moyenne) {
		this.moyenne = moyenne;
	}
	public Double getMinMoyenne() {
		return minMoyenne;
	}
	public void setMinMoyenne(Double minMoyenne) {
		this.minMoyenne = minMoyenne;
	}
	public Double getMaxMoyenne() {
		return maxMoyenne;
	}
	public void setMaxMoyenne(Double maxMoyenne) {
		this.maxMoyenne = maxMoyenne;
	}
	public List<ResultSummaryVO> getResultSummaries() {
		return resultSummaries;
	}
	public void setResultSummaries(List<ResultSummaryVO> resultSummaries) {
		this.resultSummaries = resultSummaries;
	}
}
