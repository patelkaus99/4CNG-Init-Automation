package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.policy.JourneyUnderwritingSummaryPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyUnderwritingSummaryDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyUnderwritingSummaryPage journeyUnderwritingSummaryPage;

    public JourneyUnderwritingSummaryDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyUnderwritingSummaryPage = new JourneyUnderwritingSummaryPage(context.driver);
    }

    @Then("I should see Underwriting summary page without any error")
    public void iShouldSeeUnderwritingSummaryPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyUnderwritingSummaryPage.isUnderwritingSummaryPageDisplayed(context.clientJourneyContext.getUnderwritingTypeShortName()),
                "Underwriting summary page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Underwriting Summary] Error message is displayed when navigating to page");
    }

    @And("I should see policy Underwriting summary details without any error")
    public void iShouldSeePolicyUnderwritingSummaryDetailsWithoutAnyError() {
        //Verify Underwriting summary text:
        context.softAssertion.assertEquals(journeyUnderwritingSummaryPage.getUnderwritingSummaryDetails(),
                StringArrayUtils.aOrAn(context.clientJourneyContext.getProduct(),true)+" policy to cover "+String.join(", ",context.clientJourneyContext.getAllApplicantsName())+" with a proposed start date of "+context.clientJourneyContext.getDateOfStartDate()+".\n" +
                        "The policy selected is a "+context.clientJourneyContext.getUnderwritingStyle()+" "+context.clientJourneyContext.getUnderwritingTypeFullName()+" supplied by "+context.clientJourneyContext.getProvider()+" with "+context.clientJourneyContext.getQuotationExcess()+" excess.\n" +
                        "Payment will be taken "+context.clientJourneyContext.getQuotationPaymentFrequency().toLowerCase()+".\n" +
                        "The contract for this insurance policy is for a 12 month period.",
                "[Underwriting Summary] Underwriting summary detail is displayed with ERROR");
        if (context.clientJourneyContext.getUnderwritingTypeShortName().equalsIgnoreCase("MORI")){
            context.softAssertion.assertEquals(journeyUnderwritingSummaryPage.getUnderwritingHelperText(),context.underwritingSummaryHelperText.getMori().get(context.clientJourneyContext.getProvider().toLowerCase()),
                    "[Underwriting Summary] Underwriting specific note is displayed with ERROR");
        }else if(context.clientJourneyContext.getUnderwritingTypeShortName().equalsIgnoreCase("FMU")){
            context.softAssertion.assertEquals(journeyUnderwritingSummaryPage.getUnderwritingHelperText(),context.underwritingSummaryHelperText.getFmu(),
                    "[Underwriting Summary] Underwriting specific note is displayed with ERROR");
        }
    }
}
