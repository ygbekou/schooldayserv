package com.esoft.vo;

import java.util.List;
import java.util.Map;

import com.esoft.model.Parameter;
import com.esoft.model.Report;

public class RunReportVO  {
	
	private String reportName;
	
	private Long reportId;
	
	private List<Parameter> parameters;
	
	public String getReportName() {
		return reportName;
	}

	public void setReportName(String reportName) {
		this.reportName = reportName;
	}

	public List<Parameter> getParameters() {
		return parameters;
	}

	public void setParameters(List<Parameter> parameters) {
		this.parameters = parameters;
	}

	public Long getReportId() {
		return reportId;
	}

	public void setReportId(Long reportId) {
		this.reportId = reportId;
	}

	@Override
	public String toString() {
		return "RunReportVO [reportName=" + reportName + ", reportId=" + reportId + ", parameters=" + parameters + "]";
	}
	
	

}
