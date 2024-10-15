package core.stepdefinitions.journeystepdefinitions.quotes;

import core.api.AgencyCode.AgencyCodeApi;
import core.api.ApiStatus.QuoteAPIStatusApi;
import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.Journey.quotes.JourneyConfigureQuoteFlyout;
import core.pages.Journey.quotes.JourneyProviderContactDetailsPopup;
import core.pages.Journey.quotes.JourneyQuoteComparisonPage;
import core.pages.generic.FlashMessage;
import core.pages.generic.HelperTextPopup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Objects;

public class JourneyQuoteComparisonDefinition {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyQuoteComparisonPage journeyQuoteComparisonPage;
    private final JourneyConfigureQuoteFlyout journeyConfigureQuoteFlyout;
    private final JourneyProviderContactDetailsPopup journeyProviderContactDetailsPopup;
    private final HelperTextPopup helperTextPopup;
    private final AgencyCodeApi agencyCodeApi;
    private final QuoteAPIStatusApi quoteAPIStatusApi;
    private boolean isQuoteDisplayed;
    int quoteIndex;

    public JourneyQuoteComparisonDefinition(TestContext context){
        this.context = context;
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
        journeyQuoteComparisonPage = new JourneyQuoteComparisonPage(context.driver);
        journeyConfigureQuoteFlyout = new JourneyConfigureQuoteFlyout(context.driver);
        journeyProviderContactDetailsPopup = new JourneyProviderContactDetailsPopup(context.driver);
        helperTextPopup = new HelperTextPopup(context.driver);
        agencyCodeApi = new AgencyCodeApi(context);
        quoteAPIStatusApi = new QuoteAPIStatusApi();
    }
    @Then("I should see Quote comparison page without any error")
    public void iShouldSeeQuoteComparisonPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyQuoteComparisonPage.isPMIJourneyQuoteComparisonPageDisplayed(),
                "Quote comparison page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Comparison] Error message is displayed when navigating to page");
        context.clientJourneyContext.setReconfigureQuotes(false);
    }

    @Then("I should see Quote comparison page and all elements displayed without any error")
    public void iShouldSeeQuoteComparisonPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyQuoteComparisonPage.isPMIJourneyQuoteComparisonPageDisplayed(),
                "Quote comparison page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Comparison] Error message is displayed when navigating to page");
        context.softAssertion.assertEquals(journeyQuoteComparisonPage.getQuoteComparisonSubtitle(),
                "Compare prices from all eligible providers based on the global options available and then select " +
                        "which ones you would like to refine and convert into quotes on the following page.",
                "[Quote Comparison] Quote Comparison subtitle on Quote Comparison page is displayed with ERROR");
        context.clientJourneyContext.setReconfigureQuotes(false);
    }

    @And("I wait for all quotes loading successfully")
    public void iWaitForAllQuotesLoadingSuccessfully() {
        journeyQuoteComparisonPage.waitForProgressBarToFinish();
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Comparison] Error message is displayed when loading quotes");
    }

    @And("I should see quote results of {string}{string}")
    public void iShouldSeeQuoteResultsOf(String provider, String product) throws Exception {
        journeyQuoteComparisonPage.waitForProgressBarToDisappear();
        isQuoteDisplayed = journeyQuoteComparisonPage.isQuoteOfProductDisplayed(context, provider +" - "+ product);
        if(isQuoteDisplayed){
            quoteIndex = journeyQuoteComparisonPage.getProviderAndProductList().indexOf(provider+" - "+product);    //Index of quote in the Quote Container
            String providerNameAPI = context.providersAndProductsList.getProviderAPIByProviderAndProductName(provider +" - "+ product);
            HashMap<String,Boolean> providerProductHasActiveAgencyCode = agencyCodeApi.getProductNameWithActiveAgencyCode();
            if(providerProductHasActiveAgencyCode.keySet().stream().noneMatch(pp -> pp.equals(provider +" - "+ product))){
                throw new Exception("Cannot get quote from "+provider +" - "+ product+" because user had not been assigned ACTIVE "+provider +" - "+ product+"Agency code.");
            }

            /*** Verify quote details: ***/
            //hard code because of able to get quote even thought Quote API status is fail -> remove after clarify
            //if (quoteAPIStatusApi.isProviderAPIStatusSuccess(context,providerNameAPI) && productHasActiveAgencyCode.get(provider +" - "+ product)) {       //Verify Quote API Status of providers - Success or not
            if (providerProductHasActiveAgencyCode.get(provider +" - "+ product)) {       //Verify assigned agency code of 'Provider - Product' is VALID or not
                journeyQuoteComparisonPage.scrollRightToViewQuote(quoteIndex);

                try{
                    String actualDataHospitalList = context.providerMappingDictionary.getStandardHospitalList(provider);
                    String actualDataOutpatient = context.providerMappingDictionary.getMediumOutpatient(provider);
                    String actualDataExcess;
                    if (provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("switch")){       //Excess value of Switch Vitality is current excess (FCNG-4113)
                        actualDataExcess = "£"+context.getClientJourney().getCurrentPolicy().get("currentExcess");
                    } else {
                        actualDataExcess = "£100";
                    }
                    if(context.clientJourneyContext.getReconfigureQuotes()){        //If quote have any configuration change
                        //If Underwriting Style changed:
                        if(!context.getClientJourney().getConfigureQuotesUnderwritingStyle().isEmpty()) {
                            context.clientJourneyContext.setUnderwritingStyle(context.getClientJourney().getConfigureQuotesUnderwritingStyle());
                        }
                        //If Underwriting Type changed:
                        if(!context.getClientJourney().getConfigureQuotesUnderwritingType().isEmpty()) {
                            context.clientJourneyContext.setUnderwritingTypeShortName(context.getClientJourney().getConfigureQuotesUnderwritingType().toUpperCase());       //reset underwriting type short name
                            context.clientJourneyContext.setUnderwritingTypeFullName(context.underwritingTypeName.getUnderwritingTypeName(context.getClientJourney().getConfigureQuotesUnderwritingType()));      //reset underwriting type full name
                        }
                        //If Hospital List is reconfigured:
                        if(!context.getClientJourney().getConfigureQuotesHospitalList().isEmpty()){
                            actualDataHospitalList = context.providerMappingDictionary.getHospitalListMapping(context,provider).get(context.getClientJourney().getConfigureQuotesHospitalList().toLowerCase());    //reset hospital list
                        }
                        //If Outpatient is reconfigured:
                        if(!context.getClientJourney().getConfigureQuotesOutpatient().isEmpty()){
                            actualDataOutpatient = context.providerMappingDictionary.getOutpatientMapping(provider).get(context.getClientJourney().getConfigureQuotesOutpatient().toLowerCase());    //reset outpatient
                        }
                        //if Excess is reconfigured:
                        if(!context.getClientJourney().getConfigureQuotesExcess().isEmpty() &&
                                !(provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("switch"))){
                            if(!context.getClientJourney().getConfigureQuotesOutpatient().isEmpty()) {
                                actualDataExcess = context.providerMappingDictionary.getExcessMapping(provider, context.getClientJourney().getConfigureQuotesOutpatient()).get(context.getClientJourney().getConfigureQuotesExcess());    //reset excess
                            } else {
                                actualDataExcess = context.providerMappingDictionary.getExcessMapping(provider, "Medium").get(context.getClientJourney().getConfigureQuotesExcess());    //reset excess
                            }
                        }
                    }
                    if (provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new") &&
                            context.clientJourneyContext.getUnderwritingTypeFullName().equalsIgnoreCase("Moratorium") &&
                            context.getClientJourney().getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years().equalsIgnoreCase("No")){
                        context.softAssertion.assertEquals(journeyQuoteComparisonPage.getUnderwriting(quoteIndex),"New Moratorium+",
                                "[Quote Comparison] Underwriting of "+provider+" - "+product+" quote is displayed with ERROR details");
                    } else {
                        context.softAssertion.assertEquals(journeyQuoteComparisonPage.getUnderwriting(quoteIndex),context.clientJourneyContext.getUnderwritingStyle() +" "+context.clientJourneyContext.getUnderwritingTypeFullName(),
                                "[Quote Comparison] Underwriting of "+provider+" - "+product+" quote is displayed with ERROR details");
                    }
                    context.softAssertion.assertEquals(journeyQuoteComparisonPage.getHospitalList(quoteIndex), actualDataHospitalList,
                            "[Quote Comparison] Hospital List of "+provider+" - "+product+" quote is displayed with ERROR details");
                    context.softAssertion.assertEquals(journeyQuoteComparisonPage.getOutpatient(quoteIndex), actualDataOutpatient,
                            "[Quote Comparison] Outpatient of "+provider+" - "+product+" quote is displayed with ERROR details");
                    context.softAssertion.assertEquals(journeyQuoteComparisonPage.getExcess(quoteIndex), actualDataExcess,
                            "[Quote Comparison] Excess of "+provider+" - "+product+" quote is displayed with ERROR details");

                    context.clientJourneyContext.setQuotationHospitalList(actualDataHospitalList);
                    context.clientJourneyContext.setQuotationOutpatientLimit(actualDataOutpatient);
                    context.clientJourneyContext.setQuotationExcess(actualDataExcess);
                }
                catch (IndexOutOfBoundsException exception){
                    throw new Exception("Provider "+provider+" was unable to provide a quote. Error detail: "+journeyQuoteComparisonPage.getQuoteErrorText(quoteIndex));
                }
            } else {
                Assert.assertTrue(journeyQuoteComparisonPage.isRespondQuoteErrorMessageDisplayed(quoteIndex),
                        "Quote of " + product + " is not displayed error message whether Quote API Status is Fail");
                if (journeyQuoteComparisonPage.isRespondQuoteErrorMessageDisplayed(quoteIndex)){
                    throw new Exception("Provider "+provider+" was unable to provide a quote. Error detail: "+journeyQuoteComparisonPage.getQuoteErrorText(quoteIndex));
                }
            }
        }
    }

    @And("I should see quote results of {string}{string} and see all quote details successfully")
    public void iShouldSeeQuoteResultsOfAndSeeAllQuoteDetailsSuccessfully(String provider, String product) throws Exception {
        isQuoteDisplayed = journeyQuoteComparisonPage.isQuoteOfProductDisplayed(context, provider +" - "+ product);
        if(isQuoteDisplayed){
            quoteIndex = journeyQuoteComparisonPage.getProviderAndProductList().indexOf(provider+" - "+product);    //Index of quote in the Quote Container
//            //*******//hard code for select the not-discount quote
//            if(context.clientJourneyContext.getProvider().equalsIgnoreCase("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equals("Switch")) {
//                if (journeyQuoteComparisonPage.isDiscountTagDisplayed(quoteIndex)){
//                    quoteIndex = journeyQuoteComparisonPage.getProviderAndProductList().lastIndexOf(provider+" - "+product);
//                }
//            }//********//
            String providerNameAPI = context.providersAndProductsList.getProviderAPIByProviderAndProductName(provider +" - "+ product);
            HashMap<String,Boolean> providerProductHasActiveAgencyCode = agencyCodeApi.getProductNameWithActiveAgencyCode();
            if(providerProductHasActiveAgencyCode.keySet().stream().noneMatch(pp -> pp.equals(provider +" - "+ product))){
                throw new Exception("Cannot get quote from "+provider +" - "+ product+" because user had not been assigned ACTIVE "+provider +" - "+ product+"Agency code.");
            }

            /*** Verify quote details: ***/
            //hard code because of able to get quote even thought Quote API status is fail -> remove after clarify
            //if (quoteAPIStatusApi.isProviderAPIStatusSuccess(context,providerNameAPI) && productHasActiveAgencyCode.get(provider +" - "+ product)) {       //Verify Quote API Status of providers - Success or not
            if (providerProductHasActiveAgencyCode.get(provider +" - "+ product)) {       //Verify assigned agency code of 'Provider - Product' is VALID or not
                journeyQuoteComparisonPage.scrollRightToViewQuote(quoteIndex);
                //Verify provider's contact details:
                if (!provider.equalsIgnoreCase("VitalityHealth")){
                journeyQuoteComparisonPage.clickContactProviderHelperTextIcon(quoteIndex);
//                context.softAssertion.assertEquals(journeyProviderContactDetailsPopup.getPrimaryContactEmail(), "",
//                        "Primary contact email of "+provider+" is displayed with ERROR");
//                context.softAssertion.assertEquals(journeyProviderContactDetailsPopup.getCompanyWebsite(), "",
//                        "Company website of "+provider+" is displayed with ERROR");
//                context.softAssertion.assertEquals(journeyProviderContactDetailsPopup.getRiskEmail(), "",
//                        "Risk email of "+provider+" is displayed with ERROR");
//                context.softAssertion.assertEquals(journeyProviderContactDetailsPopup.getUnderwritingEmail(), "",
//                        "Underwriting email of "+provider+" is displayed with ERROR");
//                context.softAssertion.assertEquals(journeyProviderContactDetailsPopup.getOnboardingEmail(), "",
//                        "Onboarding email of "+provider+" is displayed with ERROR");
//                context.softAssertion.assertEquals(journeyProviderContactDetailsPopup.getAgencyCodesEmail(), "",
//                        "Agency Codes email of "+provider+" is displayed with ERROR");
                journeyProviderContactDetailsPopup.clickCloseButton();
                }

                try{
                    String actualDataHospitalList = context.providerMappingDictionary.getStandardHospitalList(provider);
                    String actualDataOutpatient = context.providerMappingDictionary.getMediumOutpatient(provider);
                    String actualDataExcess;
                    if (provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("switch")){       //Excess value of Switch Vitality is current excess (FCNG-4113)
                        actualDataExcess = "£"+context.getClientJourney().getCurrentPolicy().get("currentExcess");
                    } else {
                        actualDataExcess = "£100";
                    }
                    if(context.clientJourneyContext.getReconfigureQuotes()){        //If quote have any configuration change
                        //If Underwriting Style changed:
                        if(!context.getClientJourney().getConfigureQuotesUnderwritingStyle().isEmpty()) {
                            context.clientJourneyContext.setUnderwritingStyle(context.getClientJourney().getConfigureQuotesUnderwritingStyle());
                        }
                        //If Underwriting Type changed:
                        if(!context.getClientJourney().getConfigureQuotesUnderwritingType().isEmpty()) {
                            context.clientJourneyContext.setUnderwritingTypeShortName(context.getClientJourney().getConfigureQuotesUnderwritingType().toUpperCase());       //reset underwriting type short name
                            context.clientJourneyContext.setUnderwritingTypeFullName(context.underwritingTypeName.getUnderwritingTypeName(context.getClientJourney().getConfigureQuotesUnderwritingType()));      //reset underwriting type full name
                        }
                        //If Hospital List is reconfigured:
                        if(!context.getClientJourney().getConfigureQuotesHospitalList().isEmpty()){
                            if (product.equals("Personal Health") && context.getClientJourney().getConfigureQuotesHospitalList().toLowerCase().equals("guided option")){
                                actualDataHospitalList = "Guided";
                            } else {
                                actualDataHospitalList = context.providerMappingDictionary.getHospitalListMapping(context,provider).get(context.getClientJourney().getConfigureQuotesHospitalList().toLowerCase());    //reset hospital list
                            }
                        }
                        //If Outpatient is reconfigured:
                        if(!context.getClientJourney().getConfigureQuotesOutpatient().isEmpty()){
                            actualDataOutpatient = context.providerMappingDictionary.getOutpatientMapping(provider).get(context.getClientJourney().getConfigureQuotesOutpatient().toLowerCase());    //reset outpatient
                        }
                        //if Excess is reconfigured:
                        if(!context.getClientJourney().getConfigureQuotesExcess().isEmpty() &&
                                !(provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("switch"))){
                            if(!context.getClientJourney().getConfigureQuotesOutpatient().isEmpty()) {
                                actualDataExcess = context.providerMappingDictionary.getExcessMapping(provider, context.getClientJourney().getConfigureQuotesOutpatient()).get(context.getClientJourney().getConfigureQuotesExcess());    //reset excess
                            } else {
                                actualDataExcess = context.providerMappingDictionary.getExcessMapping(provider, "Medium").get(context.getClientJourney().getConfigureQuotesExcess());    //reset excess
                            }
                        }
                    }
                    if (provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new") &&
                            context.clientJourneyContext.getUnderwritingTypeFullName().equalsIgnoreCase("Moratorium") &&
                            context.getClientJourney().getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years().equalsIgnoreCase("No")){
                        context.softAssertion.assertEquals(journeyQuoteComparisonPage.getUnderwriting(quoteIndex),"New Moratorium+",
                                "[Quote Comparison] Underwriting of "+provider+" - "+product+" quote is displayed with ERROR details");
                    } else {
                        context.softAssertion.assertEquals(journeyQuoteComparisonPage.getUnderwriting(quoteIndex),context.clientJourneyContext.getUnderwritingStyle() +" "+context.clientJourneyContext.getUnderwritingTypeFullName(),
                            "[Quote Comparison] Underwriting of "+provider+" - "+product+" quote is displayed with ERROR details");
                    }
                    context.softAssertion.assertEquals(journeyQuoteComparisonPage.getHospitalList(quoteIndex), actualDataHospitalList,
                            "[Quote Comparison] Hospital List of "+provider+" - "+product+" quote is displayed with ERROR details");
                    context.softAssertion.assertEquals(journeyQuoteComparisonPage.getOutpatient(quoteIndex), actualDataOutpatient,
                            "[Quote Comparison] Outpatient of "+provider+" - "+product+" quote is displayed with ERROR details");
                    context.softAssertion.assertEquals(journeyQuoteComparisonPage.getExcess(quoteIndex), actualDataExcess,
                            "[Quote Comparison] Excess of "+provider+" - "+product+" quote is displayed with ERROR details");

                    context.clientJourneyContext.setQuotationHospitalList(actualDataHospitalList);
                    context.clientJourneyContext.setQuotationOutpatientLimit(actualDataOutpatient);
                    context.clientJourneyContext.setQuotationExcess(actualDataExcess);
                    if(context.clientJourneyContext.getReconfigureQuotes() && !provider.equalsIgnoreCase("VitalityHealth")){
                        if (!context.getClientJourney().getConfigureQuotesExcess().isEmpty()){
                            if (!context.getClientJourney().getConfigureQuotesExcess().equalsIgnoreCase("nil") && !Objects.equals(journeyQuoteComparisonPage.getExcess(quoteIndex), context.getClientJourney().getConfigureQuotesExcess())){
                                journeyQuoteComparisonPage.clickExcessHelperTextIcon(product);
                                context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Excess notice");
                                context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                                        "Note: This provider does not offer an exact match for the excess level you have selected. The system has automatically chosen the closest match.",
                                        "[Quote Comparison] Excess helper text of quote is displayed with ERROR");
                                helperTextPopup.clickCloseHelperTextPopup();
                            }
                        }
                    }
                }
                catch (IndexOutOfBoundsException exception){
                    throw new Exception("Provider "+provider+" was unable to provide a quote. Error detail: "+journeyQuoteComparisonPage.getQuoteErrorText(quoteIndex));
                }
            } else {
                Assert.assertTrue(journeyQuoteComparisonPage.isRespondQuoteErrorMessageDisplayed(quoteIndex),
                        "[Quote Comparison] Quote of " + product + " is not displayed error message whether Quote API Status is Fail");
                if (journeyQuoteComparisonPage.isRespondQuoteErrorMessageDisplayed(quoteIndex)){
                    throw new Exception("Provider "+provider+" was unable to provide a quote. Error detail: "+journeyQuoteComparisonPage.getQuoteErrorText(quoteIndex));
                }
            }
        }
    }

    @When("I click on Configure Quotes button")
    public void iClickOnConfigureQuotesButton(){
        journeyQuoteComparisonPage.clickOnConfigureQuotesButton();
    }

    @Then("I should see Configure quotes flyout without any error")
    public void iShouldSeeConfigureQuotesFlyoutWithoutAnyError(){
        context.softAssertion.assertTrue(journeyConfigureQuoteFlyout.isConfigureQuotesFlyoutDisplayed(),
                "[Quote Comparison] Configure quotes flyout is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Comparison] Error message is displayed when open Configure quotes flyout");
    }

    @And("I select new quote configuration and click on Regenerate quotes button")
    public void iSelectNewQuoteConfigurationAndClickOnRegenerateQuotesButton(){
        if(!context.getClientJourney().getConfigureQuotes().isEmpty()){
            journeyConfigureQuoteFlyout.selectOptionOfUnderwritingStyleToggle(context.getClientJourney().getConfigureQuotesUnderwritingStyle());
            journeyConfigureQuoteFlyout.selectOptionOfUnderwritingTypeToggle(context.getClientJourney().getConfigureQuotesUnderwritingType());
            journeyConfigureQuoteFlyout.selectOptionOfHospitalListToggle(context.getClientJourney().getConfigureQuotesHospitalList());
            journeyConfigureQuoteFlyout.selectOptionOfOutpatientToggle(context.getClientJourney().getConfigureQuotesOutpatient());
            journeyConfigureQuoteFlyout.selectExcessInExcessDropdownList(context.getClientJourney().getConfigureQuotesExcess());
            journeyConfigureQuoteFlyout.clickRegenerateQuotesButton();
        }
    }

    @And("I configure quote in case there are change in quote configuration")
    public void iConfigureQuoteInCaseThereAreChangeInQuoteConfiguration() {
        if(!context.getClientJourney().getConfigureQuotes().isEmpty()){
            if(!context.getClientJourney().getConfigureQuotesUnderwritingType().isEmpty() || !context.getClientJourney().getConfigureQuotesHospitalList().isEmpty() ||
               !context.getClientJourney().getConfigureQuotesOutpatient().isEmpty() || !context.getClientJourney().getConfigureQuotesExcess().isEmpty()) {
                journeyQuoteComparisonPage.clickOnConfigureQuotesButton();
                journeyConfigureQuoteFlyout.selectOptionOfUnderwritingTypeToggle(context.getClientJourney().getConfigureQuotesUnderwritingType());
                journeyConfigureQuoteFlyout.selectOptionOfHospitalListToggle(context.getClientJourney().getConfigureQuotesHospitalList());
                journeyConfigureQuoteFlyout.selectOptionOfOutpatientToggle(context.getClientJourney().getConfigureQuotesOutpatient());
                journeyConfigureQuoteFlyout.selectExcessInExcessDropdownList(context.getClientJourney().getConfigureQuotesExcess());
                //check if configure quote data is the same with default quote data -> Close flyout
                if ((context.getClientJourney().getConfigureQuotesUnderwritingType().isEmpty() || context.getClientJourney().getConfigureQuotesUnderwritingType().equalsIgnoreCase(context.clientJourneyContext.getUnderwritingTypeShortName()))
                    && context.getClientJourney().getConfigureQuotesHospitalList().equalsIgnoreCase("Standard")
                    && context.getClientJourney().getConfigureQuotesOutpatient().equalsIgnoreCase("Medium")
                    && context.getClientJourney().getConfigureQuotesExcess().equals("£100")){
                    journeyConfigureQuoteFlyout.clickCloseButton();
                } else {
                    journeyConfigureQuoteFlyout.clickRegenerateQuotesButton();
                }
                context.clientJourneyContext.setReconfigureQuotes(true);

                //journeyQuoteComparisonPage.waitForProgressBarToFinish();
                journeyConfigureQuoteFlyout.isConfigureQuotesFlyoutDisappeared();
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quote Comparison] Error message is displayed when re-configure quote");
            }
        }
    }

    @And("I select a quote of product {string}{string} on Quote comparison page")
    public void iSelectAQuoteOfProductOnQuoteComparisonPage(String provider, String product){
        if (isQuoteDisplayed){
            journeyQuoteComparisonPage.selectQuoteOfProduct(provider,product);
        }
    }

    @And("I select all available quotes on Quote comparison page")
    public void iSelectAllAvailableQuotesOnQuoteComparisonPage(){
        if (isQuoteDisplayed){
            journeyQuoteComparisonPage.selectAllAvailableQuotes();
        }
    }
}