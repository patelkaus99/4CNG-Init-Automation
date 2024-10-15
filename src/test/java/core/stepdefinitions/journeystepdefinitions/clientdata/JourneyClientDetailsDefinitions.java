package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyClientDetailsPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyClientDetailsDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyClientDetailsPage journeyClientDetailsPage;

    public JourneyClientDetailsDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyClientDetailsPage = new JourneyClientDetailsPage(context.driver);
    }

    @Then("I should see Client Details page without any error")
    public void iShouldSeeClientDetailsPageWithoutAnyError(){
        context.softAssertion.assertTrue(journeyClientDetailsPage.isClientDetailsPageDisplayed(), "Client Details page is displayed with ERROR");
    }

    @Then("I should see Client Details page and all elements displayed without any error")
    public void iShouldSeeClientDetailsPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyClientDetailsPage.isClientDetailsPageDisplayed(), "Client Details page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Client Details] Error message is displayed when navigating to page");
        //Verify occupation helper text:
        journeyClientDetailsPage.clickOccupationHelperTextIcon();
        context.softAssertion.assertEquals(journeyClientDetailsPage.getHelperTextHeader(),"Occupation");
        context.softAssertion.assertEquals(journeyClientDetailsPage.getHelperTextBody(), "Please note that some insurers apply a discount to the premium should the client " +
                "disclose that they fall under one of the selected occupations. Your client may be asked to provide evidence of their occupation " +
                "in order to be eligible for any discounts applied. If your client is unable or unwilling to provide evidence of their occupation, " +
                "please mark their occupation as Other.",
                "[Client Details] Occupation helper text details are displayed with ERROR");
        journeyClientDetailsPage.clickCloseHelperTextPopup();

        //Verify Covered registered with a GP question helper text:
        journeyClientDetailsPage.clickCoveredWithGPRegisterHelperTextIcon();
        context.softAssertion.assertEquals(journeyClientDetailsPage.getHelperTextHeader(),"VitalityHealth");
        context.softAssertion.assertEquals(journeyClientDetailsPage.getHelperTextBody(), "GP/DENTIST REGISTRATION\n" +
                "All members must have been resident in the UK and registered with a UK GP for a minimum of six months prior " +
                "to the cover start date. If this is not in place, there may be a delay in getting authorisation for an eligible claim, " +
                "or in some circumstances it may lead to the claim being declined",
                "[Client Details] Covered registered with a GP question's helper text is displayed with ERROR");
        journeyClientDetailsPage.clickCloseHelperTextPopup();
    }

    @And("I enter Postcode, select address and answer all questions")
    public void iEnterPostcodeSelectAddressAndAnswerAllQuestions() throws Exception{
        journeyClientDetailsPage.enterClientMiddleNames(context.clientJourneyContext.getPrimaryMiddleName());
        journeyClientDetailsPage.selectOccupation(context.getClientJourney().getPrimaryOccupation());
        journeyClientDetailsPage.enterOtherPhoneNumbers(context);
        journeyClientDetailsPage.enterPostcodeAddressAndAnswerAllQuestion(context);
    }
}
