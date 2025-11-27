package com.esoft.model.statistiques;

import java.util.ArrayList;
import java.util.List;

public class FiliereStats {
	
	private List<FiliereInfos> listFiliereInfos = new ArrayList<FiliereInfos>();
	private TotauxInfos totauxInfos;
	
	public FiliereStats(List<FiliereInfos> listFiliereInfos, TotauxInfos totauxInfos) {
		super();
		this.listFiliereInfos = listFiliereInfos;
		this.totauxInfos = totauxInfos;
	}
	
	public FiliereStats() {}

	public List<FiliereInfos> getListFiliereInfos() {
		return listFiliereInfos;
	}

	public void setListFiliereInfos(List<FiliereInfos> listFiliereInfos) {
		this.listFiliereInfos = listFiliereInfos;
	}

	public TotauxInfos getTotauxInfos() {
		return totauxInfos;
	}

	public void setTotauxInfos(TotauxInfos totauxInfos) {
		this.totauxInfos = totauxInfos;
	}
	
	
	
	
	

}
