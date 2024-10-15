package core.pages.Journey.policy;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneySubmitToProviderPage extends BasePage {

    private final By submitToProviderPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Submit to provider']");
    private final By submitToProviderIntroducedText = By.xpath("//p[@data-testid='journey_page-subtitle']");

    private final By submitPolicyToProviderButton = By.xpath("//button[@data-testid='submit_policy_provider-button']");
    private final By resubmitPolicyToProviderButton = By.xpath("//button[@data-testid='resubmit_policy_provider-button']");

    private final By submitToProviderHelperText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");
    private final By underwritingAssessmentDetailsHeading = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']/h4");
    private final By underwritingAssessmentDetailsNote = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']/p[1]");

    private String toggleButtonOfClientHappyToProceedXpathLocator = "//div[@data-testid='client_happy_to_proceed_with_providers_terms-toggle-options']";

    public JourneySubmitToProviderPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isSubmitToProviderPageDisplayed
     '  Purpose:          This function returns Submit to provider page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Submit to provider page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSubmitToProviderPageDisplayed() {
        waitForVisibilityOfElementLocated(submitToProviderPageHeading);
        return findElement("xpath", toggleButtonOfClientHappyToProceedXpathLocator).isDisplayed();
    }

    /*********************************************************************************
     '  Function Name:    getSubmitToProviderIntroducedText
     '  Purpose:		  get Submit To Provider introduced text displayed on Submit To Provider page
     '  Returns:          String of Submit To Provider introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getSubmitToProviderIntroducedText(){
        return getElementText(submitToProviderIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    getSubmitToProviderHelperText
     '  Purpose:          This function returns Submit To Provider helper text
     '  Returns:		  String of Submit To Provider helper text
     '  Updated History:
    /*********************************************************************************/
    public String getSubmitToProviderHelperText(){
        return getElementText(submitToProviderHelperText);
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingAssessmentDetailsHeadingText
     '  Purpose:          This function returns Underwriting assessment heading in helper text container
     '  Returns:		  String of Underwriting assessment heading text
     '  Updated History:
     /*********************************************************************************/
    public String getUnderwritingAssessmentDetailsHeadingText(){
        return getElementText(underwritingAssessmentDetailsHeading);
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingAssessmentDetailsNoteText
     '  Purpose:          This function returns Underwriting assessment note in helper text container
     '  Returns:		  String of Underwriting assessment note text
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingAssessmentDetailsNoteText(){
        return getElementText(underwritingAssessmentDetailsNote);
    }

    /*********************************************************************************
     '  Function Name:    clickSubmitPolicyToProviderButton
     '  Purpose:		  click Submit policy to provider button
     '  Updated History:
    /*********************************************************************************/
    public JourneySubmitToProviderPage clickSubmitPolicyToProviderButton() {
        click(submitPolicyToProviderButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickResubmitPolicyToProviderButton
     '  Purpose:		  click Resubmit policy to provider button
     '  Updated History:
    /*********************************************************************************/
    public JourneySubmitToProviderPage clickResubmitPolicyToProviderButton() {
        click(resubmitPolicyToProviderButton);
        return this;
    }
}
