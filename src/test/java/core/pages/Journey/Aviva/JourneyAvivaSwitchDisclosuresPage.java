package core.pages.Journey.Aviva;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

public class JourneyAvivaSwitchDisclosuresPage extends BasePage {
    private ToggleButton toggleButton;
    private JourneyAvivaAddDisclosureNotePopup journeyAvivaAddDisclosureNotePopup;

    private final By switchDisclosuresPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Switch disclosures']");

    private String toggleButtonOfSymptomsConsultationsTestsTreatmentsLocator = "//div[@data-testid='symptoms_consultations_tests_treatments_last_12_months-toggle-options']";
    private String toggleButtonOfTreatmentsRelateToCancerLocator = "//div[@data-testid='consultations_tests_treatments_last_5_years_relating_to_cancer-toggle-options']";
    private String toggleButtonOfTreatmentsRelateToHeartConditionsLocator = "//div[@data-testid='consultations_tests_treatments_last_5_years_relating_to_heart_conditions-toggle-options']";
    private String toggleButtonOfTreatmentsRelateToMentalIllnessLocator = "//div[@data-testid='consultations_tests_treatments_last_5_years_relating_to_mental_illness-toggle-options']";

    private final By addDisclosureNoteButton = By.xpath("(//button[@data-testid='add_new-button'])[last()]");

    private String noteResultHeader = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-header']";
    private String noteResultMemberName = noteResultHeader + "/div/div[1]/h4";
    private String noteResulExtendButton = noteResultHeader + "/div/div[2]/*[3]";
    private String noteResultBody = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-body']";
    private String noteResultBodyNote = noteResultBody + "/%s/p";

    public JourneyAvivaSwitchDisclosuresPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
        journeyAvivaAddDisclosureNotePopup = new JourneyAvivaAddDisclosureNotePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAvivaSwitchDisclosuresPageDisplayed
     '  Purpose:          This function returns Switch disclosures page (journey Aviva) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Switch disclosures page (journey Aviva) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSwitchDisclosuresPageDisplayed() {
        waitForVisibilityOfElementLocated(switchDisclosuresPageHeading);
        return (findElement("xpath", toggleButtonOfSymptomsConsultationsTestsTreatmentsLocator).isDisplayed() &&
                findElement("xpath", toggleButtonOfTreatmentsRelateToCancerLocator).isDisplayed() &&
                findElement("xpath", toggleButtonOfTreatmentsRelateToHeartConditionsLocator).isDisplayed() &&
                findElement("xpath", toggleButtonOfTreatmentsRelateToMentalIllnessLocator).isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    clickAddDisclosureNoteButton
     '  Purpose:		  click on Add disclosure note Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage clickAddDisclosureNoteButton(){
        click(addDisclosureNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getToggleXpathLocator
     '  Purpose:		  get Xpath Locator of each question
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getToggleXpathLocator(String question){
        String toggleLocator;
        switch (question){
            case "symptomsConsultationsTestsTreatments":        //1
                toggleLocator = toggleButtonOfSymptomsConsultationsTestsTreatmentsLocator;
                break;
            case "treatmentsRelateToCancer":                    //2
                toggleLocator = toggleButtonOfTreatmentsRelateToCancerLocator;
                break;
            case "treatmentsRelateToHeartConditions":           //3
                toggleLocator = toggleButtonOfTreatmentsRelateToHeartConditionsLocator;
                break;
            case "treatmentsRelateToMentalIllness":             //4
                toggleLocator = toggleButtonOfTreatmentsRelateToMentalIllnessLocator;
                break;
            default:
                toggleLocator = null;
        }
        return toggleLocator;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion
     '  Purpose:          Select option Yes/No of Symptoms consultations tests treatments in last 12 months Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSymptomsConsultationsTestsTreatmentsLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTreatmentsRelateToCancerQuestion
     '  Purpose:          Select option Yes/No of Consultations, test, medication or treatment relating to Cancer Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage selectOptionOfTreatmentsRelateToCancerQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTreatmentsRelateToCancerLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTreatmentsRelateToHeartConditionsQuestion
     '  Purpose:          Select option Yes/No of Consultations, test, medication or treatment relating to Heart Conditions Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage selectOptionOfTreatmentsRelateToHeartConditionsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTreatmentsRelateToHeartConditionsLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTreatmentsRelateToMentalIllnessQuestion
     '  Purpose:          Select option Yes/No of Consultations, test, medication or treatment relating to Mental Illness Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage selectOptionOfTreatmentsRelateToMentalIllnessQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTreatmentsRelateToMentalIllnessLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDisclosureNote
     '  Purpose:		  enter member's disclosure note and click add note button
     '  Params:           context - test context shared with client journey's data
                          disclosureData - disclosure note data shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage addDisclosureNote(TestContext context,HashMap<String, String> disclosureData) throws Exception{
        clickAddDisclosureNoteButton();
        waitForVisibilityOfElementLocated(journeyAvivaAddDisclosureNotePopup.addNotePopupHeading);
        //Select member:
        if(disclosureData.get("noteMember").equalsIgnoreCase("primary")){
            journeyAvivaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPrimaryApplicantName());
        } else if(disclosureData.get("noteMember").equalsIgnoreCase("partner")){
            journeyAvivaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPartnerApplicantName());
        } else if(disclosureData.get("noteMember").toLowerCase().contains("dependant")){
            int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(disclosureData.get("noteMember")," ").get(1));
            journeyAvivaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getDependantApplicantName(i-1));
        }
        //enter note details:
        journeyAvivaAddDisclosureNotePopup.enterConditionsOrSymptomsDescription(disclosureData.get("noteCondition"));
        journeyAvivaAddDisclosureNotePopup.selectDateOfConsultation(disclosureData.get("noteDateOfConsultation"));
        if(!StringArrayUtils.isBlankString(disclosureData.get("noteDateOfLastSymptom"))){
            journeyAvivaAddDisclosureNotePopup.selectDateOfLastSymptomOrTreatment(disclosureData.get("noteDateOfConsultation"), disclosureData.get("noteDateOfLastSymptom"));
        }
        journeyAvivaAddDisclosureNotePopup.enterTreatmentReceived(disclosureData.get("noteTreatmentReceived"));
        journeyAvivaAddDisclosureNotePopup.enterPresentStateOfHealth(disclosureData.get("noteCurrentStateOfHealth"));
        journeyAvivaAddDisclosureNotePopup.selectOptionOfForeseeableNeedForTreatmentQuestion(disclosureData.get("noteForeseeableTreatment"));
        journeyAvivaAddDisclosureNotePopup.clickAddNoteButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickExtendNoteResultButton
     '  Purpose:		  click on Extended button of the Note result
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDisclosuresPage clickExtendNoteResultButton(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        click(By.xpath(getToggleXpathLocator(question) + noteResulExtendButton));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getMemberNameOfNoteResult
     '  Purpose:		  get Member Name of the note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getMemberNameOfNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultMemberName));
    }

    /*********************************************************************************
     '  Function Name:    getConditionsOrSymptomsNoteResult
     '  Purpose:		  get Condition / symptoms note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getConditionsOrSymptomsNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfConsultationNoteResult
     '  Purpose:		  get Date of consultation began note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfConsultationNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[2]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfLastSymptomOrTreatmentNoteResult
     '  Purpose:		  get Date of last symptom / treatment note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfLastSymptomOrTreatmentNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[3]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getTreatmentReceivedNoteResult
     '  Purpose:		  get Treatment received note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getTreatmentReceivedNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[4]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getPresentStateOfHealthNoteResult
     '  Purpose:		  get Present state of health note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getPresentStateOfHealthNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[5]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getFurtherConsultationNeededNoteResult
     '  Purpose:		  get Further consultation needed? note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getFurtherConsultationNeededNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[6]/p"));
    }
}
