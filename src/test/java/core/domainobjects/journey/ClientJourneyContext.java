package core.domainobjects.journey;

import java.util.HashMap;
import java.util.List;

public class ClientJourneyContext {

    private String journeyDataFile;
    private String underwritingStyle;
    private String underwritingTypeShortName;
    private String underwritingTypeFullName;
    private String provider;
    private String product;
    private String currentPolicy;
    private String quoteReferenceID;
    private String primaryFirstName;
    private String primaryLastName;
    private String primaryMiddleName;
    private String primaryEmailAddress;
    private String primaryApplicantName;
    private String primaryApplicantFullName;
    private String partnerApplicantName;
    private List<String> dependantApplicantName;
    private List<String> allApplicantsName;
    private String dateOfStartDate;
    private Boolean SkipAffordableBudget;
    private Boolean reconfigureQuotes;
    private String quotationHospitalList;
    private String quotationExcess;
    private String quotationOutpatientLimit;
    private String quotationPaymentFrequency;
    private String quotationMonthlyCost;
    private String quotationAnnuallyCost;
    private List<String> listQuotePushedToPortalSuccessful;
    private HashMap<String,HashMap<String,String>> detailsOfPushedQuote;
    public Boolean createJourneySuccessful;
    public Boolean onboardJourneySuccessful;
    private String policyReferenceID;

    public String getJourneyDataFile() {
        return journeyDataFile;
    }

    public void setJourneyDataFile(String journeyDataFile) {
        this.journeyDataFile = journeyDataFile;
    }

    public String getUnderwritingStyle() {
        return underwritingStyle;
    }

    public void setUnderwritingStyle(String underwritingStyle) {
        this.underwritingStyle = underwritingStyle;
    }

    public String getUnderwritingTypeShortName() {
        return underwritingTypeShortName;
    }

    public void setUnderwritingTypeShortName(String underwritingTypeShortName) {
        this.underwritingTypeShortName = underwritingTypeShortName;
    }

    public String getUnderwritingTypeFullName() {
        return underwritingTypeFullName;
    }

    public void setUnderwritingTypeFullName(String underwritingTypeFullName) {
        this.underwritingTypeFullName = underwritingTypeFullName;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getCurrentPolicy() {
        return currentPolicy;
    }

    public void setCurrentPolicy(String currentPolicy) {
        this.currentPolicy = currentPolicy;
    }

    public String getQuoteReferenceID() {
        return quoteReferenceID;
    }

    public void setQuoteReferenceID(String quoteReferenceID) {
        this.quoteReferenceID = quoteReferenceID;
    }

    public String getPrimaryFirstName() {
        return primaryFirstName;
    }

    public void setPrimaryFirstName(String primaryFirstName) {
        this.primaryFirstName = primaryFirstName;
    }

    public String getPrimaryLastName() {
        return primaryLastName;
    }

    public void setPrimaryLastName(String primaryLastName) {
        this.primaryLastName = primaryLastName;
    }

    public String getPrimaryMiddleName() {
        return primaryMiddleName;
    }

    public void setPrimaryMiddleName(String primaryMiddleName) {
        this.primaryMiddleName = primaryMiddleName;
    }

    public String getPrimaryEmailAddress() {
        return primaryEmailAddress;
    }

    public void setPrimaryEmailAddress(String primaryEmailAddress) {
        this.primaryEmailAddress = primaryEmailAddress;
    }

    public String getPrimaryApplicantName() {
        return primaryApplicantName;
    }

    public void setPrimaryApplicantName(String primaryApplicantName) {
        this.primaryApplicantName = primaryApplicantName;
    }

    public String getPrimaryApplicantFullName() {
        return primaryApplicantFullName;
    }

    public void setPrimaryApplicantFullName(String primaryApplicantName) {
        this.primaryApplicantFullName = primaryApplicantName;
    }

    public String getPartnerApplicantName() {
        return partnerApplicantName;
    }

    public void setPartnerApplicantName(String partnerApplicantName) {
        this.partnerApplicantName = partnerApplicantName;
    }

    public String getDependantApplicantName(int dependantIndex) {
        return dependantApplicantName.get(dependantIndex);
    }

    public void setDependantApplicantName(List<String> dependantApplicantName) {
        this.dependantApplicantName = dependantApplicantName;
    }

    public List<String> getAllApplicantsName() {
        return allApplicantsName;
    }

    public void setAllApplicantsName(List<String> allApplicantsName) {
        this.allApplicantsName = allApplicantsName;
    }

    public String getDateOfStartDate() {
        return dateOfStartDate;
    }

    public void setDateOfStartDate(String dateOfStartDate) {
        this.dateOfStartDate = dateOfStartDate;
    }

    public Boolean getSkipAffordableBudget() {
        return SkipAffordableBudget;
    }

    public void setSkipAffordableBudget(Boolean skipAffordableBudget) {
        SkipAffordableBudget = skipAffordableBudget;
    }

    public Boolean getReconfigureQuotes() {
        return reconfigureQuotes;
    }

    public void setReconfigureQuotes(Boolean reconfigureQuotes) {
        this.reconfigureQuotes = reconfigureQuotes;
    }

    public String getQuotationHospitalList() {
        return quotationHospitalList;
    }

    public void setQuotationHospitalList(String quotationHospitalList) {
        this.quotationHospitalList = quotationHospitalList;
    }

    public String getQuotationExcess() {
        return quotationExcess;
    }

    public void setQuotationExcess(String quotationExcess) {
        this.quotationExcess = quotationExcess;
    }

    public String getQuotationOutpatientLimit() {
        return quotationOutpatientLimit;
    }

    public void setQuotationOutpatientLimit(String quotationOutpatientLimit) {
        this.quotationOutpatientLimit = quotationOutpatientLimit;
    }

    public String getQuotationPaymentFrequency() {
        return quotationPaymentFrequency;
    }

    public void setQuotationPaymentFrequency(String quotationPaymentFrequency) {
        this.quotationPaymentFrequency = quotationPaymentFrequency;
    }

    public String getQuotationMonthlyCost() {
        return quotationMonthlyCost;
    }

    public void setQuotationMonthlyCost(String quotationMonthlyCost) {
        this.quotationMonthlyCost = quotationMonthlyCost;
    }

    public String getQuotationAnnuallyCost() {
        return quotationAnnuallyCost;
    }

    public void setQuotationAnnuallyCost(String quotationAnnuallyCost) {
        this.quotationAnnuallyCost = quotationAnnuallyCost;
    }

    public List<String> getListQuotePushedToPortalSuccessful() {
        return listQuotePushedToPortalSuccessful;
    }

    public void setListQuotePushedToPortalSuccessful(List<String> listQuotePushedToPortalSuccessful) {
        this.listQuotePushedToPortalSuccessful = listQuotePushedToPortalSuccessful;
    }

    public HashMap<String, HashMap<String, String>> getDetailsOfPushedQuote() {
        return detailsOfPushedQuote;
    }

    public void setDetailsOfPushedQuote(HashMap<String, HashMap<String, String>> detailsOfPushedQuote) {
        this.detailsOfPushedQuote = detailsOfPushedQuote;
    }

    public String getPolicyReferenceID() {
        return policyReferenceID;
    }

    public void setPolicyReferenceID(String policyReferenceID) {
        this.policyReferenceID = policyReferenceID;
    }
}
