package com.esoft.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="STUDENT_TRANSCRIPT")
public class StudentTranscript extends BaseEntity {
	
	@Id
	@Column(name="STUDENT_TRANSCRIPT_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="COLLEGE_ID")
	private Long college_id;
	
	@Column(name="SLOGAN")
	private String slogan;
	
	@Column(name="TERM_DESCRIPTION")
	private String termDescription;
	
	@Column(name="TERM_NAME")
	private String termName;
	
	@Column(name="YEARTERM")
	private String yearTerm;
	
	@Column(name="INSPECTOR")
	private String inspector;
	
	@Column(name="FILIERE")
	private String filiere;
	
	@Column(name="CODE")
	private String code;
	
	@Column(name="SUBJECTNAME")
	private String subjectName;
	
	@Column(name="SUBJECT_GROUP")
	private String subjectGroup;
	
	@Column(name="CREDIT")
	private Integer credit;
	
	@Column(name="MATRICULE")
	private String matricule;
	
	@Column(name="BIRTH_DATE")
	private Date birthDate;
	
	@Column(name="CITY_OF_BIRTH")
	private String cityOfBirth;
	
	@Column(name="TEACHERNAME")
	private String teacherName;
	
	@Column(name="STUDENTNAME")
	private String studentName;
	
	@Column(name="GRADE_NAME")
	private String gradeName;
	
	@Column(name="MOYENNE")
	private Double moyenne;
	
	@Column(name="AVERAGE_ID")
	private Long average_id;
	
	@Column(name="REUSSI")
	private String reussi;
	
	@Column(name="PIC")
	private String pic;
	
	@Column(name="CREDIT_VALIDE")
	private Integer creditValide;
	
	@Column(name="COMPTEUR")
	private Integer compteur;
	
	@Column(name="MOYENNE_VALIDE")
	private Double moyenneValide;
	
	@Column(name="SESSION_TYPE")
	private String sessionType;
	
	@Column(name="SYNAME")
	private String syName;
	
	@Column(name="TCODE")
	private String tCode;
	
	@Column(name="SCHOOLYEAR")
	private String schoolYear;
	
	@Column(name="COURSE_ID") 
	private Long coursId;
	
	@Column(name="DEP_GRADE")
	private String depGrade;
	
	@Column(name="DIRECTOR")
	private String director;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSlogan() {
		return slogan;
	}

	public void setSlogan(String slogan) {
		this.slogan = slogan;
	}

	public String getTermDescription() {
		return termDescription;
	}

	public void setTermDescription(String termDescription) {
		this.termDescription = termDescription;
	}
	
	

	public String getTermName() {
		return termName;
	}

	public void setTermName(String termName) {
		this.termName = termName;
	}

	public String getYearTerm() {
		return yearTerm;
	}

	public void setYearTerm(String yearTerm) {
		this.yearTerm = yearTerm;
	}

	public String getInspector() {
		return inspector;
	}

	public void setInspector(String inspector) {
		this.inspector = inspector;
	}

	public String getFiliere() {
		return filiere;
	}

	public void setFiliere(String filiere) {
		this.filiere = filiere;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getSubjectGroup() {
		return subjectGroup;
	}

	public void setSubjectGroup(String subjectGroup) {
		this.subjectGroup = subjectGroup;
	}

	public Integer getCredit() {
		return credit;
	}

	public void setCredit(Integer credit) {
		this.credit = credit;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public String getCityOfBirth() {
		return cityOfBirth;
	}

	public void setCityOfBirth(String cityOfBirth) {
		this.cityOfBirth = cityOfBirth;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getGradeName() {
		return gradeName;
	}

	public void setGradeName(String gradeName) {
		this.gradeName = gradeName;
	}

	public Double getMoyenne() {
		return moyenne;
	}

	public void setMoyenne(Double moyenne) {
		this.moyenne = moyenne;
	}

	public Long getAverage_id() {
		return average_id;
	}

	public void setAverage_id(Long average_id) {
		this.average_id = average_id;
	}

	public String getReussi() {
		return reussi;
	}

	public void setReussi(String reussi) {
		this.reussi = reussi;
	}

	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
	}

	public Integer getCreditValide() {
		return creditValide;
	}

	public void setCreditValide(Integer creditValide) {
		this.creditValide = creditValide;
	}

	public Integer getCompteur() {
		return compteur;
	}

	public void setCompteur(Integer compteur) {
		this.compteur = compteur;
	}

	public Double getMoyenneValide() {
		return moyenneValide;
	}

	public void setMoyenneValide(Double moyenneValide) {
		this.moyenneValide = moyenneValide;
	}

	public String getSessionType() {
		return sessionType;
	}

	public void setSessionType(String sessionType) {
		this.sessionType = sessionType;
	}

	public String getSyName() {
		return syName;
	}

	public void setSyName(String syName) {
		this.syName = syName;
	}

	public String gettCode() {
		return tCode;
	}

	public void settCode(String tCode) {
		this.tCode = tCode;
	}

	public String getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(String schoolYear) {
		this.schoolYear = schoolYear;
	}

	public Long getCoursId() {
		return coursId;
	}

	public void setCoursId(Long coursId) {
		this.coursId = coursId;
	}

	public String getDepGrade() {
		return depGrade;
	}

	public void setDepGrade(String depGrade) {
		this.depGrade = depGrade;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public Long getCollege_id() {
		return college_id;
	}

	public void setCollege_id(Long college_id) {
		this.college_id = college_id;
	}

	@Override
	public String toString() {
		return "StudentTranscript [id=" + id + ", college_id=" + college_id + ", slogan=" + slogan
				+ ", termDescription=" + termDescription + ", termName=" + termName + ", yearTerm=" + yearTerm
				+ ", inspector=" + inspector + ", filiere=" + filiere + ", code=" + code + ", subjectName="
				+ subjectName + ", subjectGroup=" + subjectGroup + ", credit=" + credit + ", matricule=" + matricule
				+ ", birthDate=" + birthDate + ", cityOfBirth=" + cityOfBirth + ", teacherName=" + teacherName
				+ ", studentName=" + studentName + ", gradeName=" + gradeName + ", moyenne=" + moyenne + ", average_id="
				+ average_id + ", reussi=" + reussi + ", pic=" + pic + ", creditValide=" + creditValide + ", compteur="
				+ compteur + ", moyenneValide=" + moyenneValide + ", sessionType=" + sessionType + ", syName=" + syName
				+ ", tCode=" + tCode + ", schoolYear=" + schoolYear + ", coursId=" + coursId + ", depGrade=" + depGrade
				+ ", director=" + director + "]";
	}
	
	


	
	

}
