package core.pages.AddProvider;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddProviderPage extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Add provider']")
    private WebElement addProviderPageHeading;

    @FindBy(xpath = "//button[contains(@data-testid,'upload-provider-logo')]")
    private WebElement uploadPhotoButton;

    @FindBy(id = "provider_key")
    private WebElement providerKeyDropdown;

    @FindBy(id = "name")
    private WebElement companyNameTextbox;

    @FindBy(id = "description")
    private WebElement descriptionTextarea;

    @FindBy(id = "registration_number")
    private WebElement registrationNumberTextbox;

    @FindBy(id = "primary_contact_email")
    private WebElement primaryContactEmailTextbox;

    @FindBy(id = "website_hydrated_input")
    private WebElement companyWebsiteTextbox;

    @FindBy(id = "risk_email")
    private WebElement riskEmailTextbox;

    @FindBy(id = "underwriting_email")
    private WebElement underwritingEmailTextbox;

    @FindBy(id = "onboarding_email")
    private WebElement onboardingEmailTextbox;

    @FindBy(id = "agency_codes_email")
    private WebElement agencyCodesEmailTextbox;

    @FindBy(xpath = "//button[contains(@data-testid,'additional_contact_details')]")
    private WebElement addAdditionalContactDetailButton;

    @FindBy(xpath = "//button[contains(@data-testid,'add_provider')]")
    private WebElement addProviderButton;

    @FindBy(xpath = "//button[contains(@data-testid,'cancel')]")
    private WebElement cancelButton;

    public AddProviderPage (WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAddProviderPageDisplayed
     '  Purpose:          This function returns Add Provider page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Add Provider page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAddProviderPageDisplayed() {
        waitForElementVisibility(addProviderPageHeading);
        return (uploadPhotoButton.isDisplayed() &&
                providerKeyDropdown.isDisplayed() &&
                companyNameTextbox.isDisplayed() &&
                descriptionTextarea.isDisplayed() &&
                registrationNumberTextbox.isDisplayed() &&
                primaryContactEmailTextbox.isDisplayed() &&
                companyWebsiteTextbox.isDisplayed() &&
                riskEmailTextbox.isDisplayed() &&
                underwritingEmailTextbox.isDisplayed() &&
                onboardingEmailTextbox.isDisplayed() &&
                agencyCodesEmailTextbox.isDisplayed() &&
                addAdditionalContactDetailButton.isDisplayed() &&
                addProviderButton.isDisplayed() &&
                cancelButton.isDisplayed());
    }
}
