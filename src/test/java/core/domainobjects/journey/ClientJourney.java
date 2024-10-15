package core.domainobjects.journey;

import java.util.HashMap;
import java.util.List;

public class ClientJourney {
    private String postcode;
    private String country;
    private HashMap<String,HashMap<String, String>> primary;
    private HashMap<String,HashMap<String,String>> partner;
    private List<HashMap<String,HashMap<String,String>>> dependant;
    private HashMap<String,String> currentPolicy;
    private String affordableMonthlyBudget;
    private String startDate;
    private HashMap<String,String> configureQuotes;
    private HashMap<String,String> editQuote;
    private HashMap<String, String> avivaPolicyLast12Months;
    private String gmcDmcNumber;
    private HashMap<String,String> applicationForm;
    private HashMap<String,List<HashMap<String,String>>> disclosureNote;
    private HashMap<String, String> awaitingTerms;
    private HashMap<String, String> paymentDetail;
    private HashMap<String, String> directDebitGuaranteeDetail;
    private List<String> completedApplicationFormFile;
    private List<String> pmcFile;
    private List<String> thirdPartyPayerFormZip;
    private HashMap<String, String> acceptOrRejectPolicy;

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getCountry() {
        return country;
    }

    /************************** Primary **************************/
    public HashMap<String, HashMap<String, String>> getPrimary() {
        return primary;
    }

    public String getPrimaryLeadType(){
        return primary.get("primaryDetails").get("leadType");
    }

    public String getPrimaryLeadSource(){
        return primary.get("primaryDetails").get("leadSource");
    }

    public String getPrimaryGenderAtBirth(){
        return primary.get("primaryDetails").get("genderAtBirth");
    }

    public String getPrimaryTitle(){
        return primary.get("primaryDetails").get("title");
    }

    public String getPrimaryPhoneNumber(){
        return primary.get("primaryDetails").get("phoneNumber");
    }

    public String getPrimaryDateOfBirth(){
        return primary.get("primaryDetails").get("dateOfBirth");
    }

    public String getPrimaryOccupation(){
        return primary.get("primaryDetails").get("occupation");
    }

    public String getPrimaryMobilePhoneNumbers(){
        return primary.get("otherPhoneNumbers").get("mobile");
    }

    public String getPrimaryHomePhoneNumbers(){
        return primary.get("otherPhoneNumbers").get("home");
    }

    public String getPrimaryWorkPhoneNumbers(){
        return primary.get("otherPhoneNumbers").get("work");
    }

    public String getPrimaryReceptionPhoneNumbers(){
        return primary.get("otherPhoneNumbers").get("reception");
    }

    public String getPrimaryOtherPhoneNumbers(){
        return primary.get("otherPhoneNumbers").get("other");
    }

    public String getPrimaryOtherQuestionUKResident(){
        return primary.get("otherQuestions").get("ukResident");
    }

    public String getPrimaryOtherQuestionGPRegister(){
        return primary.get("otherQuestions").get("gpRegister");
    }

    public String getPrimaryOtherQuestionVisaApplication() {
        return primary.get("otherQuestions").get("visaApplication");
    }

    public String getPrimaryOtherQuestionTobaccoProduct() {
        return primary.get("otherQuestions").get("tobaccoProduct");
    }

    public String getPrimaryOtherQuestionSportParticipating() {
        return primary.get("otherQuestions").get("sportParticipating");
    }

    public String getPrimaryAxaQuestionHeartCondition() {
        return primary.get("axaQuestions").get("heartCondition");
    }

    public String getPrimaryAxaQuestionStroke() {
        return primary.get("axaQuestions").get("stroke");
    }

    public String getPrimaryAxaQuestionCancer() {
        return primary.get("axaQuestions").get("cancer");
    }

    public String getPrimaryAxaQuestionDiabetes() {
        return primary.get("axaQuestions").get("diabetes");
    }

    public String getPrimaryAxaQuestionMentalIllness() {
        return primary.get("axaQuestions").get("mentalIllness");
    }

