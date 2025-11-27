package com.esoft.model;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="COLLEGE")
public class College extends BaseEntity {
	
	@Id
	@Column(name="COLLEGE_ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name="NAME")
	private String name;

	@Column(name="NAME_SHORT")
	private String nameShort;

	@Column(name="DESCRIPTION")
	private String description;

	@Column(name="OPEN_DATE")
	private Date openDate = new Date();
	
	@Column(name="FEES")
	private String fees;
	
	@Column(name="ADMISSION")
	private String admission;
	
	@Column(name="DURATION")
	private Short duration;

	@Column(name="CREDIT")
	private Short credit;

	@Column(name="PIC")
	private String pic= "college.jpg";
	
	@ManyToOne
	@JoinColumn(name = "CYCLE_ID", nullable = true)
	private Cycle cycle;
	
	/**
	 * 0 - Ecole
	 * 1 - Formation professionelle
	 * 2 - LMD
	 */
	@Column(name="COLLEGE_TYPE")
	private Short collegeType=0;
	
	@Column(name = "STATUS")
	private Boolean status;
	
	@Column(name="DUREE")
	private String duree;
	
	@Column(name="NEXT_SCHOOLYEAR")
	private String nextSchoolyear;
	
	@Column(name="SESSION")
	private String session;
	
	@Column(name="OFFICIAL_NAME")
	private String officialName;
	
	@Column(name="CIBLE_PUBLIC")
	private String ciblePublic;
	
	@Column(name="PRIX")
	private String prix;
	
	@Column(name="TARIF_META", nullable = true)
	private String tarifMeta;
	
	@Column(name="TARIF_ELEARNING", nullable = true)
	private String tarifElearning;
	
	@Column(name = "IS_META", columnDefinition = "tinyint default 0")
	private boolean isMet;
	
	@Column(name = "ORDREMENUSITEWEB")
	private Integer ordreAffichageMenuSiteWeb; 
	
	@Column(name = "ORDREPROJETSETUDIANT")
	private Integer ordreAffichageProjetsEtudiant; 
	
	@Transient
	private List<Level> levels;
	
	@Transient
	private List<StudentProjectCategory> themes;
	
	@Transient
	private List<StudentProjectCategoryVO> projets;


	public Short getCollegeType() {
		return collegeType;
	}

	public void setCollegeType(Short collegeType) {
		this.collegeType = collegeType;
	}

	public College() {}
	
	public College(Long id) {
		this.id = id;
	}
	
	public List<Level> getLevels() {
		return levels;
	}


	public void setLevels(List<Level> levels) {
		this.levels = levels;
	}


	public Date getOpenDate() {
		return openDate;
	}
	

	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	public String getFees() {
		return fees;
	}

	public void setFees(String fees) {
		this.fees = fees;
	}

	public String getAdmission() {
		return admission;
	}

	public void setAdmission(String admission) {
		this.admission = admission;
	}

	public Short getDuration() {
		return duration;
	}

	public void setDuration(Short duration) {
		this.duration = duration;
	}

	public Short getCredit() {
		return credit;
	}

	public void setCredit(Short credit) {
		this.credit = credit;
	}

 
	public String getPic() {
		return pic;
	}

	public void setPic(String pic) {
		this.pic = pic;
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

	public Cycle getCycle() {
		return cycle;
	}

	public void setCycle(Cycle cycle) {
		this.cycle = cycle;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getDuree() {
		return duree;
	}

	public void setDuree(String duree) {
		this.duree = duree;
	}

	public String getNextSchoolyear() {
		return nextSchoolyear;
	}

	public void setNextSchoolyear(String nextSchoolyear) {
		this.nextSchoolyear = nextSchoolyear;
	}

	public String getSession() {
		return session;
	}

	public void setSession(String session) {
		this.session = session;
	}

	public String getOfficialName() {
		return officialName;
	}

	public void setOfficialName(String officialName) {
		this.officialName = officialName;
	}

	public String getCiblePublic() {
		return ciblePublic;
	}

	public void setCiblePublic(String ciblePublic) {
		this.ciblePublic = ciblePublic;
	}

	public String getPrix() {
		return prix;
	}

	public void setPrix(String prix) {
		this.prix = prix;
	}

	public String getNameShort() {
		return nameShort;
	}

	public void setNameShort(String nameShort) {
		this.nameShort = nameShort;
	}
	
	
	public String getTarifmeta(){
		return this.tarifMeta;
	}
	
	public String getTarifElearning(){
		return this.tarifElearning;
	}
	
	public boolean getIsMeta(){
		return this.isMet;
	}
	
	public void setIsMeta(boolean t){
		this.isMet=t;
	}
	
	public void setTarifMeta(String t){
		this.tarifMeta=t;
	}
	
	public void setTarifElearning(String t){
		this.tarifElearning=t;
	}

	public Integer getOrdreAffichageMenuSiteWeb() {
		return ordreAffichageMenuSiteWeb;
	}

	public void setOrdreAffichageMenuSiteWeb(Integer ordreAffichageMenuSiteWeb) {
		this.ordreAffichageMenuSiteWeb = ordreAffichageMenuSiteWeb;
	}

	public Integer getOrdreAffichageProjetsEtudiant() {
		return ordreAffichageProjetsEtudiant;
	}

	public void setOrdreAffichageProjetsEtudiant(Integer ordreAffichageProjetsEtudiant) {
		this.ordreAffichageProjetsEtudiant = ordreAffichageProjetsEtudiant;
	}

	public List<StudentProjectCategoryVO> getProjets() {
		return projets;
	}

	public void setProjets(List<StudentProjectCategoryVO> projets) {
		this.projets = projets;
	}

	public List<StudentProjectCategory> getThemes() {
		return themes;
	}

	public void setThemes(List<StudentProjectCategory> themes) {
		this.themes = themes;
	}

}
