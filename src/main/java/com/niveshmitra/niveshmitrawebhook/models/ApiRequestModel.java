package com.niveshmitra.niveshmitrawebhook.models;


public class ApiRequestModel {

   
    private String apiUserId;
    
    private String e_data;

    // Constructors
    public ApiRequestModel() {
    }

    // Getters and Setters
    public String getApiUserId() {
        return apiUserId;
    }

    public void setApiUserId(String apiUserId) {
        this.apiUserId = apiUserId;
    }

    public String getE_data() {
        return e_data;
    }

    public void setE_data(String e_data) {
        this.e_data = e_data;
    }
}