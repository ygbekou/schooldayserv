package com.esoft.model;

public class ReportResponse {
    private boolean success;
    private String message;
    private String reportName;

    
    public ReportResponse() {}

    public ReportResponse(boolean success, String message, String reportName) {
        this.success = success;
        this.message = message;
        this.reportName = reportName;
    }

    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getReportName() {
        return reportName;
    }
    public void setReportName(String reportName) {
        this.reportName = reportName;
    }
}
