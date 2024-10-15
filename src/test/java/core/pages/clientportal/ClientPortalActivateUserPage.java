package core.pages.clientportal;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalActivateUserPage extends BasePage {
    private final By clientPortalActivateUserPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Activate user']");

    private final By passwordTextbox = By.id("password");
    private final By confirmationPasswordTextbox = By.id("password_confirmation");
    private final By activateUserButton = By.xpath("//button[@data-testid='activate_user-button']");

    public ClientPortalActivateUserPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isActivateUserPageDisplayed
     '  Purpose:          This function returns Activate user page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Activate user page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isActivateUserPageDisplayed() {
        waitForVisibilityOfElementLocated(clientPortalActivateUserPageHeading);
        return (isElementDisplayed(passwordTextbox) &&
                isElementDisplayed(confirmationPasswordTextbox) &&
                isElementDisplayed(activateUserButton));
    }

    /*********************************************************************************
     '  Function Name:    enterPasswords
     '  Purpose:		  Enter client's password in Password textbox
     '  Params:			  password - client's password
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalActivateUserPage enterPasswords(String password) {
        clearAndSendKeys(passwordTextbox, password);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterConfirmationPassword
     '  Purpose:		  Enter confirmation password in Confirmation Password textbox
     '  Params:			  password - confirmation password
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalActivateUserPage enterConfirmationPassword(String password) {
        clearAndSendKeys(confirmationPasswordTextbox, password);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickActivateUserButton
     '  Purpose:		  click on Activate user button
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalActivateUserPage clickActivateUserButton(){
        click(activateUserButton);
        return this;
    }
}
