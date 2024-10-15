package core.pages.Journey.Axa;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

public class JourneyAxaFMUDisclosuresPage extends BasePage {
    private ToggleButton toggleButton;
    private JourneyAxaAddDisclosureNotePopup journeyAxaAddDisclosureNotePopup;

    private final By axaFMUDisclosuresPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='AXA FMU Disclosures']");

    private String toggleButtonOfAnyoneSpecialistAdmissionsIllnessXpathLocator = "//div[@data-testid='specialist_admissions_illness_last_5_years-toggle-options']";
    private String toggleButtonOfAnyoneSeenMedicalPractitionerXpathLocator = "//div[@data-testid='seen_medical_practitioner_last_12_months-toggle-options']";
    private String toggleButtonOfAnyoneHadAnyMedicalConditionXpathLocator = "//div[@data-testid='medical_conditions-toggle-options']";

    private final By addDisclosureNoteButton = By.xpath("(//button[@data-testid='add_new-button'])[last()]");

    private String noteResultHeader = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-header']";
    private String noteResultMemberName = noteResultHeader + "/div/div[1]/h4";
    private String noteResulExtendButton = noteResultHeader + "/div/div[2]/*[3]";
    private String noteResultBody = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-body']";
    private String noteResultBodyNote = noteResultBody + "/%s/p";

    public JourneyAxaFMUDisclosuresPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
        journeyAxaAddDisclosureNotePopup = new JourneyAxaAddDisclosureNotePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAXAFMUDisclosuresPageDisplayed
     '  Purpose:          This function returns AXA FMU Disclosures page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of AXA FMU Disclosures page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAXAFMUDisclosuresPageDisplayed() {
        waitForVisibilityOfElementLocated(axaFMUDisclosuresPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfAnyoneSpecialistAdmissionsIllnessXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAnyoneSeenMedicalPractitionerXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAnyoneHadAnyMedicalConditionXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    clickAddDisclosureNoteButton
     '  Purpose:		  click on Add disclosure note Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaFMUDisclosuresPage clickAddDisclosureNoteButton(){
        click(addDisclosureNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getToggleXpathLocator
     '  Purpose:		  get Xpath Locator of each question
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public String getToggleXpathLocator(String question) {
        String toggleLocator;
        switch (question) {
            case "hadConsultedWithSpecialist":                 //1
                toggleLocator = toggleButtonOfAnyoneSpecialistAdmissionsIllnessXpathLocator;
                break;
            case "hadSeenMedicalPractitioner":              //2
                toggleLocator = toggleButtonOfAnyoneSeenMedicalPractitionerXpathLocator;
                break;
            case "hadAnyMedicalConditionOrHealthProblem": //3
                toggleLocator = toggleButtonOfAnyoneHadAnyMedicalConditionXpathLocator;
                break;
            default:
                toggleLocator = null;
        }
        return toggleLocator;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion
     '  Purpose:          Select option Yes/No of Any person specialist admissions illness Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaFMUDisclosuresPage selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneSpecialistAdmissionsIllnessXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneSeenMedicalPractitionerQuestion
     '  Purpose:          Select option Yes/No of Any person seen medical practitioner Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaFMUDisclosuresPage selectOptionOfAnyoneSeenMedicalPractitionerQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneSeenMedicalPractitionerXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneHadAnyMedicalConditionQuestion
     '  Purpose:          Select option Yes/No of Any person had any medical condition Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaFMUDisclosuresPage selectOptionOfAnyoneHadAnyMedicalConditionQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneHadAnyMedicalConditionXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDisclosureNote
     '  Purpose:		  enter member's disclosure note and click add note button
     '  Params:           context - test context shared with client journey's data
                          disclosureData - disclosure note data shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaFMUDisclosuresPage addDisclosureNote(TestContext context, HashMap<String, String> disclosureData) throws Exception{
        clickAddDisclosureNoteButton();
        waitForVisibilityOfElementLocated(journeyAxaAddDisclosureNotePopup.addNotePopupHeading);
        //Select member:
        if(disclosureData.get("noteMember").equalsIgnoreCase("primary")){
            journeyAxaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPrimaryApplicantName());
        } else if(disclosureData.get("noteMember").equalsIgnoreCase("partner")){
            journeyAxaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPartnerApplicantName());
        } else if(disclosureData.get("noteMember").toLowerCase().contains("dependant")){
            int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(disclosureData.get("noteMember")," ").get(1));
            journeyAxaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getDependantApplicantName(i-1));
        }
        //enter note details:
        if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
            journeyAxaAddDisclosureNotePopup.enterIllnessDisabilityDescription(disclosureData.get("noteIllnessDisability"));
            journeyAxaAddDisclosureNotePopup.enterTreatmentReceivedDescription(disclosureData.get("noteTreatmentReceived"));
        } else {
            journeyAxaAddDisclosureNotePopup.enterIllnessTreatmentReceivedDescription(disclosureData.get("noteIllnessTreatmentReceived"));
        }
        journeyAxaAddDisclosureNotePopup.selectDateOfIllnessBegan(disclosureData.get("noteDateOfIllnessBegan"));
        if(!StringArrayUtils.isBlankString(disclosureData.get("noteDateOfIllnessEnded"))){
            journeyAxaAddDisclosureNotePopup.selectDateOfIllnessEnded(disclosureData.get("noteDateOfIllnessBegan"),disclosureData.get("noteDateOfIllnessEnded"));
        }
        journeyAxaAddDisclosureNotePopup.enterPresentStateOfHealth(disclosureData.get("notePresentStateOfHealth"));
        journeyAxaAddDisclosureNotePopup.clickAddNoteButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickExtendNoteResultButton
     '  Purpose:		  click on Extended button of the Note result
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public JourneyAxaFMUDisclosuresPage clickExtendNoteResultButton(String question) {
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
    public String getMemberNameOfNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultMemberName));
    }

    /*********************************************************************************
     '  Function Name:    getIllnessDisabilityDescriptionNoteResult
     '  Purpose:		  get Illness/Disability description note
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public String getIllnessDisabilityDescriptionNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getTreatmentReceivedDescriptionNoteResult
     '  Purpose:		  get Treatment received note
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public String getTreatmentReceivedDescriptionNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[2]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getIllnessTreatmentReceivedDescriptionNoteResult
     '  Purpose:		  get Illness/Treatment received note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getIllnessTreatmentReceivedDescriptionNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfIllnessBeganNoteResult
     '  Purpose:		  get Date of illness began note
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public String getDateOfIllnessBeganNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[last()-2]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfIllnessEndedNoteResult
     '  Purpose:		  get Date of illness ended note
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public String getDateOfIllnessEndedNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[last()-1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getPresentStateOfConditionNoteResult
     '  Purpose:		  get Present state of condition note
     '  Param:            question - question Code
     '  Updated History:
     /*********************************************************************************/
    public String getPresentStateOfConditionNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[last()]/p"));
    }
}
