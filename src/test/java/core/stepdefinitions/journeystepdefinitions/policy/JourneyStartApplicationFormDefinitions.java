package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.policy.JourneyCompleteApplicationFormPage;
import core.pages.Journey.policy.JourneyStartApplicationFormPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyStartApplicationFormDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    JourneyBasePage journeyBasePage;
    private final JourneyStartApplicationFormPage journeyStartApplicationFormPage;
    private final JourneyCompleteApplicationFormPage journeyCompleteApplicationFormPage;

    public JourneyStartApplicationFormDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyStartApplicationFormPage = new JourneyStartApplicationFormPage(context.driver);
        journeyCompleteApplicationFormPage = new JourneyCompleteApplicationFormPage(context.driver);
    }

    @Then("I should see Start application form page without any error")
    public void iShouldSeeStartApplicationFormPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyStartApplicationFormPage.isStartApplicationFormPageDisplayed(),
                "Start application form page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Start application form] Error message is displayed when navigating to page");
    }

    @Then("I should see Start application form page and all elements displayed without any error")
    public void iShouldSeeStartApplicationFormPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyStartApplicationFormPage.isStartApplicationFormPageDisplayed(),
                "Start application form page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Start application form] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyStartApplicationFormPage.getStartApplicationFormIntroducedText(),
                "Processing the application\n" +
                        "There are two methods available to proceed past this point and complete the application.\n" +
                        "The easiest way to complete the application form is online. Where applicable, the platform will capture all medical questions and allow you the opportunity to submit this to the provider for terms\n" +
                        "If for any reason an electronic submission is not preferred then you are able to send a paper application form to the client which they can then manually complete.",
                "[Start application form] Start application form introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to question Complete application online?")
    public void iClickOnYesButtonToCompleteApplicationOnline() {
        journeyStartApplicationFormPage.selectOptionOfCompleteApplicationOnlineQuestion("Yes");
    }

    @And("I click on No button to question Complete application online?")
    public void iClickOnNoButtonToCompleteApplicationOnline() {
        journeyStartApplicationFormPage.selectOptionOfCompleteApplicationOnlineQuestion("No");
    }

    @Then("I should see Complete application form page and all elements displayed without any error")
    public void iShouldSeeCompleteApplicationFormPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyCompleteApplicationFormPage.isCompleteApplicationFormPageDisplayed(),
                "Completed application form page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Completed application form] Error message is displayed when navigating to page");
    }

    @And("I answer all questions on Complete application form page and upload application form file")
    public void iAnswerAllQuestionsOnCompleteApplicationFormPageAndUploadApplicationFormFile() throws Exception {
        journeyCompleteApplicationFormPage.selectOptionOfCompleteApplicationOnlineQuestion("Yes");
        journeyCompleteApplicationFormPage.selectOptionOfFormPlatformUnderwritingMatchesQuestion("Yes");
        journeyCompleteApplicationFormPage.selectOptionOfFormPlatformPremiumMatchesQuestion("Yes");
        journeyCompleteApplicationFormPage.selectOptionOfFormPlatformStartDateMatchesQuestion("Yes");
        journeyCompleteApplicationFormPage.selectOptionOfAllRelevantBoxesTickedAsRequiredQuestion("Yes");
        journeyCompleteApplicationFormPage.selectOptionOfFormSignedAndDatedCorrectlyQuestion("Yes");
        //Select signature date
        journeyCompleteApplicationFormPage.selectSignatureDateOnApplication(context.getClientJourney().getApplicationForm().get("signatureDateOnApplication"));
        //Upload Completed application form
        for (String applicationForm:context.getClientJourney().getCompletedApplicationFormFile()) {
            journeyCompleteApplicationFormPage.uploadCompletedApplicationForm(applicationForm);
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Upload completed! Your file has been uploaded successfully.");
            context.softAssertion.assertTrue(journeyCompleteApplicationFormPage.isUploadedFileDisplayed(applicationForm),
                    "[Completed application form] Uploaded file is not displayed on Completed application form page");
            flashMessage.clickCloseSuccessMsgButton();
        }
    }

    @And("I answer question Complete application online? and upload completed application form in case user not use online application form")
    public void iAnswerCompleteApplicationOnlineAndUploadCompletedApplicationFormInCaseUserNotUseOnlineApplicationForm() throws Exception {
        journeyStartApplicationFormPage.selectOptionOfCompleteApplicationOnlineQuestion(context.getClientJourney().getApplicationForm().get("completeApplicationOnline"));
        if (context.getClientJourney().getApplicationForm().get("completeApplicationOnline").equals("No")) {
            journeyBasePage.clickSaveAndContinueButton();
            context.softAssertion.assertTrue(journeyCompleteApplicationFormPage.isCompleteApplicationFormPageDisplayed(),
                    "Completed application form page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Completed application form] Error message is displayed when navigating to page");

            journeyCompleteApplicationFormPage.selectOptionOfCompleteApplicationOnlineQuestion("Yes");
            journeyCompleteApplicationFormPage.selectOptionOfFormPlatformUnderwritingMatchesQuestion("Yes");
            journeyCompleteApplicationFormPage.selectOptionOfFormPlatformPremiumMatchesQuestion("Yes");
            journeyCompleteApplicationFormPage.selectOptionOfFormPlatformStartDateMatchesQuestion("Yes");
            journeyCompleteApplicationFormPage.selectOptionOfAllRelevantBoxesTickedAsRequiredQuestion("Yes");
            journeyCompleteApplicationFormPage.selectOptionOfFormSignedAndDatedCorrectlyQuestion("Yes");
            //Select signature date
            journeyCompleteApplicationFormPage.selectSignatureDateOnApplication(context.getClientJourney().getApplicationForm().get("signatureDateOnApplication"));
            //Upload Completed application form
            for (String applicationForm:context.getClientJourney().getCompletedApplicationFormFile()) {
                journeyCompleteApplicationFormPage.uploadCompletedApplicationForm(applicationForm);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Upload completed! Your file has been uploaded successfully.");
                context.softAssertion.assertTrue(journeyCompleteApplicationFormPage.isUploadedFileDisplayed(applicationForm),
                        "[Completed application form] Uploaded file is not displayed on Completed application form page");
                flashMessage.clickCloseSuccessMsgButton();
            }
        }

    }
}
