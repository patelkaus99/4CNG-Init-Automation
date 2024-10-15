package core.pages.MyAccount;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountSettingsTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='My Account']")
    private WebElement myAccountPagePageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-settings']/a")
    private WebElement settingsTab;

    @FindBy(xpath = "//button[@data-testid='simulation-mode-toggle-option_yes']")
    private WebElement simulationModeYesToggleSwitch;

    @FindBy(xpath = "//button[@data-testid='simulation-mode-toggle-option_no']")
    private WebElement simulationModeNoToggleSwitch;

    @FindBy(xpath = "//button[@data-testid='receive-password-expiration-toggle-option_yes']")
    private WebElement receivePasswordExpirationYesToggleSwitch;

    @FindBy(xpath = "//button[@data-testid='receive-password-expiration-toggle-option_yes']")
    private WebElement receivePasswordExpirationNoToggleSwitch;

    public MyAccountSettingsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isMyAccountSettingsPageDisplayed
     '  Purpose:          This function returns My Account page > Settings tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of My Account page > Settings tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMyAccountSettingsPageDisplayed() {
        waitForElementVisibility(myAccountPagePageHeading);
        return (isSettingsTabSelected());
    }

    /*********************************************************************************
     '  Function Name:    isSettingsTabSelected
     '  Purpose:          This function returns Settings tab that it is SELECTED or NOT
     '  Returns:		  true if Settings tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSettingsTabSelected() {
        return (isElementDisplayedWithColor(settingsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}