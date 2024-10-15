package core.pages.ManageNetwork;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NetworkInvitationsTab extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageNetworkPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-invitations']/a")
    private WebElement invitationsTab;

    @FindBy(id = "search_network_invitations")
    private WebElement searchInvitationsTextbox;

    @FindBy(xpath = "//button[@data-testid='invite_organisation-button']")
    private WebElement inviteOrganisationButton;

    public NetworkInvitationsTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isNetworkInvitationsPageDisplayed
     '  Purpose:          This function returns Network page > Invitations tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Network page > Invitations tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isNetworkInvitationsPageDisplayed() {
        waitForElementVisibility(manageNetworkPageHeading);
        return (isInvitationsTabSelected() &&
                searchInvitationsTextbox.isDisplayed() &&
                inviteOrganisationButton.isDisplayed() &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isInvitationsTabSelected
     '  Purpose:          This function returns Invitations tab that it is SELECTED or NOT
     '  Returns:		  true if Invitations tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isInvitationsTabSelected() {
        return (isElementDisplayedWithColor(invitationsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}