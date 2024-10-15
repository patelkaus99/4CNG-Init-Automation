package core.pages.ManageNetwork;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InviteOrganisationsPopup extends BasePage {

    private final By inviteOrganisationsPopupHeading = By.xpath("//h2[text()='Invite organisations']");

    private final By organisationEmailTextbox = By.id("email_address");

    private final By sendInvitationButton = By.xpath("//button[@data-testid='send_invitation-button']");
    private final By cancelButton = By.xpath("//button[@data-testid='cancel-button']");
    private final By closePopupButton = By.xpath("//button[@data-testid='modal-modal-close']");

    public InviteOrganisationsPopup(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isInviteOrganisationsPopupDisplayed
     '  Purpose:          This function returns Invite Organisations popup that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Invite Organisations popup is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isInviteOrganisationsPopupDisplayed() {
        waitForVisibilityOfElementLocated(inviteOrganisationsPopupHeading);
        return (isElementDisplayed(organisationEmailTextbox) &&
                isElementDisplayed(sendInvitationButton) &&
                isElementDisplayed(cancelButton));
    }

    /*********************************************************************************
     '  Function Name:    clickClosePopupButton
     '  Purpose:          click on 'X' button to close the popup
     '  Updated History:
    /*********************************************************************************/
    public InviteOrganisationsPopup clickClosePopupButton(){
        click(closePopupButton);
        return this;
    }
}