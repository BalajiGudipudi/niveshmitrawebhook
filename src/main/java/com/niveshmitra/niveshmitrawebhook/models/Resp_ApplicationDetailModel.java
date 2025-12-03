package com.niveshmitra.niveshmitrawebhook.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Resp_ApplicationDetailModel {
	
	@JsonProperty("request_id")
    private String requestId;

    @JsonProperty("company_name")
    private String companyName;

    @JsonProperty("dateofencorporation")
    private String dateOfEncorporation;    

    @JsonProperty("first_name")
    private String firstName;

    @JsonProperty("middle_name")
    private String middleName;

    @JsonProperty("last_name")
    private String lastName;

    @JsonProperty("dob")
    private String dob;

    @JsonProperty("pan_no")
    private String panNo;

    @JsonProperty("aadhaar_no")
    private String aadhaarNo;

    @JsonProperty("email_id")
    private String emailId;

    @JsonProperty("mobile_no")
    private String mobileNo;

    @JsonProperty("category")
    private String category;

    @JsonProperty("gender")
    private String gender;

    @JsonProperty("userregdate")
    private String userRegDate;

    @JsonProperty("is_email_verify")
    private String isEmailVerify;

    @JsonProperty("email_verify_date")
    private String emailVerifyDate;

    @JsonProperty("company_entreprise_name_as_per_pan")
    private String companyEntrepriseNameAsPerPan;

    @JsonProperty("whatsappno")
    private String whatsappNo;

    @JsonProperty("userid")
    private String userId;

    @JsonProperty("districtid")
    private String districtId;

    @JsonProperty("tehsilid")
    private String tehsilId;

    @JsonProperty("villageid")
    private String villageId;

    @JsonProperty("nameofunit")
    private String nameOfUnit;

    @JsonProperty("firmtype")
    private String firmType;

    @JsonProperty("natureofindustry")
    private String natureOfIndustry;

    @JsonProperty("firmproposal")
    private String firmProposal;

    @JsonProperty("landpurchasedfromida")
    private String landPurchasedFromIda;

    @JsonProperty("authorityid")
    private String authorityId;

    @JsonProperty("industrialparkid")
    private String industrialParkId;

    @JsonProperty("housesurveynumber")
    private String houseSurveyNumber;

    @JsonProperty("streearea")
    private String streetArea;

    @JsonProperty("pincode")
    private String pinCode;

    @JsonProperty("totallandextent")
    private BigDecimal totalLandExtent;

    @JsonProperty("builtuparea")
    private BigDecimal builtUpArea;

    @JsonProperty("sector")
    private String sector;

    @JsonProperty("lineofactivity")
    private String lineOfActivity;

    @JsonProperty("proposedemployment")
    private Integer proposedEmployment;

    @JsonProperty("landvalue")
    private BigDecimal landValue;

    @JsonProperty("buildingvalue")
    private BigDecimal buildingValue;

    @JsonProperty("plantmachineryvalue")
    private BigDecimal plantMachineryValue;

    @JsonProperty("expectedannualturnover")
    private BigDecimal expectedAnnualTurnover;

    @JsonProperty("totalprojectcost")
    private BigDecimal totalProjectCost;

    @JsonProperty("powerrequirement")
    private String powerRequirement;

    @JsonProperty("buildingheight")
    private String buildingHeight;

    @JsonProperty("manufactureexplosives")
    private Boolean manufactureExplosives;

    @JsonProperty("manufacturepetroleum")
    private Boolean manufacturePetroleum;

    @JsonProperty("roadcuttingpermission")
    private Boolean roadCuttingPermission;

    @JsonProperty("treefellingpermission")
    private Boolean treeFellingPermission;

    @JsonProperty("nooftreestofell")
    private Integer noOfTreesToFell;

    @JsonProperty("existingborewell")
    private Boolean existingBorewell;

    @JsonProperty("waterdrawingpermission")
    private Boolean waterDrawingPermission;

    @JsonProperty("drawingplanapproval")
    private Boolean drawingPlanApproval;

    @JsonProperty("pollutioncategory")
    private String pollutionCategory;

    @JsonProperty("enterprisecategory")
    private String enterpriseCategory;

    @JsonProperty("numberofworker")
    private Integer numberOfWorker;

    @JsonProperty("labour1996")
    private Boolean labour1996;

    @JsonProperty("labour1948")
    private Boolean labour1948;

    @JsonProperty("bocw")
    private Boolean bocw;

    @JsonProperty("unitid")
    private String unitId;

    @JsonProperty("entrydate")
    private String entryDate;

    @JsonProperty("isintent")
    private Boolean isIntent;

    @JsonProperty("intentid")
    private String intentId;

    @JsonProperty("treetransitpermission")
    private Boolean treeTransitPermission;

    @JsonProperty("abstractionofgroundwater")
    private Boolean abstractionOfGroundwater;

    @JsonProperty("nonavailablityofwater")
    private Boolean nonAvailabilityOfWater;

    @JsonProperty("applicationtype")
    private String applicationType;

    @JsonProperty("towerservice")
    private Boolean towerService;

    @JsonProperty("ipaddress")
    private String ipAddress;

    @JsonProperty("questformfreezed")
    private Boolean questFormFreezed;

    @JsonProperty("questapprfreezed")
    private Boolean questApprFreezed;

    @JsonProperty("deptapprfreezed")
    private Boolean deptApprFreezed;

    @JsonProperty("constitutionofunit")
    private String constitutionOfUnit;

    @JsonProperty("cfeqd_genreq")
    private String cfeqdGenReq;

    @JsonProperty("dept_name_en")
    private String deptNameEn;

    @JsonProperty("service_name_en")
    private String serviceNameEn;

    @JsonProperty("entreprise_detail_jsondata")
    private String entrepriseDetailJsonData;

    @JsonProperty("entreprise_location_jsondata")
    private String entrepriseLocationJsonData;

    @JsonProperty("line_of_activity_jsondata")
    private String lineOfActivityJsonData;

    // Department-Service Detail
    @JsonProperty("deptid")
    private String deptId;

    @JsonProperty("serviceid")
    private String serviceId;

    @JsonProperty("dept_name")
    private String deptName;

    @JsonProperty("service_name")
    private String serviceName;

    @JsonProperty("dept_service_fee")
    private BigDecimal deptServiceFee;

    @JsonProperty("dept_jsondata")
    private String deptJsonData;

    @JsonProperty("paymentDetails")
    private List<PaymentDetailDTO> paymentDetails;

    @JsonProperty("documentList")
    private List<DocumentDetailsDTO> documentList;

	    // --- Getters and Setters ---
	    public String getRequestId() { return requestId; }
	    public void setRequestId(String requestId) { this.requestId = requestId; }

	    public String getCompanyName() { return companyName; }
	    public void setCompanyName(String companyName) { this.companyName = companyName; }

	    public String getDateOfEncorporation() { return dateOfEncorporation; }
	    public void setDateOfEncorporation(String dateOfEncorporation) { this.dateOfEncorporation = dateOfEncorporation; }
	    
	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }

	    public String getMiddleName() { return middleName; }
	    public void setMiddleName(String middleName) { this.middleName = middleName; }

	    public String getLastName() { return lastName; }
	    public void setLastName(String lastName) { this.lastName = lastName; }

	    //public LocalDateTime getDob() { return dob; }
	    //public void setDob(LocalDateTime dob) { this.dob = dob; }

	    public String getDob() { return dob; }
	    public void setDob(String dob) { this.dob = dob; }	    
	    
	    public String getPanNo() { return panNo; }
	    public void setPanNo(String panNo) { this.panNo = panNo; }

	    public String getAadhaarNo() { return aadhaarNo; }
	    public void setAadhaarNo(String aadhaarNo) { this.aadhaarNo = aadhaarNo; }

	    public String getEmailId() { return emailId; }
	    public void setEmailId(String emailId) { this.emailId = emailId; }

	    public String getMobileNo() { return mobileNo; }
	    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }

	    public String getCategory() { return category; }
	    public void setCategory(String category) { this.category = category; }

	    public String getGender() { return gender; }
	    public void setGender(String gender) { this.gender = gender; }
 
	    public String getUserRegDate() { return userRegDate; }
	    public void setUserRegDate(String userRegDate) { this.userRegDate = userRegDate; }

	    public String getIsEmailVerify() { return isEmailVerify; }
	    public void setIsEmailVerify(String isEmailVerify) { this.isEmailVerify = isEmailVerify; }

	    //public LocalDateTime getEmailVerifyDate() { return emailVerifyDate; }
	   // public void setEmailVerifyDate(LocalDateTime emailVerifyDate) { this.emailVerifyDate = emailVerifyDate; }

	    public String getEmailVerifyDate() { return emailVerifyDate; }
	    public void setEmailVerifyDate(String emailVerifyDate) { this.emailVerifyDate = emailVerifyDate; }
	    
	    public String getCompanyEntrepriseNameAsPerPan() { return companyEntrepriseNameAsPerPan; }
	    public void setCompanyEntrepriseNameAsPerPan(String companyEntrepriseNameAsPerPan) { this.companyEntrepriseNameAsPerPan = companyEntrepriseNameAsPerPan; }

	    public String getWhatsappNo() { return whatsappNo; }
	    public void setWhatsappNo(String whatsappNo) { this.whatsappNo = whatsappNo; }

	    public String getUserId() { return userId; }
	    public void setUserId(String userId) { this.userId = userId; }

	    public String getDistrictId() { return districtId; }
	    public void setDistrictId(String districtId) { this.districtId = districtId; }

	    public String getTehsilId() { return tehsilId; }
	    public void setTehsilId(String tehsilId) { this.tehsilId = tehsilId; }

	    public String getVillageId() { return villageId; }
	    public void setVillageId(String villageId) { this.villageId = villageId; }

	    public String getNameOfUnit() { return nameOfUnit; }
	    public void setNameOfUnit(String nameOfUnit) { this.nameOfUnit = nameOfUnit; }

	    public String getFirmType() { return firmType; }
	    public void setFirmType(String firmType) { this.firmType = firmType; }

	    public String getNatureOfIndustry() { return natureOfIndustry; }
	    public void setNatureOfIndustry(String natureOfIndustry) { this.natureOfIndustry = natureOfIndustry; }

	    public String getFirmProposal() { return firmProposal; }
	    public void setFirmProposal(String firmProposal) { this.firmProposal = firmProposal; }

	    public String getLandPurchasedFromIda() { return landPurchasedFromIda; }
	    public void setLandPurchasedFromIda(String landPurchasedFromIda) { this.landPurchasedFromIda = landPurchasedFromIda; }

	    public String getAuthorityId() { return authorityId; }
	    public void setAuthorityId(String authorityId) { this.authorityId = authorityId; }

	    public String getIndustrialParkId() { return industrialParkId; }
	    public void setIndustrialParkId(String industrialParkId) { this.industrialParkId = industrialParkId; }

	    public String getHouseSurveyNumber() { return houseSurveyNumber; }
	    public void setHouseSurveyNumber(String houseSurveyNumber) { this.houseSurveyNumber = houseSurveyNumber; }

	    public String getStreetArea() { return streetArea; }
	    public void setStreetArea(String streetArea) { this.streetArea = streetArea; }

	    public String getPinCode() { return pinCode; }
	    public void setPinCode(String pinCode) { this.pinCode = pinCode; }

	    public BigDecimal getTotalLandExtent() { return totalLandExtent; }
	    public void setTotalLandExtent(BigDecimal totalLandExtent) { this.totalLandExtent = totalLandExtent; }

	    public BigDecimal getBuiltUpArea() { return builtUpArea; }
	    public void setBuiltUpArea(BigDecimal builtUpArea) { this.builtUpArea = builtUpArea; }

	    public String getSector() { return sector; }
	    public void setSector(String sector) { this.sector = sector; }

	    public String getLineOfActivity() { return lineOfActivity; }
	    public void setLineOfActivity(String lineOfActivity) { this.lineOfActivity = lineOfActivity; }

	    public Integer getProposedEmployment() { return proposedEmployment; }
	    public void setProposedEmployment(Integer proposedEmployment) { this.proposedEmployment = proposedEmployment; }

	    public BigDecimal getLandValue() { return landValue; }
	    public void setLandValue(BigDecimal landValue) { this.landValue = landValue; }

	    public BigDecimal getBuildingValue() { return buildingValue; }
	    public void setBuildingValue(BigDecimal buildingValue) { this.buildingValue = buildingValue; }

	    public BigDecimal getPlantMachineryValue() { return plantMachineryValue; }
	    public void setPlantMachineryValue(BigDecimal plantMachineryValue) { this.plantMachineryValue = plantMachineryValue; }

	    public BigDecimal getExpectedAnnualTurnover() { return expectedAnnualTurnover; }
	    public void setExpectedAnnualTurnover(BigDecimal expectedAnnualTurnover) { this.expectedAnnualTurnover = expectedAnnualTurnover; }

	    public BigDecimal getTotalProjectCost() { return totalProjectCost; }
	    public void setTotalProjectCost(BigDecimal totalProjectCost) { this.totalProjectCost = totalProjectCost; }

	    public String getPowerRequirement() { return powerRequirement; }
	    public void setPowerRequirement(String powerRequirement) { this.powerRequirement = powerRequirement; }

	    public String getBuildingHeight() { return buildingHeight; }
	    public void setBuildingHeight(String buildingHeight) { this.buildingHeight = buildingHeight; }

	    public Boolean getManufactureExplosives() { return manufactureExplosives; }
	    public void setManufactureExplosives(Boolean manufactureExplosives) { this.manufactureExplosives = manufactureExplosives; }

	    public Boolean getManufacturePetroleum() { return manufacturePetroleum; }
	    public void setManufacturePetroleum(Boolean manufacturePetroleum) { this.manufacturePetroleum = manufacturePetroleum; }

	    public Boolean getRoadCuttingPermission() { return roadCuttingPermission; }
	    public void setRoadCuttingPermission(Boolean roadCuttingPermission) { this.roadCuttingPermission = roadCuttingPermission; }

	    public Boolean getTreeFellingPermission() { return treeFellingPermission; }
	    public void setTreeFellingPermission(Boolean treeFellingPermission) { this.treeFellingPermission = treeFellingPermission; }

	    public Integer getNoOfTreesToFell() { return noOfTreesToFell; }
	    public void setNoOfTreesToFell(Integer noOfTreesToFell) { this.noOfTreesToFell = noOfTreesToFell; }

	    public Boolean getExistingBorewell() { return existingBorewell; }
	    public void setExistingBorewell(Boolean existingBorewell) { this.existingBorewell = existingBorewell; }
	   
	    
	    public Boolean getWaterDrawingPermission() { return waterDrawingPermission; }
	    public void setWaterDrawingPermission(Boolean waterDrawingPermission) { this.waterDrawingPermission = waterDrawingPermission; }

	    public Boolean getDrawingPlanApproval() {return drawingPlanApproval; }

	    public void setDrawingPlanApproval(Boolean drawingPlanApproval) {this.drawingPlanApproval = drawingPlanApproval;}

	    public String getPollutionCategory() {return pollutionCategory;}

	    public void setPollutionCategory(String pollutionCategory) {this.pollutionCategory = pollutionCategory;}

	    public String getEnterpriseCategory() {return enterpriseCategory;}

	    public void setEnterpriseCategory(String enterpriseCategory) {this.enterpriseCategory = enterpriseCategory;}

	    public Integer getNumberOfWorker() {
	        return numberOfWorker;
	    }

	    public void setNumberOfWorker(Integer numberOfWorker) {
	        this.numberOfWorker = numberOfWorker;
	    }

	    public Boolean getLabour1996() {
	        return labour1996;
	    }

	    public void setLabour1996(Boolean labour1996) {
	        this.labour1996 = labour1996;
	    }

	    public Boolean getLabour1948() {
	        return labour1948;
	    }

	    public void setLabour1948(Boolean labour1948) {
	        this.labour1948 = labour1948;
	    }

	    public Boolean getBocw() {
	        return bocw;
	    }

	    public void setBocw(Boolean bocw) {
	        this.bocw = bocw;
	    }

	    public String getUnitId() {
	        return unitId;
	    }

	    public void setUnitId(String unitId) {
	        this.unitId = unitId;
	    }

	    public String getEntryDate() {
	        return entryDate;
	    }

	    public void setEntryDate(String entryDate) {
	        this.entryDate = entryDate;
	    }

	    public Boolean getIsIntent() {
	        return isIntent;
	    }

	    public void setIsIntent(Boolean isIntent) {
	        this.isIntent = isIntent;
	    }

	    public String getIntentId() {
	        return intentId;
	    }

	    public void setIntentId(String intentId) {
	        this.intentId = intentId;
	    }

	    public Boolean getTreeTransitPermission() {
	        return treeTransitPermission;
	    }

	    public void setTreeTransitPermission(Boolean treeTransitPermission) {
	        this.treeTransitPermission = treeTransitPermission;
	    }

	    public Boolean getAbstractionOfGroundwater() {
	        return abstractionOfGroundwater;
	    }

	    public void setAbstractionOfGroundwater(Boolean abstractionOfGroundwater) {
	        this.abstractionOfGroundwater = abstractionOfGroundwater;
	    }

	    public Boolean getNonAvailabilityOfWater() {
	        return nonAvailabilityOfWater;
	    }

	    public void setNonAvailabilityOfWater(Boolean nonAvailabilityOfWater) {
	        this.nonAvailabilityOfWater = nonAvailabilityOfWater;
	    }

	    public String getApplicationType() {
	        return applicationType;
	    }

	    public void setApplicationType(String applicationType) {
	        this.applicationType = applicationType;
	    }

	    public Boolean getTowerService() {
	        return towerService;
	    }

	    public void setTowerService(Boolean towerService) {
	        this.towerService = towerService;
	    }

	    public String getIpAddress() {
	        return ipAddress;
	    }

	    public void setIpAddress(String ipAddress) {
	        this.ipAddress = ipAddress;
	    }

	    public Boolean getQuestFormFreezed() {
	        return questFormFreezed;
	    }

	    public void setQuestFormFreezed(Boolean questFormFreezed) {
	        this.questFormFreezed = questFormFreezed;
	    }

	    public Boolean getQuestApprFreezed() {
	        return questApprFreezed;
	    }

	    public void setQuestApprFreezed(Boolean questApprFreezed) {
	        this.questApprFreezed = questApprFreezed;
	    }

	    public Boolean getDeptApprFreezed() {
	        return deptApprFreezed;
	    }

	    public void setDeptApprFreezed(Boolean deptApprFreezed) {
	        this.deptApprFreezed = deptApprFreezed;
	    }

	    public String getConstitutionOfUnit() {
	        return constitutionOfUnit;
	    }

	    public void setConstitutionOfUnit(String constitutionOfUnit) {
	        this.constitutionOfUnit = constitutionOfUnit;
	    }

	    public String getCfeqdGenReq() {
	        return cfeqdGenReq;
	    }

	    public void setCfeqdGenReq(String cfeqdGenReq) {
	        this.cfeqdGenReq = cfeqdGenReq;
	    }

	    public String getDeptNameEn() {
	        return deptNameEn;
	    }

	    public void setDeptNameEn(String deptNameEn) {
	        this.deptNameEn = deptNameEn;
	    }

	    public String getServiceNameEn() {
	        return serviceNameEn;
	    }

	    public void setServiceNameEn(String serviceNameEn) {
	        this.serviceNameEn = serviceNameEn;
	    }

	    public String getEntrepriseDetailJsonData() {
	        return entrepriseDetailJsonData;
	    }

	    public void setEntrepriseDetailJsonData(String entrepriseDetailJsonData) {
	        this.entrepriseDetailJsonData = entrepriseDetailJsonData;
	    }

	    public String getEntrepriseLocationJsonData() {
	        return entrepriseLocationJsonData;
	    }

	    public void setEntrepriseLocationJsonData(String entrepriseLocationJsonData) {
	        this.entrepriseLocationJsonData = entrepriseLocationJsonData;
	    }

	    public String getLineOfActivityJsonData() {
	        return lineOfActivityJsonData;
	    }

	    public void setLineOfActivityJsonData(String lineOfActivityJsonData) {
	        this.lineOfActivityJsonData = lineOfActivityJsonData;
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

	    public String getDeptName() {
	        return deptName;
	    }

	    public void setDeptName(String deptName) {
	        this.deptName = deptName;
	    }

	    public String getServiceName() {
	        return serviceName;
	    }

	    public void setServiceName(String serviceName) {
	        this.serviceName = serviceName;
	    }

	    public BigDecimal getDeptServiceFee() {
	        return deptServiceFee;
	    }

	    public void setDeptServiceFee(BigDecimal deptServiceFee) {
	        this.deptServiceFee = deptServiceFee;
	    }

	    public String getDeptJsonData() {
	        return deptJsonData;
	    }

	    public void setDeptJsonData(String deptJsonData) {
	        this.deptJsonData = deptJsonData;
	    }

	    public List<PaymentDetailDTO> getPaymentDetails() {
	        return paymentDetails;
	    }

	    public void setPaymentDetails(List<PaymentDetailDTO> paymentDetails) {
	        this.paymentDetails = paymentDetails;
	    }

	    public List<DocumentDetailsDTO> getDocumentList() {
	        return documentList;
	    }

	    public void setDocumentList(List<DocumentDetailsDTO> documentList) {
	        this.documentList = documentList;
	    }
}
