package com.niveshmitra.niveshmitrawebhook.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PingModel {

    @JsonProperty("PingFor")
    private String pingFor;

    @JsonProperty("encDT")
    private String encDT;

    @JsonProperty("serviceType")
    private String serviceType;

    // Getters and Setters
    public String getPingFor() { return pingFor; }
    public void setPingFor(String pingFor) { this.pingFor = pingFor; }

    public String getEncDT() { return encDT; }
    public void setEncDT(String encDT) { this.encDT = encDT; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
}
