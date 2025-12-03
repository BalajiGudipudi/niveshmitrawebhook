package com.niveshmitra.niveshmitrawebhook.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiSettings {

    @Value("${api.userId}")
    private String apiUserId;

    @Value("${api.secretKey}")
    private String secretKey;

    @Value("${api.password}")
    private String password;

    @Value("${api.tokenApi}")
    private String tokenApi;

    @Value("${api.getApplicantDetailApi}")
    private String getApplicantDetailApi;

    @Value("${api.getAcknowledgementDetailApi}")
    private String getAcknowledgementDetailApi;

    @Value("${api.getpaymentDetailApi}")
    private String getPaymentDetailApi;

    @Value("${api.getcomplianceDetailApi}")
    private String getComplianceDetailApi;

    // Getters
    public String getApiUserId() { return apiUserId; }
    public String getSecretKey() { return secretKey; }
    public String getPassword() { return password; }
    public String getTokenApi() { return tokenApi; }
    public String getGetApplicantDetailApi() { return getApplicantDetailApi; }
    public String getGetAcknowledgementDetailApi() { return getAcknowledgementDetailApi; }
    public String getGetPaymentDetailApi() { return getPaymentDetailApi; }
    public String getGetComplianceDetailApi() { return getComplianceDetailApi; }
}
