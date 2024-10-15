package core.pages.Journey.Aviva;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAvivaRenewalCommissionPage extends BasePage {
    private ToggleButton toggleButton;

    private final By avivaRenewalCommissionPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Aviva renewal commission']");
    private final By avivaRenewalCommissionIntroducedText = By.xpath("//h2[@data-testid='journey_page-title']/following-sibling::div//p");

    private String toggleButtonOfAgreeToAvivaRenewalCommissionRateXpathLocator = "//div[@data-testid='agreed_to_avivas_renewal_commission-toggle-options']";

    public JourneyAvivaRenewalCommissionPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAvivaRenewalCommissionPageDisplayed
     '  Purpose:          This function returns Aviva Renewal Commission page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Aviva Renewal Commission page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAvivaRenewalCommissionPageDisplayed() {
        waitForVisibilityOfElementLocated(avivaRenewalCommissionPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfAgreeToAvivaRenewalCommissionRateXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getAvivaRenewalCommissionIntroducedText
     '  Purpose:		  get Aviva Renewal Commission introduced text displayed on Aviva Renewal Commission page
     '  Returns:          String of Aviva Renewal Commission introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getAvivaRenewalCommissionIntroducedText(){
        return getElementText(avivaRenewalCommissionIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAgreeToAvivaRenewalCommissionRateQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of client agree to Aviva renewal commission rate
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaRenewalCommissionPage selectOptionOfAgreeToAvivaRenewalCommissionRateQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAgreeToAvivaRenewalCommissionRateXpathLocator, option);
        return this;
    }
}
