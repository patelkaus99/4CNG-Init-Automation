package core.pages.mailtrap;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MailtrapEmailTestingInboxesPage extends BasePage {

    private final By inboxesTitle = By.xpath("//h1[contains(text(),'4c next generation')]");
    private final By messageList = By.xpath("//div[@data-test-id='messages_list']");
    private String emailToAddress = "//div[@data-test-id='messages_list']//span[@class='to_email' and text()='%s']";
    private final By quickFilterTextbox = By.xpath("//input[@name='quick_filter']");
    private final By searchFilterButton = By.xpath("//div[contains(@class,'quick_filter')]/*[@aria-label='Search']");

    private final By htmlTab = By.xpath("//a[contains(@class,'message_tab_html')]");

    private final By emailMessage = By.xpath("//iframe[@data-test-id='message_view_iframe']");
    private final By emailMessageBody = By.xpath("//div[@class='body-text']");
    private final By activateYourAccountButton = By.xpath("//a[@class='button' and text()='Activate your account']");

    public MailtrapEmailTestingInboxesPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isMailtrapEmailTestingInboxesDisplayed
     '  Purpose:          This function returns Email Testing Inboxes page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Email Testing Inboxes page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMailtrapEmailTestingInboxesDisplayed() {
        waitForVisibilityOfElementLocated(inboxesTitle);
        return (isElementDisplayed(messageList));
    }

    /*********************************************************************************
     '  Function Name:    clickNextButton
     '  Purpose:		  click Next button
     '  Updated History:
    /*********************************************************************************/
    public String getBodyTexOfMail() {
        driver.switchTo().frame(waitForVisibilityOfElementLocated(emailMessage));
        waitForVisibilityOfElementLocated(emailMessageBody);
        return findElement(emailMessageBody).getText();
    }

    /*********************************************************************************
     '  Function Name:    searchMailTo
     '  Purpose:		  enter email address into search textbox and
     '  Params:           emailAddress - email address
     '  Updated History:
    /*********************************************************************************/
    public MailtrapEmailTestingInboxesPage searchMailTo(String emailAddress) {
        clearAndSendKeys(quickFilterTextbox,emailAddress);
        click(searchFilterButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickActivateYourAccountButton
     '  Purpose:		  click Activate your account button
     '  Updated History:
    /*********************************************************************************/
    public MailtrapEmailTestingInboxesPage clickActivateYourAccountButton() {
        driver.switchTo().frame(waitForVisibilityOfElementLocated(emailMessage));
        click(activateYourAccountButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectTheLatestMailTo
     '  Purpose:		  select the latest mail sent to the email address
     '  Params:           emailAddress - email address
     '  Updated History:
    /*********************************************************************************/
    public MailtrapEmailTestingInboxesPage selectTheLatestMailTo(String emailAddress) {
        click(By.xpath(String.format(emailToAddress,emailAddress)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectTheFirstMailTo
     '  Purpose:		  select the first mail sent to the email address
     '  Params:           emailAddress - email address
     '  Updated History:
    /*********************************************************************************/
    public MailtrapEmailTestingInboxesPage selectTheFirstMailTo(String emailAddress) {
        click(By.xpath("("+String.format(emailToAddress,emailAddress)+")[last()]"));
        return this;
    }
}