    public String getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years() {
        return primary.get("vitalityQuestions").get("anyoneBeInsuredLast3Years");
    }

    public String getPrimaryVitalityQuestionCancer() {
        return primary.get("vitalityQuestions").get("cancer");
    }

    public String getPrimaryVitalityQuestionHeartCondition() {
        return primary.get("vitalityQuestions").get("heartCondition");
    }

    public String getPrimaryVitalityQuestionProstate() {
        return primary.get("vitalityQuestions").get("prostate");
    }

    public String getPrimaryVitalityQuestionDiabetes() {
        return primary.get("vitalityQuestions").get("diabetes");
    }

    public String getPrimaryVitalityQuestionMentalHealth() {
        return primary.get("vitalityQuestions").get("mentalHealth");
    }

    public String getPrimaryVitalityQuestionBackPain() {
        return primary.get("vitalityQuestions").get("backPain");
    }

    public String getPrimaryVitalityQuestionArthritis() {
        return primary.get("vitalityQuestions").get("arthritis");
    }

    public String getPrimaryVitalityQuestionAdmissionToHospital() {
        return primary.get("vitalityQuestions").get("admissionToHospital");
    }

    public String getPrimaryVitalityQuestionOtherCondition() {
        return primary.get("vitalityQuestions").get("otherCondition");
    }

    public HashMap<String, String> getPrimaryExeterQuestion(){
        return primary.get("exeterQuestion");
    }

    public String getPrimaryExeterQuestionSmoke(){
        return primary.get("exeterQuestion").get("smoke");
    }

    public String getPrimaryExeterQuestionDiabetes(){
        return primary.get("exeterQuestion").get("diabetes");
    }

    public String getPrimaryExeterQuestionTumourOrCancer(){
        return primary.get("exeterQuestion").get("tumourOrCancer");
    }

    public String getPrimaryExeterQuestionHeartProblem(){
        return primary.get("exeterQuestion").get("heartProblem");
    }

    public String getPrimaryExeterQuestionStrokeOrTIA(){
        return primary.get("exeterQuestion").get("strokeOrTIA");
    }

    public String getPrimaryExeterQuestionCirculationProblems(){
        return primary.get("exeterQuestion").get("circulationProblems");
    }

    public String getPrimaryExeterQuestionSurgeryBoneOrJoint(){
        return primary.get("exeterQuestion").get("surgeryBoneOrJoint");
    }

    public String getPrimaryExeterQuestionHIVHepatitisBOrC(){
        return primary.get("exeterQuestion").get("hivHepatitisBOrC");
    }

    public String getPrimaryExeterQuestionMultipleSclerosisOrEpilepsy(){
        return primary.get("exeterQuestion").get("multipleSclerosisOrEpilepsy");
    }

    public String getPrimaryExeterQuestionStomachIntestineLiverGallBladderOrBowel(){
        return primary.get("exeterQuestion").get("stomachIntestineLiverGallBladderOrBowel");
    }

    public String getPrimaryExeterQuestionLikeMentalHealthCover1(){
        return primary.get("exeterQuestion").get("likeMentalHealthCover1");
    }

    public String getPrimaryExeterQuestionAnxietyDepressionStress1(){
        return primary.get("exeterQuestion").get("anxietyDepressionStress1");
    }

    public String getPrimaryExeterQuestionMigraines(){
        return primary.get("exeterQuestion").get("migraines");
    }

    public String getPrimaryExeterQuestionNervePainMuscleBoneOrJoint(){
        return primary.get("exeterQuestion").get("nervePainMuscleBoneOrJoint");
    }

    public String getPrimaryExeterQuestionHighBloodPressure(){
        return primary.get("exeterQuestion").get("highBloodPressure");
    }

    public String getPrimaryExeterQuestionKidneyBladderOrUrinary(){
        return primary.get("exeterQuestion").get("kidneyBladderOrUrinary");
    }

