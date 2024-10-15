package core.pages.clientportal;

import core.pages.BasePage;
import core.utils.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalLoginPage extends BasePage {
    private final By loginPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Sign in']");

    private final By emailAddressTextbox = By.id("email");
    private final By passwordTextbox = By.id("password");

    private final By signInButton = By.xpath("//button[@type='submit']");

    public ClientPortalLoginPage(WebDriver driver) {
        super(driver);
    }

    public void loadClientPortal(String endPoint) {
        driver.get(ConfigLoader.getInstance().getClientPortalUrl() + endPoint);
    }

    /*********************************************************************************
     '  Function Name:    isLoginPageDisplayed
     '  Purpose:          This function returns Login page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Login page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isLoginPageDisplayed() {
        waitForVisibilityOfElementLocated(loginPageHeading);
        return (isElementDisplayed(emailAddressTextbox) &&
                isElementDisplayed(passwordTextbox) &&
                isElementDisplayed(signInButton));
    }

    /*********************************************************************************
     '  Function Name:    enterEmailAddress
     '  Purpose:		  enter login email address in Your email address textbox
     '  Params:			  email - login email
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalLoginPage enterEmailAddress(String email) {
        clearAndSendKeys(emailAddressTextbox, email);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPassword
     '  Purpose:		  enter login password in Your password textbox
     '  Params:			  password - login password
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalLoginPage enterPassword(String password) {
        clearAndSendKeys(passwordTextbox, password);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSignInButton
     '  Purpose:		  click Sign In button
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalLoginPage clickSignInButton() {
        click(signInButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    loginWithACredential
     '  Purpose:		  enter login credential data in required fields and click Sign In button
     '  Params:           email - login email
                          password - login password
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalLoginPage loginWithACredential(String email, String password) {
        waitForVisibilityOfElementLocated(loginPageHeading);
        return enterEmailAddress(email)
                .enterPassword(password)
                .clickSignInButton();
    }
}
