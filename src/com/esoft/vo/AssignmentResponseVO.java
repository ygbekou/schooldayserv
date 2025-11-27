package com.esoft.vo;

public class AssignmentResponseVO {
	
	private Long id;
	private Long assignmentId;
	private Long courseId;
	private Long studentId;
	private String assignmentName;
	private String description;
	private String matricule;
	private String firstName;
	private String lastName;
	private String middleName;	
	
	public AssignmentResponseVO() {}

	public AssignmentResponseVO(Long id, Long assignmentId, Long courseId, Long studentId, String assignmentName, String description,
			String matricule, String firstName, String lastName, String middleName) {
		super();
		this.id = id;
		this.assignmentId = assignmentId;
		this.courseId = courseId;
		this.studentId = studentId;
		this.assignmentName = assignmentName;
		this.description = description;
		this.matricule = matricule;
		this.firstName = firstName;
		this.lastName = lastName;
		this.middleName = middleName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(Long assignmentId) {
		this.assignmentId = assignmentId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public String getAssignmentName() {
		return assignmentName;
	}

	public void setAssignmentName(String assignmentName) {
		this.assignmentName = assignmentName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}	
}
