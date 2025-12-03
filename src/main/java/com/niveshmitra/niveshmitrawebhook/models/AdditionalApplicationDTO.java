package com.niveshmitra.niveshmitrawebhook.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class AdditionalApplicationDTO {
	 private String userId;
	    private String companyEnterpriseName;
	    private LocalDateTime dateOfEncorporation;
	    private String firstName;
	    private String middleName;
	    private String lastName;
	    private LocalDateTime dob;
	    private String websiteName;
	    private String panNo;
	    private String aadhaarNo;
	    private String emailId;
	    private String mobileNo;
	    private String husbandName;
	    private String fatherName;
	    private String motherName;
	    private String wifeName;
	    private String category;
	    private String gender;
	    private LocalDateTime userRegDate;
	    private String countryIdC;
	    private String countryNameC;
	    private String stateIdC;
	    private String divisionIdC;
	    private String divisionNameC;
	    private String districtIdC;
	    private String districtNameC;
	    private String tehsilIdC;
	    private String tehsilNameC;
	    private String addressC;
	    private String pinCodeC;
	    private String unitId;
	    private String nameOfUnit;
	    private String natureOfActivity;
	    private String installedCapacity;
	    private String employees;
	    private String natureOfOperation;
	    private BigDecimal projectCost;
	    private String organizationType;
	    private String industryType;
	    private LocalDateTime expectedDateConstruction;
	    private String projectStatus;
	    private String industryColor;
	    private LocalDateTime expectedDateProduction;
	    private String unitCategory;
	    private String itemsManufactured;
	    private BigDecimal annualTurnover;
	    private String unitPincode;
	    private String unitDivisionId;
	    private String unitDistrictId;
	    private String unitTehsitId;
	    private String unitAddress;
	    private String unitLandlineNo;
	    private String unitMobileNo;
	    private String unitEmailId;
	    private String requestId;
	    private String deptId;
	    private String serviceId;
	    private String formType;
	    private String processIndustryId;
	    private String applicationId;
	    private String statusCode;
	    private LocalDateTime entryDateTime;
	    private String remarks;
	    private String deptJsonData;

	    private List<PaymentDetailDTO> paymentDetails;
	    private List<DocumentDetailsDTO> documentList;

	    // Getters and Setters

	    public String getUserId() {
	        return userId;
	    }

	    public void setUserId(String userId) {
	        this.userId = userId;
	    }

	    public String getCompanyEnterpriseName() {
	        return companyEnterpriseName;
	    }

	    public void setCompanyEnterpriseName(String companyEnterpriseName) {
	        this.companyEnterpriseName = companyEnterpriseName;
	    }

	    public LocalDateTime getDateOfEncorporation() {
	        return dateOfEncorporation;
	    }

	    public void setDateOfEncorporation(LocalDateTime dateOfEncorporation) {
	        this.dateOfEncorporation = dateOfEncorporation;
	    }

	    public String getFirstName() {
	        return firstName;
	    }

	    public void setFirstName(String firstName) {
	        this.firstName = firstName;
	    }

	    public String getMiddleName() {
	        return middleName;
	    }

	    public void setMiddleName(String middleName) {
	        this.middleName = middleName;
	    }

	    public String getLastName() {
	        return lastName;
	    }

	    public void setLastName(String lastName) {
	        this.lastName = lastName;
	    }

	    public LocalDateTime getDob() {
	        return dob;
	    }

	    public void setDob(LocalDateTime dob) {
	        this.dob = dob;
	    }

	    public String getWebsiteName() {
	        return websiteName;
	    }

	    public void setWebsiteName(String websiteName) {
	        this.websiteName = websiteName;
	    }

	    public String getPanNo() {
	        return panNo;
	    }

	    public void setPanNo(String panNo) {
	        this.panNo = panNo;
	    }

	    public String getAadhaarNo() {
	        return aadhaarNo;
	    }

	    public void setAadhaarNo(String aadhaarNo) {
	        this.aadhaarNo = aadhaarNo;
	    }

	    public String getEmailId() {
	        return emailId;
	    }

	    public void setEmailId(String emailId) {
	        this.emailId = emailId;
	    }

	    public String getMobileNo() {
	        return mobileNo;
	    }

	    public void setMobileNo(String mobileNo) {
	        this.mobileNo = mobileNo;
	    }

	    public String getHusbandName() {
	        return husbandName;
	    }

	    public void setHusbandName(String husbandName) {
	        this.husbandName = husbandName;
	    }

	    public String getFatherName() {
	        return fatherName;
	    }

	    public void setFatherName(String fatherName) {
	        this.fatherName = fatherName;
	    }

	    public String getMotherName() {
	        return motherName;
	    }

	    public void setMotherName(String motherName) {
	        this.motherName = motherName;
	    }

	    public String getWifeName() {
	        return wifeName;
	    }

	    public void setWifeName(String wifeName) {
	        this.wifeName = wifeName;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public String getGender() {
	        return gender;
	    }

	    public void setGender(String gender) {
	        this.gender = gender;
	    }

	    public LocalDateTime getUserRegDate() {
	        return userRegDate;
	    }

	    public void setUserRegDate(LocalDateTime userRegDate) {
	        this.userRegDate = userRegDate;
	    }

	    public String getCountryIdC() {
	        return countryIdC;
	    }

	    public void setCountryIdC(String countryIdC) {
	        this.countryIdC = countryIdC;
	    }

	    public String getCountryNameC() {
	        return countryNameC;
	    }

	    public void setCountryNameC(String countryNameC) {
	        this.countryNameC = countryNameC;
	    }

	    public String getStateIdC() {
	        return stateIdC;
	    }

	    public void setStateIdC(String stateIdC) {
	        this.stateIdC = stateIdC;
	    }

	    public String getDivisionIdC() {
	        return divisionIdC;
	    }

	    public void setDivisionIdC(String divisionIdC) {
	        this.divisionIdC = divisionIdC;
	    }

	    public String getDivisionNameC() {
	        return divisionNameC;
	    }

	    public void setDivisionNameC(String divisionNameC) {
	        this.divisionNameC = divisionNameC;
	    }

	    public String getDistrictIdC() {
	        return districtIdC;
	    }

	    public void setDistrictIdC(String districtIdC) {
	        this.districtIdC = districtIdC;
	    }

	    public String getDistrictNameC() {
	        return districtNameC;
	    }

	    public void setDistrictNameC(String districtNameC) {
	        this.districtNameC = districtNameC;
	    }

	    public String getTehsilIdC() {
	        return tehsilIdC;
	    }

	    public void setTehsilIdC(String tehsilIdC) {
	        this.tehsilIdC = tehsilIdC;
	    }

	    public String getTehsilNameC() {
	        return tehsilNameC;
	    }

	    public void setTehsilNameC(String tehsilNameC) {
	        this.tehsilNameC = tehsilNameC;
	    }

	    public String getAddressC() {
	        return addressC;
	    }

	    public void setAddressC(String addressC) {
	        this.addressC = addressC;
	    }

	    public String getPinCodeC() {
	        return pinCodeC;
	    }

	    public void setPinCodeC(String pinCodeC) {
	        this.pinCodeC = pinCodeC;
	    }

	    public String getUnitId() {
	        return unitId;
	    }

	    public void setUnitId(String unitId) {
	        this.unitId = unitId;
	    }

	    public String getNameOfUnit() {
	        return nameOfUnit;
	    }

	    public void setNameOfUnit(String nameOfUnit) {
	        this.nameOfUnit = nameOfUnit;
	    }

	    public String getNatureOfActivity() {
	        return natureOfActivity;
	    }

	    public void setNatureOfActivity(String natureOfActivity) {
	        this.natureOfActivity = natureOfActivity;
	    }

	    public String getInstalledCapacity() {
	        return installedCapacity;
	    }

	    public void setInstalledCapacity(String installedCapacity) {
	        this.installedCapacity = installedCapacity;
	    }

	    public String getEmployees() {
	        return employees;
	    }

	    public void setEmployees(String employees) {
	        this.employees = employees;
	    }

	    public String getNatureOfOperation() {
	        return natureOfOperation;
	    }

	    public void setNatureOfOperation(String natureOfOperation) {
	        this.natureOfOperation = natureOfOperation;
	    }

	    public BigDecimal getProjectCost() {
	        return projectCost;
	    }

	    public void setProjectCost(BigDecimal projectCost) {
	        this.projectCost = projectCost;
	    }

	    public String getOrganizationType() {
	        return organizationType;
	    }

	    public void setOrganizationType(String organizationType) {
	        this.organizationType = organizationType;
	    }

	    public String getIndustryType() {
	        return industryType;
	    }

	    public void setIndustryType(String industryType) {
	        this.industryType = industryType;
	    }

	    public LocalDateTime getExpectedDateConstruction() {
	        return expectedDateConstruction;
	    }

	    public void setExpectedDateConstruction(LocalDateTime expectedDateConstruction) {
	        this.expectedDateConstruction = expectedDateConstruction;
	    }

	    public String getProjectStatus() {
	        return projectStatus;
	    }

	    public void setProjectStatus(String projectStatus) {
	        this.projectStatus = projectStatus;
	    }

	    public String getIndustryColor() {
	        return industryColor;
	    }

	    public void setIndustryColor(String industryColor) {
	        this.industryColor = industryColor;
	    }

	    public LocalDateTime getExpectedDateProduction() {
	        return expectedDateProduction;
	    }

	    public void setExpectedDateProduction(LocalDateTime expectedDateProduction) {
	        this.expectedDateProduction = expectedDateProduction;
	    }

	    public String getUnitCategory() {
	        return unitCategory;
	    }

	    public void setUnitCategory(String unitCategory) {
	        this.unitCategory = unitCategory;
	    }

	    public String getItemsManufactured() {
	        return itemsManufactured;
	    }

	    public void setItemsManufactured(String itemsManufactured) {
	        this.itemsManufactured = itemsManufactured;
	    }

	    public BigDecimal getAnnualTurnover() {
	        return annualTurnover;
	    }

	    public void setAnnualTurnover(BigDecimal annualTurnover) {
	        this.annualTurnover = annualTurnover;
	    }

	    public String getUnitPincode() {
	        return unitPincode;
	    }

	    public void setUnitPincode(String unitPincode) {
	        this.unitPincode = unitPincode;
	    }

	    public String getUnitDivisionId() {
	        return unitDivisionId;
	    }

	    public void setUnitDivisionId(String unitDivisionId) {
	        this.unitDivisionId = unitDivisionId;
	    }

	    public String getUnitDistrictId() {
	        return unitDistrictId;
	    }

	    public void setUnitDistrictId(String unitDistrictId) {
	        this.unitDistrictId = unitDistrictId;
	    }

	    public String getUnitTehsitId() {
	        return unitTehsitId;
	    }

	    public void setUnitTehsitId(String unitTehsitId) {
	        this.unitTehsitId = unitTehsitId;
	    }

	    public String getUnitAddress() {
	        return unitAddress;
	    }

	    public void setUnitAddress(String unitAddress) {
	        this.unitAddress = unitAddress;
	    }

	    public String getUnitLandlineNo() {
	        return unitLandlineNo;
	    }

	    public void setUnitLandlineNo(String unitLandlineNo) {
	        this.unitLandlineNo = unitLandlineNo;
	    }

	    public String getUnitMobileNo() {
	        return unitMobileNo;
	    }

	    public void setUnitMobileNo(String unitMobileNo) {
	        this.unitMobileNo = unitMobileNo;
	    }

	    public String getUnitEmailId() {
	        return unitEmailId;
	    }

	    public void setUnitEmailId(String unitEmailId) {
	        this.unitEmailId = unitEmailId;
	    }

	    public String getRequestId() {
	        return requestId;
	    }

	    public void setRequestId(String requestId) {
	        this.requestId = requestId;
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

	    public String getFormType() {
	        return formType;
	    }

	    public void setFormType(String formType) {
	        this.formType = formType;
	    }

	    public String getProcessIndustryId() {
	        return processIndustryId;
	    }

	    public void setProcessIndustryId(String processIndustryId) {
	        this.processIndustryId = processIndustryId;
	    }

	    public String getApplicationId() {
	        return applicationId;
	    }

	    public void setApplicationId(String applicationId) {
	        this.applicationId = applicationId;
	    }

	    public String getStatusCode() {
	        return statusCode;
	    }

	    public void setStatusCode(String statusCode) {
	        this.statusCode = statusCode;
	    }

	    public LocalDateTime getEntryDateTime() {
	        return entryDateTime;
	    }

	    public void setEntryDateTime(LocalDateTime entryDateTime) {
	        this.entryDateTime = entryDateTime;
	    }

	    public String getRemarks() {
	        return remarks;
	    }

	    public void setRemarks(String remarks) {
	        this.remarks = remarks;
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
