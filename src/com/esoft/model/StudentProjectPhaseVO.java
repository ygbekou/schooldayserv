package com.esoft.model;

public class StudentProjectPhaseVO extends BaseEntity {

	private Long id;

	private Long studentProjectPhaseId;
	
	private String name; 
	
	private String description;
	
	private int percentage;
	
	private int ordreExecution;

	private Long studentProjectId;

	private Long studentProjectTopicPhaseId;

	private Long studentProjectCollegeId;

	private Long studentProjectCollegePhaseId;

	private boolean studentProjectCollegePhaseStatus;
	
	public StudentProjectPhaseVO(){}
	public StudentProjectPhaseVO(StudentProjectPhaseVO sl) {
		// TODO Auto-generated constructor stub
		this.name=sl.getName();
	}
 
	@Override
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getPercentage() {
		return percentage;
	}
	public void setPercentage(int percentage) {
		this.percentage = percentage;
	}
	public int getOrdreExecution() {
		return ordreExecution;
	}
	public void setOrdreExecution(int ordreExecution) {
		this.ordreExecution = ordreExecution;
	}
	public Long getStudentProjectPhaseId() {
		return studentProjectPhaseId;
	}
	public void setStudentProjectPhaseId(Long studentProjectPhaseId) {
		this.studentProjectPhaseId = studentProjectPhaseId;
	}
	public Long getStudentProjectTopicPhaseId() {
		return studentProjectTopicPhaseId;
	}
	public void setStudentProjectTopicPhaseId(Long studentProjectTopicPhaseId) {
		this.studentProjectTopicPhaseId = studentProjectTopicPhaseId;
	}
	public Long getStudentProjectId() {
		return studentProjectId;
	}
	public void setStudentProjectId(Long studentProjectId) {
		this.studentProjectId = studentProjectId;
	}
	public Long getStudentProjectCollegePhaseId() {
		return studentProjectCollegePhaseId;
	}
	public void setStudentProjectCollegePhaseId(Long studentProjectCollegePhaseId) {
		this.studentProjectCollegePhaseId = studentProjectCollegePhaseId;
	}
	public boolean isStudentProjectCollegePhaseStatus() {
		return studentProjectCollegePhaseStatus;
	}
	public void setStudentProjectCollegePhaseStatus(boolean studentProjectCollegePhaseStatus) {
		this.studentProjectCollegePhaseStatus = studentProjectCollegePhaseStatus;
	}
	public Long getStudentProjectCollegeId() {
		return studentProjectCollegeId;
	}
	public void setStudentProjectCollegeId(Long studentProjectCollegeId) {
		this.studentProjectCollegeId = studentProjectCollegeId;
	}
	
}
