package core.pages.Registration;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationThankYouPage extends BasePage {

    private final By thankYouPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Thank you for registering!']");

    private final By contactPhoneNumber = By.xpath("//p[text()='Telephone number:']/a");

    private final By contactEmailAddress = By.xpath("//p[text()='Email address:']/a");

    public RegistrationThankYouPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isThankYouPageDisplayed
     '  Purpose:          This function returns Registration Thank You page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Registration Thank You page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isThankYouPageDisplayed() {
        waitForVisibilityOfElementLocated(thankYouPageHeading);
        return (isElementDisplayed(contactPhoneNumber) &&
                isElementDisplayed(contactEmailAddress));
    }
}