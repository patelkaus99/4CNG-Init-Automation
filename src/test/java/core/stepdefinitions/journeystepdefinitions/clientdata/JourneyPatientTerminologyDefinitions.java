package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyPatientTerminologyPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyPatientTerminologyDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyPatientTerminologyPage journeyPatientTerminologyPage;

    public JourneyPatientTerminologyDefinitions(TestContext context){
        this.context = context;
        journeyPatientTerminologyPage = new JourneyPatientTerminologyPage(context.driver);
        flashMessage = new FlashMessage(context.driver);
    }

    @Then("I should see Patient Terminology page without any error")
    public void iShouldSeePatientTerminologyPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyPatientTerminologyPage.isPatientTerminologyPageDisplayed(),
                "Patient Terminology page is displayed with ERROR");
    }

    @Then("I should see Patient Terminology page and all elements displayed without any error")
    public void iShouldSeePatientTerminologyPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyPatientTerminologyPage.isPatientTerminologyPageDisplayed(),
                "Patient Terminology page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Patient Terminology] Error message is displayed when navigating to page");
        //Verify Compliance note:
        context.softAssertion.assertEquals(journeyPatientTerminologyPage.getComplianceNote(),"Compliance note\n" +
                "Explain the following terms to the client and confirm they understand each definition.",
                "[Patient Terminology] Compliance note is displayed with ERROR");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyPatientTerminologyPage.getPatientTerminologyIntroducedText(),
                "Out-Patient:\n" +
                        "This is where the patient visits a hospital, clinic or associated facility for diagnosis or treatment however a hospital bed is not required. An example of which would be a blood test or X-Ray.\n" +
                        "Day-Patient:\n" +
                        "This is where the patient visits a hospital, clinic or associated facility for diagnosis or treatment and a hospital bed is required for during the day however is not required for an overnight stay. An example of which would be the client receiving a short course of treatment.\n" +
                        "In-Patient:\n" +
                        "This is where the patient occupies a hospital bed overnight or longer, in order to undergo medical investigations or treatment. An example of which would be the client recovering from surgery.",
                "[Patient Terminology] Patient Terminology introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to question Has the client confirmed they understand?")
    public void iClickOnYesButtonToQuestionHasTheClientConfirmedTheyUnderstand() {
        journeyPatientTerminologyPage.selectOptionOfHasClientConfirmedTheyUnderstandQuestion("Yes");
    }
}
