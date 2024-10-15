package core.pages.Journey.Vitality;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class VitalityHealthPortalPage extends BasePage {

    @FindBy(xpath = "//form[@id='loginForm']//h2[text()='Log in']")
    private WebElement vitalityHealthPortalLoginPageHeading;

    @FindBy(id = "username")
    private WebElement usernameTextbox;

    @FindBy(id = "password")
    private WebElement passwordTextbox;

    @FindBy(id = "AdviserHubLoginButton")
    private WebElement loginButton;

    public VitalityHealthPortalPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isVitalityHealthPortalLoginPageDisplayed
     '  Purpose:          This function returns VitalityHealth portal - Login page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of VitalityHealth portal - Login page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isVitalityHealthPortalLoginPageDisplayed() {
        waitForElementVisibility(vitalityHealthPortalLoginPageHeading);
        return (usernameTextbox.isDisplayed() &&
                passwordTextbox.isDisplayed() &&
                loginButton.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isVitalityPortalLinkCorrect
     '  Purpose:          This function returns is VitalityHealth portal link CORRECT or NOT
     '  Returns:		  true if VitalityHealth portal link is correct, else false
     '  Updated History:
    /*********************************************************************************/
    public boolean isVitalityPortalLinkCorrect(){
        return (getCurrentUrl().equals("http://adviserhub.vitality.co.uk/health-insurance/account") ||
                getCurrentUrl().equals("https://adviserhub.vitality.co.uk/identity/login/adviserhub/Wso2IdentityServer?ReturnUrl=/health-insurance/account") ||
                getCurrentUrl().contains("https://apis.vitality.co.uk/authenticationendpoint/adviser_health_login.jsp?")
        );
    }
}
