package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyHospitalPreferencePage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyHospitalPreferenceDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyHospitalPreferencePage journeyHospitalPreferencePage;

    public JourneyHospitalPreferenceDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyHospitalPreferencePage = new JourneyHospitalPreferencePage(context.driver);
    }

    @Then("I should see Hospital Preference page without any error")
    public void iShouldSeeHospitalPreferencePageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyHospitalPreferencePage.isHospitalPreferencePageDisplayed(),
                "Hospital Preference page is displayed with ERROR");
    }

    @Then("I should see Hospital Preference page and all elements displayed without any error")
    public void iShouldSeeHospitalPreferencePageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyHospitalPreferencePage.isHospitalPreferencePageDisplayed(),
                "Hospital Preference page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Hospital Preference] Error message is displayed when navigating to page");
        //Verify helper text:
        context.softAssertion.assertEquals(journeyHospitalPreferencePage.getComplianceNote(),"Compliance note\n" +
                "The three hospitals closest to the client's residential address need to be read out.\n" +
                "Ask the client if they have any preference when it comes to private hospitals and whether they require these to be covered on their chosen hospital list. " +
                "If a preference is provided, ensure this is covered. Should it not be beneficial for the client to have access to these hospitals or if they are not included " +
                "on the clients chosen hospital list, this needs to be explained to the client and alternatives provided.",
                "[Hospital Preference] Compliance note is displayed with ERROR");
    }

    @And("I select first hospital in closet hospital list")
    public void iSelectFirstHospitalInClosetHospitalList() {
        journeyHospitalPreferencePage.selectFirstHospitalInClosetHospitalList();
    }
}
