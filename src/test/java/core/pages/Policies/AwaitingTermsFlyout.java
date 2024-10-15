package core.pages.Policies;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AwaitingTermsFlyout extends BasePage {

    private final By policyFlyout = By.xpath("//div[@data-testid='policies_panel-flyout_panel-body_wrapper']");

    private final By clientNameLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//h2[contains(@data-testid,'heading')and text()]");
    private final By createdDateTimeLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//p[contains(@data-testid,'small_text')]");
    private final By policyReferenceNumberLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[1]/span");
    private final By underwritingStatusLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[2]/span");
    private final By policyProviderLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[3]/span");
    private final By policyProductLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[4]/span");

    private final By messageButton = By.xpath("//button[@data-testid='messaging_modal-button']");
    private final By addExclusionButton = By.xpath("//button[@data-testid='edit_policy_exclusions-button']");
    private final By acceptWithExclusionButton = By.xpath("//button[@data-testid='accept_underwriting_with_exclusions-button']");
    private final By acceptButton = By.xpath("//button[@data-testid='accept_underwriting-button']");
    private final By requestInformationButton = By.xpath("//button[@data-testid='request_more_info-button']");
    private final By declineButton = By.xpath("//button[@data-testid='decline_underwriting-button']");
    private final By closeFlyoutButton = By.xpath("//button[contains(@data-testid,'flyout_panel-body_close')]");

    //Policy exclusions popup locators:
    private final By applicantDropdown = By.id("policy_applicant_id");
    private final By exclusionTextarea = By.id("exclusion");
    private final By addButton = By.xpath("//button[@data-testid='add_policy_exclusion-button']");
    private final By closeAddExclusionButton = By.xpath("//button[@data-testid='add_exclusion_cancel-button']");

    //Request information popup locators:
    private final By moreInfoRequiredTextarea = By.id("more_info_required");
    private final By okButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");

    //Confirm decline popup locators:
    private final By declineReasonTextarea = By.id("underwriting_declined_reason");
    private final By confirmDeclineButton = By.xpath("//button[@data-testid='confirmation_modal_cancel-button']");
    private final By goBackButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");

    public AwaitingTermsFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAwaitingTermsFlyoutDisplayed
     '  Purpose:          This function returns Awaiting Terms flyout that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Awaiting Terms flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAwaitingTermsFlyoutDisplayed(){
        waitForVisibilityOfElementLocated(policyFlyout);
        waitForVisibilityOfElementLocated(clientNameLabel);
        return (isElementDisplayed(messageButton) && isElementDisplayed(addExclusionButton) &&
                isElementDisplayed(acceptButton) && isElementDisplayed(requestInformationButton) &&
                isElementDisplayed(declineButton));
    }

    /*********************************************************************************
     '  Function Name:    clickCloseFlyoutButton
     '  Purpose:          click on 'X' button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickCloseFlyoutButton(){
        waitForVisibilityOfElementLocated(clientNameLabel);
        click(closeFlyoutButton);
        return this;
    }

    /** ------------------------------ Add exclusions ------------------------------ **/

    /*********************************************************************************
     '  Function Name:    clickAddExclusionButton
     '  Purpose:          click on Add Exclusion button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickAddExclusionButton(){
        waitForVisibilityOfElementLocated(clientNameLabel);
        click(addExclusionButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectApplicant
     '  Purpose:		Select Name of applicant has exclusion in Applicant dropdown list
     '  Params:			applicantName - Name of applicant has exclusion
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout selectFirstApplicant(){
        selectDropdownOption(applicantDropdown, 1);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterExclusion
     '  Purpose:		enter exclusion into textarea
     '  Params:			exclusion - exclusion details
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout enterExclusion(String exclusion){
        clearAndSendKeys(exclusionTextarea, exclusion);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddButtonInConfirmationPopup
     '  Purpose:		  click on Add button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickAddButtonInConfirmationPopup(){
        click(addButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCloseButtonInConfirmationPopup
     '  Purpose:		  click on Close button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickCloseButtonInConfirmationPopup(){
        click(closeAddExclusionButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAcceptWithExclusionButton
     '  Purpose:		  click on Accept with exclusion button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickAcceptWithExclusionButton(){
        click(acceptWithExclusionButton);
        return this;
    }

    /** ------------------------------ Accept ------------------------------ **/

    /*********************************************************************************
     '  Function Name:    clickAcceptButton
     '  Purpose:          click on Accept button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickAcceptButton(){
        waitForVisibilityOfElementLocated(clientNameLabel);
        click(acceptButton);
        return this;
    }

    /** ------------------------------ Request information ------------------------------ **/

    /*********************************************************************************
     '  Function Name:    clickRequestInformationButton
     '  Purpose:          click on Request Information button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickRequestInformationButton(){
        waitForVisibilityOfElementLocated(clientNameLabel);
        click(requestInformationButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterRequestInformation
     '  Purpose:		enter Request information of policy into textarea
     '  Params:			requestInformation - request information of policy
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout enterRequestInformation(String requestInformation){
        clearAndSendKeys(moreInfoRequiredTextarea, requestInformation);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnOKButtonInConfirmationPopup
     '  Purpose:		  click on Ok button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickOnOKButtonInConfirmationPopup(){
        click(okButton);
        return this;
    }

    /** ------------------------------ Decline ------------------------------ **/

    /*********************************************************************************
     '  Function Name:    clickDeclineButton
     '  Purpose:          click on Decline button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickDeclineButton(){
        waitForVisibilityOfElementLocated(clientNameLabel);
        click(declineButton);
        return this;
    }
    /*********************************************************************************
     '  Function Name:    enterDeclineReason
     '  Purpose:		enter reason of declining policy into textarea
     '  Params:			reason - Reason of declining policy
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout enterDeclineReason(String reason){
        clearAndSendKeys(declineReasonTextarea, reason);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnYesDeclineButtonInConfirmationPopup
     '  Purpose:		  click on Yes, Decline button
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsFlyout clickOnYesDeclineButtonInConfirmationPopup(){
        click(confirmDeclineButton);
        return this;
    }

}
