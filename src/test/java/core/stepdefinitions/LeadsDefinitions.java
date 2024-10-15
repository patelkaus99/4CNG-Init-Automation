package core.stepdefinitions;

import core.context.TestContext;
import core.enums.EndPoint;
import core.factory.PageFactoryManager;
import core.pages.Leads.CommenceJourneyPopup;
import core.pages.Leads.LeadDetailFlyout;
import core.pages.generic.FlashMessage;
import core.pages.AddLead.AddLeadPage;
import core.pages.Leads.ManageLeadsPage;
import core.utils.DateTimeUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LeadsDefinitions {
    private final TestContext context;
    public final AddLeadPage addLeadPage;
    public final ManageLeadsPage leadsPage;
    public final LeadDetailFlyout leadDetailFlyout;
    public final CommenceJourneyPopup commenceJourneyPopup;
    public final FlashMessage flashMessage;

    public LeadsDefinitions(TestContext context) {
        this.context = context;
        addLeadPage = PageFactoryManager.getAddLeadPage(context.driver);
        leadsPage = PageFactoryManager.getManageLeadsPage(context.driver);
        leadDetailFlyout = PageFactoryManager.getLeadDetailFlyout(context.driver);
        commenceJourneyPopup = PageFactoryManager.getCommenceJourneyPopup(context.driver);
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
    }

    @Given("I am on the Add Lead page")
    public void iMOnTheAddLeadPage() {
        addLeadPage.load(EndPoint.ADD_LEAD_PAGE.url);
    }

    @Given("I am on the Manage Leads page")
    public void iMOnTheManageLeadsPage() {
        leadsPage.load(EndPoint.MANAGE_LEAD_PAGE.url);
        context.softAssertion.assertTrue(leadsPage.isManageLeadPageDisplayed(), "Manage Leads page is displayed with ERROR");
    }

    @When("I enter all required fields on Add Lead page with current timestamp")
    public void iEnterAllRequiredFieldsOnAddLeadPageWithCurrentTimestamp() throws Exception{
        String timestamp = DateTimeUtils.getStringCurrentDate("ddMMyyyyHHmmss");
        context.leadDetails.setLeadEmailAddress(String.format(context.leadDetails.getLeadEmailAddress(),timestamp));
        addLeadPage.enterValuesIntoAllRequiredFields(context.leadDetails);
    }

    @When("I enter all required fields on Add Lead page with lead info for client journey")
    public void iEnterAllRequiredFieldsOnAddLeadPageWithLeadInfoForClientJourney() throws Exception{
        addLeadPage.enterValuesIntoAllRequiredFields(context,context.getClientJourney());
    }

    @And("I click on Create Lead button")
    public void iClickOnCreateLeadButton() {
        addLeadPage.clickOnCreateLeadButton();
    }

    @Then("I verify Lead successfully added text message")
    public void iVerifyLeadSuccessfullyAddedTextMessage() {
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Lead has been successfully added",
                "Add lead successfully flash message is displayed with ERROR");
        flashMessage.clickCloseSuccessMsgButton();
    }

    @And("I verify created lead account is displayed on Manage Lead page with correct email")
    public void iVerifyCreatedLeadAccountIsDisplayedOnManageLeadPageWithCorrectEmail() {
        context.softAssertion.assertTrue(leadsPage.isCreatedLeadAccountDisplayWithCorrectDetails(context),
                "Created Lead Account is displayed with ERROR");
    }

    @When("I close the notification text message")
    public void iCloseTheNotificationTextMessage() {
        flashMessage.clickCloseSuccessMsgButton();
    }

    @And("I click on meat ball icon at the end of created lead info 's row")
    public void iClickOnMeatBallIconAtTheEndOfCreatedLeadInfoSRow() {
        leadsPage.clickMeatBallIconAtTheEndOfFirstLeadInfoSRow();
    }

    @And("I click on Start Journey button on flyout panel")
    public void iClickOnStartJourneyButtonOnFlyoutPanel() {
        leadDetailFlyout.clickStartJourneyButton();
    }

    @When("I select Private Medical Insurance type and click Yes button on Commence Journey popup display")
    public void iSelectPMITypeAndClickYesButtonOnCommenceJourneyPopupDisplay() {
        commenceJourneyPopup.selectProductType("Private Medical Insurance");
        commenceJourneyPopup.clickOnYesButton();
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed when Start journey");
    }

    @Then("I verify Client journey started successfully text message")
    public void iVerifyClientJourneyStartedSuccessfullyTextMessage() {
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Client journey started successfully",
                "Client journey started successfully flash message is displayed with ERROR");
        flashMessage.clickCloseSuccessMsgButton();
    }
}