    public String getPrimaryExeterQuestionAsthmaBronchitisOrRespiratoryProblems(){
        return primary.get("exeterQuestion").get("asthmaBronchitisOrRespiratoryProblems");
    }

    public String getPrimaryExeterQuestionSkinDisease(){
        return primary.get("exeterQuestion").get("skinDisease");
    }

    public String getPrimaryExeterQuestionEyesEarsNoseThroat(){
        return primary.get("exeterQuestion").get("eyesEarsNoseThroat");
    }

    public String getPrimaryExeterQuestionHormonalProblems(){
        return primary.get("exeterQuestion").get("hormonalProblems");
    }

    public String getPrimaryExeterQuestionBloodDisorders(){
        return primary.get("exeterQuestion").get("bloodDisorders");
    }

    public String getPrimaryExeterQuestionHernia(){
        return primary.get("exeterQuestion").get("hernia");
    }

    public String getPrimaryExeterQuestionProstateConditionsOrGynaecologicalDisorder(){
        return primary.get("exeterQuestion").get("prostateConditionsOrGynaecologicalDisorder");
    }

    public String getPrimaryExeterQuestionLikeMentalHealthCover2(){
        return primary.get("exeterQuestion").get("likeMentalHealthCover2");
    }

    public String getPrimaryExeterQuestionAnxietyDepressionStress2(){
        return primary.get("exeterQuestion").get("anxietyDepressionStress2");
    }

    public String getPrimaryExeterQuestionAnyMedicalConditionsReceiveTreatment(){
        return primary.get("exeterQuestion").get("anyMedicalConditionsReceiveTreatment");
    }

    public String getPrimaryExeterQuestionBeAdvisedToTakeMedicine(){
        return primary.get("exeterQuestion").get("beAdvisedToTakeMedicine");
    }

    public String getPrimaryExeterQuestionConsultationsInvestigationsTreatmentPlanned(){
        return primary.get("exeterQuestion").get("consultationsInvestigationsTreatment");
    }

    public String getPrimaryExeterQuestionConsultationsInvestigationsSymptoms(){
        return primary.get("exeterQuestion").get("consultationsInvestigationsSymptoms");
    }

    public String getPrimaryExeterQuestionCancer(){
        return primary.get("exeterQuestion").get("cancer");
    }

    public String getPrimaryExeterQuestionMentalHealthCover(){
        return primary.get("exeterQuestion").get("mentalHealthCover");
    }

    public String getPrimaryExeterQuestionAnxietyDepressionStress(){
        return primary.get("exeterQuestion").get("anxietyDepressionStress");
    }

    public String getPrimaryExeterQuestionJointReplacement(){
        return primary.get("exeterQuestion").get("jointReplacement");
    }

    public HashMap<String, String> getPrimaryClaimHistory(){
        return primary.get("claimHistory");
    }

    public HashMap<String, String> getPrimaryMedicalNote(){
        return primary.get("medicalNote");
    }

    /************************** Partner **************************/
    public HashMap<String,HashMap<String, String>> getPartner() {
        return partner;
    }

    public String getPartnerGenderAtBirth(){
        return partner.get("partnerDetails").get("genderAtBirth");
    }

    public String getPartnerTitle(){
        return partner.get("partnerDetails").get("title");
    }

    public String getPartnerOccupation(){
        return partner.get("partnerDetails").get("occupation");
    }

    public String getPartnerDateOfBirth(){
        return partner.get("partnerDetails").get("dateOfBirth");
    }

    public String getPartnerOtherQuestionUKResident(){
        return partner.get("otherQuestions").get("ukResident");
    }

    public String getPartnerOtherQuestionGPRegister(){
        return partner.get("otherQuestions").get("gpRegister");
    }

    public String getPartnerOtherQuestionVisaApplication() {
        return partner.get("otherQuestions").get("visaApplication");
    }

    public String getPartnerOtherQuestionTobaccoProduct() {
        return partner.get("otherQuestions").get("tobaccoProduct");
    }

