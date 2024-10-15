package core.pages.Journey.Axa;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

public class JourneyAxaSwitchDisclosuresPage extends BasePage {
    private ToggleButton toggleButton;
    private JourneyAxaAddDisclosureNotePopup journeyAxaAddDisclosureNotePopup;

    private final By switchDisclosuresPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Switch disclosures']");

    private String toggleButtonOfHadTreatmentInHospitalOrConsultedSpecialistXpathLocator = "//div[@data-testid='had_treatment_in_hospital_or_consulted_a_specialist_in_the_last_12_months-toggle-options']";
    private String toggleButtonOfHaveAnyTreatmentConsultationInvestigationDiagnosticXpathLocator = "//div[@data-testid='have_any_treatment_consultations_investigations_or_diagnostic_tests_planned_or_pending-toggle-options']";

    private final By addDisclosureNoteButton = By.xpath("(//button[@data-testid='add_new-button'])[last()]");

    private String noteResultHeader = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-header']";
    private String noteResultMemberName = noteResultHeader + "/div/div[1]/h4";
    private String noteResulExtendButton = noteResultHeader + "/div/div[2]/*[3]";
    private String noteResultBody = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-body']";
    private String noteResultBodyNote = noteResultBody + "/%s/p";

    public JourneyAxaSwitchDisclosuresPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
        journeyAxaAddDisclosureNotePopup = new JourneyAxaAddDisclosureNotePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAxaSwitchDisclosuresPageDisplayed
     '  Purpose:          This function returns Switch disclosures page (journey Axa) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Switch disclosures page (journey Axa) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAxaSwitchDisclosuresPageDisplayed(TestContext context) {
        waitForVisibilityOfElementLocated(switchDisclosuresPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfHadTreatmentInHospitalOrConsultedSpecialistXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfHaveAnyTreatmentConsultationInvestigationDiagnosticXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    clickAddDisclosureNoteButton
     '  Purpose:		  click on Add disclosure note Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaSwitchDisclosuresPage clickAddDisclosureNoteButton(){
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
            case "hadTreatmentInHospitalOrConsultedSpecialist":                 //1
                toggleLocator = toggleButtonOfHadTreatmentInHospitalOrConsultedSpecialistXpathLocator;
                break;
            case "haveAnyTreatmentConsultationPlanned":              //2
                toggleLocator = toggleButtonOfHaveAnyTreatmentConsultationInvestigationDiagnosticXpathLocator;
                break;
            default:
                toggleLocator = null;
        }
        return toggleLocator;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion
     '  Purpose:          Select option Yes/No of Anyone had treatment in hospital or consulted a specialist in last 12 months Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaSwitchDisclosuresPage selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHadTreatmentInHospitalOrConsultedSpecialistXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion
     '  Purpose:          Select option Yes/No of Anyone have treatments, consultations, investigations or diagnostics planned or pending Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaSwitchDisclosuresPage selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHaveAnyTreatmentConsultationInvestigationDiagnosticXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDisclosureNote
     '  Purpose:		  enter member's disclosure note and click add note button
     '  Params:           context - test context shared with client journey's data
                          disclosureData - disclosure note data shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaSwitchDisclosuresPage addDisclosureNote(TestContext context, HashMap<String,String> disclosureData) throws Exception{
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
            if(isElementDisplayed(journeyAxaAddDisclosureNotePopup.treatmentReceivedTextarea,100)){
                journeyAxaAddDisclosureNotePopup.enterTreatmentReceivedDescription(disclosureData.get("noteTreatmentReceived"));
            }
        } else {
            journeyAxaAddDisclosureNotePopup.enterIllnessTreatmentReceivedDescription(disclosureData.get("noteIllnessTreatmentReceived"));
        }
        journeyAxaAddDisclosureNotePopup.selectDateOfIllnessBegan(disclosureData.get("noteDateOfIllnessBegan"));
        if(context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You") && !StringArrayUtils.isBlankString(disclosureData.get("noteDateOfIllnessEnded"))){
            journeyAxaAddDisclosureNotePopup.selectDateOfIllnessEnded(disclosureData.get("noteDateOfIllnessBegan"),disclosureData.get("noteDateOfIllnessEnded"));
        }
        if (isElementDisplayed(journeyAxaAddDisclosureNotePopup.currentStateOfHealthTextarea,100)){
            journeyAxaAddDisclosureNotePopup.enterPresentStateOfHealth(disclosureData.get("notePresentStateOfHealth"));
        }
        if (isElementDisplayed(journeyAxaAddDisclosureNotePopup.plannedConsultationsTextarea,100)){
            journeyAxaAddDisclosureNotePopup.enterPlannedConsultationsDescription(disclosureData.get("notePlannedConsultations"));
        }
        journeyAxaAddDisclosureNotePopup.clickAddNoteButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickExtendNoteResultButton
     '  Purpose:		  click on Extended button of the Note result
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaSwitchDisclosuresPage clickExtendNoteResultButton(String question) {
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
     '  Purpose:		  get Natural of Illness/Disability description note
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
     '  Function Name:    getIllnessDisabilityAndTreatmentReceivedNoteResult
     '  Purpose:		  get Nature of illness/disability and treatment received note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getIllnessDisabilityAndTreatmentReceivedNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfIllnessBeganNoteResult
     '  Purpose:		  get Date of illness began note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfIllnessBeganNoteResult(String question, String product) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        if(product.equalsIgnoreCase("health-on-line - Health for You")){
            return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[last()-2]/p"));
        } else {
            return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[last()-1]/p"));
        }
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

    /*********************************************************************************
     '  Function Name:    getPlannedOrPendingConsultationsNoteResult
     '  Purpose:		  get Details of planned/pending consultations note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getPlannedOrPendingConsultationsNoteResult(String question) {
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[last()]/p"));
    }
}
