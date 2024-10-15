package core.pages.Journey.Exeter;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.LocalDateTime;
import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyNewExeterQuestionsPage extends BasePage {
    ToggleButton toggleButton;

    private final By exeterQuestionsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='The Exeter Medical Questions']");

    private String answerButtonXpathLocator = "//span[text()='%s']/parent::div/following-sibling::div//button[@data-testid='answer_questions-button']";

    private String underwritingCompletedTextXpathLocator = "//span[text()='%s']/parent::div/following-sibling::div//span[text()='Questions Answered']";

    private final By ageTextbox = By.xpath("//input[@placeholder='Age']");

    private String toggleButtonOfSmokeOrUseNicotineProductsXpathLocator = "//label[contains(text(),'smoked')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfDiabetesXpathLocator = "//label[contains(text(),'Diabetes')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfTumourOrCancerXpathLocator = "//label[contains(text(),'tumour/cancer')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfHeartProblemXpathLocator = "//label[contains(text(),'Heart problems')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfStrokeOrTIAXpathLocator = "//label[contains(text(),'Stroke')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfCirculationProblemsXpathLocator = "//label[contains(text(),'Circulation problems')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfSurgeryBoneOrJointXpathLocator = "//label[contains(text(),'bone or joint')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfHIVHepatitisBOrCXpathLocator = "//label[contains(text(),'HIV')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfMultipleSclerosisOrEpilepsyXpathLocator = "//label[contains(text(),'Sclerosis or Epilepsy')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfStomachIntestineLiverGallBladderOrBowelXpathLocator = "//label[contains(text(),'Stomach')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfLikeMentalHealthCover1XpathLocator = "//label[contains(text(),'2.10')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfAnxietyDepressionStress1XpathLocator = "//label[contains(text(),'2.10.1')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfMigrainesXpathLocator = "//label[contains(text(),'Migraines')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfNervePainMuscleBoneOrJointXpathLocator = "//label[contains(text(),'Nerve pain')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfHighBloodPressureXpathLocator = "//label[contains(text(),'High blood pressure')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfKidneyBladderOrUrinaryXpathLocator = "//label[contains(text(),'urinary system')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfAsthmaBronchitisOrRespiratoryProblemsXpathLocator = "//label[contains(text(),'lung or respiratory problems')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfEczemaSkinCancersOrDermatitisXpathLocator = "//label[contains(text(),'eczema')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfEyesEarsNoseThroatXpathLocator = "//label[contains(text(),'eyes, ears, nose')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfHormonalProblemsXpathLocator = "//label[contains(text(),'hormonal problems')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfBloodDisordersXpathLocator = "//label[contains(text(),'anaemia')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfHerniaXpathLocator = "//label[contains(text(),'Hernia')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfMaleOrFemaleXpathLocator = "//label[contains(text(),'male or female')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfProstateConditionsXpathLocator = "//label[contains(text(),'prostate conditions')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfGynaecologicalDisorderXpathLocator = "//label[contains(text(),'gynaecological disorder')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfLikeMentalHealthCover2XpathLocator = "//label[contains(text(),'3.12')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfAnxietyDepressionStress2XpathLocator = "//label[contains(text(),'3.12.1')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfAnyMedicalConditionsReceiveTreatmentXpathLocator = "//label[contains(text(),'any medical conditions or symptoms for which you are receiving treatment')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfBeAdvisedToTakeMedicineXpathLocator = "//label[contains(text(),'been advised to take any medicines or drugs')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String detailsAnswerTextareaXpathLocator = "/parent::div/parent::div/following-sibling::div[1]//textarea";

    private final By saveAnswerModalButton = By.xpath("//a[@data-testid='answer_exeter_questions_modal-button']");

    public JourneyNewExeterQuestionsPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isExeterQuestionsPageDisplayed
     '  Purpose:          This function returns Exeter Questions page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Exeter Questions page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isExeterQuestionsPageDisplayed() {
        waitForVisibilityOfElementLocated(exeterQuestionsPageHeading);

        return (true);
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfApplicantRow
     '  Purpose:		  click on Answer Questions button of applicant's name row
     '  Param:            applicantName - Name of applicant
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage clickOnAnswerButtonOfApplicantRow(String applicantName){
        click(By.xpath(String.format(answerButtonXpathLocator,applicantName)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfPrimaryRow
     '  Purpose:		  click on Answer Questions button of primary row
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage clickOnAnswerButtonOfPrimaryRow(){
        click(By.xpath(String.format(answerButtonXpathLocator,"Primary")));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfPartnerRow
     '  Purpose:		  click on Answer Questions button of partner row
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage clickOnAnswerButtonOfPartnerRow(){
        click(By.xpath(String.format(answerButtonXpathLocator,"Partner")));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfDependantRow
     '  Purpose:		  click on Answer Questions button of dependant row
     '  Param:            dependantIndex - Index of dependant
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage clickOnAnswerButtonOfDependantRow(int dependantIndex){
        click(findElements("xpath",String.format(answerButtonXpathLocator,"Dependant")).get(dependantIndex));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnSaveAnswerButton
     '  Purpose:		  click on Save Answer button of Exeter question modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage clickOnSaveAnswerButton(){
        click(saveAnswerModalButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAgeOfApplicant
     '  Purpose:		  enter applicant's age in Age textbox
     '  Params:			  dateOfBirth - Applicant's date of birth
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage enterAgeOfApplicant(String dateOfBirth){
        LocalDateTime currentDateTime = DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay();       //Get current Date Time
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(dateOfBirth).atStartOfDay(),
                currentDateTime, "years");
        clearAndSendKeys(ageTextbox, String.valueOf(timePeriod));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSmokeOrUseNicotineProductsQuestion
     '  Purpose:          Select option Yes/No of smoke or use nicotine products Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfSmokeOrUseNicotineProductsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSmokeOrUseNicotineProductsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDiabetesQuestion
     '  Purpose:          Select option Yes/No of diabetes Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfDiabetesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfDiabetesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTumourOrCancerQuestion
     '  Purpose:          Select option Yes/No of tumour or cancer Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfTumourOrCancerQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTumourOrCancerXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHeartProblemQuestion
     '  Purpose:          Select option Yes/No of Heart problem Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfHeartProblemQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHeartProblemXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfStrokeOrTIAQuestion
     '  Purpose:          Select option Yes/No of Stroke or transient ischaemic attack (TIA) Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfStrokeOrTIAQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfStrokeOrTIAXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCirculationProblemsQuestion
     '  Purpose:          Select option Yes/No of circulation problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfCirculationProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCirculationProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSurgeryBoneOrJointQuestion
     '  Purpose:          Select option Yes/No of Surgery bone or joint condition Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfSurgeryBoneOrJointQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSurgeryBoneOrJointXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHIVHepatitisBOrCQuestion
     '  Purpose:          Select option Yes/No of HIV, hepatitis B or C Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfHIVHepatitisBOrCQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHIVHepatitisBOrCXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMultipleSclerosisOrEpilepsyQuestion
     '  Purpose:          Select option Yes/No of Multiple Sclerosis or Epilepsy Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfMultipleSclerosisOrEpilepsyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMultipleSclerosisOrEpilepsyXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfStomachIntestineLiverGallBladderOrBowelQuestion
     '  Purpose:          Select option Yes/No of Stomach, intestine, liver, gall bladder or bowel disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfStomachIntestineLiverGallBladderOrBowelQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfStomachIntestineLiverGallBladderOrBowelXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfLikeMentalHealthCover1Question
     '  Purpose:          Select option Yes/No of Would like Mental Health Cover 1 Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfLikeMentalHealthCover1Question(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfLikeMentalHealthCover1XpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnxietyDepressionStress1Question
     '  Purpose:          Select option Yes/No of Anxiety, depression, stress Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfAnxietyDepressionStress1Question(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnxietyDepressionStress1XpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMigrainesQuestion
     '  Purpose:          Select option Yes/No of migraines Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfMigrainesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMigrainesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfNervePainMuscleBoneOrJointQuestion
     '  Purpose:          Select option Yes/No of Nerve pain, muscle bone or joint Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfNervePainMuscleBoneOrJointQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfNervePainMuscleBoneOrJointXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHighBloodPressureQuestion
     '  Purpose:          Select option Yes/No of High blood pressure Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfHighBloodPressureQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHighBloodPressureXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfKidneyBladderOrUrinaryQuestion
     '  Purpose:          Select option Yes/No of Kidney, bladder or urinary Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfKidneyBladderOrUrinaryQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfKidneyBladderOrUrinaryXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAsthmaBronchitisOrRespiratoryProblemsQuestion
     '  Purpose:          Select option Yes/No of Asthma, bronchitis or any other lung or respiratory problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfAsthmaBronchitisOrRespiratoryProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAsthmaBronchitisOrRespiratoryProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSkinDiseaseQuestion
     '  Purpose:          Select option Yes/No of Eczema, skin cancers or dermatitis Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfSkinDiseaseQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfEczemaSkinCancersOrDermatitisXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfEyesEarsNoseThroatQuestion
     '  Purpose:          Select option Yes/No of Eyes, ears, nose, throat Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfEyesEarsNoseThroatQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfEyesEarsNoseThroatXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHormonalProblemsQuestion
     '  Purpose:          Select option Yes/No of Hormonal problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfHormonalProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHormonalProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfBloodDisordersQuestion
     '  Purpose:          Select option Yes/No of blood disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfBloodDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBloodDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHerniaQuestion
     '  Purpose:          Select option Yes/No of Hernia Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfHerniaQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHerniaXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMaleOrFemaleQuestion
     '  Purpose:          Select option Male/Female of male or female Question
     '  Param:            option - Male/Female
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfMaleOrFemaleQuestion(String option){
        click(findElement("xpath", toggleButtonOfMaleOrFemaleXpathLocator + "/button[contains(@data-testid,'toggle-option_"+option.toLowerCase()+"')]"));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfProstateConditionsQuestion
     '  Purpose:          Select option Yes/No of Any prostate conditions Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfProstateConditionsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfProstateConditionsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfGynaecologicalDisorderQuestion
     '  Purpose:          Select option Yes/No of Any gynaecological disorder or breast problem Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfGynaecologicalDisorderQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfGynaecologicalDisorderXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfLikeMentalHealthCover2Question
     '  Purpose:          Select option Yes/No of Would like Mental Health Cover 2 Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfLikeMentalHealthCover2Question(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfLikeMentalHealthCover2XpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnxietyDepressionStress1Question
     '  Purpose:          Select option Yes/No of Anxiety, depression, stress Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfAnxietyDepressionStress2Question(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnxietyDepressionStress2XpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyMedicalConditionsReceiveTreatmentQuestion
     '  Purpose:          Select option Yes/No of Do you have any medical conditions for which receiving treatment Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfAnyMedicalConditionsReceiveTreatmentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyMedicalConditionsReceiveTreatmentXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfBeenAdvisedToTakeMedicineQuestion
     '  Purpose:          Select option Yes/No of Have you been advised to take any medicines or drugs Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage selectOptionOfBeAdvisedToTakeMedicineQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBeAdvisedToTakeMedicineXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDetailsOfAnswer
     '  Purpose:          Enter answer details of the question to textarea below the question
     '  Param:            toggleButtonLocator - String of toggle button locator
                          details - details of answer
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage addDetailsOfAnswer(String toggleButtonLocator ,String details){
        clearAndSendKeys(findElement("xpath", toggleButtonLocator + detailsAnswerTextareaXpathLocator),details);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isUnderwritingCompletedTextDisplayedInApplicantRow
     '  Purpose:		  This function returns Underwriting Completed text in applicant row that it is DISPLAYED or NOT
     '  Param:            applicantName - Name of applicant
     '  Updated History:
    /*********************************************************************************/
    public boolean isUnderwritingCompletedTextDisplayedInApplicantRow(String applicantName){
        return isElementDisplayed(By.xpath(String.format(underwritingCompletedTextXpathLocator,applicantName)));
    }

    /*********************************************************************************
     '  Function Name:    isUnderwritingCompletedTextDisplayedInPrimaryRow
     '  Purpose:		  This function returns Underwriting Completed text in primary row that it is DISPLAYED or NOT
     '  Updated History:
    /*********************************************************************************/
    public boolean isUnderwritingCompletedTextDisplayedInPrimaryRow(){
        return isElementDisplayed(By.xpath(String.format(underwritingCompletedTextXpathLocator,"Primary")));
    }

    /*********************************************************************************
     '  Function Name:    isUnderwritingCompletedTextDisplayedInPartnerRow
     '  Purpose:		  This function returns Underwriting Completed text in partner row that it is DISPLAYED or NOT
     '  Updated History:
    /*********************************************************************************/
    public boolean isUnderwritingCompletedTextDisplayedInPartnerRow(){
        return isElementDisplayed(By.xpath(String.format(underwritingCompletedTextXpathLocator,"Partner")));
    }

    /*********************************************************************************
     '  Function Name:    isUnderwritingCompletedTextDisplayedInDependantRow
     '  Purpose:		  This function returns Underwriting Completed text in dependant row that it is DISPLAYED or NOT
     '  Updated History:
    /*********************************************************************************/
    public boolean isUnderwritingCompletedTextDisplayedInDependantRow(int dependantIndex){
        return isElementDisplayed(By.xpath("("+String.format(underwritingCompletedTextXpathLocator,"Dependant")+")["+(dependantIndex+1)+"]"));
    }

    /*********************************************************************************
     '  Function Name:    answerExeterQuestionsOfPrimary
     '  Purpose:		  Click Answer question button and answer all question on Exeter Questions page
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage answerExeterQuestionsOfPrimary(TestContext context){
        selectOptionOfSmokeOrUseNicotineProductsQuestion(context.getClientJourney().getPrimaryExeterQuestionSmoke());
        if (context.clientJourneyContext.getUnderwritingTypeShortName().equals("FMU")){
            enterAgeOfApplicant(context.getClientJourney().getPrimaryDateOfBirth());
            selectOptionOfDiabetesQuestion(context.getClientJourney().getPrimaryExeterQuestionDiabetes());
            if (context.getClientJourney().getPrimaryExeterQuestionDiabetes().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfDiabetesXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("diabetesNote"));
            }
            selectOptionOfTumourOrCancerQuestion(context.getClientJourney().getPrimaryExeterQuestionTumourOrCancer());
            if (context.getClientJourney().getPrimaryExeterQuestionTumourOrCancer().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfTumourOrCancerXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("tumourOrCancerNote"));
            }
            selectOptionOfHeartProblemQuestion(context.getClientJourney().getPrimaryExeterQuestionHeartProblem());
            if (context.getClientJourney().getPrimaryExeterQuestionHeartProblem().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHeartProblemXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("heartProblemNote"));
            }
            selectOptionOfStrokeOrTIAQuestion(context.getClientJourney().getPrimaryExeterQuestionStrokeOrTIA());
            if (context.getClientJourney().getPrimaryExeterQuestionStrokeOrTIA().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfStrokeOrTIAXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("strokeOrTIANote"));
            }
            selectOptionOfCirculationProblemsQuestion(context.getClientJourney().getPrimaryExeterQuestionCirculationProblems());
            if (context.getClientJourney().getPrimaryExeterQuestionCirculationProblems().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfCirculationProblemsXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("circulationProblemsNote"));
            }
            selectOptionOfSurgeryBoneOrJointQuestion(context.getClientJourney().getPrimaryExeterQuestionSurgeryBoneOrJoint());
            if (context.getClientJourney().getPrimaryExeterQuestionSurgeryBoneOrJoint().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfSurgeryBoneOrJointXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("surgeryBoneOrJointNote"));
            }
            selectOptionOfHIVHepatitisBOrCQuestion(context.getClientJourney().getPrimaryExeterQuestionHIVHepatitisBOrC());
            if (context.getClientJourney().getPrimaryExeterQuestionHIVHepatitisBOrC().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHIVHepatitisBOrCXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("hivHepatitisBOrCNote"));
            }
            selectOptionOfMultipleSclerosisOrEpilepsyQuestion(context.getClientJourney().getPrimaryExeterQuestionMultipleSclerosisOrEpilepsy());
            if (context.getClientJourney().getPrimaryExeterQuestionMultipleSclerosisOrEpilepsy().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfMultipleSclerosisOrEpilepsyXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("multipleSclerosisOrEpilepsyNote"));
            }
            selectOptionOfStomachIntestineLiverGallBladderOrBowelQuestion(context.getClientJourney().getPrimaryExeterQuestionStomachIntestineLiverGallBladderOrBowel());
            if (context.getClientJourney().getPrimaryExeterQuestionStomachIntestineLiverGallBladderOrBowel().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfStomachIntestineLiverGallBladderOrBowelXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("stomachIntestineLiverGallBladderOrBowelNote"));
            }
            selectOptionOfLikeMentalHealthCover1Question(context.getClientJourney().getPrimaryExeterQuestionLikeMentalHealthCover1());
            if (context.getClientJourney().getPrimaryExeterQuestionLikeMentalHealthCover1().equalsIgnoreCase("yes")){
                selectOptionOfAnxietyDepressionStress1Question(context.getClientJourney().getPrimaryExeterQuestionAnxietyDepressionStress1());
                if (context.getClientJourney().getPrimaryExeterQuestionAnxietyDepressionStress1().equalsIgnoreCase("yes")) {
                    addDetailsOfAnswer(toggleButtonOfLikeMentalHealthCover1XpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("anxietyDepressionStress1Note"));
                }
            }
            selectOptionOfMigrainesQuestion(context.getClientJourney().getPrimaryExeterQuestionMigraines());
            if (context.getClientJourney().getPrimaryExeterQuestionMigraines().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfMigrainesXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("migrainesNote"));
            }
            selectOptionOfNervePainMuscleBoneOrJointQuestion(context.getClientJourney().getPrimaryExeterQuestionNervePainMuscleBoneOrJoint());
            if (context.getClientJourney().getPrimaryExeterQuestionNervePainMuscleBoneOrJoint().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfNervePainMuscleBoneOrJointXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("nervePainMuscleBoneOrJointNote"));
            }
            selectOptionOfHighBloodPressureQuestion(context.getClientJourney().getPrimaryExeterQuestionHighBloodPressure());
            if (context.getClientJourney().getPrimaryExeterQuestionHighBloodPressure().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHighBloodPressureXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("highBloodPressureNote"));
            }
            selectOptionOfKidneyBladderOrUrinaryQuestion(context.getClientJourney().getPrimaryExeterQuestionKidneyBladderOrUrinary());
            if (context.getClientJourney().getPrimaryExeterQuestionKidneyBladderOrUrinary().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfKidneyBladderOrUrinaryXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("kidneyBladderOrUrinaryNote"));
            }
            selectOptionOfAsthmaBronchitisOrRespiratoryProblemsQuestion(context.getClientJourney().getPrimaryExeterQuestionAsthmaBronchitisOrRespiratoryProblems());
            if (context.getClientJourney().getPrimaryExeterQuestionAsthmaBronchitisOrRespiratoryProblems().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfAsthmaBronchitisOrRespiratoryProblemsXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("asthmaBronchitisOrRespiratoryProblemsNote"));
            }
            selectOptionOfSkinDiseaseQuestion(context.getClientJourney().getPrimaryExeterQuestionSkinDisease());
            if (context.getClientJourney().getPrimaryExeterQuestionSkinDisease().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfEczemaSkinCancersOrDermatitisXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("skinDiseaseNote"));
            }
            selectOptionOfEyesEarsNoseThroatQuestion(context.getClientJourney().getPrimaryExeterQuestionEyesEarsNoseThroat());
            if (context.getClientJourney().getPrimaryExeterQuestionEyesEarsNoseThroat().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfEyesEarsNoseThroatXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("eyesEarsNoseThroatNote"));
            }
            selectOptionOfHormonalProblemsQuestion(context.getClientJourney().getPrimaryExeterQuestionHormonalProblems());
            if (context.getClientJourney().getPrimaryExeterQuestionHormonalProblems().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHormonalProblemsXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("hormonalProblemsNote"));
            }
            selectOptionOfBloodDisordersQuestion(context.getClientJourney().getPrimaryExeterQuestionBloodDisorders());
            if (context.getClientJourney().getPrimaryExeterQuestionBloodDisorders().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfBloodDisordersXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("bloodDisordersNote"));
            }
            selectOptionOfHerniaQuestion(context.getClientJourney().getPrimaryExeterQuestionHernia());
            if (context.getClientJourney().getPrimaryExeterQuestionHernia().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHerniaXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("herniaNote"));
            }
            selectOptionOfMaleOrFemaleQuestion(context.getClientJourney().getPrimaryGenderAtBirth());
            if (context.getClientJourney().getPrimaryGenderAtBirth().equalsIgnoreCase("male")){
                selectOptionOfProstateConditionsQuestion(context.getClientJourney().getPrimaryExeterQuestionProstateConditionsOrGynaecologicalDisorder());
            } else {
                selectOptionOfGynaecologicalDisorderQuestion(context.getClientJourney().getPrimaryExeterQuestionProstateConditionsOrGynaecologicalDisorder());
                if (context.getClientJourney().getPrimaryExeterQuestionProstateConditionsOrGynaecologicalDisorder().equalsIgnoreCase("yes")){
                    addDetailsOfAnswer(toggleButtonOfGynaecologicalDisorderXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("prostateConditionsOrGynaecologicalDisorderNote"));
                }
            }
            selectOptionOfLikeMentalHealthCover2Question(context.getClientJourney().getPrimaryExeterQuestionLikeMentalHealthCover2());
            if (context.getClientJourney().getPrimaryExeterQuestionLikeMentalHealthCover2().equalsIgnoreCase("yes")){
                selectOptionOfAnxietyDepressionStress2Question(context.getClientJourney().getPrimaryExeterQuestionAnxietyDepressionStress2());
                if (context.getClientJourney().getPrimaryExeterQuestionAnxietyDepressionStress2().equalsIgnoreCase("yes")) {
                    addDetailsOfAnswer(toggleButtonOfLikeMentalHealthCover2XpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("anxietyDepressionStress2Note"));
                }
            }
            selectOptionOfAnyMedicalConditionsReceiveTreatmentQuestion(context.getClientJourney().getPrimaryExeterQuestionAnyMedicalConditionsReceiveTreatment());
            if (context.getClientJourney().getPrimaryExeterQuestionAnyMedicalConditionsReceiveTreatment().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfAnyMedicalConditionsReceiveTreatmentXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("anyMedicalConditionsReceiveTreatmentNote"));
            }
            selectOptionOfBeAdvisedToTakeMedicineQuestion(context.getClientJourney().getPrimaryExeterQuestionBeAdvisedToTakeMedicine());
            if (context.getClientJourney().getPrimaryExeterQuestionBeAdvisedToTakeMedicine().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfBeAdvisedToTakeMedicineXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("beAdvisedToTakeMedicineNote"));
            }
        }
        clickOnSaveAnswerButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    answerExeterQuestionsOfPartner
     '  Purpose:		  Click Answer question button and answer all question on Exeter Questions page
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage answerExeterQuestionsOfPartner(TestContext context){
        selectOptionOfSmokeOrUseNicotineProductsQuestion(context.getClientJourney().getPartnerExeterQuestionSmoke());
        if (context.clientJourneyContext.getUnderwritingTypeShortName().equals("FMU")){
            enterAgeOfApplicant(context.getClientJourney().getPartnerDateOfBirth());
            selectOptionOfDiabetesQuestion(context.getClientJourney().getPartnerExeterQuestionDiabetes());
            if (context.getClientJourney().getPartnerExeterQuestionDiabetes().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfDiabetesXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("diabetesNote"));
            }
            selectOptionOfTumourOrCancerQuestion(context.getClientJourney().getPartnerExeterQuestionTumourOrCancer());
            if (context.getClientJourney().getPartnerExeterQuestionTumourOrCancer().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfTumourOrCancerXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("tumourOrCancerNote"));
            }
            selectOptionOfHeartProblemQuestion(context.getClientJourney().getPartnerExeterQuestionHeartProblem());
            if (context.getClientJourney().getPartnerExeterQuestionHeartProblem().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHeartProblemXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("heartProblemNote"));
            }
            selectOptionOfStrokeOrTIAQuestion(context.getClientJourney().getPartnerExeterQuestionStrokeOrTIA());
            if (context.getClientJourney().getPartnerExeterQuestionStrokeOrTIA().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfStrokeOrTIAXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("strokeOrTIANote"));
            }
            selectOptionOfCirculationProblemsQuestion(context.getClientJourney().getPartnerExeterQuestionCirculationProblems());
            if (context.getClientJourney().getPartnerExeterQuestionCirculationProblems().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfCirculationProblemsXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("circulationProblemsNote"));
            }
            selectOptionOfSurgeryBoneOrJointQuestion(context.getClientJourney().getPartnerExeterQuestionSurgeryBoneOrJoint());
            if (context.getClientJourney().getPartnerExeterQuestionSurgeryBoneOrJoint().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfSurgeryBoneOrJointXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("surgeryBoneOrJointNote"));
            }
            selectOptionOfHIVHepatitisBOrCQuestion(context.getClientJourney().getPartnerExeterQuestionHIVHepatitisBOrC());
            if (context.getClientJourney().getPartnerExeterQuestionHIVHepatitisBOrC().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHIVHepatitisBOrCXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("hivHepatitisBOrCNote"));
            }
            selectOptionOfMultipleSclerosisOrEpilepsyQuestion(context.getClientJourney().getPartnerExeterQuestionMultipleSclerosisOrEpilepsy());
            if (context.getClientJourney().getPartnerExeterQuestionMultipleSclerosisOrEpilepsy().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfMultipleSclerosisOrEpilepsyXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("multipleSclerosisOrEpilepsyNote"));
            }
            selectOptionOfStomachIntestineLiverGallBladderOrBowelQuestion(context.getClientJourney().getPartnerExeterQuestionStomachIntestineLiverGallBladderOrBowel());
            if (context.getClientJourney().getPartnerExeterQuestionStomachIntestineLiverGallBladderOrBowel().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfStomachIntestineLiverGallBladderOrBowelXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("stomachIntestineLiverGallBladderOrBowelNote"));
            }
            selectOptionOfLikeMentalHealthCover1Question(context.getClientJourney().getPartnerExeterQuestionLikeMentalHealthCover1());
            if (context.getClientJourney().getPartnerExeterQuestionLikeMentalHealthCover1().equalsIgnoreCase("yes")){
                selectOptionOfAnxietyDepressionStress1Question(context.getClientJourney().getPartnerExeterQuestionAnxietyDepressionStress1());
                if (context.getClientJourney().getPartnerExeterQuestionAnxietyDepressionStress1().equalsIgnoreCase("yes")) {
                    addDetailsOfAnswer(toggleButtonOfLikeMentalHealthCover1XpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("anxietyDepressionStress1Note"));
                }
            }
            selectOptionOfMigrainesQuestion(context.getClientJourney().getPartnerExeterQuestionMigraines());
            if (context.getClientJourney().getPartnerExeterQuestionMigraines().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfMigrainesXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("migrainesNote"));
            }
            selectOptionOfNervePainMuscleBoneOrJointQuestion(context.getClientJourney().getPartnerExeterQuestionNervePainMuscleBoneOrJoint());
            if (context.getClientJourney().getPartnerExeterQuestionNervePainMuscleBoneOrJoint().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfNervePainMuscleBoneOrJointXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("nervePainMuscleBoneOrJointNote"));
            }
            selectOptionOfHighBloodPressureQuestion(context.getClientJourney().getPartnerExeterQuestionHighBloodPressure());
            if (context.getClientJourney().getPartnerExeterQuestionHighBloodPressure().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHighBloodPressureXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("highBloodPressureNote"));
            }
            selectOptionOfKidneyBladderOrUrinaryQuestion(context.getClientJourney().getPartnerExeterQuestionKidneyBladderOrUrinary());
            if (context.getClientJourney().getPartnerExeterQuestionKidneyBladderOrUrinary().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfKidneyBladderOrUrinaryXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("kidneyBladderOrUrinaryNote"));
            }
            selectOptionOfAsthmaBronchitisOrRespiratoryProblemsQuestion(context.getClientJourney().getPartnerExeterQuestionAsthmaBronchitisOrRespiratoryProblems());
            if (context.getClientJourney().getPartnerExeterQuestionAsthmaBronchitisOrRespiratoryProblems().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfAsthmaBronchitisOrRespiratoryProblemsXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("asthmaBronchitisOrRespiratoryProblemsNote"));
            }
            selectOptionOfSkinDiseaseQuestion(context.getClientJourney().getPartnerExeterQuestionSkinDisease());
            if (context.getClientJourney().getPartnerExeterQuestionSkinDisease().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfEczemaSkinCancersOrDermatitisXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("skinDiseaseNote"));
            }
            selectOptionOfEyesEarsNoseThroatQuestion(context.getClientJourney().getPartnerExeterQuestionEyesEarsNoseThroat());
            if (context.getClientJourney().getPartnerExeterQuestionEyesEarsNoseThroat().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfEyesEarsNoseThroatXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("eyesEarsNoseThroatNote"));
            }
            selectOptionOfHormonalProblemsQuestion(context.getClientJourney().getPartnerExeterQuestionHormonalProblems());
            if (context.getClientJourney().getPartnerExeterQuestionHormonalProblems().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHormonalProblemsXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("hormonalProblemsNote"));
            }
            selectOptionOfBloodDisordersQuestion(context.getClientJourney().getPartnerExeterQuestionBloodDisorders());
            if (context.getClientJourney().getPartnerExeterQuestionBloodDisorders().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfBloodDisordersXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("bloodDisordersNote"));
            }
            selectOptionOfHerniaQuestion(context.getClientJourney().getPartnerExeterQuestionHernia());
            if (context.getClientJourney().getPartnerExeterQuestionHernia().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHerniaXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("herniaNote"));
            }
            selectOptionOfMaleOrFemaleQuestion(context.getClientJourney().getPartnerGenderAtBirth());
            if (context.getClientJourney().getPartnerGenderAtBirth().equalsIgnoreCase("male")){
                selectOptionOfProstateConditionsQuestion(context.getClientJourney().getPartnerExeterQuestionProstateConditionsOrGynaecologicalDisorder());
            } else {
                selectOptionOfGynaecologicalDisorderQuestion(context.getClientJourney().getPartnerExeterQuestionProstateConditionsOrGynaecologicalDisorder());
                if (context.getClientJourney().getPartnerExeterQuestionProstateConditionsOrGynaecologicalDisorder().equalsIgnoreCase("yes")){
                    addDetailsOfAnswer(toggleButtonOfGynaecologicalDisorderXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("prostateConditionsOrGynaecologicalDisorderNote"));
                }
            }
            selectOptionOfLikeMentalHealthCover2Question(context.getClientJourney().getPartnerExeterQuestionLikeMentalHealthCover2());
            if (context.getClientJourney().getPartnerExeterQuestionLikeMentalHealthCover2().equalsIgnoreCase("yes")){
                selectOptionOfAnxietyDepressionStress2Question(context.getClientJourney().getPartnerExeterQuestionAnxietyDepressionStress2());
                if (context.getClientJourney().getPartnerExeterQuestionAnxietyDepressionStress2().equalsIgnoreCase("yes")) {
                    addDetailsOfAnswer(toggleButtonOfLikeMentalHealthCover2XpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("anxietyDepressionStress2Note"));
                }
            }
            selectOptionOfAnyMedicalConditionsReceiveTreatmentQuestion(context.getClientJourney().getPartnerExeterQuestionAnyMedicalConditionsReceiveTreatment());
            if (context.getClientJourney().getPartnerExeterQuestionAnyMedicalConditionsReceiveTreatment().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfAnyMedicalConditionsReceiveTreatmentXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("anyMedicalConditionsReceiveTreatmentNote"));
            }
            selectOptionOfBeAdvisedToTakeMedicineQuestion(context.getClientJourney().getPartnerExeterQuestionBeAdvisedToTakeMedicine());
            if (context.getClientJourney().getPartnerExeterQuestionBeAdvisedToTakeMedicine().equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfBeAdvisedToTakeMedicineXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("beAdvisedToTakeMedicineNote"));
            }
        }
        clickOnSaveAnswerButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    answerExeterQuestionsOfDependant
     '  Purpose:		  Click Answer question button and answer all question on Exeter Questions page
     '  Params:           context - test context shared with client journey's data
                          dependantIndex - dependants's ordinal index
     '  Updated History:
    /*********************************************************************************/
    public JourneyNewExeterQuestionsPage answerExeterQuestionsOfDependant(TestContext context, int dependantIndex){
        selectOptionOfSmokeOrUseNicotineProductsQuestion(context.getClientJourney().getDependantExeterQuestionSmoke(dependantIndex));
        if (context.clientJourneyContext.getUnderwritingTypeShortName().equals("FMU")){
            enterAgeOfApplicant(context.getClientJourney().getDependantDateOfBirth(dependantIndex));
            selectOptionOfDiabetesQuestion(context.getClientJourney().getDependantExeterQuestionDiabetes(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionDiabetes(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfDiabetesXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("diabetesNote"));
            }
            selectOptionOfTumourOrCancerQuestion(context.getClientJourney().getDependantExeterQuestionTumourOrCancer(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionTumourOrCancer(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfTumourOrCancerXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("tumourOrCancerNote"));
            }
            selectOptionOfHeartProblemQuestion(context.getClientJourney().getDependantExeterQuestionHeartProblem(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionHeartProblem(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHeartProblemXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("heartProblemNote"));
            }
            selectOptionOfStrokeOrTIAQuestion(context.getClientJourney().getDependantExeterQuestionStrokeOrTIA(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionStrokeOrTIA(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfStrokeOrTIAXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("strokeOrTIANote"));
            }
            selectOptionOfCirculationProblemsQuestion(context.getClientJourney().getDependantExeterQuestionCirculationProblems(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionCirculationProblems(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfCirculationProblemsXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("circulationProblemsNote"));
            }
            selectOptionOfSurgeryBoneOrJointQuestion(context.getClientJourney().getDependantExeterQuestionSurgeryBoneOrJoint(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionSurgeryBoneOrJoint(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfSurgeryBoneOrJointXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("surgeryBoneOrJointNote"));
            }
            selectOptionOfHIVHepatitisBOrCQuestion(context.getClientJourney().getDependantExeterQuestionHIVHepatitisBOrC(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionHIVHepatitisBOrC(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHIVHepatitisBOrCXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("hivHepatitisBOrCNote"));
            }
            selectOptionOfMultipleSclerosisOrEpilepsyQuestion(context.getClientJourney().getDependantExeterQuestionMultipleSclerosisOrEpilepsy(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionMultipleSclerosisOrEpilepsy(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfMultipleSclerosisOrEpilepsyXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("multipleSclerosisOrEpilepsyNote"));
            }
            selectOptionOfStomachIntestineLiverGallBladderOrBowelQuestion(context.getClientJourney().getDependantExeterQuestionStomachIntestineLiverGallBladderOrBowel(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionStomachIntestineLiverGallBladderOrBowel(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfStomachIntestineLiverGallBladderOrBowelXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("stomachIntestineLiverGallBladderOrBowelNote"));
            }
            selectOptionOfLikeMentalHealthCover1Question(context.getClientJourney().getDependantExeterQuestionLikeMentalHealthCover1(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionLikeMentalHealthCover1(dependantIndex).equalsIgnoreCase("yes")){
                selectOptionOfAnxietyDepressionStress1Question(context.getClientJourney().getDependantExeterQuestionAnxietyDepressionStress1(dependantIndex));
                if (context.getClientJourney().getDependantExeterQuestionAnxietyDepressionStress1(dependantIndex).equalsIgnoreCase("yes")) {
                    addDetailsOfAnswer(toggleButtonOfLikeMentalHealthCover1XpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("anxietyDepressionStress1Note"));
                }
            }
            selectOptionOfMigrainesQuestion(context.getClientJourney().getDependantExeterQuestionMigraines(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionMigraines(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfMigrainesXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("migrainesNote"));
            }
            selectOptionOfNervePainMuscleBoneOrJointQuestion(context.getClientJourney().getDependantExeterQuestionNervePainMuscleBoneOrJoint(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionNervePainMuscleBoneOrJoint(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfNervePainMuscleBoneOrJointXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("nervePainMuscleBoneOrJointNote"));
            }
            selectOptionOfHighBloodPressureQuestion(context.getClientJourney().getDependantExeterQuestionHighBloodPressure(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionHighBloodPressure(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHighBloodPressureXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("highBloodPressureNote"));
            }
            selectOptionOfKidneyBladderOrUrinaryQuestion(context.getClientJourney().getDependantExeterQuestionKidneyBladderOrUrinary(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionKidneyBladderOrUrinary(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfKidneyBladderOrUrinaryXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("kidneyBladderOrUrinaryNote"));
            }
            selectOptionOfAsthmaBronchitisOrRespiratoryProblemsQuestion(context.getClientJourney().getDependantExeterQuestionAsthmaBronchitisOrRespiratoryProblems(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionAsthmaBronchitisOrRespiratoryProblems(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfAsthmaBronchitisOrRespiratoryProblemsXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("asthmaBronchitisOrRespiratoryProblemsNote"));
            }
            selectOptionOfSkinDiseaseQuestion(context.getClientJourney().getDependantExeterQuestionSkinDisease(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionSkinDisease(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfEczemaSkinCancersOrDermatitisXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("skinDiseaseNote"));
            }
            selectOptionOfEyesEarsNoseThroatQuestion(context.getClientJourney().getDependantExeterQuestionEyesEarsNoseThroat(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionEyesEarsNoseThroat(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfEyesEarsNoseThroatXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("eyesEarsNoseThroatNote"));
            }
            selectOptionOfHormonalProblemsQuestion(context.getClientJourney().getDependantExeterQuestionHormonalProblems(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionHormonalProblems(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHormonalProblemsXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("hormonalProblemsNote"));
            }
            selectOptionOfBloodDisordersQuestion(context.getClientJourney().getDependantExeterQuestionBloodDisorders(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionBloodDisorders(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfBloodDisordersXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("bloodDisordersNote"));
            }
            selectOptionOfHerniaQuestion(context.getClientJourney().getDependantExeterQuestionHernia(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionHernia(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfHerniaXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("herniaNote"));
            }
            selectOptionOfMaleOrFemaleQuestion(context.getClientJourney().getDependantGenderAtBirth(dependantIndex));
            if (context.getClientJourney().getDependantGenderAtBirth(dependantIndex).equalsIgnoreCase("male")){
                selectOptionOfProstateConditionsQuestion(context.getClientJourney().getDependantExeterQuestionProstateConditionsOrGynaecologicalDisorder(dependantIndex));
            } else {
                selectOptionOfGynaecologicalDisorderQuestion(context.getClientJourney().getDependantExeterQuestionProstateConditionsOrGynaecologicalDisorder(dependantIndex));
                if (context.getClientJourney().getDependantExeterQuestionProstateConditionsOrGynaecologicalDisorder(dependantIndex).equalsIgnoreCase("yes")){
                    addDetailsOfAnswer(toggleButtonOfGynaecologicalDisorderXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("prostateConditionsOrGynaecologicalDisorderNote"));
                }
            }
            selectOptionOfLikeMentalHealthCover2Question(context.getClientJourney().getDependantExeterQuestionLikeMentalHealthCover2(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionLikeMentalHealthCover2(dependantIndex).equalsIgnoreCase("yes")){
                selectOptionOfAnxietyDepressionStress2Question(context.getClientJourney().getDependantExeterQuestionAnxietyDepressionStress2(dependantIndex));
                if (context.getClientJourney().getDependantExeterQuestionAnxietyDepressionStress2(dependantIndex).equalsIgnoreCase("yes")) {
                    addDetailsOfAnswer(toggleButtonOfLikeMentalHealthCover2XpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("anxietyDepressionStress2Note"));
                }
            }
            selectOptionOfAnyMedicalConditionsReceiveTreatmentQuestion(context.getClientJourney().getDependantExeterQuestionAnyMedicalConditionsReceiveTreatment(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionAnyMedicalConditionsReceiveTreatment(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfAnyMedicalConditionsReceiveTreatmentXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("anyMedicalConditionsReceiveTreatmentNote"));
            }
            selectOptionOfBeAdvisedToTakeMedicineQuestion(context.getClientJourney().getDependantExeterQuestionBeAdvisedToTakeMedicine(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionBeAdvisedToTakeMedicine(dependantIndex).equalsIgnoreCase("yes")){
                addDetailsOfAnswer(toggleButtonOfBeAdvisedToTakeMedicineXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("beAdvisedToTakeMedicineNote"));
            }
        }
        clickOnSaveAnswerButton();
        return this;
    }
}
