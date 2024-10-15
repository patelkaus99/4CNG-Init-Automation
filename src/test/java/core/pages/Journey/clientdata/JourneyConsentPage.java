package core.pages.Journey.clientdata;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyConsentPage extends BasePage {
    private ToggleButton toggleButton;

    private final By consentPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Consent to use personal information']");

    private final By consentText = By.xpath("//div[@type='info' and @data-testid='compliance-wrapper']");

    private String toggleButtonOfClientConsentReceived = "//div[@data-testid='consent_to_personal_information-toggle-options']";

    public JourneyConsentPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isConsentPageDisplayed
     '  Purpose:          This function returns Consent page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Consent page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isConsentPageDisplayed() {
        waitForVisibilityOfElementLocated(consentPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfClientConsentReceived)));
    }

    /*********************************************************************************
     '  Function Name:    getConsentText
     '  Purpose:		  get Consent text displayed on Consent page
     '  Returns:          String of Consent text
     '  Updated History:
    /*********************************************************************************/
    public String getConsentText(){
        return getElementText(consentText);
    }

    /*********************************************************************************
     '  Function Name:    clickOnYesOptionOfClientConsentReceived
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No to 'Client Consent Received'
     '  Updated History:
    /*********************************************************************************/
    public JourneyConsentPage selectOptionOfClientConsentReceived(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConsentReceived, option);
        return this;
    }
}