    public String getPartnerAxaQuestionHeartCondition() {
        return partner.get("axaQuestions").get("heartCondition");
    }

    public String getPartnerAxaQuestionStroke() {
        return partner.get("axaQuestions").get("stroke");
    }

    public String getPartnerAxaQuestionCancer() {
        return partner.get("axaQuestions").get("cancer");
    }

    public String getPartnerAxaQuestionDiabetes() {
        return partner.get("axaQuestions").get("diabetes");
    }

    public String getPartnerAxaQuestionMentalIllness() {
        return partner.get("axaQuestions").get("mentalIllness");
    }

    public HashMap<String, String> getPartnerExeterQuestion(){
        return partner.get("exeterQuestion");
    }

    public String getPartnerExeterQuestionSmoke(){
        return partner.get("exeterQuestion").get("smoke");
    }

    public String getPartnerExeterQuestionDiabetes(){
        return partner.get("exeterQuestion").get("diabetes");
    }

    public String getPartnerExeterQuestionTumourOrCancer(){
        return partner.get("exeterQuestion").get("tumourOrCancer");
    }

    public String getPartnerExeterQuestionHeartProblem(){
        return partner.get("exeterQuestion").get("heartProblem");
    }

    public String getPartnerExeterQuestionStrokeOrTIA(){
        return partner.get("exeterQuestion").get("strokeOrTIA");
    }

    public String getPartnerExeterQuestionCirculationProblems(){
        return partner.get("exeterQuestion").get("circulationProblems");
    }

    public String getPartnerExeterQuestionSurgeryBoneOrJoint(){
        return partner.get("exeterQuestion").get("surgeryBoneOrJoint");
    }

    public String getPartnerExeterQuestionHIVHepatitisBOrC(){
        return partner.get("exeterQuestion").get("hivHepatitisBOrC");
    }

    public String getPartnerExeterQuestionMultipleSclerosisOrEpilepsy(){
        return partner.get("exeterQuestion").get("multipleSclerosisOrEpilepsy");
    }

    public String getPartnerExeterQuestionStomachIntestineLiverGallBladderOrBowel(){
        return partner.get("exeterQuestion").get("stomachIntestineLiverGallBladderOrBowel");
    }

    public String getPartnerExeterQuestionLikeMentalHealthCover1(){
        return partner.get("exeterQuestion").get("likeMentalHealthCover1");
    }

    public String getPartnerExeterQuestionAnxietyDepressionStress1(){
        return partner.get("exeterQuestion").get("anxietyDepressionStress1");
    }

    public String getPartnerExeterQuestionMigraines(){
        return partner.get("exeterQuestion").get("migraines");
    }

    public String getPartnerExeterQuestionNervePainMuscleBoneOrJoint(){
        return partner.get("exeterQuestion").get("nervePainMuscleBoneOrJoint");
    }

    public String getPartnerExeterQuestionHighBloodPressure(){
        return partner.get("exeterQuestion").get("highBloodPressure");
    }

    public String getPartnerExeterQuestionKidneyBladderOrUrinary(){
        return partner.get("exeterQuestion").get("kidneyBladderOrUrinary");
    }

    public String getPartnerExeterQuestionAsthmaBronchitisOrRespiratoryProblems(){
        return partner.get("exeterQuestion").get("asthmaBronchitisOrRespiratoryProblems");
    }

    public String getPartnerExeterQuestionSkinDisease(){
        return partner.get("exeterQuestion").get("skinDisease");
    }

    public String getPartnerExeterQuestionEyesEarsNoseThroat(){
        return partner.get("exeterQuestion").get("eyesEarsNoseThroat");
    }

    public String getPartnerExeterQuestionHormonalProblems(){
        return partner.get("exeterQuestion").get("hormonalProblems");
    }

    public String getPartnerExeterQuestionBloodDisorders(){
        return partner.get("exeterQuestion").get("bloodDisorders");
    }

    public String getPartnerExeterQuestionHernia(){
        return partner.get("exeterQuestion").get("hernia");
    }

