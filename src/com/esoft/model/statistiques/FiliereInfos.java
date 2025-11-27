package com.esoft.model.statistiques;

public class FiliereInfos {

	private String classe;
    private int totalEtudiants;
    private int nbreFilles;
    private int nbreGarcons;
    private double pourcentageFilles;
    private double pourcentageGarcons;
    private double ratioFillesGarcons;
    
    private CountryStats countryStats;
	
	public FiliereInfos(String classe, int totalEtudiants, int nbreFilles, int nbreGarcons, double pourcentageFilles,
			double pourcentageGarcons, double ratioFillesGarcons, CountryStats countryStats) {
		super();
		this.classe = classe;
		this.totalEtudiants = totalEtudiants;
		this.nbreFilles = nbreFilles;
		this.nbreGarcons = nbreGarcons;
		this.pourcentageFilles = pourcentageFilles;
		this.pourcentageGarcons = pourcentageGarcons;
		this.ratioFillesGarcons = ratioFillesGarcons;
		this.countryStats = countryStats;
	}


	public FiliereInfos() {}


	public String getClasse() {
		return classe;
	}


	public void setClasse(String classe) {
		this.classe = classe;
	}


	public int getTotalEtudiants() {
		return totalEtudiants;
	}


	public void setTotalEtudiants(int totalEtudiants) {
		this.totalEtudiants = totalEtudiants;
	}


	public int getNbreFilles() {
		return nbreFilles;
	}


	public void setNbreFilles(int nbreFilles) {
		this.nbreFilles = nbreFilles;
	}


	public int getNbreGarcons() {
		return nbreGarcons;
	}


	public void setNbreGarcons(int nbreGarcons) {
		this.nbreGarcons = nbreGarcons;
	}


	public double getPourcentageFilles() {
		return pourcentageFilles;
	}


	public void setPourcentageFilles(double pourcentageFilles) {
		this.pourcentageFilles = pourcentageFilles;
	}


	public double getPourcentageGarcons() {
		return pourcentageGarcons;
	}


	public void setPourcentageGarcons(double pourcentageGarcons) {
		this.pourcentageGarcons = pourcentageGarcons;
	}


	public double getRatioFillesGarcons() {
		return ratioFillesGarcons;
	}


	public void setRatioFillesGarcons(double ratioFillesGarcons) {
		this.ratioFillesGarcons = ratioFillesGarcons;
	}


	public CountryStats getCountryStats() {
		return countryStats;
	}


	public void setCountryStats(CountryStats countryStats) {
		this.countryStats = countryStats;
	};
	

}
