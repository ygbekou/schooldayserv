package com.esoft.model;
import java.util.List;
import java.util.Set;

public class ChartData {

	Set<String> labels;
	List<Dataset> datasets; 
	
	public Set<String> getLabels() {
		return labels;
	}

	public void setLabels(Set<String> labels) {
		this.labels = labels;
	}

	public List<Dataset> getDatasets() {
		return datasets;
	}

	public void setDatasets(List<Dataset> datasets) {
		this.datasets = datasets;
	}


}