    public String getPartnerExeterQuestionProstateConditionsOrGynaecologicalDisorder(){
        return partner.get("exeterQuestion").get("prostateConditionsOrGynaecologicalDisorder");
    }

    public String getPartnerExeterQuestionLikeMentalHealthCover2(){
        return partner.get("exeterQuestion").get("likeMentalHealthCover2");
    }

    public String getPartnerExeterQuestionAnxietyDepressionStress2(){
        return partner.get("exeterQuestion").get("anxietyDepressionStress2");
    }

    public String getPartnerExeterQuestionAnyMedicalConditionsReceiveTreatment(){
        return partner.get("exeterQuestion").get("anyMedicalConditionsReceiveTreatment");
    }

    public String getPartnerExeterQuestionBeAdvisedToTakeMedicine(){
        return partner.get("exeterQuestion").get("beAdvisedToTakeMedicine");
    }

    public String getPartnerExeterQuestionConsultationsInvestigationsTreatmentPlanned(){
        return partner.get("exeterQuestion").get("consultationsInvestigationsTreatment");
    }

    public String getPartnerExeterQuestionConsultationsInvestigationsSymptoms(){
        return partner.get("exeterQuestion").get("consultationsInvestigationsSymptoms");
    }

    public String getPartnerExeterQuestionCancer(){
        return partner.get("exeterQuestion").get("cancer");
    }

    public String getPartnerExeterQuestionMentalHealthCover(){
        return partner.get("exeterQuestion").get("mentalHealthCover");
    }

    public String getPartnerExeterQuestionAnxietyDepressionStress(){
        return partner.get("exeterQuestion").get("anxietyDepressionStress");
    }

    public String getPartnerExeterQuestionJointReplacement(){
        return partner.get("exeterQuestion").get("jointReplacement");
    }

    public HashMap<String, String> getPartnerClaimHistory(){
        return partner.get("claimHistory");
    }

    public HashMap<String, String> getPartnerMedicalNote(){
        return partner.get("medicalNote");
    }

    /************************** Dependant **************************/
    public List<HashMap<String,HashMap<String, String>>> getDependant() {
        return dependant;
    }

    public void setDependant(List<HashMap<String,HashMap<String, String>>> dependant){
        this.dependant = dependant;
    }

    public String getDependantGenderAtBirth(int dependantIndex){
        return dependant.get(dependantIndex).get("dependantDetails").get("genderAtBirth");
    }

    public String getDependantTitle(int dependantIndex){
        return dependant.get(dependantIndex).get("dependantDetails").get("title");
    }

    public String getDependantChildStatus(int dependantIndex){
        return dependant.get(dependantIndex).get("dependantDetails").get("child");
    }

    public String getDependantOccupation(int dependantIndex){
        return dependant.get(dependantIndex).get("dependantDetails").get("occupation");
    }

    public String getDependantDateOfBirth(int dependantIndex){
        return dependant.get(dependantIndex).get("dependantDetails").get("dateOfBirth");
    }

    public String getDependantOtherQuestionUKResident(int dependantIndex){
        return dependant.get(dependantIndex).get("otherQuestions").get("ukResident");
    }

    public String getDependantOtherQuestionGPRegister(int dependantIndex){
        return dependant.get(dependantIndex).get("otherQuestions").get("gpRegister");
    }

    public String getDependantOtherQuestionVisaApplication(int dependantIndex) {
        return dependant.get(dependantIndex).get("otherQuestions").get("visaApplication");
    }

    public String getDependantOtherQuestionTobaccoProduct(int dependantIndex) {
        return dependant.get(dependantIndex).get("otherQuestions").get("tobaccoProduct");
    }

    public String getDependantAxaQuestionHeartCondition(int dependantIndex) {
        return dependant.get(dependantIndex).get("axaQuestions").get("heartCondition");
    }

    public String getDependantAxaQuestionStroke(int dependantIndex) {
        return dependant.get(dependantIndex).get("axaQuestions").get("stroke");
    }

