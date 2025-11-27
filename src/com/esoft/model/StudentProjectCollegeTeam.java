package com.esoft.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENTS_PROJECTS_COLLEGE_TEAM")
public class StudentProjectCollegeTeam extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STUDENTS_PROJECTS_COLLEGE_TEAM_ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "STUDENTS_PROJECTS_COLLEGE_ID", nullable = false)
	private StudentProjectCollege studentProjectCollege;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_ID", nullable = false)
	private Student student;
	
	@Column(name = "STATUS", nullable = false)
	private Short status;

	public StudentProjectCollegeTeam() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public StudentProjectCollege getStudentProjectCollege() {
		return studentProjectCollege;
	}

	public void setStudentProjectCollege(StudentProjectCollege studentProjectCollege) {
		this.studentProjectCollege = studentProjectCollege;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "StudentProjectCollegeTeam [id=" + id + ", studentProjectCollege=" + studentProjectCollege + ", student="
				+ student + ", status=" + status + "]";
	}
}
