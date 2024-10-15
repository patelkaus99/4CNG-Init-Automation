package core.stepdefinitions.journeystepdefinitions.quotes;

import core.api.ApiJourney.QuotationSummaryApi;
import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.quotes.JourneyHospitalListConfirmationPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;

public class JourneyHospitalListConfirmationDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final QuotationSummaryApi quotationSummaryApi;
    private final JourneyBasePage journeyBasePage;
    private final JourneyHospitalListConfirmationPage journeyHospitalListConfirmationPage;

    public JourneyHospitalListConfirmationDefinitions(TestContext context){
        this.context = context;
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
        quotationSummaryApi = new QuotationSummaryApi(context);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyHospitalListConfirmationPage = new JourneyHospitalListConfirmationPage(context.driver);
    }

    @And("I check is hospital reference matched")
    public void iCheckIsHospitalReferenceMatched() {
        if(quotationSummaryApi.isHospitalPreferenceNotMatchedHospitalList(context.clientJourneyContext.getProvider(), context.clientJourneyContext.getProduct())){
            context.softAssertion.assertTrue(journeyHospitalListConfirmationPage.isHospitalListConfirmationPageDisplayed(),
                    "Hospital list confirmation page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Hospital List Confirmation] Error message is displayed when navigating to page");
            journeyHospitalListConfirmationPage.selectOptionOfClientHappyToProceedQuestion("Yes");
            journeyBasePage.clickSaveAndContinueButton();
        }
    }

    @And("I check is hospital reference matched and verify Hospital List Confirmation page")
    public void iCheckIsHospitalReferenceMatchedAndVerifyHospitalListConfirmationPage() {
        if(context.clientJourneyContext.getProvider().equals("VitalityHealth") && context.clientJourneyContext.getQuotationHospitalList().equals("Consultant Select")){     //FCNG-4106
            context.softAssertion.assertTrue(journeyHospitalListConfirmationPage.isHospitalListConfirmationPageDisplayed(),
                    "Hospital list confirmation page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Hospital List Confirmation] Error message is displayed when navigating to page");
            //Verify compliance note:
            context.softAssertion.assertEquals(journeyHospitalListConfirmationPage.getHospitalListConfirmationComplianceNote(),
                    "Confirm hospital list\n" +
                            "Access to the client's hospital preference is not guaranteed due to them choosing the providers' guided option. Ensure the client is aware of the providers' claims process when " +
                            "guided option has been chosen before proceeding.",
                    "[Hospital List Confirmation] Hospital List Confirmation compliance note is displayed with ERROR");
            journeyHospitalListConfirmationPage.selectOptionOfClientHappyToProceedQuestion("Yes");
            journeyBasePage.clickSaveAndContinueButton();
        } else if(quotationSummaryApi.isHospitalPreferenceNotMatchedHospitalList(context.clientJourneyContext.getProvider(), context.clientJourneyContext.getProduct())){
            context.softAssertion.assertTrue(journeyHospitalListConfirmationPage.isHospitalListConfirmationPageDisplayed(),
                    "Hospital list confirmation page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Hospital List Confirmation] Error message is displayed when navigating to page");
            //Verify compliance note:
            context.softAssertion.assertEquals(journeyHospitalListConfirmationPage.getHospitalListConfirmationComplianceNote(),
                    "Confirm hospital list\n" +
                            "The client's hospital preference is not included on the quoted hospital list. Ensure the client is aware that the hospital list selected does not contain the client's preferred hospital.",
                    "[Hospital List Confirmation] Hospital List Confirmation compliance note is displayed with ERROR");
            journeyHospitalListConfirmationPage.selectOptionOfClientHappyToProceedQuestion("Yes");
            journeyBasePage.clickSaveAndContinueButton();
        }
    }
}
