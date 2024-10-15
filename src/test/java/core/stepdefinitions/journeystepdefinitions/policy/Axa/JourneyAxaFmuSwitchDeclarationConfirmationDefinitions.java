package core.stepdefinitions.journeystepdefinitions.policy.Axa;

import core.context.TestContext;
import core.pages.Journey.Axa.JourneyAxaFmuSwitchDeclarationConfirmationPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyAxaFmuSwitchDeclarationConfirmationDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAxaFmuSwitchDeclarationConfirmationPage journeyAxaFmuSwitchDeclarationConfirmationPage;

    public JourneyAxaFmuSwitchDeclarationConfirmationDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAxaFmuSwitchDeclarationConfirmationPage = new JourneyAxaFmuSwitchDeclarationConfirmationPage(context.driver);
    }

    @Then("I should see Axa FMU Switch Declaration Confirmation page without any error")
    public void iShouldSeeAxaFMUSwitchDeclarationConfirmationPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAxaFmuSwitchDeclarationConfirmationPage.isAxaFmuOrSwitchDeclarationConfirmationPageDisplayed(),
                "Axa FMU Switch Declaration Confirmation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Axa FMU Switch Declaration Confirmation] Error message is displayed when navigating to page");
    }

    @Then("I should see Axa FMU Switch Declaration Confirmation page and all elements displayed without any error")
    public void iShouldSeeAxaFMUSwitchDeclarationConfirmationPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAxaFmuSwitchDeclarationConfirmationPage.isAxaFmuOrSwitchDeclarationConfirmationPageDisplayed(),
                "Axa FMU Switch Declaration Confirmation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Axa FMU Switch Declaration Confirmation] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyAxaFmuSwitchDeclarationConfirmationPage.getAxaFmuSwitchDeclarationConfirmationIntroducedText(),
                "I declare that to the best of my knowledge and belief that statements made on this form are full, true and correct.\n" +
                        "I understand that the acceptance of my application shall be on the basis of these statements and that I and any family members included in this plan shall be bound by " +
                        "the terms of the plan, which I shall read when I receive my plan details. I understand that you will send most correspondence about the plan to the lead member but will, " +
                        "where possible, correspond with each individual member over the age of 16 about their claim.\n" +
                        "I understand that we are allowed to choose which law govern the policy. Unless we agree something different this policy will be governed by the law of England and Wales.\n" +
                        "Please note: If you don't take reasonable care and the information you give us is inaccurate or incomplete then we may take one or more of the following actions:\n" +
                        "Cancel your plan;\n" +
                        "Declare your membership void (treating your plan as it it has never existed)\n" +
                        "Change the terms of your plan; or\n" +
                        "Refuse to deal with all or part of any claim or reduce the amount of any claim payments\n" +
                        "We may ask you to provide further information and/or documentation to make sure that the information you gave us when taking out, making changes or renewing your plan was " +
                        "accurate and complete.\n" +
                        "Please do not assume that we will carry out any searches or contact any other person to check any of the information to the answers to any of the questions on this application " +
                        "form or any of the information provided in response to these questions. It remains your responsibility to complete the application form and check that the information within it " +
                        "is accurate and complete.\n" +
                        "We advise you to keep a record of all the information you provide in connection with this application, including any letter(s) you send in connection with it.\n" +
                        "If you would like a copy of this application, please let us know within three months. We may turn down an application if we discover that the information you provide is not " +
                        "sufficiently true, accurate and complete so as to present to us fairly the risk we are taking on, We reserve the right to no accept your application.\n" +
                        "If you don't inform us of any treatment, investigation or tests that we ask about this may change the terms of your plan or invalidate it entirely in such circumstances, any " +
                        "subscription that has been collected will be returned in full.",
                "[Axa FMU Switch Declaration Confirmation] Axa FMU Switch Declaration Confirmation introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to Client confirms declaration on Axa FMU Switch Declaration Confirmation page")
    public void iClickOnYesButtonToClientConfirmsDeclarationOnAxaFMUSwitchDeclarationConfirmationPage() {
        journeyAxaFmuSwitchDeclarationConfirmationPage.selectOptionOfClientConfirmsDeclarationQuestion("Yes");
    }
}
