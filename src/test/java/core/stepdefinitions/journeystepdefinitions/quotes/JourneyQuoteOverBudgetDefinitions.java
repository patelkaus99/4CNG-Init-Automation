package core.stepdefinitions.journeystepdefinitions.quotes;

import core.api.ApiJourney.QuotationSummaryApi;
import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.quotes.JourneyQuoteOverBudgetPage;
import core.pages.generic.FlashMessage;
import core.utils.NumericUtils;
import io.cucumber.java.en.And;

public class JourneyQuoteOverBudgetDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final QuotationSummaryApi quotationSummaryApi;
    private final JourneyBasePage journeyBasePage;
    private final JourneyQuoteOverBudgetPage journeyQuoteOverBudgetPage;

    public JourneyQuoteOverBudgetDefinitions(TestContext context){
        this.context = context;
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
        quotationSummaryApi = new QuotationSummaryApi(context);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyQuoteOverBudgetPage = new JourneyQuoteOverBudgetPage(context.driver);
    }

    @And("I check is monthly budget over")
    public void iCheckIsMonthlyBudgetOver() {
        if(!quotationSummaryApi.isSkipAffordableBudget()){
            if(quotationSummaryApi.isMonthlyBudgetOver(context.clientJourneyContext.getProvider(), context.clientJourneyContext.getProduct())){
                context.softAssertion.assertTrue(journeyQuoteOverBudgetPage.isQuoteOverBudgetPageDisplayed(),
                        "Quote over budget page is displayed with ERROR");
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Over Budget] Error message is displayed when navigating to page");
                journeyQuoteOverBudgetPage.selectOptionOfClientHappyToProceedQuestion("Yes");
                journeyBasePage.clickSaveAndContinueButton();
            }
        }
    }

    @And("I check is monthly budget over and verify Quote Over Budget page")
    public void iCheckIsMonthlyBudgetOverAndVerifyQuoteOverBudgetPage() throws Exception {
        if(!quotationSummaryApi.isSkipAffordableBudget()){
            if(quotationSummaryApi.isMonthlyBudgetOver(context.clientJourneyContext.getProvider(), context.clientJourneyContext.getProduct())){
                context.softAssertion.assertTrue(journeyQuoteOverBudgetPage.isQuoteOverBudgetPageDisplayed(),
                        "Quote over budget page is displayed with ERROR");
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Over Budget] Error message is displayed when navigating to page");
                context.softAssertion.assertEquals(journeyQuoteOverBudgetPage.getQuoteOverBudgetHelperText(),
                        "The client's stated budget: £"+ NumericUtils.convertFloatToStringOfFloatWithDecimal(context.getClientJourney().getAffordableMonthlyBudget(),2)+"\n"+
                        "The quoted amount: £"+ context.clientJourneyContext.getQuotationMonthlyCost() +"\n"+
                        "Over budget by: £"+NumericUtils.calculateFloatThenFormatWithDecimal(context.clientJourneyContext.getQuotationMonthlyCost(),context.getClientJourney().getAffordableMonthlyBudget(), NumericUtils.Operators.SUBTRACT,2));
                journeyQuoteOverBudgetPage.selectOptionOfClientHappyToProceedQuestion("Yes");
                journeyBasePage.clickSaveAndContinueButton();
            }
        }
    }
}