    public String getDependantAxaQuestionCancer(int dependantIndex) {
        return dependant.get(dependantIndex).get("axaQuestions").get("cancer");
    }

    public String getDependantAxaQuestionDiabetes(int dependantIndex) {
        return dependant.get(dependantIndex).get("axaQuestions").get("diabetes");
    }

    public String getDependantAxaQuestionMentalIllness(int dependantIndex) {
        return dependant.get(dependantIndex).get("axaQuestions").get("mentalIllness");
    }

    public HashMap<String, String> getDependantExeterQuestion(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion");
    }

    public String getDependantExeterQuestionSmoke(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("smoke");
    }

    public String getDependantExeterQuestionDiabetes(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("diabetes");
    }

    public String getDependantExeterQuestionTumourOrCancer(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("tumourOrCancer");
    }

    public String getDependantExeterQuestionHeartProblem(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("heartProblem");
    }

    public String getDependantExeterQuestionStrokeOrTIA(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("strokeOrTIA");
    }

    public String getDependantExeterQuestionCirculationProblems(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("circulationProblems");
    }

    public String getDependantExeterQuestionSurgeryBoneOrJoint(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("surgeryBoneOrJoint");
    }

    public String getDependantExeterQuestionHIVHepatitisBOrC(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("hivHepatitisBOrC");
    }

    public String getDependantExeterQuestionMultipleSclerosisOrEpilepsy(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("multipleSclerosisOrEpilepsy");
    }

    public String getDependantExeterQuestionStomachIntestineLiverGallBladderOrBowel(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("stomachIntestineLiverGallBladderOrBowel");
    }

    public String getDependantExeterQuestionLikeMentalHealthCover1(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("likeMentalHealthCover1");
    }

    public String getDependantExeterQuestionAnxietyDepressionStress1(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("anxietyDepressionStress1");
    }

    public String getDependantExeterQuestionMigraines(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("migraines");
    }

    public String getDependantExeterQuestionNervePainMuscleBoneOrJoint(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("nervePainMuscleBoneOrJoint");
    }

    public String getDependantExeterQuestionHighBloodPressure(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("highBloodPressure");
    }

    public String getDependantExeterQuestionKidneyBladderOrUrinary(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("kidneyBladderOrUrinary");
    }

    public String getDependantExeterQuestionAsthmaBronchitisOrRespiratoryProblems(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("asthmaBronchitisOrRespiratoryProblems");
    }

    public String getDependantExeterQuestionSkinDisease(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("skinDisease");
    }

    public String getDependantExeterQuestionEyesEarsNoseThroat(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("eyesEarsNoseThroat");
    }

    public String getDependantExeterQuestionHormonalProblems(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("hormonalProblems");
    }

    public String getDependantExeterQuestionBloodDisorders(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("bloodDisorders");
    }

    public String getDependantExeterQuestionHernia(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("hernia");
    }

    public String getDependantExeterQuestionProstateConditionsOrGynaecologicalDisorder(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("prostateConditionsOrGynaecologicalDisorder");
    }

    public String getDependantExeterQuestionLikeMentalHealthCover2(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("likeMentalHealthCover2");
    }

    public String getDependantExeterQuestionAnxietyDepressionStress2(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("anxietyDepressionStress2");
    }

    public String getDependantExeterQuestionAnyMedicalConditionsReceiveTreatment(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("anyMedicalConditionsReceiveTreatment");
    }

    public String getDependantExeterQuestionBeAdvisedToTakeMedicine(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("beAdvisedToTakeMedicine");
    }

    public String getDependantExeterQuestionConsultationsInvestigationsTreatmentPlanned(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("consultationsInvestigationsTreatment");
    }

    public String getDependantExeterQuestionConsultationsInvestigationsSymptoms(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("consultationsInvestigationsSymptoms");
    }

    public String getDependantExeterQuestionCancer(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("cancer");
    }

    public String getDependantExeterQuestionMentalHealthCover(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("mentalHealthCover");
    }

