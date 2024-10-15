package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.policy.JourneyPaymentSetupPage;
import core.pages.generic.FlashMessage;
import core.utils.NumericUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyPaymentSetupDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyPaymentSetupPage journeyPaymentSetupPage;

    public JourneyPaymentSetupDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyPaymentSetupPage = new JourneyPaymentSetupPage(context.driver);
    }

    @Then("I should see Payment setup page without any error")
    public void iShouldSeePaymentSetupPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyPaymentSetupPage.isPaymentSetupPageDisplayed(),
                "Payment setup page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Payment Setup] Error message is displayed when navigating to page");
    }

    @Then("I should see Payment setup page and all elements displayed without any error")
    public void iShouldSeePaymentSetupPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyPaymentSetupPage.isPaymentSetupPageDisplayed(),
                "Payment setup page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Payment Setup] Error message is displayed when navigating to page");
        if (!context.getClientJourney().getEditQuote().isEmpty()){
            if(context.getClientJourney().getEditQuote().get("paymentFrequency").equals("Annually")){
                context.softAssertion.assertEquals(journeyPaymentSetupPage.getPaymentFrequency(),"Yearly premium",
                        "[Payment Setup] Payment frequency is displayed with ERROR");
                context.softAssertion.assertEquals(journeyPaymentSetupPage.getPaymentAmount(),"£"+ NumericUtils.convertFloatToStringOfFloatWithDecimalAndThousandSeparator(context.clientJourneyContext.getQuotationAnnuallyCost(),2),
                        "[Payment Setup] Payment amount is displayed with ERROR");
            } else {
                context.softAssertion.assertEquals(journeyPaymentSetupPage.getPaymentFrequency(),"Monthly premium",
                        "[Payment Setup] Error message is displayed when navigating to page");
                context.softAssertion.assertEquals(journeyPaymentSetupPage.getPaymentAmount(),"£"+NumericUtils.convertFloatToStringOfFloatWithDecimalAndThousandSeparator(context.clientJourneyContext.getQuotationMonthlyCost(),2),
                        "[Payment Setup] Payment amount is displayed with ERROR");
            }
        } else {
            context.softAssertion.assertEquals(journeyPaymentSetupPage.getPaymentFrequency(),"Monthly premium",
                    "[Payment Setup] Error message is displayed when navigating to page");
            context.softAssertion.assertEquals(journeyPaymentSetupPage.getPaymentAmount(),"£"+NumericUtils.convertFloatToStringOfFloatWithDecimalAndThousandSeparator(context.clientJourneyContext.getQuotationMonthlyCost(),2),
                    "[Payment Setup] Payment amount is displayed with ERROR");
        }
    }

    @And("I answer question Will use personal account to pay policy?")
    public void iAnswerQuestionWillUsePersonalAccountToPayPolicy() {
        journeyPaymentSetupPage.selectOptionOfWillUsePersonalAccountPayPolicyQuestion(context.getClientJourney().getPaymentDetail().get("personalAccount"));
    }

    @And("I click on Yes button to question Will use personal account to pay policy?")
    public void iClickOnYesButtonToQuestionWillUsePersonalAccountToPayPolicy() {
        journeyPaymentSetupPage.selectOptionOfWillUsePersonalAccountPayPolicyQuestion("Yes");
    }
}
