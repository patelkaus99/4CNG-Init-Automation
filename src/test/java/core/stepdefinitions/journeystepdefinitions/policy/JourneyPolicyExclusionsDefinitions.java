package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.policy.JourneyPolicyExclusionsPage;
import core.pages.generic.FlashMessage;
import core.pages.generic.HelperTextPopup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyPolicyExclusionsDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final HelperTextPopup helperTextPopup;
    private final JourneyPolicyExclusionsPage journeyPolicyExclusionsPage;

    public JourneyPolicyExclusionsDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        helperTextPopup = new HelperTextPopup(context.driver);
        journeyPolicyExclusionsPage = new JourneyPolicyExclusionsPage(context.driver);
    }

    @Then("I should see Policy exclusions page without any error")
    public void iShouldSeePolicyExclusionsPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyPolicyExclusionsPage.isPolicyExclusionsPageDisplayed(),
                "Policy exclusions page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Policy exclusions] Error message is displayed when navigating to page");
    }

    @Then("I should see Policy exclusions page and all elements displayed without any error")
    public void iShouldSeePolicyExclusionsPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyPolicyExclusionsPage.isPolicyExclusionsPageDisplayed(),
                "Policy exclusions page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Policy exclusions] Error message is displayed when navigating to page");
        //Verify Compliance note:
        context.softAssertion.assertEquals(journeyPolicyExclusionsPage.getComplianceNote(),"Compliance note\n" +
                        "Confirm below that the client understands the policy exclusions and policy information. You can cover all of these by reading the following " +
                        "script or alternatively you can enter your own script within your account settings.",
                "[Policy exclusions] Compliance note is displayed with ERROR");

        //Verify helper text of each question:
        //1:
        journeyPolicyExclusionsPage.clickLimitedProductDisclosuresHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Limited Product Disclosures");
        int day;
        if (context.clientJourneyContext.getProvider().equalsIgnoreCase("Aviva") || context.clientJourneyContext.getProvider().equalsIgnoreCase("AXA Health")){
            day = 14;
        } else {
            day = 30;
        }
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "You need to make the customer aware that you have covered off the main features and benefits of the policy but the full literature " +
                        "is provided.\n" +
                        "\n"+
                        "'I have gone over the main features and benefits of the policy and the full details of the policy is provided within the literature. " +
                        "You have a "+day+" day cooling off period to make any amendments to the policy and this starts from the date you receive your policy " +
                        "documents. Please ensure you read through the literature to ensure you understand exactly what your policy does and does not cover " +
                        "and make sure you query any of the information you are unsure of. Whilst the literature covers all the benefits and exclusions of " +
                        "the policy I am going to make you aware of some of the general exclusions.'",
                "[Policy exclusions] Limited product disclosures helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //2:
        journeyPolicyExclusionsPage.clickAccidentAndEmergencyHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Accident and Emergency");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "In an A&E situation you must continue to call 999. The policy does not provide cover for this situation and A&E are best equipped " +
                        "to help you in this scenario.",
                "[Policy exclusions] Accident and emergency helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //3:
        journeyPolicyExclusionsPage.clickWarRiotsAndTerrorismHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"War, riots and terrorism");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "No cover is provided for treatment required as a direct or indirect result of war, military, paramilitary or terrorist activity.",
                "[Policy exclusions] War, riots and terrorism helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //4:
        journeyPolicyExclusionsPage.clickProfessionalSportsHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Professional Sports");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "No insurer will provide cover for any injury that occurs directly for or as a result of participating in a paid or funded sport.",
                "[Policy exclusions] Professional sports helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //5:
        journeyPolicyExclusionsPage.clickHivAidsHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"HIV/Aids and addictions");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "No cover is provided for treatment of HIV/Aids. Also there is no cover for treatment of any addiction or substance abuse eg. " +
                        "Related to alcohol or drugs. Any condition directly or indirectly related to the addiction/abuse is also not covered.",
                "[Policy exclusions] HIV/Aids and addictions helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //6:
        journeyPolicyExclusionsPage.clickChronicConditionsHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Chronic conditions");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "A Chronic condition is a condition which is controlled with medication however has no known cure. Typical examples of these " +
                        "would include asthma, psoriasis and diabetes. If you suffer from a chronic condition prior to the start of the policy then " +
                        "this will never be covered. If you are diagnosed with a chronic condition after the policy starts, the policy may cover " +
                        "acute flare-ups of the condition however any day to day medication or monitoring will not be.",
                "[Policy exclusions] Chronic conditions helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //7:
        journeyPolicyExclusionsPage.clickCosmeticTreatmentHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Cosmetic treatment");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "Cosmetic surgery intended to change your appearance (tummy tuck or facelift etc.) will not be covered whether it be for psychological " +
                        "or medical reasons or not. However, the policy will cover a surgical procedure to restore your appearance if it is medically needed " +
                        "after eligible Cancer treatment or after an accident.",
                "[Policy exclusions] Cosmetic treatment helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //8:
        journeyPolicyExclusionsPage.clickPregnancyAndChildbirthHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Pregnancy and childbirth");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "Pregnancy and childbirth If the customer has reduced / Nil Out-Patient cover then there is no cover for pregnancy or childbirth under any " +
                        "circumstances. If the customer has full Out-Patient cover then pregnancy and childbirth is not covered, however, some specific conditions " +
                        "will be. The appropriate statement will depend on which level of cover you have sold:\n" +
                        "\n"+
                        "Reduced / Nil Out-Patient Pregnancy and childbirth is not covered in any form under this policy.\n" +
                        "\n"+
                        "Full Out-patient - Pregnancy and childbirth is not covered however there are some specific complications which will be covered. There is " +
                        "usually a 10 month qualifying period in respect of this.",
                "[Policy exclusions] Pregnancy and childbirth helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();

        //9:
        journeyPolicyExclusionsPage.clickChangeOfDetailsHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Change of details");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                "If there are any changes to your personal information or your medical history between now and the start date of the policy then you " +
                        "must inform us as this may impact the policy.",
                "[Policy exclusions] Change of details helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();
    }

    @And("I click on Yes button to all questions on Policy exclusions page")
    public void iClickOnYesButtonToAllQuestionsOnPolicyExclusionsPage() {
        journeyPolicyExclusionsPage.selectOptionOfLimitedProductDisclosuresQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfAccidentAndEmergencyQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfWarRiotsAndTerrorismQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfProfessionalSportsQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfHIVAidsAndAddictionQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfChronicConditionsQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfCosmeticTreatmentQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfPregnancyAndChildbirthQuestion("Yes");
        journeyPolicyExclusionsPage.selectOptionOfChangeOfDetailsQuestion("Yes");
    }
}
