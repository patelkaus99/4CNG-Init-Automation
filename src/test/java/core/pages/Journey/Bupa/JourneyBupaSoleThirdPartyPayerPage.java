package core.pages.Journey.Bupa;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyBupaSoleThirdPartyPayerPage extends BasePage {

    private final By soleThirdPartyPayerPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Sole Third Party Payer']");

    private final By sendNewDocumentNotificationToClientButton = By.xpath("//button[@data-testid='send_new_document_notification_to_client-button']");
    private final By sentClientTheDocumentNotificationSuccessfullyButton = By.xpath("//button[@data-testid='sent_client_the_document_notification_successfully-button']");

    public JourneyBupaSoleThirdPartyPayerPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaSoleThirdPartyPayerPageDisplayed
     '  Purpose:          This function returns Sole Third Party Payer page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Sole Third Party Payer page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBupaSoleThirdPartyPayerPageDisplayed() {
        waitForVisibilityOfElementLocated(soleThirdPartyPayerPageHeading);
        return isElementDisplayed(sendNewDocumentNotificationToClientButton);
    }

    /*********************************************************************************
     '  Function Name:    clickSendNewDocumentNotificationToClientButton
     '  Purpose:		  click on Send New Document notificationToClient button at the bottom of page
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSoleThirdPartyPayerPage clickSendNewDocumentNotificationToClientButton(){
        click(sendNewDocumentNotificationToClientButton);
        waitForVisibilityOfElementLocated(sentClientTheDocumentNotificationSuccessfullyButton);
        return this;
    }
}
