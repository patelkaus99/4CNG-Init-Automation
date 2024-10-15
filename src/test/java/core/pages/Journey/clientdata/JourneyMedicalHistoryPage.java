package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.domainobjects.journey.ClientJourney;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyMedicalHistoryPage extends BasePage {
    private final ToggleButton toggleButton;

    private final By medicalHistoryPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Medical history']");
    private final By medicalHistoryIntroducedText = By.xpath("//p[@data-testid='journey_page-subtitle']");

    private String toggleButtonOfAnyoneHadConsultationsTestsTherapiesOrTreatment = "//div[contains(@data-testid,'consultations_tests_therapies_or_treatment_last_twelve_months-toggle-option')]";
    private String toggleButtonOfAnyoneHadConsultationsTestsMedicationOrTreatment = "//div[contains(@data-testid,'consultations_tests_medication_or_treatment_last_five_years-toggle-option')]";
    private String toggleButtonOfAnyoneHadCancerHeartDiseasePsychiatricOrthopaedic = "//div[contains(@data-testid,'cancer_heart_disease_psychiatric_orthopaedic_last_five_years-toggle-option')]";
    private String toggleButtonOfAnyAppointmentsPlannedOrPending = "//div[contains(@data-testid,'appointments_planned_or_pending_in_the_future-toggle-option')]";

    private final By clientAXAQuestionHelperTextIcon = By.xpath("//h3[text()='AXA Questions']/following-sibling::div/*[@data-testid='heading_3-helper_text-icon']");
    private String toggleButtonOfAXAHeartConditionLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//div[contains(@data-testid,'heart_condition_or_heart_problem-toggle-option')]";
    private String toggleButtonOfAXAStrokeLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//div[contains(@data-testid,'stroke-toggle-option')]";
    private String toggleButtonOfAXACancerLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//div[contains(@data-testid,'cancer-toggle-option')]";
    private String toggleButtonOfAXADiabetesLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//div[contains(@data-testid,'diabetes-toggle-option')]";
    private String toggleButtonOfAXAMentalIllnessLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//div[contains(@data-testid,'mental_illness-toggle-option')]";

    private final By clientVitalityQuestionHelperTextIcon = By.xpath("//h3[text()='Vitality Question']/following-sibling::div/*[@data-testid='heading_3-helper_text-icon']");
    private String toggleButtonOfVitalityInsuredInLast3YearsLocator = "//div[contains(@data-testid,'injured-toggle-option')]";
    private final By vitalityCancerDropdown = By.id("last_three_years_cancer");
    private final By vitalityHeartConditionsDropdown = By.id("last_three_years_heart_conditions");
    private final By vitalityProstateDropdown = By.id("last_three_years_prostate");
    private final By vitalityDiabetesDropdown = By.id("last_three_years_diabetes");
    private final By vitalityMentalHealthIssuesDropdown = By.id("last_three_years_mental_health_issues");
    private final By vitalityBackPainDropdown = By.id("last_three_years_back_pain");
    private final By vitalityArthritisDropdown = By.id("last_three_years_arthritis");
    private final By vitalityAdmissionDropdown = By.id("last_three_years_admission");
    private final By vitalityOtherDropdown = By.id("last_three_years_other");

    private final By addMedicalNoteButton = By.xpath("//button[@data-testid='add_new_note-button']");
    private final By addMedicalNoteHelperTextIcon = By.xpath("//h3[text()='Medical Notes']/following-sibling::div/*[@data-testid='heading_3-helper_text-icon']");

    private final By addMedicalNotePopupHeader = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Add Medical Note']");
    private final By medicalNoteHelperTextIcon = By.xpath("//*[@data-testid='heading_2-helper_text-icon']");
    private final By personWhomTheNoteRefersDropDown = By.id("journey_applicant_id");
    private final By medicalConditionTextbox = By.id("condition");
    private final By noteTextarea = By.id("note");
    private final By modalAddNoteButton = By.xpath("//button[@data-testid='add_edit_note-button']");
    private final By modalCancelButton = By.xpath("//button[@data-testid='cancel-button']");

    private final By modalPopup = By.xpath("//div[@data-testid='modal-modal-wrapper']");
    private final By modalTextHeader = By.xpath("//div[@data-testid='modal-modal-header']");
    private final By modalTextBody = By.xpath("//div[@data-testid='modal-modal-body']");
    private final By modalCloseButton = By.xpath("//button[@data-testid='modal-modal-close']");

    private final By helperTextHeader = By.xpath("//div[@data-testid='modal-modal-header']");
    private final By helperTextBody = By.xpath("//div[@data-testid='modal-modal-body']");
    private final By closeHelperTextButton = By.xpath("//button[@data-testid='modal-modal-close']");

    public JourneyMedicalHistoryPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isMedicalHistoryPageDisplayed
     '  Purpose:          This function returns Medical History page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Medical History page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMedicalHistoryPageDisplayed() {
        waitForVisibilityOfElementLocated(medicalHistoryPageHeading);
        return (isElementDisplayed(medicalHistoryIntroducedText) &&
                isElementDisplayed(addMedicalNoteButton));
    }

    /*********************************************************************************
     '  Function Name:    getIntroducedText
     '  Purpose:		  get Introduced text displayed on Medical History page
     '  Returns:          String of Introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getIntroducedText(){
        return getElementText(medicalHistoryIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    getHelperTextHeader
     '  Purpose:		  get header of helper text displayed on Helper text popup
     '  Returns:          String of header ofhelper text
     '  Updated History:
     /*********************************************************************************/
    public String getHelperTextHeader(){
        return getElementText(helperTextHeader);
    }

    /*********************************************************************************
     '  Function Name:    getHelperText
     '  Purpose:		  get helper text displayed on Helper text popup
     '  Returns:          String of helper text
     '  Updated History:
     /*********************************************************************************/
    public String getHelperTextBody(){
        return getElementText(helperTextBody);
    }

    /*********************************************************************************
     '  Function Name:    clickCloseHelperTextPopup
     '  Purpose:		  click on 'X' icon on Helper text popup
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage clickCloseHelperTextPopup(){
        click(closeHelperTextButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    areAXAQuestionsDisplayed
     '  Purpose:          This function returns AXA questions in Medical history page that they are DISPLAYED or NOT
     '  Returns:		  true if all elements of AXA questions in Medical history page are displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean areAXAQuestionsDisplayed() {
        waitForVisibilityOfElementLocated(medicalHistoryPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfAXAHeartConditionLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAXAStrokeLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAXACancerLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAXADiabetesLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAXAMentalIllnessLocator)));
    }

    /*********************************************************************************
     '  Function Name:    isVitalityQuestionsDisplayed
     '  Purpose:          This function returns Vitality question in Medical history page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Vitality question in Medical history page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isVitalityQuestionsDisplayed() {
        waitForVisibilityOfElementLocated(medicalHistoryPageHeading);
        return isElementDisplayed(By.xpath(toggleButtonOfVitalityInsuredInLast3YearsLocator));
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneHadConsultationsTestsTherapiesOrTreatmentQuestion
     '  Purpose:          Select option Yes/No of Anyone Had Consultations Tests Therapies Or Treatment Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfAnyoneHadConsultationsTestsTherapiesOrTreatmentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneHadConsultationsTestsTherapiesOrTreatment, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneHadConsultationsTestsMedicationOrTreatmentQuestion
     '  Purpose:          Select option Yes/No of Anyone Had Consultations Tests Medication Or Treatment Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfAnyoneHadConsultationsTestsMedicationOrTreatmentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneHadConsultationsTestsMedicationOrTreatment, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneHadCancerHeartDiseasePsychiatricOrthopaedicQuestion
     '  Purpose:          Select option Yes/No of Anyone Had Cancer, Heart Disease, Psychiatric, Orthopaedic Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfAnyoneHadCancerHeartDiseasePsychiatricOrthopaedicQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneHadCancerHeartDiseasePsychiatricOrthopaedic, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyAppointmentsPlannedOrPendingQuestion
     '  Purpose:          Select option Yes/No of Any Appointments Planned Or Pending Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfAnyAppointmentsPlannedOrPendingQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyAppointmentsPlannedOrPending, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAXAQuestionHelperTextIcon
     '  Purpose:		  click on helper text Icon next to AXA Question title
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickAXAQuestionHelperTextIcon(){
        click(clientAXAQuestionHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHeartConditionAXAQuestion
     '  Purpose:          Select option Yes/No of Heart Condition AXA Question
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          option - Yes/No
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfHeartConditionAXAQuestion(String applicantRole, String option){
        toggleButton.selectOptionOfYesNoToggleButton(String.format(toggleButtonOfAXAHeartConditionLocator,applicantRole), option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNoButtonOfStrokeAXAQuestion
     '  Purpose:          Select option Yes/No of Stroke AXA Question
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          option - Yes/No
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfStrokeAXAQuestion(String applicantRole, String option){
        toggleButton.selectOptionOfYesNoToggleButton(String.format(toggleButtonOfAXAStrokeLocator,applicantRole), option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNoButtonOfCancerAXAQuestion
     '  Purpose:          Select option Yes/No of Cancer AXA Question
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          option - Yes/No
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfCancerAXAQuestion(String applicantRole, String option){
        toggleButton.selectOptionOfYesNoToggleButton(String.format(toggleButtonOfAXACancerLocator,applicantRole), option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNoButtonOfDiabetesAXAQuestion
     '  Purpose:          Select option Yes/No of Diabetes AXA Question
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          option - Yes/No
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfDiabetesAXAQuestion(String applicantRole, String option){
        toggleButton.selectOptionOfYesNoToggleButton(String.format(toggleButtonOfAXADiabetesLocator,applicantRole), option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNoButtonOfMentalIllnessAXAQuestion
     '  Purpose:          Select option Yes/No of Mental Illness AXA Question
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          option - Yes/No
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfMentalIllnessAXAQuestion(String applicantRole, String option){
        toggleButton.selectOptionOfYesNoToggleButton(String.format(toggleButtonOfAXAMentalIllnessLocator,applicantRole), option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickVitalityQuestionHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Vitality Question title
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage clickVitalityQuestionHelperTextIcon(){
        click(clientVitalityQuestionHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfBeInsuredInLast3YearsVitalityQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Mental Illness Vitality Question
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOptionOfBeInsuredInLast3YearsVitalityQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfVitalityInsuredInLast3YearsLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCancerInCancerVitalityDropdownList
     '  Purpose:		  Select option in Cancer dropdown list
     '  Param:            cancer - cancer option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectCancerInCancerVitalityDropdownList(String cancer){
        selectDropdownOption(vitalityCancerDropdown, cancer);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectHeartConditionsInHeartConditionsVitalityDropdownList
     '  Purpose:		  Select option in Heart Conditions dropdown list
     '  Param:            heartConditions - heart conditions option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectHeartConditionsInHeartConditionsVitalityDropdownList(String heartConditions){
        selectDropdownOption(vitalityHeartConditionsDropdown, heartConditions);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectProstateInProstateVitalityDropdownList
     '  Purpose:		  Select option in Prostate dropdown list
     '  Param:            prostate - Prostate option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectProstateInProstateVitalityDropdownList(String prostate){
        selectDropdownOption(vitalityProstateDropdown, prostate);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDiabetesInDiabetesVitalityDropdownList
     '  Purpose:		  Select option in Diabetes dropdown list
     '  Param:            diabetes - Diabetes option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectDiabetesInDiabetesVitalityDropdownList(String diabetes){
        selectDropdownOption(vitalityDiabetesDropdown, diabetes);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectMentalHealthIssuesInMentalHealthIssuesVitalityDropdownList
     '  Purpose:		  Select option in Mental Health Issues dropdown list
     '  Param:            mentalHealthIssues - Mental Health Issues option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectMentalHealthIssuesInMentalHealthIssuesVitalityDropdownList(String mentalHealthIssues){
        selectDropdownOption(vitalityMentalHealthIssuesDropdown, mentalHealthIssues);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectBackPainInBackPainVitalityDropdownList
     '  Purpose:		  Select option in Back Pain dropdown list
     '  Param:            backPain - Back Pain option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectBackPainInBackPainVitalityDropdownList(String backPain){
        selectDropdownOption(vitalityBackPainDropdown, backPain);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectArthritisInArthritisVitalityDropdownList
     '  Purpose:		  Select option in Arthritis dropdown list
     '  Param:            arthritis - Arthritis option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectArthritisInArthritisVitalityDropdownList(String arthritis){
        selectDropdownOption(vitalityArthritisDropdown, arthritis);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectAdmissionInAdmissionToHospitalVitalityDropdownList
     '  Purpose:		  Select option in Admission to hospital dropdown list
     '  Param:            admissionToHospital - Admission to hospital option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectAdmissionInAdmissionToHospitalVitalityDropdownList(String admissionToHospital){
        selectDropdownOption(vitalityAdmissionDropdown, admissionToHospital);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOtherInOtherVitalityDropdownList
     '  Purpose:		  Select option in Other dropdown list
     '  Param:            other - Other option
     '  Updated History:
     /*********************************************************************************/
    public JourneyMedicalHistoryPage selectOtherInOtherVitalityDropdownList(String other){
        selectDropdownOption(vitalityOtherDropdown, other);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCloseButtonOnModalPopup
     '  Purpose:		  click on 'X' button in the top left of modal popup
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickCloseButtonOnModalPopup(){
        waitForVisibilityOfElementLocated(modalPopup);
        click(modalCloseButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddMedicalHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Medical Notes title
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickAddMedicalHelperTextIcon(){
        click(addMedicalNoteHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAddMedicalNoteButton
     '  Purpose:		  click on Add medical note button
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickOnAddMedicalNoteButton(){
        waitForElementToBeClickable(addMedicalNoteButton);
        click(addMedicalNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickMedicalHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Add Medical Notes popup title
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickMedicalHelperTextIcon(){
        click(medicalNoteHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectPersonWhomTheNoteRefers
     '  Purpose:		  Select Name of person whom the note refers in dropdown list
     '  Params:			  personWhomTheNoteRefers - Name of person whom that note refers
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectPersonWhomTheNoteRefers(String personWhomTheNoteRefers){
        selectDropdownOption(personWhomTheNoteRefersDropDown, personWhomTheNoteRefers);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterMedicalCondition
     '  Purpose:		  enter medical condition in Medical condition textbox
     '  Params:			  medicalCondition - Applicant's medical condition
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage enterMedicalCondition(String medicalCondition){
        clearAndSendKeys(medicalConditionTextbox, medicalCondition);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterMedicalNote
     '  Purpose:		  enter applicant's medical note in Note textbox
     '  Params:			  medicalNote - Applicant's medical note
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage enterMedicalNote(String medicalNote){
        clearAndSendKeys(noteTextarea, medicalNote);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddNoteButton
     '  Purpose:		  click on Add Note button at the bottom of the modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickAddNoteButton(){
        click(modalAddNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCancelButton
     '  Purpose:		  click on Cancel button at the bottom of the modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage clickCancelButton(){
        click(modalCancelButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectAnswerOfAXAQuestionOfPrimary
     '  Purpose:		  enter Primary's answer for AXA questions
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectAnswerOfAXAQuestionOfPrimary(TestContext context){
        ClientJourney data = context.getClientJourney();
        selectOptionOfHeartConditionAXAQuestion("Primary",data.getPrimaryAxaQuestionHeartCondition());
        selectOptionOfStrokeAXAQuestion("Primary",data.getPrimaryAxaQuestionStroke());
        selectOptionOfCancerAXAQuestion("Primary",data.getPrimaryAxaQuestionCancer());
        if (data.getPrimaryAxaQuestionCancer().equalsIgnoreCase("yes")){    //if answer of Axa question - Cancer is Yes: -> click Confirm on confirmation modal
            clickCloseButtonOnModalPopup();
        }
        selectOptionOfDiabetesAXAQuestion("Primary",data.getPrimaryAxaQuestionDiabetes());
        selectOptionOfMentalIllnessAXAQuestion("Primary",data.getPrimaryAxaQuestionMentalIllness());
        if (data.getPrimaryAxaQuestionMentalIllness().equalsIgnoreCase("yes")){ //if answer of Axa question - Mental illness is Yes: -> click Confirm on confirmation modal
            clickCloseButtonOnModalPopup();
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectAnswerOfAXAQuestionOfPartner
     '  Purpose:		  enter Partner's answer for AXA questions
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectAnswerOfAXAQuestionOfPartner(TestContext context){
        ClientJourney data = context.getClientJourney();
        selectOptionOfHeartConditionAXAQuestion("Partner",data.getPartnerAxaQuestionHeartCondition());
        selectOptionOfStrokeAXAQuestion("Partner",data.getPartnerAxaQuestionStroke());
        selectOptionOfCancerAXAQuestion("Partner",data.getPartnerAxaQuestionCancer());
        if (data.getPartnerAxaQuestionCancer().equalsIgnoreCase("yes")){    //if answer of Axa question - Cancer is Yes: -> click Confirm on confirmation modal
            clickCloseButtonOnModalPopup();
        }
        selectOptionOfDiabetesAXAQuestion("Partner",data.getPartnerAxaQuestionDiabetes());
        selectOptionOfMentalIllnessAXAQuestion("Partner",data.getPartnerAxaQuestionMentalIllness());
        if (data.getPartnerAxaQuestionMentalIllness().equalsIgnoreCase("yes")){ //if answer of Axa question - Mental illness is Yes: -> click Confirm on confirmation modal
            clickCloseButtonOnModalPopup();
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectAnswerOfAXAQuestionOfDependant
     '  Purpose:		  enter Dependant's answer for AXA questions
     '  Params:           context - test context shared with client journey's data
                          dependantIndex - Index of dependant
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectAnswerOfAXAQuestionOfDependant(TestContext context, int dependantIndex){
        ClientJourney data = context.getClientJourney();
        selectOptionOfHeartConditionAXAQuestion("Dependant",data.getDependantAxaQuestionHeartCondition(dependantIndex));
        selectOptionOfStrokeAXAQuestion("Dependant",data.getDependantAxaQuestionStroke(dependantIndex));
        selectOptionOfCancerAXAQuestion("Dependant",data.getDependantAxaQuestionCancer(dependantIndex));
        if (data.getDependantAxaQuestionCancer(dependantIndex).equalsIgnoreCase("yes")){    //if answer of Axa question - Cancer is Yes: -> click Confirm on confirmation modal
            clickCloseButtonOnModalPopup();
        }
        selectOptionOfDiabetesAXAQuestion("Dependant",data.getDependantAxaQuestionDiabetes(dependantIndex));
        selectOptionOfMentalIllnessAXAQuestion("Dependant",data.getDependantAxaQuestionMentalIllness(dependantIndex));
        if (data.getDependantAxaQuestionMentalIllness(dependantIndex).equalsIgnoreCase("yes")){ //if answer of Axa question - Mental illness is Yes: -> click Confirm on confirmation modal
            clickCloseButtonOnModalPopup();
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAnswerOfVitalityQuestion
     '  Purpose:		  enter client's answer for Vitality question
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage selectAnswerOfVitalityQuestion(TestContext context) {
        ClientJourney data = context.getClientJourney();
        selectOptionOfBeInsuredInLast3YearsVitalityQuestion(data.getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years());
        if(data.getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years().equalsIgnoreCase("Yes")){      //answer Vitality questions if
            selectCancerInCancerVitalityDropdownList(data.getPrimaryVitalityQuestionCancer());
            selectHeartConditionsInHeartConditionsVitalityDropdownList(data.getPrimaryVitalityQuestionHeartCondition());
            selectProstateInProstateVitalityDropdownList(data.getPrimaryVitalityQuestionProstate());
            selectDiabetesInDiabetesVitalityDropdownList(data.getPrimaryVitalityQuestionDiabetes());
            selectMentalHealthIssuesInMentalHealthIssuesVitalityDropdownList(data.getPrimaryVitalityQuestionMentalHealth());
            selectBackPainInBackPainVitalityDropdownList(data.getPrimaryVitalityQuestionBackPain());
            selectArthritisInArthritisVitalityDropdownList(data.getPrimaryVitalityQuestionArthritis());
            selectAdmissionInAdmissionToHospitalVitalityDropdownList(data.getPrimaryVitalityQuestionAdmissionToHospital());
            selectOtherInOtherVitalityDropdownList(data.getPrimaryVitalityQuestionOtherCondition());
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAllRequiredDataForMedicalNoteOfPrimary
     '  Purpose:		  enter all applicant's medical note in all required fields on Add Medical Note modal and Save
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage enterAllRequiredDataForMedicalNoteOfPrimary(TestContext context){
        ClientJourney data = context.getClientJourney();
        selectPersonWhomTheNoteRefers(context.clientJourneyContext.getPrimaryFirstName()+" "+context.clientJourneyContext.getPrimaryLastName());
        enterMedicalCondition(data.getPrimaryMedicalNote().get("medicalCondition"));
        enterMedicalNote(data.getPrimaryMedicalNote().get("medicalNotes"));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAllRequiredDataForMedicalNoteOfPartner
     '  Purpose:		  enter all applicant's medical note in all required fields on Add Medical Note modal and Save
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage enterAllRequiredDataForMedicalNoteOfPartner(TestContext context){
        ClientJourney data = context.getClientJourney();
        selectPersonWhomTheNoteRefers(context.clientJourneyContext.getPartnerApplicantName());
        enterMedicalCondition(data.getPartnerMedicalNote().get("medicalCondition"));
        enterMedicalNote(data.getPartnerMedicalNote().get("medicalNotes"));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAllRequiredDataForMedicalNoteOfDependant
     '  Purpose:		  enter all applicant's medical note in all required fields on Add Medical Note modal and Save
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyMedicalHistoryPage enterAllRequiredDataForMedicalNoteOfDependant(TestContext context, int dependantIndex){
        ClientJourney data = context.getClientJourney();
        selectPersonWhomTheNoteRefers(context.clientJourneyContext.getDependantApplicantName(dependantIndex));
        enterMedicalCondition(data.getDependantMedicalNote(dependantIndex).get("medicalCondition"));
        enterMedicalNote(data.getDependantMedicalNote(dependantIndex).get("medicalNotes"));
        return this;
    }
}
