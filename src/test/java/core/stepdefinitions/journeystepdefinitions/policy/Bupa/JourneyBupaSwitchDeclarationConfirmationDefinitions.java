package core.stepdefinitions.journeystepdefinitions.policy.Bupa;

import core.context.TestContext;
import core.pages.Journey.Bupa.JourneyBupaSwitchDeclarationConfirmationPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyBupaSwitchDeclarationConfirmationDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBupaSwitchDeclarationConfirmationPage journeyBupaSwitchDeclarationConfirmationPage;

    public JourneyBupaSwitchDeclarationConfirmationDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBupaSwitchDeclarationConfirmationPage = new JourneyBupaSwitchDeclarationConfirmationPage(context.driver);
    }

    @Then("I should see Bupa Switch declaration confirmation page without any error")
    public void iShouldSeeBupaSwitchDeclarationConfirmationPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyBupaSwitchDeclarationConfirmationPage.isSwitchDeclarationConfirmationPageDisplayed(),
                "Switch declaration confirmation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Bupa Switch Declaration] Error message is displayed when navigating to page");
    }

    @Then("I should see Bupa Switch declaration confirmation page and all elements displayed without any error")
    public void iShouldSeeBupaSwitchDeclarationConfirmationPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyBupaSwitchDeclarationConfirmationPage.isSwitchDeclarationConfirmationPageDisplayed(),
                "Switch declaration confirmation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Bupa Switch Declaration] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyBupaSwitchDeclarationConfirmationPage.getBupaSwitchDeclarationNoteIntroducedText(),
                "Obtaining medical reports from a GP\n" +
                        "When you or your dependant needs to request a medical report from your/your dependants doctor, we can do this on your/your dependants behalf with your or " +
                        "their consent. We will always ask for your/your dependants consent before requesting a report from your/your dependants doctor on your/your dependants behalf " +
                        "and we will ask for your/your dependants consent on the telephone when we explain to you/your dependant the need for the report.\n" +
                        "When we ask you/your dependant for your/your dependants consent to obtain a medical report from your/your dependants doctor, you/your dependants have certain " +
                        "rights under the Access to Medical Reports Act 1988 or the Access to Personal Files and Medical Reports (NI) Order 1991 (the \"Acts\"). The section below " +
                        "summarises your/your dependants rights under the Acts.\n" +
                        "You and your dependants should read this section carefully and if you/your dependants don't understand any point, you/your dependants should ask for further " +
                        "information.\n" +
                        "Your/your dependants rights\n" +
                        "You can authorise the disclosure of your doctors report without asking to see it. The report will then be sent directly to us by your doctor. Should you give " +
                        "your consent to the disclosure of a report without indicating your wish to see it, you can change your mind by contacting your doctor before the report is " +
                        "sent to us, in which case you will have the opportunity to see the report and ask your doctor to change the report if you think it is misleading. If your " +
                        "doctor refuses, you can insist on adding your own comments to the report before it is sent to us or withhold your consent for its release.\n" +
                        "You can give your consent but ask to see the report before it is sent to us. If you do this you should contact your doctor within 21 days of sending the " +
                        "request to them. If you do not contact your doctor within the 21 day period you have authorised them to disclose the report to us directly without further " +
                        "notice to you. If you do contact your doctor within the 21 day period you must give them your written consent to disclose the report. You may ask your doctor " +
                        "to change the report if you think it is misleading. If your doctor refuses, you can insist on adding your own comments to the report before it is sent to us or " +
                        "withhold your consent for its release.\n" +
                        "You can withhold your consent but, if you do, please bear in mind that we may be unable to process your request. Whether or not you indicate that you wish to " +
                        "see the report before it is sent, you have the right to ask your doctor to let you see a copy, provided you ask them within six months of the report having been " +
                        "supplied to us.\n" +
                        "Your doctor is entitled to withhold some, or all of the information contained in the report if, in their opinion, this information:\n" +
                        "might cause serious harm to your physical or mental health or that of another person, or\n" +
                        "would reveal the identity of another person without their consent (other than that provided by a healthcare professional in their professional capacity in relation " +
                        "to your care).\n" +
                        "We may make a contribution to the costs of any medical report that we have requested on your behalf. This will be confirmed at point of telephone consent. If we do " +
                        "make a contribution, you will be responsible for any amount above this.\n" +
                        "Your legal declaration\n" +
                        "I confirm the following:\n" +
                        "To the best of my knowledge and belief the information given in this form is true, accurate and complete. I understand that Bupa can end a person's policy and treat " +
                        "it as never having existed or refuse to pay a claim in full or part if there is reasonable evidence that I or a dependant did not take reasonable care when providing " +
                        "any information requested in this form.\n" +
                        "Where I have provided information on behalf of any other person to be covered on the policy, I confirm that I have checked with them that the information is correct " +
                        "before completing this form and I have their express agreement to submit this form on their behalf, or I am their legal representative.\n" +
                        "I understand that my personal information and that of any other person to be covered on this policy will be processed by Bupa for the purposes set out in Bupa's privacy " +
                        "notice. I confirm that I have brought Bupa's privacy notice to the attention of the persons covered.\n" +
                        "I agree to be bound by the policy terms and conditions (including in respect of those terms that apply to any other person to be covered on this policy). I agree that " +
                        "English law will apply to the policy terms and conditions.\n" +
                        "I understand that should my employment circumstances change prior to the start of this cover, that I will need to notify Bupa of this change.\n" +
                        "It is essential that you take reasonable care to provide us with full, complete and accurate information when you complete this form. Please be sure to check the entire form.\n" +
                        "If you do not provide complete information about yourself or any other person covered under the policy, we may have the right to end your policy and treat it as never " +
                        "having existed, or to refuse to pay all or part of a claim.\n" +
                        "We recommend that you keep a record of all the information you supply to us in connection with this form, including letters.\n" +
                        "If you would like a copy of this form, please ask us.\n" +
                        "Obtaining medical reports from your doctor\n" +
                        "I have shown this declaration to the proposed dependants on the policy and confirm that they understand and accept that if they need to claim they may be asked on the " +
                        "telephone to confirm their consent to Bupa requesting a medical report on their behalf.\n" +
                        "I understand that Bupa may need me to provide a medical report from my doctor to support my application before treatment is authorised or a claim paid.\n" +
                        "I consent to Bupa obtaining this information from my doctor on my behalf and I understand that Bupa will gain verbal confirmation from me prior to any medical report " +
                        "being requested in this way.\n" +
                        "I acknowledge the rights I have in relation to such reports as explained in section 7.",
                "[Bupa Switch Declaration] Bupa Switch Declaration introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to all Consent questions on Bupa Switch declaration confirmation page")
    public void iClickOnNoButtonToAllQuestionsOnBupaSwitchDeclarationConfirmationPage() {
        journeyBupaSwitchDeclarationConfirmationPage.selectOptionOfClientConfirmedBupaCanObtainMedicalReportQuestion("Yes");
    }
}
