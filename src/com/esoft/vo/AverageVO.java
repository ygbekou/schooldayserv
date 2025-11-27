package com.esoft.vo;

public class AverageVO{

	private Long id;
	private String subjectName;
	private Double maxMark;
	private Double classMark;
	private Double classRatio;
	private Double examMark;
	private Double examRatio;
	private Double averageMark;
	private String teacherFirstName;
	private String teacherMiddleName;
	private String teacherLastName;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	public Double getMaxMark() {
		return maxMark;
	}
	public void setMaxMark(Double maxMark) {
		this.maxMark = maxMark;
	}
	public Double getClassMark() {
		return classMark;
	}
	public void setClassMark(Double classMark) {
		this.classMark = classMark;
	}
	public Double getClassRatio() {
		return classRatio;
	}
	public void setClassRatio(Double classRatio) {
		this.classRatio = classRatio;
	}
	public Double getExamMark() {
		return examMark;
	}
	public void setExamMark(Double examMark) {
		this.examMark = examMark;
	}
	public Double getExamRatio() {
		return examRatio;
	}
	public void setExamRatio(Double examRatio) {
		this.examRatio = examRatio;
	}
	public Double getAverageMark() {
		return averageMark;
	}
	public void setAverageMark(Double averageMark) {
		this.averageMark = averageMark;
	}
	public String getTeacherFirstName() {
		return teacherFirstName;
	}
	public void setTeacherFirstName(String teacherFirstName) {
		this.teacherFirstName = teacherFirstName;
	}
	public String getTeacherMiddleName() {
		return teacherMiddleName;
	}
	public void setTeacherMiddleName(String teacherMiddleName) {
		this.teacherMiddleName = teacherMiddleName;
	}
	public String getTeacherLastName() {
		return teacherLastName;
	}
	public void setTeacherLastName(String teacherLastName) {
		this.teacherLastName = teacherLastName;
	}
}
