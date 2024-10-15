package core.pages.JourneysInProgress;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JourneysInProgressFlyout extends BasePage {
    @FindBy(xpath = "//div[@data-testid='journeys_panel-flyout_panel-body_wrapper']")
    private WebElement journeysFlyout;

    @FindBy(xpath = "//div[contains(@data-testid,'flyout_panel-body')]//h2[contains(@data-testid,'heading')and text()]")
    private WebElement clientNameLabel;

    @FindBy(xpath = "//div[contains(@data-testid,'flyout_panel-body')]//p[contains(@data-testid,'small_text')][1]")
    private WebElement createdDateTimeLabel;

    @FindBy(xpath = "//div[contains(@data-testid,'flyout_panel-body')]//p[contains(@data-testid,'small_text')][2]")
    private WebElement updatesDateTimeLabel;

    @FindBy(xpath = "//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[1]/span")
    private WebElement inProgressLabel;

    @FindBy(xpath = "//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[2]/span")
    private WebElement referenceIDLabel;

    @FindBy(xpath = "//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[3]/span")
    private WebElement productTypeLabel;

    @FindBy(xpath = "//button[@data-testid='resume_journey-button']")
    private WebElement resumeJourneyButton;

    @FindBy(xpath = "//button[contains(@data-testid,'flyout_panel-body_close')]")
    private WebElement closeButton;

    public JourneysInProgressFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    JourneysInProgressFlyoutDisplayed
     '  Purpose:          This function returns Journeys In Progress flyout that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Journeys In Progress flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isJourneysInProgressFlyoutDisplayed(){
        waitForElementVisibility(journeysFlyout);
        waitForElementVisibility(clientNameLabel);
        return (createdDateTimeLabel.isDisplayed() && updatesDateTimeLabel.isDisplayed() &&
                inProgressLabel.isDisplayed() && referenceIDLabel.isDisplayed() &&
                productTypeLabel.isDisplayed() && resumeJourneyButton.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    clickResumeJourneyButton
     '  Purpose:          click on Resume Journey button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public JourneysInProgressFlyout clickResumeJourneyButton(){
        waitForElementVisibility(clientNameLabel);
        click(resumeJourneyButton);
        return this;
    }
}
