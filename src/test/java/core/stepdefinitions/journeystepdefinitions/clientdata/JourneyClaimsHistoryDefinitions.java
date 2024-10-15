package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.api.AgencyCode.AgencyCodeApi;
import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyClaimsHistoryPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.ArrayList;
import java.util.List;

public class JourneyClaimsHistoryDefinitions {
    private final TestContext context;
    private final AgencyCodeApi agencyCodeApi;
    private final FlashMessage flashMessage;
    private final JourneyClaimsHistoryPage journeyClaimsHistoryPage;

    public JourneyClaimsHistoryDefinitions(TestContext context){
        this.context = context;
        agencyCodeApi = new AgencyCodeApi(context);
        flashMessage = new FlashMessage(context.driver);
        journeyClaimsHistoryPage = new JourneyClaimsHistoryPage(context.driver);
    }

    @Then("I should see Claims History page without any error")
    public void iShouldSeeClaimsHistoryPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyClaimsHistoryPage.isClaimsHistoryPageDisplayed(),
                "Claims History page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Claims History] Error message is displayed when navigating to page");
    }

    @Then("I should see Claims History page and all elements displayed without any error")
    public void iShouldSeeClaimsHistoryPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyClaimsHistoryPage.isClaimsHistoryPageDisplayed(),
                "Claims History page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Claims History] Error message is displayed when navigating to page");
        //Verify all applications' name displayed in Claim history table:
        context.softAssertion.assertEquals(journeyClaimsHistoryPage.getListApplicantNameInClaimHistoryTable(),context.clientJourneyContext.getAllApplicantsName(),
                "[Claims History] List name of applicants in Claim History table are displayed with ERROR");

    }

    @And("I select Claim history for each applicants and answer all questions")
    public void iSelectClaimHistoryForEachApplicantsAndAnswerAllQuestions() {
        journeyClaimsHistoryPage.selectClaimsHistoryOfPrimary(context);
        if (!context.getClientJourney().getPartner().isEmpty()){
            journeyClaimsHistoryPage.selectClaimsHistoryOfPartner(context);
        }
        if (!context.getClientJourney().getDependant().isEmpty()){
        for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
            journeyClaimsHistoryPage.selectClaimsHistoryOfDependant(context, i);
            }
        }
        List<String> listProductHasActiveAgencyCodeAssigned = new ArrayList<>(agencyCodeApi.getProductNameWithActiveAgencyCode().keySet());
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("AXA Health"))){
            journeyClaimsHistoryPage.selectOptionOfAnyonePlannedOrPendingAXAQuestion("No");
            journeyClaimsHistoryPage.selectOptionOfAnyoneTreatmentOrConsultationAXAQuestion("No");
        }
    }
}
