package core.stepdefinitions.journeystepdefinitions.policy.Aviva;

import core.context.TestContext;
import core.pages.Journey.Aviva.JourneyAvivaRenewalCommissionPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyAvivaRenewalCommissionDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAvivaRenewalCommissionPage journeyAvivaRenewalCommissionPage;

    public JourneyAvivaRenewalCommissionDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAvivaRenewalCommissionPage = new JourneyAvivaRenewalCommissionPage(context.driver);
    }

    @Then("I should see Aviva renewal commission page without any error")
    public void iShouldSeeAvivaRenewalCommissionPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaRenewalCommissionPage.isAvivaRenewalCommissionPageDisplayed(),
                "Aviva renewal commission page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva renewal commission] Error message is displayed when navigating to page");
    }

    @And("I click on Yes button to question Client agree to Aviva renewal commission rate?")
    public void iClickOnYesButtonToQuestionClientAgreeToAvivaRenewalCommissionRate() {
        journeyAvivaRenewalCommissionPage.selectOptionOfAgreeToAvivaRenewalCommissionRateQuestion("Yes");
    }
}
