package com.niveshmitra.niveshmitrawebhook.controllers;

import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.niveshmitra.niveshmitrawebhook.config.ApiSettings;
import com.niveshmitra.niveshmitrawebhook.models.AdditionalApplicationDTO;
import com.niveshmitra.niveshmitrawebhook.models.ApiResponse;
import com.niveshmitra.niveshmitrawebhook.models.ApiResponseModel;
import com.niveshmitra.niveshmitrawebhook.models.ApplicationAcknowledgmentReqModel;
import com.niveshmitra.niveshmitrawebhook.models.PingModel;
import com.niveshmitra.niveshmitrawebhook.models.Resp_ApplicationDetailModel;
import com.niveshmitra.niveshmitrawebhook.models.Resp_PaymentDetailModel;
import com.niveshmitra.niveshmitrawebhook.models.Resp_QueryComplianceModel;
import com.niveshmitra.niveshmitrawebhook.models.Resp_TokenModel;
import com.niveshmitra.niveshmitrawebhook.models.TokenRequestModel;
import com.niveshmitra.niveshmitrawebhook.services.NiveshAPIService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.http.ResponseEntity;

import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/webhook")
public class WebhookController {
	
	@Autowired
    private NiveshAPIService niveshAPIService;

    @Autowired
    private ApiSettings settings;     
	

