package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.policy.JourneyDirectDebitGuaranteePage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyDirectDebitGuaranteeDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyDirectDebitGuaranteePage journeyDirectDebitGuaranteePage;

    public JourneyDirectDebitGuaranteeDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyDirectDebitGuaranteePage = new JourneyDirectDebitGuaranteePage(context.driver);
    }

    @Then("I should see Direct debit guarantee page without any error")
    public void iShouldSeeDirectDebitGuaranteePageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyDirectDebitGuaranteePage.isDirectDebitGuaranteePageDisplayed(context),
                "Direct debit guarantee page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Direct debit guarantee] Error message is displayed when navigating to page");
    }

    @Then("I should see Direct debit guarantee page and all elements displayed without any error")
    public void iShouldSeeDirectDebitGuaranteePageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyDirectDebitGuaranteePage.isDirectDebitGuaranteePageDisplayed(context),
                "Direct debit guarantee page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Direct debit guarantee] Error message is displayed when navigating to page");
        //Verify introduced text:
        if (context.clientJourneyContext.getProvider().equalsIgnoreCase("Aviva")){
            context.softAssertion.assertEquals(journeyDirectDebitGuaranteePage.getDirectDebitGuaranteeIntroducedText(),
                    "This Guarantee is offered by all banks and building societies that accept instructions to pay Direct Debits\n" +
                            "If there are any changes to the amount, date or frequency of your Direct Debit Aviva Health UK Limited will notify you 7 working " +
                            "days in advance of your account being debited or as otherwise agreed. If you request Aviva Health UK Limited to collect a payment, " +
                            "confirmation of the amount and date will be given to you at the time of the request\n" +
                            "If an error is made in the payment of your Direct Debit, by Aviva Health UK Limited or your bank or building society, you are " +
                            "entitled to a full and immediate refund of the amount paid from your bank or building society\n" +
                            "If you receive a refund you are not entitled to, you must pay it back when Aviva Health UK Limited asks you to\n" +
                            "You can cancel a Direct Debit at any time by simply contacting your bank or building society. Written confirmation may be required. " +
                            "Please also notify us.",
                    "[Direct debit guarantee] Direct debit guarantee introduced text is displayed with ERROR");
        } else {
            context.softAssertion.assertEquals(journeyDirectDebitGuaranteePage.getDirectDebitGuaranteeIntroducedText(),
                    "The Guarantee is offered by all banks and building societies that accept instructions to pay Direct Debits\n" +
                            "If there are any changes to the amount, date or frequency of your Direct Debit the organisation will notify you (normally 10 " +
                            "working days) in advance of your account being debited or as otherwise agreed. If you request the organisation to collect a " +
                            "payment, confirmation of the amount and date will be given to you at the time of the request\n" +
                            "If an error is made in the payment of your Direct Debit, by the organisation or your bank or building society, you are entitled " +
                            "to a full and immediate refund of the amount paid from your bank or building society\n" +
                            "If you receive a refund you are not entitled to, you must pay it back when the organisation asks you to\n" +
                            "You can cancel a Direct Debit at any time by simply contacting your bank or building society. Written confirmation may be required. " +
                            "Please also notify the organisation.",
                    "[Direct debit guarantee] Direct debit guarantee introduced text is displayed with ERROR");
        }
        //Verify compliance note:
        context.softAssertion.assertEquals(journeyDirectDebitGuaranteePage.getComplianceNote(),"Compliance note\n" +
                        "Please note that all bank details are encrypted.\n" +
                        "If the client has chosen to pay monthly for their policy, for compliance reasons you will need to disclose the total annual " +
                        "premium and ask the client to confirm this is affordable.",
                "[Direct debit guarantee] Compliance note is displayed with ERROR");
    }

    @And("I enter all required fields of debit info on Direct debit guarantee page")
    public void iEnterAllRequiredFieldsOfDebitInfoOnDirectDebitGuaranteePage() {
        journeyDirectDebitGuaranteePage.enterDebitAccountAndSelectAutoBankAddress(context);
    }
}
