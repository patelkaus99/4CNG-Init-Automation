package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.policy.JourneyRequestCertificateOfInsurancePage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyRequestCertificateOfInsuranceDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyRequestCertificateOfInsurancePage journeyRequestCertificateOfInsurancePage;

    public JourneyRequestCertificateOfInsuranceDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyRequestCertificateOfInsurancePage = new JourneyRequestCertificateOfInsurancePage(context.driver);
    }

    @Then("I should see Request certificate of Insurance page without any error")
    public void iShouldSeeRequestCertificateOfInsurancePageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyRequestCertificateOfInsurancePage.isRequestCertificateOfInsurancePageDisplayed(),
                "Request certificate of Insurance page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Request certificate of Insurance] Error message is displayed when navigating to page");
    }

    @Then("I should see Request certificate of Insurance page and all elements displayed without any error")
    public void iShouldSeeRequestCertificateOfInsurancePageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyRequestCertificateOfInsurancePage.isRequestCertificateOfInsurancePageDisplayed(),
                "Request certificate of Insurance page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Request certificate of Insurance] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyRequestCertificateOfInsurancePage.getRequestCertificateOfInsuranceIntroducedText(),
                "Requested copy of Previous Medical Certificate (PMC) from client. PMC must meet the following criteria:\n" +
                        "Most recent certificate\n" +
                        "Letter headed paper\n" +
                        "Confirmation of members covered\n" +
                        "Original start date\n" +
                        "Underwriting method applied\n" +
                        "Confirmation of terms / exclusions\n" +
                        "It is possible to continue with the sales journey without confirmation that the client's PMC has been received and meets the " +
                        "required criteria. However, this will be required later before being able to submit the application.",
                "[Request certificate of Insurance] Request certificate of Insurance introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to question PMC received and meets criteria on Request certificate of Insurance page")
    public void iClickOnYesButtonToPMCReceivedAndMeetsCriteriaOnRequestCertificateOfInsurancePage() {
        journeyRequestCertificateOfInsurancePage.selectOptionOfPMCReceivedAndMeetsCriteriaQuestion("Yes");
    }

    @And("I upload Previous Medical Certificate file on Request certificate of Insurance page")
    public void iUploadPreviousMedicalCertificatePMCFileOnRequestCertificateOfInsurancePage() {
        for (String pmcFile:context.getClientJourney().getPmcFile()) {
            journeyRequestCertificateOfInsurancePage.uploadPMC(pmcFile);
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Upload completed! Your file has been uploaded successfully.");
            context.softAssertion.assertTrue(journeyRequestCertificateOfInsurancePage.isUploadedFileDisplayed(pmcFile),
                    "[Request certificate of Insurance] Uploaded file is not displayed on Request certificate of Insurance page");
            flashMessage.clickCloseSuccessMsgButton();
        }
    }
}
