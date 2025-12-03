package com.niveshmitra.niveshmitrawebhook.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.niveshmitra.niveshmitrawebhook.config.ApiSettings;
import com.niveshmitra.niveshmitrawebhook.config.SSLUtils;
import com.niveshmitra.niveshmitrawebhook.models.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;

import java.util.Map;

import org.springframework.web.util.UriComponentsBuilder;

@Service
public class NiveshAPIService {

	    @Autowired
	    private ApiSettings settings;

	    private final RestTemplate restTemplate;

	    public NiveshAPIService() {
	        this.restTemplate = new RestTemplate();
	    }

	    // -------------------- Get Token --------------------
	    
	    public Resp_TokenModel getToken(TokenRequestModel tokenReqModel) {
	        try {
	            RestTemplate restTemplate = SSLUtils.getUnsafeRestTemplate(); //This line should be removed in production
	            String url = settings.getTokenApi(); // https://49.50.109.86:8088/api/OAuth/gettoken

	            HttpHeaders headers = new HttpHeaders();
	            headers.setContentType(MediaType.APPLICATION_JSON);

	            // The token request body
	            Map<String, String> body = new HashMap<>();
	            body.put("APIUserId", tokenReqModel.getApiUserId());
	            body.put("Password", tokenReqModel.getPassword());	           

	            HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

	            ResponseEntity<ApiResponse> response = restTemplate.postForEntity(url, entity, ApiResponse.class);

	            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
	                Map<String, Object> dataMap = (Map<String, Object>) response.getBody().getData();
	                if (dataMap != null && dataMap.get("access_token") != null) {
	                    Resp_TokenModel tokenModel = new Resp_TokenModel();
	                    tokenModel.setAccessToken(dataMap.get("access_token").toString());
	                    return tokenModel;
	                }
	            }
      
	            System.out.println("Response status: " + response.getStatusCode());
	            System.out.println("Response status: " + response.getStatusCode());
	            System.out.println("Response body: " + response.getBody());
	            return new Resp_TokenModel();

	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
	    
	    // -------------------- Get Application Details --------------------
	    
	    public ApiResponse getApplicationDetails(String apiUserId, String encDT, String token) {
	        try {
	            RestTemplate restTemplate = SSLUtils.getUnsafeRestTemplate(); //This line should be removed in production

	            // Build URL with query parameters safely
	            String url = UriComponentsBuilder
	                    .fromHttpUrl(settings.getGetApplicantDetailApi())
	                    .queryParam("APIUserId", apiUserId)
	                    .queryParam("e_data", encDT)
	                    .toUriString();

	            // Prepare headers
	            HttpHeaders headers = new HttpHeaders();
	            headers.setContentType(MediaType.APPLICATION_JSON);
	            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
	            headers.set("Authorization", "Bearer " + token);

	            HttpEntity<String> entity = new HttpEntity<>(headers);

	            // Make GET request
	            ResponseEntity<ApiResponse> response = restTemplate.exchange(
	                    url,
	                    HttpMethod.GET,
	                    entity,
	                    ApiResponse.class
	            );

	            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
	            	 System.out.println("data get successfully: " + response.getBody());
	                return response.getBody();
	            }

	            return null;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    }


	    // -------------------- Acknowledge Application --------------------
	    
	    public String acknowledgeApplication(ApplicationAcknowledgmentReqModel ackReqModel, String token) {
	        try {
	            RestTemplate restTemplate = SSLUtils.getUnsafeRestTemplate(); //This line should be removed in production
	            String url = settings.getGetAcknowledgementDetailApi();

	            HttpHeaders headers = new HttpHeaders();
	            headers.setContentType(MediaType.APPLICATION_JSON);
	            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
	            headers.set("Authorization", "Bearer " + token);

	            HttpEntity<ApplicationAcknowledgmentReqModel> request = new HttpEntity<>(ackReqModel, headers);

	            ResponseEntity<ApiResponse> response = restTemplate.postForEntity(url, request, ApiResponse.class);

	            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
	                // Convert ApiResponse to JSON string
	                ObjectMapper mapper = new ObjectMapper();
	                return mapper.writeValueAsString(response.getBody());
	            } else {
	                System.err.println("Error: " + response.getStatusCode());
	                return "";
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            return "";
	        }
	    }

	 

	    // -------------------- Get Additional Payment Details --------------------
	    public ApiResponse getAdditionalPaymentDetails(String apiUserId, String encDT, String token) {
	    	
	    	try {
	            RestTemplate restTemplate = SSLUtils.getUnsafeRestTemplate(); //This line should be removed in production

	            // Build URL with query parameters safely
	            String url = UriComponentsBuilder
	                    .fromHttpUrl(settings.getGetPaymentDetailApi())
	                    .queryParam("APIUserId", apiUserId)
	                    .queryParam("e_data", encDT)
	                    .toUriString();

	            // Prepare headers
	            HttpHeaders headers = new HttpHeaders();
	            headers.setContentType(MediaType.APPLICATION_JSON);
	            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
	            headers.set("Authorization", "Bearer " + token);

	            HttpEntity<String> entity = new HttpEntity<>(headers);

	            // Make GET request
	            ResponseEntity<ApiResponse> response = restTemplate.exchange(
	                    url,
	                    HttpMethod.GET,
	                    entity,
	                    ApiResponse.class
	            );

	            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
	            	 System.out.println("data get successfully: " + response.getBody());
	                return response.getBody();
	            }

	            return null;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }	    	
	    }
	   

	    // -------------------- Get Query Compliance Details --------------------
	    
	    public ApiResponse getQueryComplianceDetails(String apiUserId, String encDT, String token) {
	    	
	    	try {
	            RestTemplate restTemplate = SSLUtils.getUnsafeRestTemplate();  //This line should be removed in production

	            // Build URL with query parameters safely
	            String url = UriComponentsBuilder
	                    .fromHttpUrl(settings.getGetComplianceDetailApi())
	                    .queryParam("APIUserId", apiUserId)
	                    .queryParam("e_data", encDT)
	                    .toUriString();

	            // Prepare headers
	            HttpHeaders headers = new HttpHeaders();
	            headers.setContentType(MediaType.APPLICATION_JSON);
	            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
	            headers.set("Authorization", "Bearer " + token);

	            HttpEntity<String> entity = new HttpEntity<>(headers);

	            // Make GET request
	            ResponseEntity<ApiResponse> response = restTemplate.exchange(
	                    url,
	                    HttpMethod.GET,
	                    entity,
	                    ApiResponse.class
	            );

	            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
	            	 System.out.println("data get successfully: " + response.getBody());
	                return response.getBody();
	            }

	            return null;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }	    	
	    }
	    
}
