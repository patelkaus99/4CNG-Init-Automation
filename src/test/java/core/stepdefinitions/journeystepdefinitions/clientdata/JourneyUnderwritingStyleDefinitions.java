package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.api.ApiJourney.ClaimHistoryApi;
import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyUnderwritingStylePage;
import core.pages.generic.FlashMessage;
import core.pages.generic.HelperTextPopup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyUnderwritingStyleDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyUnderwritingStylePage journeyUnderwritingStylePage;
    private final HelperTextPopup helperTextPopup;

    public JourneyUnderwritingStyleDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyUnderwritingStylePage = new JourneyUnderwritingStylePage(context.driver);
        helperTextPopup = new HelperTextPopup(context.driver);
    }

    @Then("I should see Underwriting Style page without any error")
    public void iShouldSeeUnderwritingStylePageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyUnderwritingStylePage.isUnderwritingStylePageDisplayed(),
                "Underwriting Style page is displayed with ERROR");
    }

    @Then("I should see Underwriting Style page and all elements displayed without any error")
    public void iShouldSeeUnderwritingStylePageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyUnderwritingStylePage.isUnderwritingStylePageDisplayed(),
                "Underwriting Style page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Underwriting Style] Error message is displayed when navigating to page");
        //Verify helper text of Underwriting Style page:
        context.softAssertion.assertEquals(journeyUnderwritingStylePage.getUnderwritingStylePageHelperText(),
        "Description of underwriting types\n" +
                "There are three ways in which the insurer will look to underwrite a policy and provide cover for your client:\n" +
                "Option 1\n" +
                "Full Medical Underwriting (FMU) requires full disclosure of your medical history prior to the policy start date. " +
                "The application will be underwritten prior to cover commencing, underwriters will review all disclosures made and " +
                "will submit their terms of acceptance. This form of underwriting lets you know your exclusions if any, prior to the " +
                "policy start date and exclusions for those stated medical conditions may apply when your policy is set live.\n" +
                "Option 2\n" +
                "Moratorium Underwriting (Mori) does not require you to disclose your full medical history at the point of sale, medical " +
                "history will only need to be provided at point of claim. Any medical condition that you have had symptoms, treatment, " +
                "medication or advice on in the 5 years prior to the policy start date is automatically excluded from cover for the first " +
                "2 years of the policy. However, provided certain criteria has been met, then that medical condition may be covered in full. " +
                "This form of underwriting offers the potential for pre-existing conditions to eventually be covered on the policy.\n" +
                "Option 3\n" +
                "Switch Underwriting (Switch/CME) is only available to clients who have previously been insured on a private medical insurance " +
                "policy within the last 30 days. This option allows you to carry your current underwriting terms from one insurer to another. " +
                "Switch is subject to set criteria questions, provided this is fulfilled the criteria questions have been answered favourably, " +
                "this will ensure eligible conditions which were covered by your previous insurer will remain covered.",
        "[Underwriting Style] Underwriting Style helper text is displayed with ERROR");

        if (context.clientJourneyContext.getCurrentPolicy().equalsIgnoreCase("No") ||
                context.getClientJourney().getCurrentPolicy().get("underwritingType").equalsIgnoreCase("Don't know")){
            //Verify helper text of Underwriting Style option:
            journeyUnderwritingStylePage.clickUnderwritingStyleHelperTextIcon();
            context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Underwriting style");
            context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
            "If you are looking to quote for a switch policy you must complete the relevant information regarding your clients existing " +
                    "policy in order for a price to be calculated.",
            "[Underwriting Style] Underwriting Style option helper text is displayed with ERROR");
            helperTextPopup.clickCloseHelperTextPopup();
        }
    }

    @And("I select Underwriting Style, Underwriting Type and enter Note")
    public void iSelectUnderwritingStyleUnderwritingTypeAndEnterNote() throws Exception{
        if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("Switch")){
            ClaimHistoryApi claimHistoryApi = new ClaimHistoryApi(context);
            if (claimHistoryApi.isAny0YearsCovered()){
                context.softAssertion.assertEquals(journeyUnderwritingStylePage.getUnderwritingStyleHelperText(),"Note\n" +
                        "Switch is not available for this policy because at least one member is not on the existing policy or has not been covered for a full year",
                "[Underwriting Style] Underwriting Style option helper text is displayed with ERROR");
                throw new RuntimeException("Switch is not available for this policy because at least one member is not on the existing policy or has not been covered for a full year");
            }
        }
        journeyUnderwritingStylePage.selectUnderwritingStyleUnderwritingTypeAndEnterNote(context, "test");
        if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("Switch")){
            String underwritingType = context.clientJourneyContext.getUnderwritingTypeShortName();
            if (underwritingType.equals("MORI") || underwritingType.equals("FMU") || underwritingType.equals("MHD")) {
                    context.softAssertion.assertEquals(journeyUnderwritingStylePage.getAutoSetUnderwritingTypeHelperText(), "Underwriting Set Automatically\n" +
                            "The underwriting type has been automatically set to "+context.getClientJourney().getCurrentPolicy().get("underwritingType")+" because you have " +
                            "selected to Switch from a current "+context.getClientJourney().getCurrentPolicy().get("underwritingType")+" policy.",
                    "[Underwriting Style] Underwriting Type helper text is displayed with ERROR");
            } else if (underwritingType.equals("CMORI") || underwritingType.equals("CME") || underwritingType.equals("CPME")){
                    context.softAssertion.assertEquals(journeyUnderwritingStylePage.getAutoSetUnderwritingTypeHelperText(), "Underwriting Changed\n" +
                            "The underwriting type has been automatically set to "+context.getClientJourney().getCurrentPolicy().get("underwritingType")+" because you have " +
                            "selected to Switch from a current "+context.getClientJourney().getCurrentPolicy().get("underwritingType")+" policy.",
                    "[Underwriting Style] Underwriting Type helper text is displayed with ERROR");
            }
        }
        journeyUnderwritingStylePage.selectUnderwritingStyleUnderwritingTypeAndEnterNote(context, "test");
    }

    @And("I click on Save and Continue button on Switch Declarations modal")
    public void iClickOnSaveAndContinueButtonOnSwitchDeclarationsModal() {
        journeyUnderwritingStylePage.clickSaveSwitchDeclarationsButton();
    }
}
