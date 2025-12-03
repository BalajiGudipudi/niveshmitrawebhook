package com.niveshmitra.niveshmitrawebhook.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TokenRequestModel {

    @JsonProperty("APIUserId")
    private String apiUserId;

    @JsonProperty("Password")
    private String password;

    // Constructors
    public TokenRequestModel() {
    }

    public TokenRequestModel(String apiUserId, String password) {
        this.apiUserId = apiUserId;
        this.password = password;
    }

    // Getters and Setters
    public String getApiUserId() {
        return apiUserId;
    }

    public void setApiUserId(String apiUserId) {
        this.apiUserId = apiUserId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}