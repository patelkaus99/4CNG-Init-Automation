package core.pages.Journey.quotes;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyProviderContactDetailsPopup extends BasePage {
    private final By configureQuotesFlyoutPanel = By.xpath("//div[@data-testid='configure_quotes_panel-flyout_panel-wide_body_wrapper']");
    private final By contactDetailsPopupHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Contact details']]");

    private final By primaryContactEmailText = By.xpath("//label[text()='Primary contact email']/following-sibling::div/a");
    private final By companyWebsiteText = By.xpath("//label[text()='Company website']/following-sibling::div/a");
    private final By riskEmailText = By.xpath("//label[text()='Risk email']/following-sibling::div/a");
    private final By underwritingEmailText = By.xpath("//label[text()='Underwriting email']/following-sibling::div/a");
    private final By onboardingEmailText = By.xpath("//label[text()='Onboarding email']/following-sibling::div/a");
    private final By agencyCodesEmailText = By.xpath("//label[text()='Agency codes email']/following-sibling::div/a");
    private final By additionalContactEmailText = By.xpath("//label[text()='Email address']/following-sibling::div/a");

    private final By closeButton = By.xpath("//button[@data-testid='provider_info_close-button']");

    public JourneyProviderContactDetailsPopup(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    getPrimaryContactEmail
     '  Purpose:		  get Primary contact email displayed on Contact Details popup
     '  Returns:          String of Primary contact email
     '  Updated History:
    /*********************************************************************************/
    public String getPrimaryContactEmail(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(primaryContactEmailText).getText();
    }

    /*********************************************************************************
     '  Function Name:    getCompanyWebsite
     '  Purpose:		  get Company website displayed on Contact Details popup
     '  Returns:          String of Company website
     '  Updated History:
    /*********************************************************************************/
    public String getCompanyWebsite(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(companyWebsiteText).getText();
    }

    /*********************************************************************************
     '  Function Name:    getRiskEmail
     '  Purpose:		  get Risk email displayed on Contact Details popup
     '  Returns:          String of Risk email
     '  Updated History:
    /*********************************************************************************/
    public String getRiskEmail(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(riskEmailText).getText();
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingEmail
     '  Purpose:		  get Underwriting email displayed on Contact Details popup
     '  Returns:          String of Underwriting email
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingEmail(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(underwritingEmailText).getText();
    }

    /*********************************************************************************
     '  Function Name:    getOnboardingEmail
     '  Purpose:		  get Onboarding email displayed on Contact Details popup
     '  Returns:          String of Onboarding email
     '  Updated History:
    /*********************************************************************************/
    public String getOnboardingEmail(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(onboardingEmailText).getText();
    }

    /*********************************************************************************
     '  Function Name:    getAgencyCodesEmail
     '  Purpose:		  get Agency codes email displayed on Contact Details popup
     '  Returns:          String of Agency codes email
     '  Updated History:
    /*********************************************************************************/
    public String getAgencyCodesEmail(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(agencyCodesEmailText).getText();
    }

    /*********************************************************************************
     '  Function Name:    getAdditionalContactEmail
     '  Purpose:		  get Additional contact email displayed on Contact Details popup
     '  Returns:          String of Additional contact email
     '  Updated History:
    /*********************************************************************************/
    public String getAdditionalContactEmail(){
        waitForVisibilityOfElementLocated(contactDetailsPopupHeading);
        return findElement(additionalContactEmailText).getText();
    }

    /*********************************************************************************
     '  Function Name:    clickCloseButton
     '  Purpose:		  click on Close button on Contact details popup
     '  Updated History:
    /*********************************************************************************/
    public JourneyProviderContactDetailsPopup clickCloseButton(){
        click(closeButton);
        return this;
    }
}
