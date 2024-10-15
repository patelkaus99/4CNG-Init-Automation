package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.api.ApiJourney.JourneySettingApi;
import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyConsentPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyConsentDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyConsentPage journeyConsentPage;
    private final JourneySettingApi journeySettingApi;

    public JourneyConsentDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyConsentPage = new JourneyConsentPage(context.driver);
        journeySettingApi = new JourneySettingApi(context);
    }

    @Then("I should see Consent page without any error")
    public void iShouldSeeConsentPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyConsentPage.isConsentPageDisplayed(), "Consent page is displayed with ERROR");
    }

    @Then("I should see Consent page and all elements displayed without any error")
    public void iShouldSeeConsentPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyConsentPage.isConsentPageDisplayed(), "Consent page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Consent] Error message is displayed when navigating to page");
        context.softAssertion.assertEquals(journeyConsentPage.getConsentText(),"Consent text\n"+ journeySettingApi.getCustomConsentText());
    }

    @And("I click on Yes button to Client consent received")
    public void iClickOnYesButtonToClientConsentReceived() {
        journeyConsentPage.selectOptionOfClientConsentReceived("Yes");
    }
}