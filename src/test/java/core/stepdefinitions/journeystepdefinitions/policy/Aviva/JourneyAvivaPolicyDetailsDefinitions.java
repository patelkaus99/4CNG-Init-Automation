package core.stepdefinitions.journeystepdefinitions.policy.Aviva;

import core.context.TestContext;
import core.pages.Journey.Aviva.JourneyAvivaPolicyDetailsPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyAvivaPolicyDetailsDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAvivaPolicyDetailsPage journeyAvivaPolicyDetailsPage;

    public JourneyAvivaPolicyDetailsDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAvivaPolicyDetailsPage = new JourneyAvivaPolicyDetailsPage(context.driver);
    }

    @Then("I should see Aviva policy details page without any error")
    public void iShouldSeeAvivaPolicyDetailsPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaPolicyDetailsPage.isAvivaPolicyDetailsPageDisplayed(),
                "Aviva policy details page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva renewal commission] Error message is displayed when navigating to page");
    }


    @And("I enter last Policy number and last Member number")
    public void iEnterLastPolicyNumberAndLastMemberNumber() {
        journeyAvivaPolicyDetailsPage.enterPolicyNumber(context.getClientJourney().getAvivaPolicyLast12Months().get("policyNumber"));
        journeyAvivaPolicyDetailsPage.enterMemberNumber(context.getClientJourney().getAvivaPolicyLast12Months().get("memberNumber"));
    }
}
