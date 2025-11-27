package com.esoft.model;

public class StudentGlobalResultRequest {
	
	
	private SchoolYear schoolYear;

    private Classe classe;
    
    public StudentGlobalResultRequest() {}

	public StudentGlobalResultRequest(SchoolYear schoolYear, Classe classe) {
		super();
		this.schoolYear = schoolYear;
		this.classe = classe;
	}

	public SchoolYear getSchoolYear() {
		return schoolYear;
	}

	public void setSchoolYear(SchoolYear schoolYear) {
		this.schoolYear = schoolYear;
	}

	public Classe getClasse() {
		return classe;
	}

	public void setClasse(Classe classe) {
		this.classe = classe;
	}

	
	
    

}
