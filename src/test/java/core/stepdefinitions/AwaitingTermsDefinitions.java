package core.stepdefinitions;

import core.api.ApiJourney.SubmitToProviderApi;
import core.context.TestContext;
import core.pages.Policies.AcceptedUnderwritingPage;
import core.pages.Policies.AwaitingTermsFlyout;
import core.pages.Policies.AwaitingTermsPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class AwaitingTermsDefinitions {
    private final TestContext context;
    private final SubmitToProviderApi submitToProviderApi;
    public final AwaitingTermsPage awaitingTermsPage;
    public final AwaitingTermsFlyout awaitingTermsFlyout;
    public final AcceptedUnderwritingPage acceptedUnderwritingPage;
    public final FlashMessage flashMessage;

    public AwaitingTermsDefinitions(TestContext context){
        this.context = context;
        submitToProviderApi = new SubmitToProviderApi(context);
        awaitingTermsPage = new AwaitingTermsPage(context.driver);
        awaitingTermsFlyout = new AwaitingTermsFlyout(context.driver);
        acceptedUnderwritingPage = new AcceptedUnderwritingPage(context.driver);
        flashMessage = new FlashMessage(context.driver);
    }

    @And("I click on meat ball icon at the row of Policy of client")
    public void iClickOnMeatBallIconAtTheRowOfPolicyOfClient() {
        awaitingTermsPage.clickOnShowSimulatedPoliciesCheckbox();
        awaitingTermsPage.clickMeatBallIconAtRowOfPolicyOfClient(context.clientJourneyContext.getPrimaryApplicantFullName());
    }

    @And("I click on Accept button on Policy flyout panel")
    public void iClickOnAcceptButtonOnFlyoutPanel() {
        //Accept Policy after submit to provider:
        String policyReferenceNumber = submitToProviderApi.getPolicyReferenceNumber();
        awaitingTermsFlyout.clickAcceptButton();
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Underwriting acceptance success",
                "Success flash message is displayed with ERROR");
        flashMessage.clickCloseSuccessMsgButton();
        //Verify status of quote after accept underwriting:
        awaitingTermsPage.selectFilterStatus("Accepted underwriting");
        context.softAssertion.assertTrue(acceptedUnderwritingPage.isAcceptedUnderwritingPolicyDisplayed(policyReferenceNumber),
                "[Accepted underwriting] Accepted quote not displayed with Accepted underwriting status.");
    }

    @Then("I verify Underwriting acceptance successfully text message")
    public void iVerifyLeadSuccessfullyAddedTextMessage() {
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Underwriting acceptance success",
                "Success Flash message is displayed with ERROR");
    }
}