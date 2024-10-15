package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.api.ApiJourney.JourneySettingApi;
import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyStartDateAndBudgetPage;
import core.pages.generic.FlashMessage;
import core.pages.generic.HelperTextPopup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyStartDateAndBudgetDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneySettingApi journeySettingApi;
    private final JourneyStartDateAndBudgetPage journeyStartDateAndBudgetPage;
    private final HelperTextPopup helperTextPopup;

    public JourneyStartDateAndBudgetDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeySettingApi = new JourneySettingApi(context);
        journeyStartDateAndBudgetPage = new JourneyStartDateAndBudgetPage(context.driver);
        helperTextPopup = new HelperTextPopup(context.driver);
    }

    @Then("I should see Start Date & Budget page without any error")
    public void iShouldSeeStartDateBudgetPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyStartDateAndBudgetPage.isStartDateAndBudgetPageDisplayed(),
                "Start Date & Budget page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Start Date & Budget] Error message is displayed when navigating to page");
        context.clientJourneyContext.setSkipAffordableBudget(journeySettingApi.isSkipAffordableBudget());
    }

    @Then("I should see Start Date & Budget page and all elements displayed without any error")
    public void iShouldSeeStartDateBudgetPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyStartDateAndBudgetPage.isStartDateAndBudgetPageDisplayed(),
                "Start Date & Budget page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Start Date & Budget] Error message is displayed when navigating to page");
        context.clientJourneyContext.setSkipAffordableBudget(journeySettingApi.isSkipAffordableBudget());
        //Verify helper text:
        context.softAssertion.assertEquals(journeyStartDateAndBudgetPage.getStartDateAndBudgetHelperText(),
                "Ensure the client understands that by selecting a future start date for their insurance policy, the client will need to " +
                        "notify you should there be any change in the client's health or circumstances during the intervening period as this may " +
                        "affect the advice and recommendation that has been provided.",
                "[Start Date & Budget] Start Date & Budget helper text is displayed with ERROR");
        if (!context.clientJourneyContext.getSkipAffordableBudget()){
            //Verify helper text of Affordable monthly budget:
            journeyStartDateAndBudgetPage.clickAffordableMonthlyBudgetHelperTextIcon();
            context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                    "The affordable budget will be printed on the client's demands and needs document and therefore must only be entered if you " +
                            "have obtained a figure from the client. If you would rather not ask this question then please remove it by visiting your account settings.",
                    "[Start Date & Budget] Affordable monthly budget helper text is displayed with ERROR");
            helperTextPopup.clickCloseHelperTextPopup();
        }
        //Verify Start date helper text:
        if(context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("New")){
            context.softAssertion.assertEquals(journeyStartDateAndBudgetPage.getStartDateHelperText(),
                    "The start date cannot be back-dated. The start date cannot be future-dated by more than 30 days.",
                    "[Start Date & Budget] Start date helper text is displayed with ERROR");
        } else {
            context.softAssertion.assertEquals(journeyStartDateAndBudgetPage.getStartDateHelperText(),
                    "The policy start date has been automatically set to the renewal date for the client's current policy.",
                    "[Start Date & Budget] Start date helper text is displayed with ERROR");
        }
    }

    @And("I enter Affordable Monthly Budget and select Start Date")
    public void iEnterAffordableMonthlyBudgetAndSelectStartDate() throws Exception{
        journeyStartDateAndBudgetPage.enterValuesIntoAllRequiredFields(context);
    }
}
