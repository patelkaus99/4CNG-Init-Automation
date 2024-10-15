package core.stepdefinitions;

import com.github.dockerjava.api.exception.NotFoundException;
import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.Policies.AcceptedPage;
import core.pages.Policies.AwaitingAcceptancePage;
import core.pages.Policies.AwaitingAcceptanceFlyout;
import core.pages.Policies.DeclinedPage;
import core.pages.generic.FlashMessage;
import core.utils.DownloadUtils;
import core.utils.RandomUtils;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import org.testng.Assert;

import java.io.IOException;

public class AwaitingAcceptanceDefinitions {
    private final TestContext context;
    private final AwaitingAcceptancePage awaitingAcceptancePage;
    private final AwaitingAcceptanceFlyout awaitingAcceptanceFlyout;
    private final AcceptedPage acceptedPage;
    private final DeclinedPage declinedPage;
    private final FlashMessage flashMessage;

    public AwaitingAcceptanceDefinitions(TestContext context){
        this.context = context;
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
        awaitingAcceptancePage = new AwaitingAcceptancePage(context.driver);
        awaitingAcceptanceFlyout = new AwaitingAcceptanceFlyout(context.driver);
        acceptedPage = new AcceptedPage(context.driver);
        declinedPage = new DeclinedPage(context.driver);
    }

    @And("I should see Awaiting Acceptance page with Policy detail flyout opened")
    public void iShouldSeeAwaitingAcceptancePageWithPolicyDetailFlyoutOpened() {
        Assert.assertTrue(awaitingAcceptanceFlyout.isPolicyDetailFlyoutDisplayed(), "Awaiting Acceptance detail flyout in Awaiting Acceptance page is NOT displayed");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed");

        String expectedClientName = context.clientJourneyContext.getPrimaryApplicantFullName();
        if (!context.getClientJourney().getPrimaryTitle().equals("Other")){
            expectedClientName = context.getClientJourney().getPrimaryTitle() + " " + expectedClientName;
        }
        context.softAssertion.assertEquals(awaitingAcceptanceFlyout.getClientNameLabel(),expectedClientName,
                "Client Name of policy is displayed incorrectly.");
        if(context.clientJourneyContext.getProvider().equals("VitalityHealth")){
            context.clientJourneyContext.setPolicyReferenceID(awaitingAcceptanceFlyout.getPolicyReferenceNumber());
        } else {
            context.softAssertion.assertEquals(awaitingAcceptanceFlyout.getPolicyReferenceNumber(), context.clientJourneyContext.getPolicyReferenceID(),
                    "Policy reference number of policy is displayed incorrectly.");
        }
        context.softAssertion.assertEquals(awaitingAcceptanceFlyout.getPolicyProvider(), context.clientJourneyContext.getProvider(),
                "Provider of policy is displayed incorrectly.");
        context.softAssertion.assertEquals(awaitingAcceptanceFlyout.getPolicyProduct(), context.clientJourneyContext.getProduct(),
                "Product of policy is displayed incorrectly.");
    }

    @And("I click Application form button on flyout then see and download Application form documents successfully")
    public void IClickApplicationFormButtonOnFlyoutAndSeeApplicationFormDocumentsSuccessfully() throws IOException {
        int numberOfCurrentTab = awaitingAcceptancePage.getNumberOfCurrentTab();
        context.platform4cWindow = awaitingAcceptancePage.getIDOfOriginalWindow();
        //Click Application form button:
        awaitingAcceptanceFlyout.clickApplicationFormButton();
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "Error message is displayed when click View Application form on Awaiting Acceptance flyout");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            awaitingAcceptancePage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Application form Url: "+awaitingAcceptancePage.getCurrentUrl());
            String[] dataFile = context.clientJourneyContext.getJourneyDataFile().replace(".json","").split("/");
            DownloadUtils.downloadFile("download-results/awaiting-acceptance/application-form/","PMI-ApplicationForm-"+dataFile[dataFile.length-1]+".pdf",awaitingAcceptancePage.getCurrentUrl());
            awaitingAcceptancePage.closeCurrentTab();
            awaitingAcceptancePage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click Application form button on flyout and see Application form documents successfully")
    public void iClickApplicationFormButtonOnFlyoutAndSeeApplicationFormDocumentsSuccessfully() {
        int numberOfCurrentTab = awaitingAcceptancePage.getNumberOfCurrentTab();
        context.platform4cWindow = awaitingAcceptancePage.getIDOfOriginalWindow();
        //Click Application form button:
        awaitingAcceptanceFlyout.clickApplicationFormButton();
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "Error message is displayed when click View Application form on Awaiting Acceptance flyout");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            awaitingAcceptancePage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Application form Url: "+awaitingAcceptancePage.getCurrentUrl());
            awaitingAcceptancePage.closeCurrentTab();
            awaitingAcceptancePage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table")
    public void iClickOnMeatBallIconAtTheRowOfPolicyOfClientInAwaitingAcceptanceTable() {
        awaitingAcceptancePage.clickOnShowSimulatedPoliciesCheckbox();
        awaitingAcceptancePage.clickMeatBallIconAtRowOfPolicy(context.clientJourneyContext.getPolicyReferenceID());
    }

    @And("I click on Accept or Decline button to accept or decline policy successfully")
    public void iClickOnAcceptDeclineButtonToAcceptDeclinePolicySuccessfully() {
        String policyNumber = "PMI-"+RandomUtils.getRandomUpperAlphanumeric(6);
        awaitingAcceptanceFlyout.enterPolicyNumber(policyNumber);
        if(context.getClientJourney().getAcceptOrRejectPolicy().get("status").equalsIgnoreCase("Accept")){
            awaitingAcceptanceFlyout.clickOnAcceptPolicyButton();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Policy acceptance success");
            flashMessage.clickCloseSuccessMsgButton();

            awaitingAcceptancePage.selectFilterStatus("Accepted");
            context.softAssertion.assertTrue(acceptedPage.isAcceptedPolicyDisplayed(policyNumber),
                    "[Accepted] Accepted policy not displayed with Accepted status.");

        }
        else if(context.getClientJourney().getAcceptOrRejectPolicy().get("status").equalsIgnoreCase("Decline")){
            awaitingAcceptanceFlyout.clickOnDeclinePolicyButton();
            awaitingAcceptanceFlyout.enterDeclineReason(context.getClientJourney().getAcceptOrRejectPolicy().get("declineReason"));
            awaitingAcceptanceFlyout.clickOnYesDeclineButtonInConfirmationPopup();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Policy decline success");
            flashMessage.clickCloseSuccessMsgButton();

            awaitingAcceptancePage.selectFilterStatus("Declined");
            context.softAssertion.assertTrue(declinedPage.isDeclinePolicyDisplayed(context.clientJourneyContext.getPolicyReferenceID()),
                    "[Declined] Declined policy not displayed with Declined status.");
        }
        else {
            throw new NotFoundException("Not found status: "+context.getClientJourney().getAcceptOrRejectPolicy().get("status")+
                    ". Please set data for policy status as Accept or Decline");
        }
    }
}
