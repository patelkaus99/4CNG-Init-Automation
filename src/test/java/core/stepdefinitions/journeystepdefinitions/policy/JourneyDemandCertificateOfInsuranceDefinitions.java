package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.policy.JourneyDemandCertificateOfInsurancePage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyDemandCertificateOfInsuranceDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyDemandCertificateOfInsurancePage journeyDemandCertificateOfInsurancePage;

    public JourneyDemandCertificateOfInsuranceDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyDemandCertificateOfInsurancePage = new JourneyDemandCertificateOfInsurancePage(context.driver);
    }

    @Then("I should see Demand certificate of Insurance page without any error")
    public void iShouldSeeDemandCertificateOfInsurancePageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyDemandCertificateOfInsurancePage.isDemandCertificateOfInsurancePageDisplayed(),
                "Demand certificate of Insurance page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Demand certificate of Insurance] Error message is displayed when navigating to page");
    }

    @Then("I should see Demand certificate of Insurance page and all elements displayed without any error")
    public void iShouldSeeDemandCertificateOfInsurancePageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyDemandCertificateOfInsurancePage.isDemandCertificateOfInsurancePageDisplayed(),
                "Demand certificate of Insurance page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Demand certificate of Insurance] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyDemandCertificateOfInsurancePage.getDemandCertificateOfInsuranceIntroducedText(),
                "Requested copy of Previous Medical Certificate (PMC) from client. PMC must meet the following criteria:\n" +
                        "Most recent certificate\n" +
                        "Letter headed paper\n" +
                        "Confirmation of members covered\n" +
                        "Original start date\n" +
                        "Underwriting method applied\n" +
                        "Confirmation of terms/exclusions",
                "[Demand certificate of Insurance] Demand certificate of Insurance introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to question PMC received and meets criteria on Demand certificate of Insurance page")
    public void iClickOnYesButtonToPMCReceivedAndMeetsCriteriaOnDemandCertificateOfInsurancePage() {
        journeyDemandCertificateOfInsurancePage.selectOptionOfPMCReceivedAndMeetsCriteriaQuestion("Yes");
    }

    @And("I upload Previous Medical Certificate file on Demand certificate of Insurance page")
    public void iUploadPreviousMedicalCertificatePMCFileOnDemandCertificateOfInsurancePage() {
        for (String pmcFile:context.getClientJourney().getPmcFile()) {
            journeyDemandCertificateOfInsurancePage.uploadPMC(pmcFile);
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Upload completed! Your file has been uploaded successfully.");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertTrue(journeyDemandCertificateOfInsurancePage.isUploadedFileDisplayed(pmcFile),
                    "[Demand certificate of Insurance] Uploaded file is not displayed on Demand certificate of Insurance page");
        }
    }
}
