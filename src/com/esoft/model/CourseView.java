package com.esoft.model;
import java.util.Date;

public class CourseView {
	private Long id;
	private Long courseId;
	private String name;
	private String description;
	private String code;
	private String exam;
	private Double duration;
	private Long durationPro;
	private Date beginDate;
	private Date endDate;
	private Double cost;
	private Double paid;
	private Long studentCourseId;
	private Double pay;
	private Double toPay;
	private Long courseRegistrationId;
	private String studentName;
	private String studentMail;
	private String studentPhone;
	private String prereq;
	private String level;
	private Double maxMark;
	private Integer credit;
	private Double mark;
	private Short status;
	private String statusDesc;
	private String teacherFirstName;
	private String teacherLastName;
	private String teacherName;
	private String termName;
	private String year;
	private String courseStatus;	
	private String error; 
	private String classe;
	private Short sessionType=0; 
	private String syllabusName;
	private String groupeCode;
	
	private Integer courseNumberHours;
	private Integer tpNumberHours;
	private Integer personnalNumberHours;
	
	private Double averageMark;
	private Integer rankNbr;
	
	public Short getSessionType() {
		return sessionType;
	}

	public void setSessionType(Short sessionType) {
		this.sessionType = sessionType;
	}

	public String getSessionTypeDesc() {
		
		if(this.sessionType==null||this.sessionType == (short)0) {
			return "Normale";
		}else if (this.sessionType == (short)1) {
			return "Rattrapage";
		}else if(this.sessionType == (short)2) {
			return "Rattrapage spécial";
		}else {
			return "";
		}
		//return (this.sessionType==null||this.sessionType == (short)0 ? "Normale" : "Rattrapage");
	} 

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getCourseStatus() {
		return courseStatus;
	}

	public void setCourseStatus(String courseStatus) {
		this.courseStatus = courseStatus;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

 
	public String getClasse() {
		return classe;
	}

	public void setClasse(String classe) {
		this.classe = classe;
	}

	public String getTermName() {
		return termName;
	}

	public void setTermName(String termName) {
		this.termName = termName;
	}

	public Double getMark() {
		return mark;
	}

	public Integer getCredit() {
		return credit;
	}

	public void setCredit(Integer credit) {
		this.credit = credit;
	}

	public void setMark(Double mark) {
		this.mark = mark;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
		if(status!=null)
		if(status==0){
			statusDesc="Nouveau";
		}else if(status ==1){
			statusDesc="Approve";
		}else if(status ==2){
			statusDesc="Rejete";
		}
	}

	public Double getMaxMark() {
		return maxMark;
	}

	public void setMaxMark(Double maxMark) {
		this.maxMark = maxMark;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getPrereq() {
		return prereq;
	}

	public void setPrereq(String prereq) {
		this.prereq = prereq;
	}

	
	public Long getCourseRegistrationId() {
		return courseRegistrationId;
	}

	public void setCourseRegistrationId(Long courseRegistrationId) {
		this.courseRegistrationId = courseRegistrationId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStudentMail() {
		return studentMail;
	}

	public void setStudentMail(String studentMail) {
		this.studentMail = studentMail;
	}

	public String getStudentPhone() {
		return studentPhone;
	}

	public void setStudentPhone(String studentPhone) {
		this.studentPhone = studentPhone;
	}

	public Double getToPay() {
		return toPay;
	}

	public void setToPay(Double toPay) {
		this.toPay = toPay;
	}

	public Double getPay() {
		return pay;
	}

	public void setPay(Double pay) {
		this.pay = pay;
	}

	public Double getPaid() {
		return paid;
	}

	public void setPaid(Double paid) {
		this.paid = paid;
	}

	public Date getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(Date beginDate) {
		this.beginDate = beginDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Double getCost() {
		return cost;
	}

	public void setCost(Double cost) {
		this.cost = cost;
	}

	public Long getStudentCourseId() {
		return studentCourseId;
	}

	public void setStudentCourseId(Long studentCourseId) {
		this.studentCourseId = studentCourseId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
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

	public String getExam() {
		return exam;
	}

	public void setExam(String exam) {
		this.exam = exam;
	}

	public Double getDuration() {
		return duration;
	}

	public void setDuration(Double duration) {
		this.duration = duration;
	}

	public String getTeacherFirstName() {
		return teacherFirstName;
	}

	public void setTeacherFirstName(String teacherFirstName) {
		this.teacherFirstName = teacherFirstName;
	}

	public String getTeacherLastName() {
		return teacherLastName;
	}

	public void setTeacherLastName(String teacherLastName) {
		this.teacherLastName = teacherLastName;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getSyllabusName() {
		return syllabusName;
	}

	public void setSyllabusName(String syllabusName) {
		this.syllabusName = syllabusName;
	}

	public String getGroupeCode() {
		return groupeCode;
	}

	public void setGroupeCode(String groupeCode) {
		this.groupeCode = groupeCode;
	}

	public Integer getCourseNumberHours() {
		return courseNumberHours;
	}

	public void setCourseNumberHours(Integer courseNumberHours) {
		this.courseNumberHours = courseNumberHours;
	}

	public Integer getTpNumberHours() {
		return tpNumberHours;
	}

	public void setTpNumberHours(Integer tpNumberHours) {
		this.tpNumberHours = tpNumberHours;
	}

	public Integer getPersonnalNumberHours() {
		return personnalNumberHours;
	}

	public void setPersonnalNumberHours(Integer personnalNumberHours) {
		this.personnalNumberHours = personnalNumberHours;
	}

	public Long getDurationPro() {
		return durationPro;
	}

	public void setDurationPro(Long durationPro) {
		this.durationPro = durationPro;
	}

	public Double getAverageMark() {
		return averageMark;
	}

	public void setAverageMark(Double averageMark) {
		this.averageMark = averageMark;
	}

	public Integer getRankNbr() {
		return rankNbr;
	}

	public void setRankNbr(Integer rankNbr) {
		this.rankNbr = rankNbr;
	}

	public String getRankAsString() {
	    if (rankNbr == null) return "-";
	    if (rankNbr == 1) return "1er";
	    return rankNbr + "e";
	}
	
	
	
	
}
