package core.pages.mailtrap;

import core.pages.BasePage;
import core.utils.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MailtrapLoginPage extends BasePage {

    private final By loginPageHeading = By.xpath("//h1[text()='Log In']");

    private final By emailAddressTextbox = By.id("user_email");
    private final By passwordTextbox = By.id("user_password");

    private final By nextButton = By.xpath("//a[contains(@class,'login_next_button')]");
    private final By signInButton = By.xpath("//input[@type='submit']");

//    private final By acceptAllButton = By.xpath("//button[@id='CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll']");
//    private final By acceptAllButton = By.xpath("//button[text()='Allow all']");
    public MailtrapLoginPage(WebDriver driver) {
        super(driver);
    }

    public void loadMailtrap() {
        driver.get(ConfigLoader.getInstance().getMailtrapUrl());
    }

    /*********************************************************************************
     '  Function Name:    isMailtrapLoginPageDisplayed
     '  Purpose:          This function returns Login page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Login page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMailtrapLoginPageDisplayed() {
        waitForVisibilityOfElementLocated(loginPageHeading);
        return (isElementDisplayed(emailAddressTextbox) &&
                isElementDisplayed(nextButton));
    }

    /*********************************************************************************
     '  Function Name:    enterEmailAddress
     '  Purpose:		  enter login email address in Your email address textbox
     '  Params:			  email - login email
     '  Updated History:
    /*********************************************************************************/
    public MailtrapLoginPage enterEmailAddress(String email) {
        clearAndSendKeys(emailAddressTextbox, email);
        return this;
    }
    /*********************************************************************************
     '  Function Name:    clickNextButton
     '  Purpose:		  click Next button
     '  Updated History:
    /*********************************************************************************/
    public MailtrapLoginPage clickNextButton() {
        click(nextButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPassword
     '  Purpose:		  enter login password in Your password textbox
     '  Params:			  password - login password
     '  Updated History:
    /*********************************************************************************/
    public MailtrapLoginPage enterPassword(String password) {
        waitForElementToBeClickable(passwordTextbox);
        clearAndSendKeys(passwordTextbox, password);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSignInButton
     '  Purpose:		  click Sign In button
     '  Updated History:
    /*********************************************************************************/
    public MailtrapLoginPage clickSignInButton() {
        click(signInButton);
        return this;
    }
//    public MailtrapLoginPage clickAcceptAllPopUp()
//    {
//        click(acceptAllButton);
//        return this;
//    }

    /*********************************************************************************
     '  Function Name:    loginWithACredential
     '  Purpose:		  enter login credential data in required fields and click Sign In button
     '  Params:
                          email - login email
                          password - login password
     '  Updated History:
    /*********************************************************************************/
    public MailtrapLoginPage loginWithACredential(String email, String password) {
        waitForVisibilityOfElementLocated(loginPageHeading);
        enterEmailAddress(email);
        clickNextButton();
        enterPassword(password);
        clickSignInButton();
        return this;
    }

//    public void acceptAllPopUp()
//    {
//        click(acceptAllButton);
//    }

}
