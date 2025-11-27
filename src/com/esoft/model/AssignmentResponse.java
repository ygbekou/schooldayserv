package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.vo.AssignmentResponseVO;

@Entity
@Table(name="ASSIGNMENT_RESPONSE")
public class AssignmentResponse extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ASSIGNMENT_RESPONSE_ID")
	private Long id;

	@Column(name="DESCRIPTION")
	private String description;
 
	@ManyToOne
	@JoinColumn(name = "ASSIGNMENT_ID", nullable = true)
	private Assignment assignment;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = true)
	private Student student;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Assignment getAssignment() {
		return assignment;
	}

	public void setAssignment(Assignment assignment) {
		this.assignment = assignment;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public static AssignmentResponse fromVoToEntity(AssignmentResponseVO vo) {
		AssignmentResponse assignmentResponse = new AssignmentResponse();
		assignmentResponse.setId(vo.getId());
		assignmentResponse.setDescription(vo.getDescription());
		Assignment assignment = new Assignment();
		assignment.setId(vo.getAssignmentId());
		Student student = new Student(vo.getStudentId());
		assignmentResponse.setAssignment(assignment);
		assignmentResponse.setStudent(student);
		
		return assignmentResponse;
	}
	
	public static AssignmentResponseVO fromEntityToVo(AssignmentResponse entity) {
		AssignmentResponseVO assignmentResponseVO = new AssignmentResponseVO();
		assignmentResponseVO.setId(entity.getId());
		assignmentResponseVO.setDescription(entity.getDescription());
		assignmentResponseVO.setAssignmentId(entity.getAssignment().getId());
		assignmentResponseVO.setStudentId(entity.getStudent().getId());
		
		return assignmentResponseVO;
	}

}
