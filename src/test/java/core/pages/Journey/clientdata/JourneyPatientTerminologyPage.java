package core.pages.Journey.clientdata;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyPatientTerminologyPage extends BasePage {
    private ToggleButton toggleButton;

    private final By patientTerminologyPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Explain in-patient/out-patient terminology']");
    private final By patientTerminologyComplianceNote = By.xpath("//h4[text()='Compliance note']/parent::div[@data-testid='compliance-wrapper']");
    private final By patientTerminologyIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfHasClientConfirmedTheyUnderstandTerminology = "//div[@data-testid='understood_inpatient_outpatient-toggle-options']";

    public JourneyPatientTerminologyPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPatientTerminologyPageDisplayed
     '  Purpose:          This function returns Patient Terminology page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Patient Terminology page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPatientTerminologyPageDisplayed() {
        waitForVisibilityOfElementLocated(patientTerminologyPageHeading);
        return (isElementDisplayed(patientTerminologyComplianceNote) &&
                isElementDisplayed(patientTerminologyIntroducedText) &&
                isElementDisplayed(By.xpath(toggleButtonOfHasClientConfirmedTheyUnderstandTerminology)));
    }

    /*********************************************************************************
     '  Function Name:    getComplianceNote
     '  Purpose:		  get Compliance Note displayed on Patient Terminology page
     '  Returns:          String of Compliance Note text
     '  Updated History:
    /*********************************************************************************/
    public String getComplianceNote(){
        return getElementText(patientTerminologyComplianceNote);
    }

    /*********************************************************************************
     '  Function Name:    getPatientTerminologyIntroducedText
     '  Purpose:		  get Patient Terminology introduced text displayed on Patient Terminology page
     '  Returns:          String of Patient Terminology introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getPatientTerminologyIntroducedText(){
        return getElementText(patientTerminologyIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    clickOnYesButtonOfHasClientConfirmedTheyUnderstandQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Has Client Confirmed They Understand Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPatientTerminologyPage selectOptionOfHasClientConfirmedTheyUnderstandQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHasClientConfirmedTheyUnderstandTerminology, option);
        return this;
    }
}
