package core.stepdefinitions;

import core.context.TestContext;
import core.pages.ManageMyOrganisation.MyOrganisationApprovalTab;
import core.pages.ManageMyOrganisation.MyOrganisationPage;
import core.pages.Organisations.ManageOrganisationsPage;
import core.pages.Organisations.OrganisationDetailFlyout;
import core.pages.generic.ConfirmationPopup;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;

public class OrganisationDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final ManageOrganisationsPage manageOrganisationsPage;
    private final OrganisationDetailFlyout organisationDetailFlyout;
    private final MyOrganisationPage myOrganisationPage;
    private final MyOrganisationApprovalTab myOrganisationApprovalTab;
    private final ConfirmationPopup confirmationPopup;

    public OrganisationDefinitions(TestContext context) {
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        manageOrganisationsPage = new ManageOrganisationsPage(context.driver);
        organisationDetailFlyout = new OrganisationDetailFlyout(context.driver);
        myOrganisationPage = new MyOrganisationPage(context.driver);
        myOrganisationApprovalTab = new MyOrganisationApprovalTab(context.driver);
        confirmationPopup = new ConfirmationPopup(context.driver);
    }


    @And("I click on meat ball icon at the row of newly created Organisation account")
    public void iClickOnMeatBallIconAtTheRowOfNewlyCreatedOrganisationAccount() {
        manageOrganisationsPage.doubleClickSortID();
        manageOrganisationsPage.sleep(500);
        manageOrganisationsPage.clickMeatBallIconAtOrganisationInfoSRow(context.registrationsData.getRegisEmailAddress());
    }

    @And("I approve and activate Organisation account")
    public void iApproveAndActivateOrganisationAccount() {
        organisationDetailFlyout.clickManageOrganisationButton();
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed");
        myOrganisationPage.clickApprovalTab();
        context.softAssertion.assertTrue(myOrganisationApprovalTab.isOrganisationApprovalPageDisplayed(),
                "Approval tab under Organisation page is displayed with ERROR");

        myOrganisationApprovalTab.clickBypassDueDiligenceCheckbox();
        confirmationPopup.clickConfirmButton();

        myOrganisationApprovalTab.clickActivateButton();
        confirmationPopup.clickConfirmButton();
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Organisation has been successfully activated",
                "Organisation activated successfully flash message is displayed with ERROR");
        flashMessage.clickCloseSuccessMsgButton();
    }
}
