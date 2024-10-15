package core.pages.Journey.Bupa;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

public class JourneyBupaSwitchDisclosuresPage extends BasePage {
    private ToggleButton toggleButton;
    private JourneyBupaAddDisclosureNotePopup journeyBupaAddDisclosureNotePopup;

    private final By switchDisclosuresPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Switch disclosures']");
    private final By bupaSwitchDisclosuresNoteIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfApplicantBeingCoveredCancerXpathLocator = "//div[@data-testid='applicant_being_covered_cancer_last_5_years-toggle-options']";
    private String toggleButtonOfApplicantHadHeartOrCirculatoryXpathLocator = "//div[@data-testid='applicant_had_a_heart_or_circulatory_condition_last_5_years-toggle-options']";
    private String toggleButtonOfApplicantHadArthriticConditionsXpathLocator = "//div[contains(@data-testid,'spinal_condition_or_joint_replacements_last_2_years-toggle-options')]";
    private String toggleButtonOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryXpathLocator = "//div[@data-testid='applicants_have_any_planned_or_pending_investigations_treatment_or_surgery-toggle-options']";

    private final By addDisclosureNoteButton = By.xpath("(//button[@data-testid='add_new-button'])[last()]");

    private String noteResultHeader = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-header']";
    private String noteResultMemberName = noteResultHeader + "/div/div[1]/h4";
    private String noteResulExtendButton = noteResultHeader + "/div/div[2]/*[3]";
    private String noteResultBody = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-body']";
    private String noteResultBodyNote = noteResultBody + "/%s/p";

    public JourneyBupaSwitchDisclosuresPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
        journeyBupaAddDisclosureNotePopup = new JourneyBupaAddDisclosureNotePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaSwitchDisclosuresPageDisplayed
     '  Purpose:          This function returns Switch disclosures page (journey Bupa) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Switch disclosures page (journey Bupa) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBupaSwitchDisclosuresPageDisplayed() {
        waitForVisibilityOfElementLocated(switchDisclosuresPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfApplicantBeingCoveredCancerXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfApplicantHadHeartOrCirculatoryXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getBupaSwitchDisclosuresNoteIntroducedText
     '  Purpose:		  get Bupa Switch Disclosures introduced text displayed on Bupa Switch Disclosures Note page
     '  Returns:          String of Bupa Switch Disclosures Note introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getBupaSwitchDisclosuresNoteIntroducedText(){
        return getElementText(bupaSwitchDisclosuresNoteIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    clickAddDisclosureNoteButton
     '  Purpose:		  click on Add disclosure note Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage clickAddDisclosureNoteButton(){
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
            case "beingCoveredCancer":                          //1
                toggleLocator = toggleButtonOfApplicantBeingCoveredCancerXpathLocator;
                break;
            case "hadHeartOrCirculatory":                       //2
                toggleLocator = toggleButtonOfApplicantHadHeartOrCirculatoryXpathLocator;
                break;
            case "hadArthriticConditionsOrJointReplacements":    //3
                toggleLocator = toggleButtonOfApplicantHadArthriticConditionsXpathLocator;
                break;
            case "haveAnyInvestigationsTreatment":                //4
                toggleLocator = toggleButtonOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryXpathLocator;
                break;
            default:
                toggleLocator = null;
        }
        return toggleLocator;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApplicantBeingCoveredCancerQuestion
     '  Purpose:          Select option Yes/No of Applicant being covered cancer last 5 years Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage selectOptionOfApplicantBeingCoveredCancerQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantBeingCoveredCancerXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApplicantHadHeartOrCirculatoryQuestion
     '  Purpose:          Select option Yes/No of Applicant had heart or circulatory condition last 5 years Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage selectOptionOfApplicantHadHeartOrCirculatoryQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantHadHeartOrCirculatoryXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApplicantHadArthriticConditionsQuestion
     '  Purpose:          Select option Yes/No of Applicant had any arthritic conditions, back and neck conditions, spinal conditions, or joint replacements Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage selectOptionOfApplicantHadArthriticConditionsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantHadArthriticConditionsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryQuestion
     '  Purpose:          Select option Yes/No of Applicants have any planned or pending investigations treatment or surgery Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage selectOptionOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfToggleQuestion
     '  Purpose:		  Select option Yes/No of question
     '  Param:            question - question Code
                          option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage selectOptionOfToggleQuestion(String question, String option){
        switch (question) {
            case "beingCoveredCancer":                          //1
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantBeingCoveredCancerXpathLocator,option);
                break;
            case "hadHeartOrCirculatory":                       //2
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantHadHeartOrCirculatoryXpathLocator,option);
                break;
            case "hadArthriticConditionsOrJointReplacements":    //3
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantHadArthriticConditionsXpathLocator,option);
                break;
            case "haveAnyInvestigationsTreatment":                //4
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryXpathLocator,option);
                break;
            default:
                throw new NotFoundException("Not found data of question "+question);
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDisclosureNote
     '  Purpose:		  enter member's disclosure note and click add note button
     '  Params:           context - test context shared with client journey's data
                          disclosureData - disclosure note data shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage addDisclosureNote(TestContext context, HashMap<String, String> disclosureData) throws Exception{
        clickAddDisclosureNoteButton();
        waitForVisibilityOfElementLocated(journeyBupaAddDisclosureNotePopup.addNotePopupHeading);
        //Select member:
        if(disclosureData.get("noteMember").equalsIgnoreCase("primary")){
            journeyBupaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPrimaryApplicantName());
        } else if(disclosureData.get("noteMember").equalsIgnoreCase("partner")){
            journeyBupaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPartnerApplicantName());
        } else if(disclosureData.get("noteMember").toLowerCase().contains("dependant")){
            int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(disclosureData.get("noteMember")," ").get(1));
            journeyBupaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getDependantApplicantName(i-1));
        }
        //enter note details:
        journeyBupaAddDisclosureNotePopup.enterMedicalProblemDescription(disclosureData.get("noteMedicalProblem"));
        journeyBupaAddDisclosureNotePopup.selectDateOfSymptomsBegan(disclosureData.get("noteDateOfSymptomsBegan"));
        if (!StringArrayUtils.isBlankString(disclosureData.get("noteDateOfSymptomsEnded"))){
            journeyBupaAddDisclosureNotePopup.selectDateOfSymptomsEnded(disclosureData.get("noteDateOfSymptomsBegan"), disclosureData.get("noteDateOfSymptomsEnded"));
        }
        journeyBupaAddDisclosureNotePopup.enterTreatment(disclosureData.get("noteTreatment"));
        journeyBupaAddDisclosureNotePopup.selectCurrentStateOfCondition(disclosureData.get("noteCurrentStateOfCondition"));
        journeyBupaAddDisclosureNotePopup.enterNumberOfConsultsLast2Years(disclosureData.get("noteNumberOfConsults"));
        journeyBupaAddDisclosureNotePopup.clickAddNoteButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickExtendNoteResultButton
     '  Purpose:		  click on Extended button of the Note result
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDisclosuresPage clickExtendNoteResultButton(String question){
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
     '  Function Name:    getMedicalProblemDescriptionNoteResult
     '  Purpose:		  get Medical problem description note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getMedicalProblemDescriptionNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfSymptomsBeganNoteResult
     '  Purpose:		  get Date of symptoms began note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfSymptomsBeganNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[2]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfSymptomsEndedNoteResult
     '  Purpose:		  get Date of symptoms ended note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfSymptomsEndedNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[3]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getTreatmentNoteResult
     '  Purpose:		  get Treatment note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getTreatmentNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[4]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getCurrentStateOfConditionNoteResult
     '  Purpose:		  get Current state of condition note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getCurrentStateOfConditionNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[5]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getNumberOfConsultsLast2YearsNoteResult
     '  Purpose:		  get Number of consults last 2 years note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getNumberOfConsultsLast2YearsNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[6]/p"));
    }
}
