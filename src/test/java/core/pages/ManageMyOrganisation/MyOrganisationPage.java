package core.pages.ManageMyOrganisation;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyOrganisationPage extends BasePage {
    private final By myOrganisationPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()]");

    private final By detailsTab = By.xpath("//li[@data-testid='tab-details']/a");
    private final By usersTab = By.xpath("//li[@data-testid='tab-users']/a");
    private final By clientJourneysTab = By.xpath("//li[@data-testid='tab-client_journeys']/a");
    private final By settingsTab = By.xpath("//li[@data-testid='tab-settings']/a");
    private final By agencyCodesTab = By.xpath("//li[@data-testid='tab-agency_codes']/a");
    private final By policiesTab = By.xpath("//li[@data-testid='tab-policies']/a");
    private final By approvalTab = By.xpath("//li[@data-testid='tab-approval']/a");
    private final By notesTab = By.xpath("//li[@data-testid='tab-notes']/a");
    private final By documentsTab = By.xpath("//li[@data-testid='tab-documents']/a");

    public MyOrganisationPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    clickDetailsTab
     '  Purpose:          click on Details tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickDetailsTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);
        click(detailsTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickUsersTab
     '  Purpose:          click on Users tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickUsersTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);
        click(usersTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickClientJourneysTab
     '  Purpose:          click on Client Journeys tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickClientJourneysTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(clientJourneysTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSettingsTab
     '  Purpose:          click on Settings tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickSettingsTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(settingsTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAgencyCodesTab
     '  Purpose:          click on Agency Codes tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickAgencyCodesTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(agencyCodesTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickPoliciesTab
     '  Purpose:          click on Policies tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickPoliciesTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(policiesTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickApprovalTab
     '  Purpose:          click on Approval tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickApprovalTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(approvalTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickNotesTab
     '  Purpose:          click on Notes tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickNotesTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(notesTab);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickDocumentsTab
     '  Purpose:          click on Documents tab on my Organisation page
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationPage clickDocumentsTab(){
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);click(clientJourneysTab);
        click(documentsTab);
        return this;
    }
}
