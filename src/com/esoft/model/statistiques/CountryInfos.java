package com.esoft.model.statistiques;

public class CountryInfos {
	
	
	private String pays;
    private int totalEtudiants;
    private int nbreFilles;
    private int nbreGarcons;
    private double pourcentageFilles;
    private double pourcentageGarcons;
    private double pourcentageTotal;
    
    
	public CountryInfos(String pays, int totalEtudiants, int nbreFilles, int nbreGarcons, double pourcentageFilles,
			double pourcentageGarcons, double pourcentageTotal) {
		super();
		this.pays = pays;
		this.totalEtudiants = totalEtudiants;
		this.nbreFilles = nbreFilles;
		this.nbreGarcons = nbreGarcons;
		this.pourcentageFilles = pourcentageFilles;
		this.pourcentageGarcons = pourcentageGarcons;
		this.pourcentageTotal = pourcentageTotal;
	}
	
	public CountryInfos() {
		
	}

	public String getPays() {
		return pays;
	}

	public void setPays(String pays) {
		this.pays = pays;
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

	public double getPourcentageTotal() {
		return pourcentageTotal;
	}

	public void setPourcentageTotal(double pourcentageTotal) {
		this.pourcentageTotal = pourcentageTotal;
	}
	
	
    
    
    

}
