package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.context.TestContext;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.clientdata.JourneyClaimsHistoryPage;
import core.pages.Journey.clientdata.JourneyCurrentPolicyOptionsPage;
import core.pages.Journey.clientdata.JourneyCurrentPolicyPage;
import core.pages.generic.FlashMessage;
import core.pages.generic.HelperTextPopup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyCurrentPolicyDefinitions {
    private final TestContext context;
    private final JourneyBasePage journeyBasePage;
    private final FlashMessage flashMessage;
    private final HelperTextPopup helperTextPopup;
    private final JourneyCurrentPolicyPage journeyCurrentPolicyPage;
    private final JourneyCurrentPolicyOptionsPage journeyCurrentPolicyOptionsPage;
    private final JourneyClaimsHistoryPage journeyClaimsHistoryPage;

    public JourneyCurrentPolicyDefinitions(TestContext context){
        this.context = context;
        journeyBasePage = new JourneyBasePage(context.driver);
        flashMessage = new FlashMessage(context.driver);
        helperTextPopup = new HelperTextPopup(context.driver);
        journeyCurrentPolicyPage = new JourneyCurrentPolicyPage(context.driver);
        journeyCurrentPolicyOptionsPage = new JourneyCurrentPolicyOptionsPage(context.driver);
        journeyClaimsHistoryPage = new JourneyClaimsHistoryPage(context.driver);
    }

    @Then("I should see Current Policy page without any error")
    public void iShouldSeeCurrentPolicyPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyCurrentPolicyPage.isCurrentPolicyPageDisplayed(),
                "Current Policy page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Current Policy] Error message is displayed when navigating to page");
    }

    @Then("I should see Current Policy page and all elements displayed without any error")
    public void iShouldSeeCurrentPolicyPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyCurrentPolicyPage.isCurrentPolicyPageDisplayed(),
                "Current Policy page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Current Policy] Error message is displayed when navigating to page");
        //Verify helper text:
        journeyCurrentPolicyPage.clickCurrentPolicyHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Current policy");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "By clicking Yes and confirming the client has a live PMI policy in place you will be presented " +
                        "with the option of switching to other providers on the same underwriting terms. By clicking on " +
                        "No you will only have the underwriting options available for people who are currently uninsured.",
                "[Current Policy] Current Policy helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();
    }

    @And("I click on {string} option to Client has a current policy")
    public void iClickOnToClientHasACurrentPolicy(String option){
        journeyCurrentPolicyPage.selectOptionOfOfClientHasCurrentPolicyQuestion(option);
    }

    @And("I click on Yes to Client has a current policy and enter all required fields")
    public void iClickOnYesToClientHasACurrentPolicyAndEnterAllRequiredFields() throws Exception{
        journeyCurrentPolicyPage.selectOptionOfOfClientHasCurrentPolicyQuestion("Yes");
        journeyCurrentPolicyPage.enterValuesIntoAllRequiredFields(context);
    }

    @Then("I should see Current Policy Options page without any error")
    public void iShouldSeeCurrentPolicyOptionsPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyCurrentPolicyOptionsPage.isCurrentPolicyOptionsPageDisplayed(),
                "Current Policy Options page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Current Policy Options] Error message is displayed when navigating to page");
    }

    @Then("I should see Current Policy Options page and all elements displayed without any error")
    public void iShouldSeeCurrentPolicyOptionsPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyCurrentPolicyOptionsPage.isCurrentPolicyOptionsPageDisplayed(),
                "Current Policy Options page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Current Policy Options] Error message is displayed when navigating to page");
        //Verify helper text of Underwriting Type:
        journeyCurrentPolicyOptionsPage.clickUnderwritingTypeHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "If selecting Don't know as a current underwriting method, you will only be able to quote for a new policy. " +
                        "If you are looking to quote for a switch policy, please select the current underwriting method before proceeding.",
                "[Current Policy Options] Underwriting Type helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();
    }

    @And("I select options according to the current policy's data")
    public void iSelectOptionsAccordingToTheCurrentPolicySData() {
        journeyCurrentPolicyOptionsPage.selectUnderwritingTypeProvider(context.getClientJourney().getCurrentPolicy().get("underwritingType"));
    }

    @And("I enter current policy details in case client has current policy")
    public void iEnterCurrentPolicyDetailsInCaseClientHasCurrentPolicy()  throws Exception{
        if (context.clientJourneyContext.getCurrentPolicy().equalsIgnoreCase("Yes")){
            //Verify Compliance note:
            context.softAssertion.assertEquals(journeyCurrentPolicyPage.getComplianceNoteText(), "Compliance note\n" +
                    "You need to prompt the client that they would need to cancel their existing policy or wait until the term end to start this policy, " +
                    "which will start from the date their cancellation/term ends.",
                    "[Current Policy] Compliance note is displayed with ERROR");
            //Verify Helper text of Current Policy Details
            journeyCurrentPolicyPage.clickCurrentPolicyDetailsHelperTextIcon();
            context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Current policy details");
            context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                    "This information can be found on the renewal documents from your existing insurer or certificate of insurance.",
                    "[Current Policy] Current Policy Details helper text is displayed with ERROR");
            helperTextPopup.clickCloseHelperTextPopup();

            journeyCurrentPolicyPage.selectUnderwritingTypeProvider(context.getClientJourney().getCurrentPolicy().get("underwritingType"));
            if (!context.getClientJourney().getCurrentPolicy().get("underwritingType").equalsIgnoreCase("Don't know")){
                journeyCurrentPolicyPage.enterValuesIntoAllRequiredFields(context);
                journeyBasePage.clickSaveAndContinueButton();

                //Claims history page:
                context.softAssertion.assertTrue(journeyClaimsHistoryPage.isClaimsHistoryPageDisplayed(),
                        "Claims History page is displayed with ERROR");
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Claims History] Error message is displayed when navigating to page");
                //Verify all applications' name displayed in Claim history table:
                context.softAssertion.assertEquals(journeyClaimsHistoryPage.getListApplicantNameInClaimHistoryTable(),context.clientJourneyContext.getAllApplicantsName(),
                        "[Claims History] List name of applicants in Claim History table are displayed with ERROR");
                journeyClaimsHistoryPage.selectClaimsHistoryOfPrimary(context);
                if (!context.getClientJourney().getPartner().isEmpty()){
                    journeyClaimsHistoryPage.selectClaimsHistoryOfPartner(context);
                }
                if (!context.getClientJourney().getDependant().isEmpty()){
                    for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                        journeyClaimsHistoryPage.selectClaimsHistoryOfDependant(context, i);
                    }
                }
                journeyClaimsHistoryPage.selectOptionOfAnyonePlannedOrPendingAXAQuestion("No");
                journeyClaimsHistoryPage.selectOptionOfAnyoneTreatmentOrConsultationAXAQuestion("No");
            }
        }
    }
}
