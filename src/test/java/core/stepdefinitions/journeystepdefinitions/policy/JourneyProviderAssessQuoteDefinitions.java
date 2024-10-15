package core.stepdefinitions.journeystepdefinitions.policy;

import core.api.ApiJourney.SubmitToProviderApi;
import core.context.TestContext;
import core.domainobjects.Credential;
import core.pages.Dashboard.DashboardPage;
import core.pages.Journey.policy.JourneySubmitToProviderPage;
import core.pages.JourneysInProgress.JourneysInProgressFlyout;
import core.pages.JourneysInProgress.JourneysInProgressPage;
import core.pages.Login.LoginPage;
import core.pages.NavigationBar.HeaderBar;
import core.pages.Policies.*;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.HashMap;

public class JourneyProviderAssessQuoteDefinitions {
    /**
     * Definitions for All awating underwriting acceptance steps, which following when user click "Submit policy to provider" in Submit To Provider page
     * Include 4 policy's underwriting status:
     * - Accepted
     * - Accepted with exclusions
     * - Requested more information
     * - Declined
     **/
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final SubmitToProviderApi submitToProviderApi;
    private final HeaderBar headerBar;
    private final LoginPage loginPage;
    private final DashboardPage dashboardPage;
    private final AwaitingTermsPage awaitingTermsPage;
    private final AwaitingTermsFlyout awaitingTermsFlyout;
    private final AcceptedUnderwritingPage acceptedUnderwritingPage;
    private final AcceptedUnderwritingWithExclusionsPage acceptedUnderwritingWithExclusionsPage;
    private final RequestedMoreInformationPage requestedMoreInformationPage;
    private final DeclinedUnderwritingPage declinedUnderwritingPage;
    private final JourneysInProgressPage journeysInProgressPage;
    private final JourneysInProgressFlyout journeysInProgressFlyout;
    private final JourneySubmitToProviderPage journeySubmitToProviderPage;
    
    public JourneyProviderAssessQuoteDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        submitToProviderApi = new SubmitToProviderApi(context);
        headerBar = new HeaderBar(context.driver);
        loginPage = new LoginPage(context.driver);
        dashboardPage = new DashboardPage(context.driver);
        awaitingTermsPage = new AwaitingTermsPage(context.driver);
        awaitingTermsFlyout = new AwaitingTermsFlyout(context.driver);
        acceptedUnderwritingPage = new AcceptedUnderwritingPage(context.driver);
        acceptedUnderwritingWithExclusionsPage = new AcceptedUnderwritingWithExclusionsPage(context.driver);
        requestedMoreInformationPage = new RequestedMoreInformationPage(context.driver);
        declinedUnderwritingPage = new DeclinedUnderwritingPage(context.driver);
        journeysInProgressPage = new JourneysInProgressPage(context.driver);
        journeysInProgressFlyout = new JourneysInProgressFlyout(context.driver);
        journeySubmitToProviderPage = new JourneySubmitToProviderPage(context.driver);
    }

    @Then("I logout and login with provider {user_role_name} to assess quote")
    public void iLogoutAndLoginWithProviderToAssessQuote(Credential userRoleName) throws Exception{
        String policyReferenceNumber = submitToProviderApi.getPolicyReferenceNumber();
        /** -----Logout:----- **/
        headerBar.clickLogoutButton();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout Unsuccessfully");

        /** -----Login with provider account:----- **/
        HashMap<String, String> account = context.credentialsList.getCredentialByUserRoleName(userRoleName.getFullName());
        loginPage.loginWithACredential(account.get("email"), account.get("password"));
        Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(),
                "Login with provider "+userRoleName.getFullName()+" unsuccessful. Error message is displayed");

        /** -----Click on Awaiting Terms button and navigate to Awaiting Terms page:----- **/
        dashboardPage.clickAwaitingTermsButton();
        context.softAssertion.assertTrue(awaitingTermsPage.isAwaitingTermsPageDisplayed(), "Awaiting Terms page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Awaiting Terms] Error message is displayed when navigating to page");

         /** -----Select simulated mode & click on '...' button to show flyout:----- **/
        awaitingTermsPage.clickOnShowSimulatedPoliciesCheckbox();
        awaitingTermsPage.clickMeatBallIconAtRowOfPolicy(policyReferenceNumber);


        /** -----Assess quote:----- **/
        //Accept
        if(context.getClientJourney().getAwaitingTerms().get("underwritingStatus").equalsIgnoreCase("accept")){
            awaitingTermsFlyout.clickAcceptButton();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Underwriting acceptance success",
                    "[Awaiting Terms][Underwriting acceptance] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            //Verify status of quote after accept underwriting:
            awaitingTermsPage.selectFilterStatus("Accepted underwriting");
            context.softAssertion.assertTrue(acceptedUnderwritingPage.isAcceptedUnderwritingPolicyDisplayed(policyReferenceNumber),
                    "[Accepted underwriting] Accepted quote not displayed with Accepted underwriting status.");
        }

        //Accept with exclusion
        else if(context.getClientJourney().getAwaitingTerms().get("underwritingStatus").equalsIgnoreCase("accept with exclusions")){
            awaitingTermsFlyout.clickAddExclusionButton();
            awaitingTermsFlyout.selectFirstApplicant();
            awaitingTermsFlyout.enterExclusion(context.getClientJourney().getAwaitingTerms().get("exclusion"));
            awaitingTermsFlyout.clickAddButtonInConfirmationPopup();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Exclusion add successful",
                    "[Awaiting Terms][Add exclusion] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            awaitingTermsFlyout.clickCloseButtonInConfirmationPopup();
            awaitingTermsFlyout.clickAcceptWithExclusionButton();

            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Underwriting with exclusions acceptance success",
                    "[Awaiting Terms][Underwriting with exclusions acceptance] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            //Verify status of quote after accepted with exclusions underwriting:
            awaitingTermsPage.selectFilterStatus("Accepted underwriting with exclusions");
            context.softAssertion.assertTrue(acceptedUnderwritingWithExclusionsPage.isAcceptedUnderwritingWithExclusionsPolicyDisplayed(policyReferenceNumber),
                    "[Accepted underwriting with exclusions] Accepted with exclusions quote not displayed with Accepted underwriting with exclusions status.");
        }
        //Request information
        else if(context.getClientJourney().getAwaitingTerms().get("underwritingStatus").equalsIgnoreCase("request information")){
            awaitingTermsFlyout.clickRequestInformationButton();
            awaitingTermsFlyout.enterRequestInformation(context.getClientJourney().getAwaitingTerms().get("moreInfoRequired"));
            awaitingTermsFlyout.clickOnOKButtonInConfirmationPopup();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Requested more information successfully",
                    "[Awaiting Terms][Requested more information] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            //Verify status of quote after add information required:
            awaitingTermsPage.selectFilterStatus("Requested more information");
            context.softAssertion.assertTrue(requestedMoreInformationPage.isRequestedMoreInformationPolicyDisplayed(policyReferenceNumber),
                    "[Requested more information] Requested more information quote not displayed with Requested more information status.");
            //Back to journey:
            headerBar.clickLogoutButton();      //Logout
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout Unsuccessfully");
            loginPage.loginWithACredential(context.email, context.password);        //Login by credential that created journey
            Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Login unsuccessful. Error message is displayed");
            dashboardPage.clickJourneysInProgressButton();
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Journey in progress] Error message is displayed when navigating to page");
            journeysInProgressPage.clickOnShowSimulatedPoliciesCheckbox();
            journeysInProgressPage.clickMeatBallIconAtTheRowOfJourneyOfClient(context.clientJourneyContext.getQuoteReferenceID());
            journeysInProgressFlyout.clickResumeJourneyButton();    //Resume journey
            //Verify Submit to provider page shown without any error
            context.softAssertion.assertTrue(journeySubmitToProviderPage.isSubmitToProviderPageDisplayed(),
                    "Submit to provider page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Submit to provider] Error message is displayed when navigating to page");
            //Verify Requested more information displayed in helper text:
            context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsHeadingText(),
                    "The provider has requested more information about this policy. Please view the notes as seen below, address them, and submit the policy again.",
                    "[Submit to provider] More information required text is display with ERROR");
            context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsNoteText(), "Note: "+context.getClientJourney().getAwaitingTerms().get("moreInfoRequired"),
                    "[Submit to provider] More information required text is display with ERROR");
            //Click Resubmit policy to provider button:
            journeySubmitToProviderPage.clickResubmitPolicyToProviderButton();
            //Logout and then login to provider again to accept underwriting:
            headerBar.clickLogoutButton();
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout Unsuccessfully");

            loginPage.loginWithACredential(account.get("email"), account.get("password"));
            Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(),
                    "Login with provider "+userRoleName+" unsuccessful. Error message is displayed");

            dashboardPage.clickAwaitingTermsButton();
            context.softAssertion.assertTrue(awaitingTermsPage.isAwaitingTermsPageDisplayed(), "Awaiting Terms page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Awaiting Terms] Error message is displayed when navigating to page");

            awaitingTermsPage.clickOnShowSimulatedPoliciesCheckbox();
            awaitingTermsPage.clickMeatBallIconAtRowOfPolicy(policyReferenceNumber);

            awaitingTermsFlyout.clickAcceptButton();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Underwriting acceptance success",
                    "[Awaiting Terms][Underwriting acceptance] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            //Verify status of quote after accept underwriting:
            awaitingTermsPage.selectFilterStatus("Accepted underwriting");
            context.softAssertion.assertTrue(acceptedUnderwritingPage.isAcceptedUnderwritingPolicyDisplayed(policyReferenceNumber),
                    "[Accepted underwriting] Accepted quote not displayed with Accepted underwriting status.");
        }
        //Decline
        else if(context.getClientJourney().getAwaitingTerms().get("underwritingStatus").equalsIgnoreCase("decline")){
            awaitingTermsFlyout.clickDeclineButton();
            awaitingTermsFlyout.enterDeclineReason(context.getClientJourney().getAwaitingTerms().get("declineReason"));
            awaitingTermsFlyout.clickOnYesDeclineButtonInConfirmationPopup();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Underwriting decline success",
                    "[Awaiting Terms][Underwriting decline] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            //Verify status of quote after decline underwriting:
            awaitingTermsPage.selectFilterStatus("Declined underwriting");
            context.softAssertion.assertTrue(declinedUnderwritingPage.isDeclineUnderwritingPolicyDisplayed(policyReferenceNumber),
                    "[Decline underwriting] Declined quote not displayed with Declined underwriting status.");
            //Back to journey:
            headerBar.clickLogoutButton();      //Logout
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout Unsuccessfully");
            loginPage.loginWithACredential(context.email, context.password);        //Login by credential that created journey
            Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Login unsuccessful. Error message is displayed");
            dashboardPage.clickJourneysInProgressButton();
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Journey in progress] Error message is displayed when navigating to page");
            journeysInProgressPage.clickOnShowSimulatedPoliciesCheckbox();
            journeysInProgressPage.clickMeatBallIconAtTheRowOfJourneyOfClient(context.clientJourneyContext.getQuoteReferenceID());
            journeysInProgressFlyout.clickResumeJourneyButton();    //Resume journey
            //Verify Submit to provider page shown without any error
            context.softAssertion.assertTrue(journeySubmitToProviderPage.isSubmitToProviderPageDisplayed(),
                    "Submit to provider page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Submit to provider] Error message is displayed when navigating to page");
            //Verify decline reason displayed in helper text:
            context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsHeadingText(),"Policy underwriting has been declined by provider.",
                    "[Submit to provider] Declined reason text is display with ERROR");
            context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsNoteText(), context.getClientJourney().getAwaitingTerms().get("declineReason"),
                    "[Submit to provider] Declined reason text is display with ERROR");
            //Click Resubmit policy to provider button:
            journeySubmitToProviderPage.clickResubmitPolicyToProviderButton();
            //Logout and then login to provider again to accept underwriting:
            headerBar.clickLogoutButton();
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout Unsuccessfully");

            loginPage.loginWithACredential(account.get("email"), account.get("password"));
            Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(),
                    "Login with provider "+userRoleName+" unsuccessful. Error message is displayed");

            dashboardPage.clickAwaitingTermsButton();
            context.softAssertion.assertTrue(awaitingTermsPage.isAwaitingTermsPageDisplayed(), "Awaiting Terms page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Awaiting Terms] Error message is displayed when navigating to page");

            awaitingTermsPage.clickOnShowSimulatedPoliciesCheckbox();
            awaitingTermsPage.clickMeatBallIconAtRowOfPolicy(policyReferenceNumber);

            awaitingTermsFlyout.clickAcceptButton();
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Underwriting acceptance success",
                    "[Awaiting Terms][Underwriting acceptance] Success flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            //Verify status of quote after accept underwriting:
            awaitingTermsPage.selectFilterStatus("Accepted underwriting");
            context.softAssertion.assertTrue(acceptedUnderwritingPage.isAcceptedUnderwritingPolicyDisplayed(policyReferenceNumber),
                    "[Accepted underwriting] Accepted quote not displayed with Accepted underwriting status.");
        }
    }
}
