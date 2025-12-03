package com.niveshmitra.niveshmitrawebhook.models;

import java.time.LocalDateTime;

public class Resp_QueryComplianceModel {

    private String userId;
    private String unitId;
    private String serviceId;
    private String requestId;
    private String queryId;
    private String queryCode;
    private String queryText;
    private LocalDateTime complianceDate;
    private String complianceText;
    private String complianceFilepath;
    private String applicationId;
    private String processIndustryId;
    private String statusCode;

    // Constructors
    public Resp_QueryComplianceModel() {
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getQueryId() {
        return queryId;
    }

    public void setQueryId(String queryId) {
        this.queryId = queryId;
    }

    public String getQueryCode() {
        return queryCode;
    }

    public void setQueryCode(String queryCode) {
        this.queryCode = queryCode;
    }

    public String getQueryText() {
        return queryText;
    }

    public void setQueryText(String queryText) {
        this.queryText = queryText;
    }

    public LocalDateTime getComplianceDate() {
        return complianceDate;
    }

    public void setComplianceDate(LocalDateTime complianceDate) {
        this.complianceDate = complianceDate;
    }

    public String getComplianceText() {
        return complianceText;
    }

    public void setComplianceText(String complianceText) {
        this.complianceText = complianceText;
    }

    public String getComplianceFilepath() {
        return complianceFilepath;
    }

    public void setComplianceFilepath(String complianceFilepath) {
        this.complianceFilepath = complianceFilepath;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getProcessIndustryId() {
        return processIndustryId;
    }

    public void setProcessIndustryId(String processIndustryId) {
        this.processIndustryId = processIndustryId;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }
}
