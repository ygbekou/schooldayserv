package com.esoft.vo;

import java.util.Date;

public class ContractDetailVO {
	
	private Long idBank;
    private String nameBank;
    private String codeBank;
    private String emailBank;
    private String phoneNumberBank;
    private String addressBank;
    
	private Long idTeacherOrEmploye;
	private String matriculeTeacherOrEmploye;
	private String lastNameTeacherOrEmploye;
	private String firstNameTeacherOrEmploye;
	private String middleNameTeacherOrEmploye;
	private String resumeTeacherOrEmploye;
	private Short statusTeacherOrEmploye;
	private Date hiredDateTeacherOrEmploye;
	private String allergy;

	private String phoneUser;
	private String sexUser;

	private String nameDepartment;
	
    private Long idContract;
    private String numberContract;
    private Date startDateContract;
    private Date endDateContract;
    private String cnssNumerContract;
    
    private String keyContractType;
    private String wordingContractType;

    private Long idContractBank;
    private String employeeAccountNumberContractBank;
    private Short statusContractBank;
    public ContractDetailVO() {
		super();
	}
	public ContractDetailVO(Long idBank, String nameBank, String codeBank, String emailBank, String phoneNumberBank,
			String addressBank, Long idTeacherOrEmploye, String matriculeTeacherOrEmploye,
			String lastNameTeacherOrEmploye, String firstNameTeacherOrEmploye, String middleNameTeacherOrEmploye,
			String resumeTeacherOrEmploye, Short statusTeacherOrEmploye, Date hiredDateTeacherOrEmploye, String allergy,
			String phoneUser, String sexUser, String nameDepartment, Long idContract, String numberContract,
			Date startDateContract, Date endDateContract, String cnssNumerContract, String keyContractType,
			String wordingContractType, Long idContractBank, String employeeAccountNumberContractBank,
			Short statusContractBank) {
		super();
		this.idBank = idBank;
		this.nameBank = nameBank;
		this.codeBank = codeBank;
		this.emailBank = emailBank;
		this.phoneNumberBank = phoneNumberBank;
		this.addressBank = addressBank;
		this.idTeacherOrEmploye = idTeacherOrEmploye;
		this.matriculeTeacherOrEmploye = matriculeTeacherOrEmploye;
		this.lastNameTeacherOrEmploye = lastNameTeacherOrEmploye;
		this.firstNameTeacherOrEmploye = firstNameTeacherOrEmploye;
		this.middleNameTeacherOrEmploye = middleNameTeacherOrEmploye;
		this.resumeTeacherOrEmploye = resumeTeacherOrEmploye;
		this.statusTeacherOrEmploye = statusTeacherOrEmploye;
		this.hiredDateTeacherOrEmploye = hiredDateTeacherOrEmploye;
		this.allergy = allergy;
		this.phoneUser = phoneUser;
		this.sexUser = sexUser;
		this.nameDepartment = nameDepartment;
		this.idContract = idContract;
		this.numberContract = numberContract;
		this.startDateContract = startDateContract;
		this.endDateContract = endDateContract;
		this.cnssNumerContract = cnssNumerContract;
		this.keyContractType = keyContractType;
		this.wordingContractType = wordingContractType;
		this.idContractBank = idContractBank;
		this.employeeAccountNumberContractBank = employeeAccountNumberContractBank;
		this.statusContractBank = statusContractBank;
	}
	public Long getIdBank() {
		return idBank;
	}
	public void setIdBank(Long idBank) {
		this.idBank = idBank;
	}
	public String getNameBank() {
		return nameBank;
	}
	public void setNameBank(String nameBank) {
		this.nameBank = nameBank;
	}
	public String getCodeBank() {
		return codeBank;
	}
	public void setCodeBank(String codeBank) {
		this.codeBank = codeBank;
	}
	public String getEmailBank() {
		return emailBank;
	}
	public void setEmailBank(String emailBank) {
		this.emailBank = emailBank;
	}
	public String getPhoneNumberBank() {
		return phoneNumberBank;
	}
	public void setPhoneNumberBank(String phoneNumberBank) {
		this.phoneNumberBank = phoneNumberBank;
	}
	public String getAddressBank() {
		return addressBank;
	}
	public void setAddressBank(String addressBank) {
		this.addressBank = addressBank;
	}
	public Long getIdTeacherOrEmploye() {
		return idTeacherOrEmploye;
	}
	public void setIdTeacherOrEmploye(Long idTeacherOrEmploye) {
		this.idTeacherOrEmploye = idTeacherOrEmploye;
	}
	public String getMatriculeTeacherOrEmploye() {
		return matriculeTeacherOrEmploye;
	}
	public void setMatriculeTeacherOrEmploye(String matriculeTeacherOrEmploye) {
		this.matriculeTeacherOrEmploye = matriculeTeacherOrEmploye;
	}
	public String getLastNameTeacherOrEmploye() {
		return lastNameTeacherOrEmploye;
	}
	public void setLastNameTeacherOrEmploye(String lastNameTeacherOrEmploye) {
		this.lastNameTeacherOrEmploye = lastNameTeacherOrEmploye;
	}
	public String getFirstNameTeacherOrEmploye() {
		return firstNameTeacherOrEmploye;
	}
	public void setFirstNameTeacherOrEmploye(String firstNameTeacherOrEmploye) {
		this.firstNameTeacherOrEmploye = firstNameTeacherOrEmploye;
	}
	public String getMiddleNameTeacherOrEmploye() {
		return middleNameTeacherOrEmploye;
	}
	public void setMiddleNameTeacherOrEmploye(String middleNameTeacherOrEmploye) {
		this.middleNameTeacherOrEmploye = middleNameTeacherOrEmploye;
	}
	public String getResumeTeacherOrEmploye() {
		return resumeTeacherOrEmploye;
	}
	public void setResumeTeacherOrEmploye(String resumeTeacherOrEmploye) {
		this.resumeTeacherOrEmploye = resumeTeacherOrEmploye;
	}
	public Short getStatusTeacherOrEmploye() {
		return statusTeacherOrEmploye;
	}
	public void setStatusTeacherOrEmploye(Short statusTeacherOrEmploye) {
		this.statusTeacherOrEmploye = statusTeacherOrEmploye;
	}
	public Date getHiredDateTeacherOrEmploye() {
		return hiredDateTeacherOrEmploye;
	}
	public void setHiredDateTeacherOrEmploye(Date hiredDateTeacherOrEmploye) {
		this.hiredDateTeacherOrEmploye = hiredDateTeacherOrEmploye;
	}
	public String getAllergy() {
		return allergy;
	}
	public void setAllergy(String allergy) {
		this.allergy = allergy;
	}
	public String getPhoneUser() {
		return phoneUser;
	}
	public void setPhoneUser(String phoneUser) {
		this.phoneUser = phoneUser;
	}
	public String getSexUser() {
		return sexUser;
	}
	public void setSexUser(String sexUser) {
		this.sexUser = sexUser;
	}
	public String getNameDepartment() {
		return nameDepartment;
	}
	public void setNameDepartment(String nameDepartment) {
		this.nameDepartment = nameDepartment;
	}
	public Long getIdContract() {
		return idContract;
	}
	public void setIdContract(Long idContract) {
		this.idContract = idContract;
	}
	public String getNumberContract() {
		return numberContract;
	}
	public void setNumberContract(String numberContract) {
		this.numberContract = numberContract;
	}
	public Date getStartDateContract() {
		return startDateContract;
	}
	public void setStartDateContract(Date startDateContract) {
		this.startDateContract = startDateContract;
	}
	public Date getEndDateContract() {
		return endDateContract;
	}
	public void setEndDateContract(Date endDateContract) {
		this.endDateContract = endDateContract;
	}
	public String getCnssNumerContract() {
		return cnssNumerContract;
	}
	public void setCnssNumerContract(String cnssNumerContract) {
		this.cnssNumerContract = cnssNumerContract;
	}
	public String getKeyContractType() {
		return keyContractType;
	}
	public void setKeyContractType(String keyContractType) {
		this.keyContractType = keyContractType;
	}
	public String getWordingContractType() {
		return wordingContractType;
	}
	public void setWordingContractType(String wordingContractType) {
		this.wordingContractType = wordingContractType;
	}
	public Long getIdContractBank() {
		return idContractBank;
	}
	public void setIdContractBank(Long idContractBank) {
		this.idContractBank = idContractBank;
	}
	public String getEmployeeAccountNumberContractBank() {
		return employeeAccountNumberContractBank;
	}
	public void setEmployeeAccountNumberContractBank(String employeeAccountNumberContractBank) {
		this.employeeAccountNumberContractBank = employeeAccountNumberContractBank;
	}
	public Short getStatusContractBank() {
		return statusContractBank;
	}
	public void setStatusContractBank(Short statusContractBank) {
		this.statusContractBank = statusContractBank;
	}
    
    
    
    
    
    

}
