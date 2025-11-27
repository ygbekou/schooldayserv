package com.esoft.vo;

import java.util.ArrayList;
import java.util.List;

public class ResultSummaryVO {

	protected Long id;
	protected String schoolYear;
	protected String className;
	protected String studentFirstName;
	protected String studentLastName;
	protected String studentMiddleName;
	protected Double mark;
	protected Integer rankNbr;
	protected String gradeName;
	protected String decision;
	protected Long schoolYearId;
	protected Long classId;
	protected Long studentId;
	protected String term; 
	
	List<AverageVO> averages;
	List<ResultSummaryVO> childSummaries;
	
	private Long summaryId;
 
	public String getTerm() {
		return term;
	}
	public void setTerm(String term) {
		this.term = term;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSchoolYear() {
		return schoolYear;
	}
	public void setSchoolYear(String schoolYear) {
		this.schoolYear = schoolYear;
	}
	public String getClassName() {
		return className;
	}
	public void setClassName(String className) {
		this.className = className;
	}
	public String getStudentFirstName() {
		return studentFirstName;
	}
	public void setStudentFirstName(String studentFirstName) {
		this.studentFirstName = studentFirstName;
	}
	public String getStudentLastName() {
		return studentLastName;
	}
	public void setStudentLastName(String studentLastName) {
		this.studentLastName = studentLastName;
	}
	public String getStudentMiddleName() {
		return studentMiddleName;
	}
	public void setStudentMiddleName(String studentMiddleName) {
		this.studentMiddleName = studentMiddleName;
	}
	public Double getMark() {
		return mark;
	}
	public void setMark(Double mark) {
		this.mark = mark;
	}
	public Integer getRankNbr() {
		return rankNbr;
	}
	public void setRankNbr(Integer rankNbr) {
		this.rankNbr = rankNbr;
	}
	public String getGradeName() {
		return gradeName;
	}
	public void setGradeName(String gradeName) {
		this.gradeName = gradeName;
	}
	public String getDecision() {
		return decision;
	}
	public void setDecision(String decision) {
		this.decision = decision;
	}
	public Long getSchoolYearId() {
		return schoolYearId;
	}
	public void setSchoolYearId(Long schoolYearId) {
		this.schoolYearId = schoolYearId;
	}
	public Long getClassId() {
		return classId;
	}
	public void setClassId(Long classId) {
		this.classId = classId;
	}
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public Long getSummaryId() {
		return summaryId;
	}
	public void setSummaryId(Long summaryId) {
		this.summaryId = summaryId;
	}
	public List<AverageVO> getAverages() {
		return averages;
	}
	public void setAverages(List<AverageVO> averages) {
		this.averages = averages;
	}
	public List<ResultSummaryVO> getChildSummaries() {
		return childSummaries;
	}
	public void setChildSummaries(List<ResultSummaryVO> childSummaries) {
		this.childSummaries = childSummaries;
	}
}
