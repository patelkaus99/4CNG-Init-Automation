package core.stepdefinitions;

import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.api.AgencyCode.AgencyCodeApi;
import core.api.ApiStatus.QuoteAPIStatusApi;
import core.pages.QuickQuote.QuickQuoteApplicantForm;
import core.pages.QuickQuote.QuickQuoteProviderSection;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class QuickQuoteDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final QuickQuoteApplicantForm quickQuoteApplicantForm;
    private final QuickQuoteProviderSection quickQuoteProviderSection;
    private final AgencyCodeApi agencyCodeApi;
    private final QuoteAPIStatusApi quoteAPIStatusApi;

    public QuickQuoteDefinitions(TestContext context){
        this.context = context;
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
        quickQuoteApplicantForm = PageFactoryManager.getQuickQuoteApplicantForm(context.driver);
        quickQuoteProviderSection = PageFactoryManager.getQuickQuoteProviderResults(context.driver);
        agencyCodeApi = new AgencyCodeApi(context);
        quoteAPIStatusApi = new QuoteAPIStatusApi();
    }

    @When("I enter {string} and all required fields on Quick Quote form for Primary applicant")
    public void iEnterAllRequiredFieldsOnQuickQuoteFormForPrimaryApplicant(String postcode) {
        quickQuoteApplicantForm.enterApplicantsInfoInRequiredFields(postcode, false, false, 0);
    }

    @When("I enter {string} and all required fields on Quick Quote form for Primary with 1 Partner and {int} Dependants applicant")
    public void iEnterAllRequiredFieldsOnQuickQuoteFormForPrimaryWithPartnerAndDependantsApplicant(String postcode, int numberOfDependant) {
        quickQuoteApplicantForm.enterApplicantsInfoInRequiredFields(postcode, true, true, numberOfDependant);
    }

    @When("I enter {string} and all required fields on Quick Quote form for Primary with {int} Dependants without Partner applicant")
    public void iEnterAllRequiredFieldsOnQuickQuoteFormForPrimaryWithDependantsWithoutPartnerApplicant(String postcode, int numberOfDependant) {
        quickQuoteApplicantForm.enterApplicantsInfoInRequiredFields(postcode, false, true, numberOfDependant);
    }

    @And("I select payment frequency {string} and click Calculate button")
    public void iSelectPaymentFrequencyAndClickCalculateButton(String frequency) {
        quickQuoteApplicantForm.selectPaymentFrequency(frequency);
        quickQuoteApplicantForm.clickCalculateButton();
        //Save payment frequency type for assertion
        context.applicantInfoForQuickQuote.setPaymentFrequency(frequency);
    }

    @And("I wait for all quick quotes loading successfully")
    public void iWaitForAllQuickQuotesLoadingSuccessfully(){
        //go through this step if User is assigned agency code and that code is Active, otherwise skip
        if (agencyCodeApi.isUserAssignedAgencyCode() && !agencyCodeApi.getProductNameWithActiveAgencyCode().isEmpty()) {
            quickQuoteApplicantForm.waitForProgressBarToFinish();
        }
    }

    @Then("I should see quick quote results are sorted by ascending of Standard Policy price")
    public void iShouldSeeQuickQuoteResultsAreSortedByAscendingOfStandardPolicyPrice(){
        //go through this step if User is assigned agency code and that code is Active, otherwise skip
        if (agencyCodeApi.isUserAssignedAgencyCode() && !agencyCodeApi.getProductNameWithActiveAgencyCode().isEmpty()) {
            if(context.applicantInfoForQuickQuote.getPaymentFrequency().equalsIgnoreCase("Monthly")){
                context.softAssertion.assertTrue(quickQuoteProviderSection.areQuickQuotesSortedInAscendingOrderOfStandardPolicyPrice(),
                "Quick Quotes are not sorted by ascending of Standard Policy price.\nList of Standard Policy prices displayed from top to bottom: "+quickQuoteProviderSection.getStandardPoliciesPriceList().toString());
            }
        }
    }

    @Then("I would get all quick quote results without any error")
    public void iWouldGetAllQuickQuoteResultsWithoutAnyError(){
        if (agencyCodeApi.isUserAssignedAgencyCode() && !agencyCodeApi.getProductNameWithActiveAgencyCode().isEmpty()) {
            List<String> providerHeaderList = quickQuoteProviderSection.getProviderHeaderList();
            System.out.println("List of products return Quick Quote: "+providerHeaderList);

            //Verify that if user can get all Quick Quote from provider's products, which has active agency code assigned to user, or Not
            context.softAssertion.assertTrue(quickQuoteProviderSection.isQuickQuoteOfAllProvidersDisplayed(context),
                "Quick quotes are not displayed enough");

            //Verify each Quick Quote's information are displayed without any Error
            for (String providerAndProductName : providerHeaderList) {
                String providerNameAPI = context.providersAndProductsList.getProviderAPIByProviderAndProductName(providerAndProductName);
                //if (quoteAPIStatusApi.isProviderAPIStatusSuccess(context,providerNameAPI) && agencyCodeApi.getProductNameWithActiveAgencyCode().get(providerAndProductName)) {       //Verify Quote API Status of providers - Success or not
                if (agencyCodeApi.getProductNameWithActiveAgencyCode().get(providerAndProductName)) {       //hardcode due to bug in Quote Status Api page

                        context.softAssertion.assertTrue(quickQuoteProviderSection.isQuickQuoteOfProviderWithKeywordDisplayed(providerAndProductName, context.applicantInfoForQuickQuote.getPaymentFrequency()),
                            "Quick Quote of " + providerAndProductName + " is displayed with ERROR");
                } else {
                    context.softAssertion.assertFalse(quickQuoteProviderSection.isQuickQuoteOfProviderWithKeywordDisplayed(providerAndProductName, context.applicantInfoForQuickQuote.getPaymentFrequency()),
                            "Quick Quote of " + providerAndProductName + " is not displayed error message whether Quote API Status is Fail");
                }
            }
        } else {
            System.out.println("No Active agency code assigned so no quotes return");
            Assert.assertFalse( quickQuoteProviderSection.isAnyQuickQuoteDisplayed(),
                    "Quick Quote are displayed even if the user is not assigned any agent code");
        }
    }
}