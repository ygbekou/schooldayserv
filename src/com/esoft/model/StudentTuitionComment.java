package com.esoft.model;

import java.util.Date;

import javax.persistence.*;
@Entity
@Table (name="STUDENT_TUITION_COMMENT")
public class StudentTuitionComment extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="STUDENT_TUITION_COMMENT_ID")
	private Long id;
	
	@Column(name="COMMENT", nullable = true)
	private String comment;
	
	@Column(name="RECEIVED_DOCUMENT", nullable = true)
	private String receivedDocument;
	
	@Column(name="STUDENT_TUITION_COMMENT_DATE", nullable = false)
	private Date studentTuitionCommentDate;
	
	@ManyToOne
	@JoinColumn(name = "STUDENT_TUITION_ID", nullable = false)
	private StudentTuition studentTuition;
	
	@Transient
	private long studentTuitionId;

	public StudentTuitionComment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getReceivedDocument() {
		return receivedDocument;
	}

	public void setReceivedDocument(String receivedDocument) {
		this.receivedDocument = receivedDocument;
	}

	public Date getStudentTuitionCommentDate() {
		return studentTuitionCommentDate;
	}

	public void setStudentTuitionCommentDate(Date studentTuitionCommentDate) {
		this.studentTuitionCommentDate = studentTuitionCommentDate;
	}

	public StudentTuition getStudentTuition() {
		return studentTuition;
	}

	public void setStudentTuition(StudentTuition studentTuition) {
		this.studentTuition = studentTuition;
	}

	public long getStudentTuitionId() {
		return this.studentTuitionId;
	}

	public void setStudentTuitionId(long studentTuitionId) {
		this.studentTuitionId = studentTuitionId;
	}	

}
