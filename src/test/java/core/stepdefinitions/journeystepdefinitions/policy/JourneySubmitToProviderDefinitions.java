package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.policy.JourneySubmitToProviderPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class JourneySubmitToProviderDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBasePage journeyBasePage;
    private final JourneySubmitToProviderPage journeySubmitToProviderPage;

    public JourneySubmitToProviderDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeySubmitToProviderPage = new JourneySubmitToProviderPage(context.driver);
    }

    @Then("I should see Submit to provider page without any error")
    public void iShouldSeeSubmitToProviderPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeySubmitToProviderPage.isSubmitToProviderPageDisplayed(),
                "Submit to provider page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Submit to provider] Error message is displayed when navigating to page");
    }

    @Then("I should see Submit to provider page and all elements displayed without any error")
    public void iShouldSeeSubmitToProviderPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeySubmitToProviderPage.isSubmitToProviderPageDisplayed(),
                "Submit to provider page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Submit to provider] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeySubmitToProviderPage.getSubmitToProviderIntroducedText(),
                "This application must now be submitted to the provider for underwriting. You will not be able to progress beyond this page until " +
                        "they accept the policy, and you will receive a notification on the 4CPlatform when they have done this.",
                "[Submit to provider] Submit to provider introduced text is displayed with ERROR");
    }

    @And("I click on Submit policy to provider button")
    public void iClickOnSubmitPolicyToProviderButton() {
        journeySubmitToProviderPage.clickSubmitPolicyToProviderButton();
        context.softAssertion.assertEquals(journeySubmitToProviderPage.getSubmitToProviderHelperText(),"Policy has been submitted to provider.");
        Assert.assertTrue(journeyBasePage.isJourneyLockedNotificationDisplayed(), "[Submit to provider] Journey is not locked after submit policy to provider");
    }

    @And("I verify submit to provider helper text")
    public void iVerifySubmitToProviderHelperText() {
//        context.softAssertion.assertEquals(journeySubmitToProviderPage.getSubmitToProviderHelperText(), "Client journey has been cleared to proceed.",
//                "Submit to provider helper text is display with ERROR");
    }

    @And("I verify underwriting status details after submit to provider")
    public void iVerifyUnderwritingStatusDetailsAfterSubmitToProvider() {
        switch (context.getClientJourney().getAwaitingTerms().get("underwritingStatus").toLowerCase()){
            case "accept":
                context.softAssertion.assertEquals(journeySubmitToProviderPage.getSubmitToProviderHelperText(), "Client journey has been cleared to proceed.",
                        "[Submit to provider] Submit to provider helper text is display with ERROR");
                break;
            case "accept with exclusions":
                context.softAssertion.assertEquals(journeySubmitToProviderPage.getSubmitToProviderHelperText(), "Client journey has been cleared to proceed.\n" +
                                "The provider has accepted this policy with exclusions. A full table of these can be found below:",
                        "[Submit to provider] Submit to provider helper text is display with ERROR");
                break;
//            case "request information":
//                context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsHeadingText(),
//                        "The provider has requested more information about this policy. Please view the notes as seen below, address them, and submit the policy again.",
//                        "[Submit to provider] More information required text is display with ERROR");
//                context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsNoteText(), "Note: "+context.getClientJourney().getAwaitingTerms().get("moreInfoRequired"),
//                        "[Submit to provider] More information required text is display with ERROR");
//
//                break;
//            case "decline":
//                context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsHeadingText(),"Policy underwriting has been declined by provider.",
//                        "[Submit to provider] Declined reason text is display with ERROR");
//                context.softAssertion.assertEquals(journeySubmitToProviderPage.getUnderwritingAssessmentDetailsNoteText(), context.getClientJourney().getAwaitingTerms().get("declineReason"),
//                        "[Submit to provider] Declined reason text is display with ERROR");
//                break;
        }
    }
}
