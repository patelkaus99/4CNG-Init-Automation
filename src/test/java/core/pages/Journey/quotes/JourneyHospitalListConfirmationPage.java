package core.pages.Journey.quotes;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyHospitalListConfirmationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By hospitalListConfirmationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Hospital list confirmation']");
    private final By hospitalListConfirmationComplianceNote = By.xpath("//div[@data-testid='compliance-wrapper' and @type='warning']");

    private String toggleButtonOfClientHappyToProceed = "//div[contains(@data-testid,'happy_with_selected_hospital_list-toggle-options')]";

    public JourneyHospitalListConfirmationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isHospitalListConfirmationPageDisplayed
     '  Purpose:          This function returns Hospital List Confirmation page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Hospital List Confirmation page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isHospitalListConfirmationPageDisplayed() {
        waitForVisibilityOfElementLocated(hospitalListConfirmationPageHeading);
        return isElementDisplayed(By.xpath(toggleButtonOfClientHappyToProceed));
    }

    /*********************************************************************************
     '  Function Name:    getHospitalListConfirmationComplianceNote
     '  Purpose:		  get compliance note displayed on HospitalListConfirmation page
     '  Returns:          String of Hospital List Confirmation compliance note
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalListConfirmationComplianceNote(){
        return getElementText(hospitalListConfirmationComplianceNote);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientHappyToProceedQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Client Happy To Proceed Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyHospitalListConfirmationPage selectOptionOfClientHappyToProceedQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientHappyToProceed, option);
        return this;
    }
}
