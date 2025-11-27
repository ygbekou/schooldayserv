package com.esoft.model.statistiques;

import java.util.ArrayList;
import java.util.List;

public class CountryStats {
	
	private List<CountryInfos> listCountryInfos = new ArrayList<CountryInfos>();
	private TotauxInfos totauxInfos;
	
	public CountryStats(List<CountryInfos> listCountryInfos, TotauxInfos totauxInfos) {
		super();
		this.listCountryInfos = listCountryInfos;
		this.totauxInfos = totauxInfos;
	}
	
	public CountryStats() {}

	public List<CountryInfos> getListCountryInfos() {
		return listCountryInfos;
	}

	public void setListCountryInfos(List<CountryInfos> listCountryInfos) {
		this.listCountryInfos = listCountryInfos;
	}

	public TotauxInfos getTotauxInfos() {
		return totauxInfos;
	}

	public void setTotauxInfos(TotauxInfos totauxInfos) {
		this.totauxInfos = totauxInfos;
	}
	
	
	
	

}
