package core.pages.ManageProvider;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProviderDetailsTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageProviderPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-details']/a")
    private WebElement detailsTab;

    @FindBy(xpath = "//label[text()='Provider key']/following-sibling::div/span")
    private WebElement providerKeyLabel;

    @FindBy(xpath = "//label[text()='Company name']/following-sibling::div/span")
    private WebElement companyNameLabel;

    @FindBy(xpath = "//label[text()='Description']/following-sibling::div/span")
    private WebElement descriptionLabel;

    @FindBy(xpath = "//label[text()='Registration number']/following-sibling::div/span")
    private WebElement registrationNumberLabel;

    @FindBy(xpath = "//label[text()='Primary contact email']/following-sibling::div/a")
    private WebElement primaryContactEmailLabel;

    @FindBy(xpath = "//label[text()='Company website']/following-sibling::div/a")
    private WebElement companyWebsiteLabel;

    @FindBy(xpath = "//label[text()='Risk email']/following-sibling::div/a")
    private WebElement riskEmailLabel;

    @FindBy(xpath = "//label[text()='Underwriting email']/following-sibling::div/a")
    private WebElement underwritingEmailLabel;

    @FindBy(xpath = "//label[text()='Onboarding email']/following-sibling::div/a")
    private WebElement onboardingEmailLabel;

    @FindBy(xpath = "//label[text()='Agency codes email']/following-sibling::div/a")
    private WebElement agencyCodesEmailLabel;

    @FindBy(xpath = "//label[text()='Email address']/following-sibling::div/a")
    private WebElement emailAddressLabel;

    @FindBy(xpath = "//button[@data-testid='update_provider_information-button']")
    private WebElement updateProviderInformationButton;

    public ProviderDetailsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isProviderDetailsPageDisplayed
     '  Purpose:          This function returns Provider page > Details tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Provider page > Details tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isProviderDetailsPageDisplayed() {
        waitForElementVisibility(manageProviderPageHeading);
        return (isDetailsTabSelected() &&
                providerKeyLabel.isDisplayed() &&
                companyNameLabel.isDisplayed() &&
                descriptionLabel.isDisplayed() &&
                registrationNumberLabel.isDisplayed() &&
                primaryContactEmailLabel.isDisplayed() &&
                companyWebsiteLabel.isDisplayed() &&
                riskEmailLabel.isDisplayed() &&
                underwritingEmailLabel.isDisplayed() &&
                onboardingEmailLabel.isDisplayed() &&
                agencyCodesEmailLabel.isDisplayed() &&
                emailAddressLabel.isDisplayed() &&
                updateProviderInformationButton.isDisplayed());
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
