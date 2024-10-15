package core.pages.Policies;

import core.context.TestContext;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AwaitingAcceptanceFlyout extends BasePage {

    private final By policyFlyout = By.xpath("//div[@data-testid='policies_panel-flyout_panel-body_wrapper']");

    private final By clientNameLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//h2[contains(@data-testid,'heading')and text()]");
    private final By createdDateTimeLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//p[contains(@data-testid,'small_text')]");
    private final By policyReferenceNumberLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[1]/span");
    private final By policyStatusLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[2]/span");
    private final By policyProviderLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[3]/span");
    private final By policyProductLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[4]/span");
    private final By policyAnnualPremiumLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[7]/span");

    private final By applicationFormButton = By.xpath("//a[text()='Application Form']");

    private final By policyNumberTextbox = By.id("policy_number");
    private final By acceptButton = By.xpath("//button[@data-testid='accept_policy-button']");
    private final By declineButton = By.xpath("//button[@data-testid='decline_policy-button']");

    private final By closeButton = By.xpath("//button[contains(@data-testid,'flyout_panel-body_close')]");

    //Confirm decline policy popup
    private final By declineReasonTextarea = By.id("declined_reason");
    private final By confirmDeclineButton = By.xpath("//button[@data-testid='confirmation_modal_cancel-button']");
    private final By goBackButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");

    public AwaitingAcceptanceFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPolicyDetailFlyoutDisplayed
     '  Purpose:          This function returns Underwriting Summary page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Underwriting Summary page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPolicyDetailFlyoutDisplayed(){
        return isElementDisplayed(policyFlyout);
    }

    /*********************************************************************************
     '  Function Name:    isPolicyDetailMatchedWithOnboardedClientJourney
     '  Purpose:          This function returns Underwriting Summary page that it is DISPLAYED or NOT
     '  Returns:		  true if all details of policy is matched with onboarded client journey detail displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPolicyDetailMatchedWithOnboardedClientJourneyDetail(TestContext context){
        waitForVisibilityOfElementLocated(clientNameLabel);
        return (isElementDisplayed(createdDateTimeLabel) &&
                isElementDisplayed(policyReferenceNumberLabel) &&
                isElementDisplayed(policyStatusLabel) &&
                findElement(policyStatusLabel).getText().equals("Awaiting acceptance"));
    }

    /*********************************************************************************
     '  Function Name:    clickApplicationFormButton
     '  Purpose:		  click Application Form Button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptanceFlyout clickApplicationFormButton(){
        click(applicationFormButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getClientNameLabel
     '  Purpose:          get Client's name displayed on Policy detail flyout
     '  Returns:          Client's name on Policy detail flyout
     '  Updated History:
    /*********************************************************************************/
    public String getClientNameLabel(){
        return getElementText(clientNameLabel);
    }

    /*********************************************************************************
     '  Function Name:    getPolicyReferenceNumber
     '  Purpose:          get Policy's reference number displayed on Policy detail flyout
     '  Returns:          Policy's reference number on Policy detail flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyReferenceNumber(){
        return getElementText(policyReferenceNumberLabel);
    }

    /*********************************************************************************
     '  Function Name:    getPolicyStatus
     '  Purpose:          get Policy's status displayed on Policy detail flyout
     '  Returns:          Policy's status on Policy detail flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyStatus(){
        return getElementText(policyStatusLabel);
    }

    /*********************************************************************************
     '  Function Name:    getPolicyProvider
     '  Purpose:          get Policy's provider displayed on Policy detail flyout
     '  Returns:          Policy's provider on Policy detail flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyProvider(){
        return getElementText(policyProviderLabel);
    }

    /*********************************************************************************
     '  Function Name:    getPolicyProduct
     '  Purpose:          get Policy's product displayed on Policy detail flyout
     '  Returns:          Policy's product on Policy detail flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyProduct(){
        return getElementText(policyProductLabel);
    }

    /*********************************************************************************
     '  Function Name:    getPolicyAnnualPremium
     '  Purpose:          get Policy's Annual premium displayed on Policy detail flyout
     '  Returns:          Policy's Annual premium on Policy detail flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyAnnualPremium(){
        return getElementText(policyAnnualPremiumLabel);
    }

    /*********************************************************************************
     '  Function Name:    clickOnAcceptPolicyButton
     '  Purpose:		  click on Accept Policy button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptanceFlyout clickOnAcceptPolicyButton(){
        click(acceptButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDeclinePolicyButton
     '  Purpose:		  click on Decline Policy button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptanceFlyout clickOnDeclinePolicyButton(){
        click(declineButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPolicyNumber
     '  Purpose:		enter number of policy into textbox
     '  Params:			policyNumber - Number of policy
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptanceFlyout enterPolicyNumber(String policyNumber){
        clearAndSendKeys(policyNumberTextbox, policyNumber);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterDeclineReason
     '  Purpose:		enter reason of declining policy into textarea
     '  Params:			reason - Reason of declining policy
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptanceFlyout enterDeclineReason(String reason){
        clearAndSendKeys(declineReasonTextarea, reason);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnYesDeclineButtonInConfirmationPopup
     '  Purpose:		  click on Yes, Decline button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptanceFlyout clickOnYesDeclineButtonInConfirmationPopup(){
        click(confirmDeclineButton);
        return this;
    }
}
