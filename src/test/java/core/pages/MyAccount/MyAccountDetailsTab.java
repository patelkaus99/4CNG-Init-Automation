package core.pages.MyAccount;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountDetailsTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='My Account']")
    private WebElement myAccountPagePageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-details']/a")
    private WebElement detailsTab;

    @FindBy(xpath = "//label[text()='Full name']/following-sibling::div/span")
    private WebElement fullNameLabel;

    @FindBy(xpath = "//label[text()='Email address']/following-sibling::div//span")
    private WebElement emailAddressLabel;

    @FindBy(xpath = "//label[text()='Account type']/following-sibling::div/span")
    private WebElement accountTypeLabel;

    @FindBy(xpath = "//button[@data-testid='update_personal_information-button']")
    private WebElement updatePersonalInformationButton;

    @FindBy(xpath = "//button[@data-testid='change_password-button']")
    private WebElement changePasswordButton;

    @FindBy(xpath = "//button[@data-testid='change_two_factor_authentication-button']")
    private WebElement addTwoFactorAuthenticationButton;

    public MyAccountDetailsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isMyAccountDetailsPageDisplayed
     '  Purpose:          This function returns My Account page > Details tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of My Account page > Details tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMyAccountDetailsPageDisplayed() {
        waitForElementVisibility(myAccountPagePageHeading);
        return (isDetailsTabSelected() &&
                accountTypeLabel.isDisplayed() &&
                emailAddressLabel.isDisplayed() &&
                accountTypeLabel.isDisplayed() &&
                updatePersonalInformationButton.isDisplayed() &&
                changePasswordButton.isDisplayed() &&
                addTwoFactorAuthenticationButton.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isDetailsTabSelected
     '  Purpose:          This function returns Details tab that it is SELECTED or NOT
     '  Returns:		  true if Details tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDetailsTabSelected() {
        return (isElementDisplayedWithColor(detailsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}
