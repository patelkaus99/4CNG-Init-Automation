package core.stepdefinitions.journeystepdefinitions.policy.Aviva;

import core.context.TestContext;
import core.pages.Journey.Aviva.JourneyAvivaSwitchDeclarationConfirmationPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyAvivaSwitchDeclarationConfirmationDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAvivaSwitchDeclarationConfirmationPage journeyAvivaSwitchDeclarationConfirmationPage;

    public JourneyAvivaSwitchDeclarationConfirmationDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAvivaSwitchDeclarationConfirmationPage = new JourneyAvivaSwitchDeclarationConfirmationPage(context.driver);
    }

    @Then("I should see Aviva Switch declaration confirmation page without any error")
    public void iShouldSeeAvivaSwitchDeclarationConfirmationPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaSwitchDeclarationConfirmationPage.isAvivaSwitchDeclarationConfirmationPageDisplayed(),
                "Switch declaration confirmation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Switch declaration confirmation] Error message is displayed when navigating to page");
    }

    @Then("I should see Aviva Switch declaration confirmation page and all elements displayed without any error")
    public void iShouldSeeAvivaSwitchDeclarationConfirmationPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaSwitchDeclarationConfirmationPage.isAvivaSwitchDeclarationConfirmationPageDisplayed(),
                "Switch declaration confirmation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Switch declaration confirmation] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyAvivaSwitchDeclarationConfirmationPage.getSwitchDeclarationConfirmationFirstDescriptionText(),
                "In order for us to determine your underwriting terms, we may contact your doctor(s) for a medical report. If we do approach your doctor, we will tell you that that " +
                        "we have done so. We will not approach your doctor as an alternative to an incomplete form.\n" +
                        "However, before we can apply for a medical report from you/your dependant's doctor(s) we need consent to do so. You should be aware that you have certain rights under " +
                        "the Access to Medical Reports Act 1988 or the Access to Personal Files and Medical Reports (Northern Ireland) Order 1991. The main points of the act are:\n" +
                        "We will write to you at the same time as we contact your doctor. If you indicate that you wish to see the report, we will tell your doctor that you have asked to see " +
                        "the report and you will have 21 days to contact your doctor to make arrangements to do so. When you have seen the report the doctor may not send it to us until you " +
                        "have given your consent to do so. If you do not contact your doctor within 21 days the report will be sent to us.\n" +
                        "You can ask your doctor if he/she will amend any part of the report which you consider to be incorrect or misleading. If your doctor is not in agreement, you may attach " +
                        "your comments.\n" +
                        "During the six months after we have received your report you may ask your doctor for a copy. If you ask for a personal copy of the report the doctor can charge you a fee " +
                        "to cover the cost.\n" +
                        "In some circumstances the doctor may decide, in the interest of your health, or to respect the interest of other persons, that you should not see all or part of the " +
                        "report. The doctor will tell you of this and you will have the right to see any remaining part of the report. If your doctor decides that you should not see any of the " +
                        "report, he will not give it to us without your consent\n" +
                        "Authorisation for the release of medical information\n" +
                        "I have read the section about my rights under the Access to Medical Reports Act 1988 (or the Access to Personal Files and Medical Reports (Northern Ireland) Order 1991). " +
                        "I agree to the provision of any and/or all of my records to Aviva in connection with this application.\n" +
                        "By Signing below, I give my permission to any institute or person (including, but not limited to, hospitals, doctors, nurses and health professionals) who has been " +
                        "involved in my treatment both past and present, to provide Aviva (and third parties acting on its behalf) with any information, including full medical records, reports " +
                        "and notes, concerning my physical or mental health.\n" +
                        "I also give my permission for any medical exclusions that are applied to my policy as a result of information provided on this form or from my medical records, to be " +
                        "disclosed to my insurance intermediary (if I am using one) for the purposes of advising on or administering the policy.\n" +
                        "Compliance note\n" +
                        "Confirm that you have read the above text and the client understands it.",
                "[Switch declaration confirmation] Switch declaration confirmation description text is displayed with ERROR");

        context.softAssertion.assertEquals(journeyAvivaSwitchDeclarationConfirmationPage.getSwitchDeclarationConfirmationSecondDescriptionText(),
                "We'll use the information you give us to:\n" +
                        "Process and underwrite your application\n" +
                        "Decide if we can offer cover and on what terms\n" +
                        "Administer your policy and handle any claims\n" +
                        "Help detect and prevent fraudulent activity\n" +
                        "Other companies from across the Aviva group, or third parties who provide services to us, in any country(including those outside the European Economic Area) could also " +
                        "use your information in this way. If they do, we'll make sure they agree to treat your information with the same level of protection as we would.\n" +
                        "We may share your information with regulatory bodies, other insurers (directly or using shared databases), your insurance intermediary, or third parties providing " +
                        "services to them.\n" +
                        "To keep our products and services competitive and suitable for customers' needs, we may also use your information for research and customer profiling.\n" +
                        "From time to time, we may tell you about other products or services which may be of interest. Please tick this box if you don't want us to.\n" +
                        "Compliance note\n" +
                        "Confirm that you have read the above text and the client understands it.",
                "[Switch declaration confirmation] Switch declaration confirmation description text is displayed with ERROR");

        context.softAssertion.assertEquals(journeyAvivaSwitchDeclarationConfirmationPage.getSwitchDeclarationConfirmationThirdDescriptionText(),
                "I declare that:\n" +
                        "I have answered all questions in Section A correctly (if appropriate)\n" +
                        "I have read section 3 on the underwriting options and have chosen the option that is applicable to my policy.\n" +
                        "I will advise you if there are any changes in the information given on this form between now and the start date of cover under the policy.\n" +
                        "To the best of my knowledge and belief the information given on this form if true and complete. I have checked any answers or statements on this form that are not in " +
                        "my own handwriting and they are correct.\n" +
                        "I agree that if my application is accepted, the terms and conditions of the policy will be Aviva's standard at that time. (A copy of the terms and conditions is " +
                        "available on request)\n" +
                        "I have received the ABI Guide to Buying Private Medical Insurance, Direct Debit guarantee (if applicable)and the Healthier Solutions Brochure.\n" +
                        "For the hospital list that I have chosen I have checked that there is a hospital within reasonable distance from my home.\n" +
                        "I agree on behalf of all persons to be covered to Aviva processing all information associated with my application and resulting policy as set out in the 'important " +
                        "notes' section of this application. (You are signing this form on behalf of all persons to be covered. You must inform them how their data, including medical " +
                        "information, will be used).\n" +
                        "All persons to be covered permanently live in the UK.\n" +
                        "Compliance note\n" +
                        "Confirm that you have read the above declarations and the client complies.",
                "[Switch declaration confirmation] Switch declaration confirmation description text is displayed with ERROR");
    }

    @And("I click on Yes button to all Consent questions on Aviva Switch declaration confirmation page")
    public void iClickOnNoButtonToAllQuestionsOnAvivaSwitchDeclarationConfirmationPage() {
        journeyAvivaSwitchDeclarationConfirmationPage.selectOptionOfClientConsentsReleaseMedicalInfoQuestion("Yes");
        journeyAvivaSwitchDeclarationConfirmationPage.selectOptionOfClientConsentsGetOtherProductsInfoQuestion("Yes");
        journeyAvivaSwitchDeclarationConfirmationPage.selectOptionOfClientConsentsMarketingQuestion("Yes");
        journeyAvivaSwitchDeclarationConfirmationPage.selectOptionOfClientCompliesWithDeclarationsQuestion("Yes");
    }
}
