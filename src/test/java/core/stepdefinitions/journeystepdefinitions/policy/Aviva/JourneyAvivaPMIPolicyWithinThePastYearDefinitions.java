package core.stepdefinitions.journeystepdefinitions.policy.Aviva;

import core.context.TestContext;
import core.pages.Journey.Aviva.JourneyAvivaPMIPolicyWithinThePastYearPage;
import core.pages.Journey.Aviva.JourneyAvivaPolicyDetailsPage;
import core.pages.Journey.Aviva.JourneyAvivaRenewalCommissionPage;
import core.pages.Journey.JourneyBasePage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyAvivaPMIPolicyWithinThePastYearDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBasePage journeyBasePage;
    private final JourneyAvivaPMIPolicyWithinThePastYearPage journeyAvivaPMIPolicyWithinThePastYearPage;
    private final JourneyAvivaRenewalCommissionPage journeyAvivaRenewalCommissionPage;
    private final JourneyAvivaPolicyDetailsPage journeyAvivaPolicyDetailsPage;

    public JourneyAvivaPMIPolicyWithinThePastYearDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyAvivaPMIPolicyWithinThePastYearPage = new JourneyAvivaPMIPolicyWithinThePastYearPage(context.driver);
        journeyAvivaRenewalCommissionPage = new JourneyAvivaRenewalCommissionPage(context.driver);
        journeyAvivaPolicyDetailsPage = new JourneyAvivaPolicyDetailsPage(context.driver);
    }

    @Then("I should see Aviva PMI policy within the past year page without any error")
    public void iShouldSeeAvivaPMIPolicyWithinThePastYearPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaPMIPolicyWithinThePastYearPage.isAvivaPMIPolicyWithinThePastYearPageDisplayed(),
                "Aviva PMI policy within the past year page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva PMI Policy within last year] Error message is displayed when navigating to page");
    }

    @And("I click on No button to question Anyone covered insured under Aviva PMI policy within the past 12months?")
    public void iClickOnNoButtonToQuestionAnyoneCoveredInsuredUnderAvivaPMIPolicyWithinThePast12Months() {
        journeyAvivaPMIPolicyWithinThePastYearPage.selectOptionOfAnyoneCoveredAvivaInsuredQuestion("No");
    }

    @And("I click on Yes button to question Anyone covered insured under Aviva PMI policy within the past 12 months?")
    public void iClickOnYesButtonToQuestionAnyoneCoveredInsuredUnderAvivaPMIPolicyWithinThePast12Months() {
        journeyAvivaPMIPolicyWithinThePastYearPage.selectOptionOfAnyoneCoveredAvivaInsuredQuestion("Yes");
    }

    @And("I select option to question Anyone covered insured under Aviva PMI policy within the past 12 months?")
    public void iSelectOptionToQuestionAnyoneCoveredInsuredUnderAvivaPMIPolicyWithinThePast12Months() {
        journeyAvivaPMIPolicyWithinThePastYearPage.selectOptionOfAnyoneCoveredAvivaInsuredQuestion(context.getClientJourney().getAvivaPolicyLast12Months().get("hadPolicyPastYear"));

    }

    @And("I verify elements and enter last Aviva policy details in case user had an Aviva policy within the past 12 months")
    public void iVerifyElementsAndEnterLastAvivaPolicyDetailsInCaseUserHadAnAvivaPolicyWithinThePastMonths() {
        if(context.getClientJourney().getAvivaPolicyLast12Months().get("hadPolicyPastYear").equals("Yes")){
            journeyBasePage.clickSaveAndContinueButton();

            context.softAssertion.assertTrue(journeyAvivaRenewalCommissionPage.isAvivaRenewalCommissionPageDisplayed(),
                    "Aviva renewal commission page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva renewal commission] Error message is displayed when navigating to page");
            //Verify introduced text:
            context.softAssertion.assertEquals(journeyAvivaRenewalCommissionPage.getAvivaRenewalCommissionIntroducedText(),
                    "The client has declared that he / she has had an Aviva policy within the past 12 months. As Aviva defines this as a renewal, your commission will be calculated " +
                            "at your renewal rate, if you are unaware of what your renewal rate is you should contact your Aviva account manager.",
                    "[Aviva renewal commission] Aviva renewal commission introduced text is displayed with ERROR");
            journeyAvivaRenewalCommissionPage.selectOptionOfAgreeToAvivaRenewalCommissionRateQuestion("Yes");
            journeyBasePage.clickSaveAndContinueButton();

            context.softAssertion.assertTrue(journeyAvivaPolicyDetailsPage.isAvivaPolicyDetailsPageDisplayed(),
                    "Aviva policy details page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva policy details] Error message is displayed when navigating to page");
            journeyAvivaPolicyDetailsPage.enterPolicyNumber(context.getClientJourney().getAvivaPolicyLast12Months().get("policyNumber"));
            journeyAvivaPolicyDetailsPage.enterMemberNumber(context.getClientJourney().getAvivaPolicyLast12Months().get("memberNumber"));
        }
    }
}
