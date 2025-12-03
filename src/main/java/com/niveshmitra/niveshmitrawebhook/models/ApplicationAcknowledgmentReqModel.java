package com.niveshmitra.niveshmitrawebhook.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApplicationAcknowledgmentReqModel {

    @JsonProperty("APIUserId")
    private String apiUserId;

    private String controlId;
    private String unitId;

    @JsonProperty("Dept_ID")
    private String deptId;

    private String serviceId;
    private String requestId;
    private String applicationId;
    private String applicationURL;
    private String remarks;
    private String actionTakenTime; // format: dd/MM/yyyy HH:mm:ss
    private String acknowledgementFor;

    // Constructors
    public ApplicationAcknowledgmentReqModel() {
    }

    public ApplicationAcknowledgmentReqModel(String apiUserId, String controlId, String unitId, String deptId,
                                             String serviceId, String requestId, String applicationId,
                                             String applicationURL, String remarks, String actionTakenTime,
                                             String acknowledgementFor) {
        this.apiUserId = apiUserId;
        this.controlId = controlId;
        this.unitId = unitId;
        this.deptId = deptId;
        this.serviceId = serviceId;
        this.requestId = requestId;
        this.applicationId = applicationId;
        this.applicationURL = applicationURL;
        this.remarks = remarks;
        this.actionTakenTime = actionTakenTime;
        this.acknowledgementFor = acknowledgementFor;
    }

    // Getters and Setters
    public String getApiUserId() {
        return apiUserId;
    }

    public void setApiUserId(String apiUserId) {
        this.apiUserId = apiUserId;
    }

    public String getControlId() {
        return controlId;
    }

    public void setControlId(String controlId) {
        this.controlId = controlId;
    }

    public String getUnitId() {
        return unitId;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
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

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicationURL() {
        return applicationURL;
    }

    public void setApplicationURL(String applicationURL) {
        this.applicationURL = applicationURL;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getActionTakenTime() {
        return actionTakenTime;
    }

    public void setActionTakenTime(String actionTakenTime) {
        this.actionTakenTime = actionTakenTime;
    }

    public String getAcknowledgementFor() {
        return acknowledgementFor;
    }

    public void setAcknowledgementFor(String acknowledgementFor) {
        this.acknowledgementFor = acknowledgementFor;
    }
}