    @PostMapping("/pingAPI")
    public ResponseEntity<ApiResponseModel> pingAPI(
            @RequestBody PingModel model,
            @RequestHeader(value = "AccessId", required = false) String accessId,
            @RequestHeader(value = "SecretKey", required = false) String secretKey) {

        ApiResponseModel apiResponse = new ApiResponseModel();
        Map<String, String> respList = new LinkedHashMap<>();

        try {
            // Header Validation
            if (accessId == null || secretKey == null
                    || !accessId.equals(settings.getApiUserId())
                    || !secretKey.equals(settings.getSecretKey())) {
                apiResponse.setSuccess(false);
                apiResponse.setMessage("Header is Missing or Invalid Header Passed");
                return ResponseEntity.badRequest().body(apiResponse);
            }

            if (model.getPingFor() == null) {
                apiResponse.setSuccess(false);
                apiResponse.setMessage("Invalid model data");
                return ResponseEntity.badRequest().body(apiResponse);
            }

            switch (model.getPingFor()) {
            
                case "PULL_DATA":
                	TokenRequestModel tokenReq = new TokenRequestModel();
                	tokenReq.setApiUserId(settings.getApiUserId());
                	tokenReq.setPassword(settings.getPassword());
                	                    
                	Resp_TokenModel respToken = niveshAPIService.getToken(tokenReq);                   	
                	 
                	String token=respToken.getAccessToken();                	
                   
                    
                    if (token != null) {
                        respList.put("TokenAPI", "Success");
                        
                        System.out.println("before passing apiuserid : " + settings.getApiUserId());
                        System.out.println("before passing encdt : " + model.getEncDT());
                        System.out.println("before passing token : " + token);
                        ApiResponse appDetail = niveshAPIService.getApplicationDetails(settings.getApiUserId(), model.getEncDT(), token);

                        if (appDetail!=null) {
                        	
                        	String apiUserId=""; String controlId=""; String unitId=""; String deptId="";
                            String serviceId=""; String requestId=""; String applicationId="";
                            String applicationURL=""; String remarks=""; String actionTakenTime="";
                            String acknowledgementFor="";
                            
                            apiUserId=settings.getApiUserId();
                            
                        	ObjectMapper mapper = new ObjectMapper();
                        	
                        	switch (model.getServiceType()) {
                        	
                            case "PreEstablishment":                            	
                            	
                            	 List<Resp_ApplicationDetailModel> applicants = mapper.convertValue(
                            	            appDetail.getData(),
                            	            new TypeReference<List<Resp_ApplicationDetailModel>>() {}
                            	    );

                            	    if (!applicants.isEmpty()) {                            	    	
                            	        System.out.println("Request ID: " + applicants.get(0).getRequestId());
                            	        System.out.println("Company Name: " + applicants.get(0).getCompanyName());
                            	    }                        
                            	
                                break;                               
                            

                            case "Additional":
                            	 List<AdditionalApplicationDTO> additionalList = mapper.convertValue(
                         	            appDetail.getData(),
                         	            new TypeReference<List<AdditionalApplicationDTO>>() {}
                         	    );

                         	    if (!additionalList.isEmpty()) {                            	    	
                         	        System.out.println("Request ID: " + additionalList.get(0).getRequestId());
                         	       // System.out.println("Company Name: " + additionalList.get(0).getCompanyName());
                         	    } 
                         	    
                                break;

                            case "Renewal":
                            	
                            	 List<AdditionalApplicationDTO> renewalList = mapper.convertValue(
                          	            appDetail.getData(),
                          	            new TypeReference<List<AdditionalApplicationDTO>>() {}
                          	    );

                          	    if (!renewalList.isEmpty()) {                            	    	
                          	        System.out.println("Request ID: " + renewalList.get(0).getRequestId());
                          	       // System.out.println("Company Name: " + renewalList.get(0).getCompanyName());
                          	    } 
                          	    
                                break;

                            case "PreOperation":
                            	 List<Resp_ApplicationDetailModel> preOperationList = mapper.convertValue(
                         	            appDetail.getData(),
                         	            new TypeReference<List<Resp_ApplicationDetailModel>>() {}
                         	    );

                         	    if (!preOperationList.isEmpty()) {                            	    	
                         	        System.out.println("Request ID: " + preOperationList.get(0).getRequestId());
                         	        System.out.println("Company Name: " + preOperationList.get(0).getCompanyName());
                         	    }                        
                         	                           	
                                break;                                

                            default:
                                // handle unknown service type
                                break;
                        }                    	
                        	respList.put("getApplicationDetail", "Success");                        	
                        	 //-----------SAVE APPLICATION DETAIL TO DB------------------//
                            String deptAppId="123";
                            respList.put("SavedInDB", "Record Saved with Id=123");
                            
                            LocalDateTime now = LocalDateTime.now();
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                            String formattedDateTime = now.format(formatter);

                        	applicationId=deptAppId;
                            applicationURL="http://department.applicationurl.com";
                            remarks="Application received successfully";
                            actionTakenTime=formattedDateTime;
                            acknowledgementFor="PULL_DATA";                           
                            
                            ApplicationAcknowledgmentReqModel ackReqModel=new ApplicationAcknowledgmentReqModel(apiUserId,controlId,unitId,deptId,
                                    serviceId,requestId,applicationId,
                                    applicationURL,remarks,actionTakenTime,
                                    acknowledgementFor);                        
                                                        
                            String ackResp = niveshAPIService.acknowledgeApplication(ackReqModel, token);
                            
                            if ("SUCCESS".equalsIgnoreCase(ackResp)) {
                                respList.put("AcknowledgeAPI", "Success");
                                apiResponse.setSuccess(true);
                                apiResponse.setMessage("Process completed Successfully!");
                            } else {
                                respList.put("AcknowledgeAPI", "Failed");
                                apiResponse.setSuccess(false);
                                apiResponse.setMessage("Error Occurred in Process!");
                            }
                        } else {
                            respList.put("getApplicationDetail", "Failed");
                            respList.put("AcknowledgeAPI", "NOT EXECUTED");
                            apiResponse.setSuccess(false);
                            apiResponse.setMessage("Error Occurred in Process!");
                        }
                    } else {
                        respList.put("TokenAPI", "Failed");
                        apiResponse.setSuccess(false);
                        apiResponse.setMessage("Token retrieval failed");
                    }
                    apiResponse.setData(respList);
                    return ResponseEntity.ok(apiResponse);
                     
                case "ADDITIONAL_PAYMENT_RECEIVED":
                	
                	TokenRequestModel _tokenReq = new TokenRequestModel();
                	_tokenReq.setApiUserId(settings.getApiUserId());
                	_tokenReq.setPassword(settings.getPassword());
                	                    
                	Resp_TokenModel _respToken = niveshAPIService.getToken(_tokenReq);                   	
                	 
                	String _token=_respToken.getAccessToken();           	
                                       
                    if (_token != null) {
                        respList.put("TokenAPI", "Success");
                        
                        ApiResponse payDetail = niveshAPIService.getAdditionalPaymentDetails(settings.getApiUserId(), model.getEncDT(), _token);
                
                     ObjectMapper _mapper = new ObjectMapper();
                   	 List<Resp_PaymentDetailModel> addPayDetails = _mapper.convertValue(
                   			payDetail.getData(),
                   	            new TypeReference<List<Resp_PaymentDetailModel>>() {}
                   	    );

                   	 if (!addPayDetails.isEmpty()) {
                        	System.out.println("Request ID: " + addPayDetails.get(0).getRequestId());
                            respList.put("GetAdditionalPaymentDetail", "Success");

                            //-----------SAVE PAYMENT DETAIL TO DB------------------//
                            //-----------After Successfully Saved-------------------//
                            respList.put("SaveAdditionalPaymentDetail", "Success");

                        } else {
                            respList.put("GetAdditionalPaymentDetail", "Failed");
                            respList.put("SaveAdditionalPaymentDetail", "NOT EXECUTED");
                        }

                    } else {
                        respList.put("TokenAPI", "Failed");
                        respList.put("GetAdditionalPaymentDetail", "NOT EXECUTED");
                        respList.put("SaveAdditionalPaymentDetail", "NOT EXECUTED");
                    }    
                    
                 case "QUERY_COMPLIANCE":
                	
                	TokenRequestModel token_Req = new TokenRequestModel();
                	token_Req.setApiUserId(settings.getApiUserId());
                	token_Req.setPassword(settings.getPassword());
                	                    
                	Resp_TokenModel resp_Token = niveshAPIService.getToken(token_Req);                   	
                	 
                	String __token=resp_Token.getAccessToken();           	
                                       
                    if (__token != null) {
                        respList.put("TokenAPI", "Success");
                        
                        ApiResponse complianceDetail = niveshAPIService.getQueryComplianceDetails(settings.getApiUserId(), model.getEncDT(), __token);
                
                     ObjectMapper __mapper = new ObjectMapper();
                   	 List<Resp_QueryComplianceModel> complianceDetails = __mapper.convertValue(
                   			complianceDetail.getData(),
                   	            new TypeReference<List<Resp_QueryComplianceModel>>() {}
                   	    );

                   	 if (!complianceDetails.isEmpty()) {
                        	System.out.println("Request ID: " + complianceDetails.get(0).getRequestId());
                            respList.put("GetQueryComplianceDetail", "Success");

                            //-----------SAVE QueryCompliance DETAIL TO DB------------------//
                            //-----------After Successfully Saved-------------------//
                            respList.put("SaveGetQueryComplianceDetail", "Success");

                        } else {
                            respList.put("GetQueryComplianceDetail", "Failed");
                            respList.put("SaveGetQueryComplianceDetail", "NOT EXECUTED");
                        }

                    } else {
                        respList.put("TokenAPI", "Failed");
                        respList.put("GetQueryComplianceDetail", "NOT EXECUTED");
                        respList.put("SaveGetQueryComplianceDetail", "NOT EXECUTED");
                    }    

                case "HEALTH":
                    respList.put("Server", "Working Fine");
                    apiResponse.setSuccess(true);
                    apiResponse.setData(respList);
                    return ResponseEntity.ok(apiResponse);

                default:
                    apiResponse.setSuccess(false);
                    apiResponse.setMessage("Wrong Parameter Passed");
                    return ResponseEntity.ok(apiResponse);
            }

        } catch (Exception e) {
            apiResponse.setSuccess(false);
            apiResponse.setMessage("Error Occurred: " + e.getMessage());
            return ResponseEntity.internalServerError().body(apiResponse);
        }
    
    }
    
    	
	
	/*@PostMapping("/pingAPI")
    public ResponseEntity<String> ping() {
        String response = "Ping received successfully at: " ;
        System.out.println(response);
        return ResponseEntity.ok(response);
    }
	*/
	/*
	 * http://localhost:8080/api/webhook/pingAPI
	 @GetMapping
    public ResponseEntity<String[]> get() {
        return ResponseEntity.ok(new String[]{"value1", "value2"});
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getById(@PathVariable int id) {
        return ResponseEntity.ok("value" + id);
    }
	 */
}
