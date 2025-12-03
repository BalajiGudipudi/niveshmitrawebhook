package com.niveshmitra.niveshmitrawebhook.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Resp_TokenModel {
    @JsonProperty("access_token")
    private String accessToken;

    private List<ClaimModel> claims;

    // getters / setters
    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

    public List<ClaimModel> getClaims() { return claims; }
    public void setClaims(List<ClaimModel> claims) { this.claims = claims; }
}

