package com.esoft.model.statistiques;

public class TotauxInfos {

    private int totalEtudiants;     
    private int totalFilles;         
    private int totalGarcons;      

    private double totalPourcentageFilles;     
    private double totalPourcentageGarcons;    
    private double totalRatioFillesGarcons;
    
    private double TotalPourcentageEtudiants;

	public TotauxInfos(int totalEtudiants, int totalFilles, int totalGarcons, double totalPourcentageFilles,
			double totalPourcentageGarcons, double totalRatioFillesGarcons, double totalPourcentageEtudiants) {
		super();
		this.totalEtudiants = totalEtudiants;
		this.totalFilles = totalFilles;
		this.totalGarcons = totalGarcons;
		this.totalPourcentageFilles = totalPourcentageFilles;
		this.totalPourcentageGarcons = totalPourcentageGarcons;
		this.totalRatioFillesGarcons = totalRatioFillesGarcons;
		TotalPourcentageEtudiants = totalPourcentageEtudiants;
	}

	public TotauxInfos () {}
	public int getTotalEtudiants() {
		return totalEtudiants;
	}

	public void setTotalEtudiants(int totalEtudiants) {
		this.totalEtudiants = totalEtudiants;
	}

	public int getTotalFilles() {
		return totalFilles;
	}

	public void setTotalFilles(int totalFilles) {
		this.totalFilles = totalFilles;
	}

	public int getTotalGarcons() {
		return totalGarcons;
	}

	public void setTotalGarcons(int totalGarcons) {
		this.totalGarcons = totalGarcons;
	}

	public double getTotalPourcentageFilles() {
		return totalPourcentageFilles;
	}

	public void setTotalPourcentageFilles(double totalPourcentageFilles) {
		this.totalPourcentageFilles = totalPourcentageFilles;
	}

	public double getTotalPourcentageGarcons() {
		return totalPourcentageGarcons;
	}

	public void setTotalPourcentageGarcons(double totalPourcentageGarcons) {
		this.totalPourcentageGarcons = totalPourcentageGarcons;
	}

	public double getTotalRatioFillesGarcons() {
		return totalRatioFillesGarcons;
	}

	public void setTotalRatioFillesGarcons(double totalRatioFillesGarcons) {
		this.totalRatioFillesGarcons = totalRatioFillesGarcons;
	}

	public double getTotalPourcentageEtudiants() {
		return TotalPourcentageEtudiants;
	}

	public void setTotalPourcentageEtudiants(double totalPourcentageEtudiants) {
		TotalPourcentageEtudiants = totalPourcentageEtudiants;
	}
    
	
	
	
    
}
