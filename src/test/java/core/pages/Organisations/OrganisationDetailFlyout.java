package core.pages.Organisations;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrganisationDetailFlyout extends BasePage {

    private final By companyNameLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//h2[contains(@data-testid,'heading')and text()]");

    private final By organisationContactPhoneNumber = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[3]//span");
    private final By organisationContactName = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[5]//span");
    private final By organisationContactEmail = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div[6]//span");

    private final By manageOrganisationButton = By.xpath("//a[@data-testid='manage_organisation-button']");
    private final By deleteOrganisationButton = By.xpath("//button[@data-testid='delete_organisation-button']");

    private final By closeButton = By.xpath("//button[contains(@data-testid,'flyout_panel-body_close')]");

    public OrganisationDetailFlyout(WebDriver driver) {
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    getOrganisationContactPhoneNumber
     '  Purpose:          get organisation's contact phone number displayed on flyout
     '  Returns:          Organisation's contact phone number
     '  Updated History:
    /*********************************************************************************/
    public String getOrganisationContactPhoneNumber(){
        return getElementText(organisationContactPhoneNumber);
    }

    /*********************************************************************************
     '  Function Name:    getOrganisationContactName
     '  Purpose:          get organisation's contact name displayed on flyout
     '  Returns:          Organisation's contact name
     '  Updated History:
    /*********************************************************************************/
    public String getOrganisationContactName(){
        return getElementText(organisationContactName);
    }

    /*********************************************************************************
     '  Function Name:    getOrganisationContactEmail
     '  Purpose:          get organisation's contact email displayed on flyout
     '  Returns:          Organisation's contact email
     '  Updated History:
    /*********************************************************************************/
    public String getOrganisationContactEmail(){
        return getElementText(organisationContactEmail);
    }

    /*********************************************************************************
     '  Function Name:    clickManageOrganisationButton
     '  Purpose:          click on Manage Organisation button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public OrganisationDetailFlyout clickManageOrganisationButton(){
        waitForElementToBeClickable(manageOrganisationButton);
        click(manageOrganisationButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickDeleteOrganisationButton
     '  Purpose:          click on Delete Organisation button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public OrganisationDetailFlyout clickDeleteOrganisationButton(){
        waitForElementToBeClickable(deleteOrganisationButton);
        click(deleteOrganisationButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCloseButton
     '  Purpose:          click on 'X' button to close the flyout
     '  Updated History:
    /*********************************************************************************/
    public OrganisationDetailFlyout clickCloseButton(){
        click(closeButton);
        return this;
    }
}