    public String getDependantExeterQuestionAnxietyDepressionStress(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("anxietyDepressionStress");
    }

    public String getDependantExeterQuestionJointReplacement(int dependantIndex){
        return dependant.get(dependantIndex).get("exeterQuestion").get("jointReplacement");
    }
    public HashMap<String, String> getDependantClaimHistory(int dependantIndex){
        return dependant.get(dependantIndex).get("claimHistory");
    }

    public HashMap<String, String> getDependantMedicalNote(int dependantIndex){
        return dependant.get(dependantIndex).get("medicalNote");
    }

    /************************** Other data **************************/
    public HashMap<String, String> getCurrentPolicy() {
        return currentPolicy;
    }

    public void setCurrentPolicy(HashMap<String, String> currentPolicy) {
        this.currentPolicy = currentPolicy;
    }

    public String getAffordableMonthlyBudget() {
        return affordableMonthlyBudget;
    }

    public void setAffordableMonthlyBudget(String affordableMonthlyBudget) {
        this.affordableMonthlyBudget = affordableMonthlyBudget;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    /************************** Configure Quotes **************************/
    public HashMap<String, String> getConfigureQuotes() {
        return configureQuotes;
    }

    public String getConfigureQuotesUnderwritingStyle(){
        return configureQuotes.get("underwritingStyle");
    }

    public String getConfigureQuotesUnderwritingType(){
        return configureQuotes.get("underwritingType");
    }

    public String getConfigureQuotesHospitalList(){
        return configureQuotes.get("hospitalList");
    }

    public String getConfigureQuotesOutpatient(){
        return configureQuotes.get("outpatient");
    }

    public String getConfigureQuotesExcess(){
        return configureQuotes.get("excess");
    }

    /************************** Edit Quote **************************/
    public HashMap<String, String> getEditQuote() {
        return editQuote;
    }

    /************************** Other data **************************/
    public HashMap<String, String> getAvivaPolicyLast12Months() {
        return avivaPolicyLast12Months;
    }

    public void setAvivaPolicyLast12Months(HashMap<String, String> avivaPolicyLast12Months) {
        this.avivaPolicyLast12Months = avivaPolicyLast12Months;
    }

    public String getGmcDmcNumber() {
        return gmcDmcNumber;
    }

    public HashMap<String, String> getApplicationForm() {
        return applicationForm;
    }

    public HashMap<String, List<HashMap<String, String>>> getDisclosureNote() {
        return disclosureNote;
    }

    public HashMap<String, String> getAwaitingTerms() {
        return awaitingTerms;
    }

    public HashMap<String, String> getPaymentDetail() {
        return paymentDetail;
    }

    public void setPaymentDetail(HashMap<String, String> paymentDetail) {
        this.paymentDetail = paymentDetail;
    }

    public HashMap<String, String> getDirectDebitGuaranteeDetail() {
        return directDebitGuaranteeDetail;
    }

    public void setDirectDebitGuaranteeDetail(HashMap<String, String> directDebitGuaranteeDetail) {
        this.directDebitGuaranteeDetail = directDebitGuaranteeDetail;
    }

    public List<String> getCompletedApplicationFormFile() {
        return completedApplicationFormFile;
    }

    public void setCompletedApplicationFormFile(List<String> completedApplicationFormFile) {
        this.completedApplicationFormFile = completedApplicationFormFile;
    }

    public List<String> getPmcFile() {
        return pmcFile;
    }

    public void setPmcFile(List<String> pmcFile) {
        this.pmcFile = pmcFile;
    }

    public List<String> getThirdPartyPayerFormZip() {
        return thirdPartyPayerFormZip;
    }

    public void setThirdPartyPayerFormZip(List<String> thirdPartyPayerFormZip) {
        this.thirdPartyPayerFormZip = thirdPartyPayerFormZip;
    }

    public HashMap<String, String> getAcceptOrRejectPolicy() {
        return acceptOrRejectPolicy;
    }
}
