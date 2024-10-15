package core.pages.Journey;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class JourneyBasePage extends BasePage {

    private final By pmiJourneyPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()]");

    private final By pmiJourneyUrlBreadcrumbsTrail = By.xpath("//span[contains(@data-testid,'PMI Journey')]");

    private  final By medicalDictionaryButton = By.xpath("//button[@data-testid='medical_dictionary-button']");

    private final By faqsButton = By.xpath("//button[@data-testid='faq_s-button']");

    private final By journeyLockedNotification = By.xpath("//p[text()='Journey locked']/parent::div");

    private final By saveAndContinueButton = By.xpath("//button[@data-testid='journey_save-button']");

    private final By previousButton = By.xpath("//button[@data-testid='journey_previous-button']");

    private final By journeyFooterBar = By.xpath("//button[@data-testid='journey_save-button']/parent::div");

    public JourneyBasePage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    clickSaveAndContinueButton
     '  Purpose:		  click on Save and Continue button at the bottom of page
     '  Updated History:
    /*********************************************************************************/
    public JourneyBasePage clickSaveAndContinueButton(){
        waitForElementToBeClickable(saveAndContinueButton);
        click(saveAndContinueButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickPreviousButton
     '  Purpose:		  click on Previous button at the bottom of page
     '  Updated History:
    /*********************************************************************************/
    public JourneyBasePage clickPreviousButton(){
        click(previousButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getPMIJourneyQuoteReferenceID
     '  Purpose:		  get String of Quote Reference ID of the PMI journey displayed at the top left of page
     '  Updated History:
    /*********************************************************************************/
    public String getPMIJourneyQuoteReferenceID(){
        waitForVisibilityOfElementLocated(pmiJourneyPageHeading);
        return findElement(pmiJourneyUrlBreadcrumbsTrail).getText().replace("PMI Journey - ","");
    }

    /*********************************************************************************
     '  Function Name:    isJourneyLockedNotificationDisplayed
     '  Purpose:          This function returns Journey Locked notification that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Journey Locked notification is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isJourneyLockedNotificationDisplayed() {
        return isElementDisplayed(journeyLockedNotification);
    }

    /*********************************************************************************
     '  Function Name:    getFooterBarSize
     '  Purpose:		  get Dimension of journey footer bar displayed at the bottom of page
     '  Updated History:
    /*********************************************************************************/
    public Dimension getFooterBarSize(){
        return findElement(journeyFooterBar).getSize();
    }
}
