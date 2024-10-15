package core.pages.Journey.Exeter;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneySwitchExeterQuestionsPage extends BasePage {
    ToggleButton toggleButton;

    private final By exeterQuestionsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='The Exeter Medical Questions']");

    private String answerButtonXpathLocator = "//span[text()='%s']/parent::div/following-sibling::div//button[@data-testid='answer_questions-button']";

    private String underwritingCompletedTextXpathLocator = "//span[text()='%s']/parent::div/following-sibling::div//span[text()='Questions Answered']";
    private String toggleButtonOfSmokeOrUseNicotineProductsXpathLocator = "//label[contains(text(),'smoked')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfConsultationsInvestigationsTreatmentPlannedXpathLocator = "//label[contains(text(),'consultations, investigations or treatment')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfConsultationsInvestigationsSymptomsXpathLocator = "//label[contains(text(),'consultations, investigations, symptoms')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfHeartConditionXpathLocator = "//label[contains(text(),'Heart')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfCancerXpathLocator = "//label[contains(text(),'Cancer')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfStrokeOrTIAXpathLocator = "//label[contains(text(),'Stroke')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfMentalHealthCoverXpathLocator = "//label[contains(text(),'Mental Health Cover')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfAnxietyDepressionStressXpathLocator = "//label[contains(text(),'Anxiety, depression, stress')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfJointReplacementXpathLocator = "//label[contains(text(),'Joint replacement')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String toggleButtonOfDiabetesXpathLocator = "//label[contains(text(),'Diabetes')]/parent::div/following-sibling::div[contains(@data-testid,'toggle-options')]";
    private String detailsAnswerTextareaXpathLocator = "/parent::div/parent::div/following-sibling::div[1]//textarea";

    private final By saveAnswerModalButton = By.xpath("//a[@data-testid='answer_exeter_questions_modal-button']");

    public JourneySwitchExeterQuestionsPage(WebDriver driver){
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
    public JourneySwitchExeterQuestionsPage clickOnAnswerButtonOfApplicantRow(String applicantName){
        click(findElement("xpath",String.format(answerButtonXpathLocator,applicantName)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfPrimaryRow
     '  Purpose:		  click on Answer Questions button of primary row
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage clickOnAnswerButtonOfPrimaryRow(){
        click(findElement("xpath",String.format(answerButtonXpathLocator,"Primary")));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfPartnerRow
     '  Purpose:		  click on Answer Questions button of partner row
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage clickOnAnswerButtonOfPartnerRow(){
        click(findElement("xpath",String.format(answerButtonXpathLocator,"Partner")));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAnswerButtonOfDependantRow
     '  Purpose:		  click on Answer Questions button of dependant row
     '  Param:            dependantIndex - Index of dependant
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage clickOnAnswerButtonOfDependantRow(int dependantIndex){
        click(findElements("xpath",String.format(answerButtonXpathLocator,"Dependant")).get(dependantIndex));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnSaveAnswerButton
     '  Purpose:		  click on Save Answer button of Exeter question modal
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage clickOnSaveAnswerButton(){
        click(saveAnswerModalButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSmokeOrUseNicotineProductsQuestion
     '  Purpose:          Select option Yes/No of smoke or use nicotine products Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfSmokeOrUseNicotineProductsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSmokeOrUseNicotineProductsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfConsultationsInvestigationsTreatmentPlannedQuestion
     '  Purpose:          Select option Yes/No of consultations, investigations or treatment planned or pending Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfConsultationsInvestigationsTreatmentPlannedQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfConsultationsInvestigationsTreatmentPlannedXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfConsultationsInvestigationsSymptomsQuestion
     '  Purpose:          Select option Yes/No of consultations, investigations, symptoms Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfConsultationsInvestigationsSymptomsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfConsultationsInvestigationsSymptomsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHeartConditionQuestion
     '  Purpose:          Select option Yes/No of Heart condition Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfHeartConditionQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHeartConditionXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCancerQuestion
     '  Purpose:          Select option Yes/No of Cancer Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfCancerQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCancerXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfStrokeOrTIAQuestion
     '  Purpose:          Select option Yes/No of Stroke or TIA Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfStrokeOrTIAQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfStrokeOrTIAXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMentalHealthCoverQuestion
     '  Purpose:          Select option Yes/No of Mental Health Cover Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfMentalHealthCoverQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMentalHealthCoverXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnxietyDepressionStressQuestion
     '  Purpose:          Select option Yes/No of Anxiety, depression, stress Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfAnxietyDepressionStressQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnxietyDepressionStressXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfJointReplacementQuestion
     '  Purpose:          Select option Yes/No of Joint replacement Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfJointReplacementQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfJointReplacementXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDiabetesQuestion
     '  Purpose:          Select option Yes/No of Diabetes Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage selectOptionOfDiabetesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfDiabetesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDetailsOfAnswer
     '  Purpose:          Enter answer details of the question to textarea below the question
     '  Param:            toggleButtonLocator - String of toggle button locator
                          details - details of answer
     '  Updated History:
    /*********************************************************************************/
    public JourneySwitchExeterQuestionsPage addDetailsOfAnswer(String toggleButtonLocator ,String details){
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
    public JourneySwitchExeterQuestionsPage answerExeterQuestionsOfPrimary(TestContext context){
        selectOptionOfSmokeOrUseNicotineProductsQuestion(context.getClientJourney().getPrimaryExeterQuestionSmoke());
        selectOptionOfConsultationsInvestigationsTreatmentPlannedQuestion(context.getClientJourney().getPrimaryExeterQuestionConsultationsInvestigationsTreatmentPlanned());
        if (context.getClientJourney().getPrimaryExeterQuestionConsultationsInvestigationsTreatmentPlanned().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfConsultationsInvestigationsTreatmentPlannedXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("consultationsInvestigationsTreatmentNote"));
        }
        selectOptionOfConsultationsInvestigationsSymptomsQuestion(context.getClientJourney().getPrimaryExeterQuestionConsultationsInvestigationsSymptoms());
        if (context.getClientJourney().getPrimaryExeterQuestionConsultationsInvestigationsSymptoms().equalsIgnoreCase("yes")){
            if (context.clientJourneyContext.getUnderwritingTypeShortName().equals("FMU")){
                addDetailsOfAnswer(toggleButtonOfConsultationsInvestigationsSymptomsXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("consultationsInvestigationsSymptomsNote"));
            }
        }
        selectOptionOfHeartConditionQuestion(context.getClientJourney().getPrimaryExeterQuestionHeartProblem());
        if (context.getClientJourney().getPrimaryExeterQuestionHeartProblem().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfHeartConditionXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("heartProblemNote"));
        }
        selectOptionOfCancerQuestion(context.getClientJourney().getPrimaryExeterQuestionCancer());
        if (context.getClientJourney().getPrimaryExeterQuestionCancer().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfCancerXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("cancerNote"));
        }
        selectOptionOfStrokeOrTIAQuestion(context.getClientJourney().getPrimaryExeterQuestionStrokeOrTIA());
        if (context.getClientJourney().getPrimaryExeterQuestionStrokeOrTIA().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfStrokeOrTIAXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("strokeOrTIANote"));
        }
        selectOptionOfMentalHealthCoverQuestion(context.getClientJourney().getPrimaryExeterQuestionMentalHealthCover());
        if (context.getClientJourney().getPrimaryExeterQuestionMentalHealthCover().equalsIgnoreCase("yes")){
            selectOptionOfAnxietyDepressionStressQuestion(context.getClientJourney().getPrimaryExeterQuestionAnxietyDepressionStress());
            if (context.getClientJourney().getPrimaryExeterQuestionAnxietyDepressionStress().equalsIgnoreCase("yes")) {
                addDetailsOfAnswer(toggleButtonOfAnxietyDepressionStressXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("anxietyDepressionStressNote"));
            }
        }
        selectOptionOfJointReplacementQuestion(context.getClientJourney().getPrimaryExeterQuestionJointReplacement());
        if (context.getClientJourney().getPrimaryExeterQuestionJointReplacement().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfJointReplacementXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("jointReplacementNote"));
        }
        selectOptionOfDiabetesQuestion(context.getClientJourney().getPrimaryExeterQuestionDiabetes());
        if (context.getClientJourney().getPrimaryExeterQuestionDiabetes().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfDiabetesXpathLocator, context.getClientJourney().getPrimaryExeterQuestion().get("diabetesNote"));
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
    public JourneySwitchExeterQuestionsPage answerExeterQuestionsOfPartner(TestContext context){
        selectOptionOfSmokeOrUseNicotineProductsQuestion(context.getClientJourney().getPartnerExeterQuestionSmoke());
        selectOptionOfConsultationsInvestigationsTreatmentPlannedQuestion(context.getClientJourney().getPartnerExeterQuestionConsultationsInvestigationsTreatmentPlanned());
        if (context.getClientJourney().getPartnerExeterQuestionConsultationsInvestigationsTreatmentPlanned().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfConsultationsInvestigationsTreatmentPlannedXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("consultationsInvestigationsTreatmentNote"));
        }
        selectOptionOfConsultationsInvestigationsSymptomsQuestion(context.getClientJourney().getPartnerExeterQuestionConsultationsInvestigationsSymptoms());
        if (context.getClientJourney().getPartnerExeterQuestionConsultationsInvestigationsSymptoms().equalsIgnoreCase("yes")){
            if (context.clientJourneyContext.getUnderwritingTypeShortName().equals("FMU")) {
                addDetailsOfAnswer(toggleButtonOfConsultationsInvestigationsSymptomsXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("consultationsInvestigationsSymptomsNote"));
            }
        }
        selectOptionOfHeartConditionQuestion(context.getClientJourney().getPartnerExeterQuestionHeartProblem());
        if (context.getClientJourney().getPartnerExeterQuestionHeartProblem().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfHeartConditionXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("heartProblemNote"));
        }
        selectOptionOfCancerQuestion(context.getClientJourney().getPartnerExeterQuestionCancer());
        if (context.getClientJourney().getPartnerExeterQuestionCancer().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfCancerXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("cancerNote"));
        }
        selectOptionOfStrokeOrTIAQuestion(context.getClientJourney().getPartnerExeterQuestionStrokeOrTIA());
        if (context.getClientJourney().getPartnerExeterQuestionStrokeOrTIA().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfStrokeOrTIAXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("strokeOrTIANote"));
        }
        selectOptionOfMentalHealthCoverQuestion(context.getClientJourney().getPartnerExeterQuestionMentalHealthCover());
        if (context.getClientJourney().getPartnerExeterQuestionMentalHealthCover().equalsIgnoreCase("yes")){
            selectOptionOfAnxietyDepressionStressQuestion(context.getClientJourney().getPartnerExeterQuestionAnxietyDepressionStress());
            if (context.getClientJourney().getPartnerExeterQuestionAnxietyDepressionStress().equalsIgnoreCase("yes")) {
                addDetailsOfAnswer(toggleButtonOfAnxietyDepressionStressXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("anxietyDepressionStressNote"));
            }
        }
        selectOptionOfJointReplacementQuestion(context.getClientJourney().getPartnerExeterQuestionJointReplacement());
        if (context.getClientJourney().getPartnerExeterQuestionJointReplacement().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfJointReplacementXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("jointReplacementNote"));
        }
        selectOptionOfDiabetesQuestion(context.getClientJourney().getPartnerExeterQuestionDiabetes());
        if (context.getClientJourney().getPartnerExeterQuestionDiabetes().equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfDiabetesXpathLocator, context.getClientJourney().getPartnerExeterQuestion().get("diabetesNote"));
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
    public JourneySwitchExeterQuestionsPage answerExeterQuestionsOfDependant(TestContext context, int dependantIndex){
        selectOptionOfSmokeOrUseNicotineProductsQuestion(context.getClientJourney().getDependantExeterQuestionSmoke(dependantIndex));
        selectOptionOfConsultationsInvestigationsTreatmentPlannedQuestion(context.getClientJourney().getDependantExeterQuestionConsultationsInvestigationsTreatmentPlanned(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionConsultationsInvestigationsTreatmentPlanned(dependantIndex).equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfConsultationsInvestigationsTreatmentPlannedXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("consultationsInvestigationsTreatmentNote"));
        }
        selectOptionOfConsultationsInvestigationsSymptomsQuestion(context.getClientJourney().getDependantExeterQuestionConsultationsInvestigationsSymptoms(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionConsultationsInvestigationsSymptoms(dependantIndex).equalsIgnoreCase("yes")) {
            if (context.clientJourneyContext.getUnderwritingTypeShortName().equals("FMU")){
                addDetailsOfAnswer(toggleButtonOfConsultationsInvestigationsSymptomsXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("consultationsInvestigationsSymptomsNote"));
            }
        }
        selectOptionOfHeartConditionQuestion(context.getClientJourney().getDependantExeterQuestionHeartProblem(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionHeartProblem(dependantIndex).equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfHeartConditionXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("heartProblemNote"));
        }
        selectOptionOfCancerQuestion(context.getClientJourney().getDependantExeterQuestionCancer(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionCancer(dependantIndex).equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfCancerXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("cancerNote"));
        }
        selectOptionOfStrokeOrTIAQuestion(context.getClientJourney().getDependantExeterQuestionStrokeOrTIA(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionStrokeOrTIA(dependantIndex).equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfStrokeOrTIAXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("strokeOrTIANote"));
        }
        selectOptionOfMentalHealthCoverQuestion(context.getClientJourney().getDependantExeterQuestionMentalHealthCover(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionMentalHealthCover(dependantIndex).equalsIgnoreCase("yes")){
            selectOptionOfAnxietyDepressionStressQuestion(context.getClientJourney().getDependantExeterQuestionAnxietyDepressionStress(dependantIndex));
            if (context.getClientJourney().getDependantExeterQuestionAnxietyDepressionStress(dependantIndex).equalsIgnoreCase("yes")) {
                addDetailsOfAnswer(toggleButtonOfAnxietyDepressionStressXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("anxietyDepressionStressNote"));
            }
        }
        selectOptionOfJointReplacementQuestion(context.getClientJourney().getDependantExeterQuestionJointReplacement(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionJointReplacement(dependantIndex).equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfJointReplacementXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("jointReplacementNote"));
        }
        selectOptionOfDiabetesQuestion(context.getClientJourney().getDependantExeterQuestionDiabetes(dependantIndex));
        if (context.getClientJourney().getDependantExeterQuestionDiabetes(dependantIndex).equalsIgnoreCase("yes")){
            addDetailsOfAnswer(toggleButtonOfDiabetesXpathLocator, context.getClientJourney().getDependantExeterQuestion(dependantIndex).get("diabetesNote"));
        }
        clickOnSaveAnswerButton();
        return this;
    }
}
