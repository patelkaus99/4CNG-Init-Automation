package core.stepdefinitions.journeystepdefinitions.quotes;

import core.api.ApiJourney.ApplicantsApi;
import core.api.ApiJourney.QuotationSummaryApi;
import core.context.TestContext;
import core.pages.Journey.quotes.JourneyQuotationSummaryPage;
import core.pages.Journey.quotes.editQuote.*;
import core.pages.generic.ConfirmationPopup;
import core.pages.generic.FlashMessage;
import core.utils.DateTimeUtils;
import core.utils.DownloadUtils;
import core.utils.StringArrayUtils;
import core.utils.NumericUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.NotFoundException;
import org.testng.Assert;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyQuotationSummaryDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final ApplicantsApi applicantsApi;
    private final JourneyQuotationSummaryPage journeyQuotationSummaryPage;
    private final JourneyEditQuoteBaseFlyout journeyEditQuoteBaseFlyout;
    private final JourneyAvivaEditQuoteFlyout journeyAvivaEditQuoteFlyout;
    private final JourneyBupaEditQuoteFlyout journeyBupaEditQuoteFlyout;
    private final JourneyAxaEditQuoteFlyout journeyAxaEditQuoteFlyout;
    private final JourneyExeterEditQuoteFlyout journeyExeterEditQuoteFlyout;
    private final JourneyVitalityEditQuoteFlyout journeyVitalityEditQuoteFlyout;
    private final ConfirmationPopup confirmationPopup;
    int quotationIndex;
    private final int editQuoteWaitMillis = 240000;
    private final int errorMsgWaitMillis = 10;

    public JourneyQuotationSummaryDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        applicantsApi = new ApplicantsApi(context);
        journeyQuotationSummaryPage = new JourneyQuotationSummaryPage(context.driver);
        journeyEditQuoteBaseFlyout = new JourneyEditQuoteBaseFlyout(context.driver);
        journeyAvivaEditQuoteFlyout = new JourneyAvivaEditQuoteFlyout(context.driver);
        journeyBupaEditQuoteFlyout = new JourneyBupaEditQuoteFlyout(context.driver);
        journeyAxaEditQuoteFlyout = new JourneyAxaEditQuoteFlyout(context.driver);
        journeyExeterEditQuoteFlyout = new JourneyExeterEditQuoteFlyout(context.driver);
        journeyVitalityEditQuoteFlyout = new JourneyVitalityEditQuoteFlyout(context.driver);
        confirmationPopup = new ConfirmationPopup(context.driver);
    }

    @Then("I should see Quotation summary page without any error")
    public void iShouldSeeQuotationSummaryPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyQuotationSummaryPage.isPMIJourneyQuotationSummaryPageDisplayed(),
                "Quote comparison page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quotation Summary] Error message is displayed when navigating to page");
    }

    @And("I should see quotation summary of {string} {string} with default values")
    public void iShouldSeeQuotationSummaryOfWithDefaultValues(String provider, String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        LocalDate startDateSelected;
        startDateSelected = DateTimeUtils.convertDateStringToLocalDate(context.clientJourneyContext.getDateOfStartDate());
        if(provider.equalsIgnoreCase("aviva")){    //if provider is aviva, Start date selected in 29th, 30th or 31st will change to 1st next month
            if(startDateSelected.getDayOfMonth()==29 || startDateSelected.getDayOfMonth()==30 ||startDateSelected.getDayOfMonth()==31){
                if(startDateSelected.getMonthValue()==12){
                    context.clientJourneyContext.setDateOfStartDate("01/01/"+(startDateSelected.getYear()+1));
                } else {
                    context.clientJourneyContext.setDateOfStartDate("01/"+String.format("%02d",startDateSelected.getMonthValue()+1)+"/"+startDateSelected.getYear());
                }
                startDateSelected = DateTimeUtils.convertDateStringToLocalDate(context.clientJourneyContext.getDateOfStartDate());
            }
        }
        String suffix = DateTimeUtils.getDayNumberSuffix(startDateSelected.getDayOfMonth());

        //Verify Quotation details:
        if (provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new") &&
                context.clientJourneyContext.getUnderwritingTypeFullName().equalsIgnoreCase("Moratorium") &&
                context.getClientJourney().getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years().equalsIgnoreCase("No")){
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getProductQuotationUnderwriting(quotationIndex),
                    "New Moratorium+", "[Quotation Summary] Underwriting items of "+product+" Quotation are displayed with ERROR");
        } else {
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getProductQuotationUnderwriting(quotationIndex),
                context.clientJourneyContext.getUnderwritingStyle() +" "+context.clientJourneyContext.getUnderwritingTypeFullName(),
                "[Quotation Summary] Underwriting items of "+product+" Quotation are displayed with ERROR");
        }
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationInsuranceType(quotationIndex), "Private Medical Insurance",
                "[Quotation Summary] Insurance type items of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationMembers(quotationIndex), String.join(", ",context.clientJourneyContext.getAllApplicantsName()),
                "[Quotation Summary] Members name of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationStartDate(quotationIndex),
                DateTimeUtils.convertDateStringToDateStringByFormat(context.clientJourneyContext.getDateOfStartDate(),DATE_FORMAT,"d'"+suffix+"' MMMM yyyy"),
                "[Quotation Summary] Start date of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPaymentFrequency(quotationIndex), "Monthly",
                "[Quotation Summary] Payment frequency of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationHospitalList(quotationIndex), context.clientJourneyContext.getQuotationHospitalList(),
                "[Quotation Summary] Hospital list of "+product+" Quotation are displayed with ERROR");
        if(provider.equalsIgnoreCase("axa health") && context.clientJourneyContext.getQuotationExcess().equals("Nil")){
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationExcess(quotationIndex), "nil",
                    "[Quotation Summary] Excess of "+product+" Quotation are displayed with ERROR");
        } else if((provider.equalsIgnoreCase("Bupa") || provider.equalsIgnoreCase("VitalityHealth")) && context.clientJourneyContext.getQuotationExcess().equals("£0")){
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationExcess(quotationIndex), "zero",
                    "[Quotation Summary] Excess of "+product+" Quotation are displayed with ERROR");
        } else {
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationExcess(quotationIndex), context.clientJourneyContext.getQuotationExcess(),
                    "[Quotation Summary] Excess of "+product+" Quotation are displayed with ERROR");
        }
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationOutpatientLimit(quotationIndex), context.clientJourneyContext.getQuotationOutpatientLimit(),
                "[Quotation Summary] Outpatient limit of "+product+" Quotation are displayed with ERROR");
        if (provider.equalsIgnoreCase("axa health") && applicantsApi.isAnyApplicantHasCancerLast5Years()){         //if at least 1 applicant has Cancer treatment last 5 years -> Cancer Cover is "NHS Support"
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationCancerCover(quotationIndex), "NHS Support",
                    "[Quotation Summary] Cancer cover of "+product+" Quotation are displayed with ERROR");
        } else {
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationCancerCover(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("cancerCover"),
                    "[Quotation Summary] Cancer cover of "+product+" Quotation are displayed with ERROR");
        }
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationDentalCover(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("dentalCover"),
                "[Quotation Summary] Dental cover of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTherapiesCover(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("therapiesCover"),
                "[Quotation Summary] Therapies cover of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPsychiatricCover(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("psychiatricCover"),
                "[Quotation Summary] Psychiatric cover of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTravelCover(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("travelCover"),
                "[Quotation Summary] Travel cover of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationProtectedNCD(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("protectedNCD"),
                "[Quotation Summary] Protected NCD of "+product+" Quotation are displayed with ERROR");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotation6WeekOptions(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("sixWeekOptions"),
                "[Quotation Summary] 6 Week Options of "+product+" Quotation are displayed with ERROR");
        if(context.clientJourneyContext.getReconfigureQuotes()){
            if ((provider.equalsIgnoreCase("aviva") || provider.equalsIgnoreCase("bupa") || provider.equalsIgnoreCase("the exeter") || product.equalsIgnoreCase("Personal Health"))
                    && context.getClientJourney().getConfigureQuotesHospitalList().equalsIgnoreCase("Guided Option")){   //if configured Hospital List = Guided Option, Guided care will be = Yes (FCNG-3142, FCNG-4093)
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationGuidedCare(quotationIndex), "Yes",
                    "[Quotation Summary] Guided care of "+product+" Quotation are displayed with ERROR");
            } else {
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationGuidedCare(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("guidedCare"),
                        "[Quotation Summary] Guided care of "+product+" Quotation are displayed with ERROR");
            }
        } else {
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationGuidedCare(quotationIndex), context.quotationDefaultItems.getDefaultQuotationItems(provider,product).get("guidedCare"),
                    "[Quotation Summary] Guided care of "+product+" Quotation are displayed with ERROR");
        }
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationMonthlyCost(quotationIndex), NumericUtils.convertFloatToStringOfFloatWithDecimal(journeyQuotationSummaryPage.getQuotationMonthlyCost(quotationIndex),2),
                "[Quotation Summary] Monthly cost of "+product+" Quotation are not displayed with 2 decimal");
        context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationAnnuallyCost(quotationIndex), NumericUtils.convertFloatToStringOfFloatWithDecimal(journeyQuotationSummaryPage.getQuotationAnnuallyCost(quotationIndex),2),
                "[Quotation Summary] Annually cost of "+product+" Quotation are not displayed with 2 decimal");
    }

    @And("I edit the quote in case {string} {string} quotation details change")
    public void iEditTheQuoteInCaseQuotationDetailsChange(String provider, String product) {
        if(!context.getClientJourney().getEditQuote().isEmpty()){
            quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
            /******** Open Edit quote flyout: ********/
            journeyQuotationSummaryPage.clickOnEditQuoteButton(quotationIndex);
            Assert.assertTrue(journeyEditQuoteBaseFlyout.isEditQuotesFlyoutDisplayed(context,product), "[Quotation Summary] Edit Quote flyout is NOT displayed");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quotation Summary] Error message is displayed when opening Edit quote flyout");

            /******** Edit quote: ********/
            if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("Switch")){        //if underwriting style is "Switch", user can edit Underwriting Style option
                journeyEditQuoteBaseFlyout.selectOptionOfUnderwritingStyleToggle(context.getClientJourney().getEditQuote().get("underwritingStyle"));
                journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Underwriting Style");
            }
            if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("New")) {      //if underwriting style is "New", user can edit Underwriting Type option
                journeyEditQuoteBaseFlyout.selectOptionOfUnderwritingTypeToggle(context.getClientJourney().getEditQuote().get("underwritingType"));
                journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Underwriting Type");
            }
            journeyEditQuoteBaseFlyout.selectOptionOfPaymentFrequencyToggle(context.getClientJourney().getEditQuote().get("paymentFrequency"));
            journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Payment frequency");
            switch (provider.toLowerCase()){
                case "aviva":
                    //if Out-patient detail is configured to Zero or Full -> Excess in Edit quote flyout is in form of a dropdown list.
                    if(context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Aviva").get("zero")) ||
                       context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Aviva").get("full"))){
                        journeyAvivaEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                    } else{
                        journeyAvivaEditQuoteFlyout.selectOptionOfExcessToggle(context.getClientJourney().getEditQuote().get("excess"));
                    }
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Excess");
                    journeyAvivaEditQuoteFlyout.selectOptionOfOutpatientLimitToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Outpatient Limit");
                    if (context.getClientJourney().getCountry().equalsIgnoreCase("Scotland") || context.getClientJourney().getCountry().equalsIgnoreCase("Northern Ireland")){
                        journeyAvivaEditQuoteFlyout.selectOptionOfHospitalOption(context.getClientJourney().getEditQuote().get("hospitalList"));
                    } else{
                        journeyAvivaEditQuoteFlyout.selectOptionOfHospitalOptionToggle(context.getClientJourney().getEditQuote().get("hospitalList"));
                    }
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Hospital Option");
                    journeyAvivaEditQuoteFlyout.selectOptionOfDentalAndOpticalToggle(context.getClientJourney().getEditQuote().get("dental"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Dental and Optical");
                    journeyAvivaEditQuoteFlyout.selectOptionOfPsychiatricToggle(context.getClientJourney().getEditQuote().get("psychiatric"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Psychiatric");
                    journeyAvivaEditQuoteFlyout.selectOptionOfProtectedNCDToggle(context.getClientJourney().getEditQuote().get("protectedNCD"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Protected NCD");
                    journeyAvivaEditQuoteFlyout.selectOptionOfGPReferredServicesToggle(context.getClientJourney().getEditQuote().get("gpReferredServices"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit GP Referred Services");
                    //if (context.getClientJourney().getCountry().equalsIgnoreCase("Channel Islands")){
                        journeyAvivaEditQuoteFlyout.selectOptionOfSixWeekOptionToggle(context.getClientJourney().getEditQuote().get("sixWeekOption"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Six Week Option");
                    //}
                    break;
                case "bupa":
                    journeyBupaEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Excess");
                    if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new")){
                        journeyBupaEditQuoteFlyout.selectOptionOfOutpatientCover(context.getClientJourney().getEditQuote().get("outpatient"));
                    } else {
                        journeyBupaEditQuoteFlyout.selectOptionOfOutpatientCoverToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                    }
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Outpatient Cover");
                    journeyBupaEditQuoteFlyout.selectOptionOfDentalToggle(context.getClientJourney().getEditQuote().get("dental"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Dental");
                    journeyBupaEditQuoteFlyout.selectOptionOfCancerToggle(context.getClientJourney().getEditQuote().get("cancer"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Cancer");
                    journeyBupaEditQuoteFlyout.selectOptionOfGuidedCareToggle(context.getClientJourney().getEditQuote().get("guidedCare"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Guided Care");
                    journeyBupaEditQuoteFlyout.selectOptionOfHospitalNetwork(context.getClientJourney().getEditQuote().get("hospitalList"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Hospital Network");
                    break;
                case "axa health":
                    //if Out-patient detail is configured to Zero or Full -> Excess in Edit quote flyout is in form of a dropdown list.
                    if(context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Axa Health").get("zero")) ||
                       context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Axa Health").get("full"))){
                        journeyAxaEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                    } else{
                        journeyAxaEditQuoteFlyout.selectOptionOfExcessToggle(context.getClientJourney().getEditQuote().get("excess"));
                    }
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Excess");
                    journeyAxaEditQuoteFlyout.selectOptionOfOutpatientCoverToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Outpatient Cover");
                    journeyAxaEditQuoteFlyout.selectOptionOfProtectedNCDToggle(context.getClientJourney().getEditQuote().get("protectedNCD"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Protected NCD");
                    journeyAxaEditQuoteFlyout.selectOptionOfTherapyCoverToggle(context.getClientJourney().getEditQuote().get("therapies"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Therapy Cover");
                    journeyAxaEditQuoteFlyout.selectOptionOfTravelCover(context.getClientJourney().getEditQuote().get("travelCover"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Travel Cover");
                    //if at least 1 applicant has had/received treatment for mental illness -> mental health option set to "No" and cannot change
                    if (!applicantsApi.isAnyApplicantHasMentalHealthLast5Years()) {
                        journeyAxaEditQuoteFlyout.selectOptionOfMentalHealthToggle(context.getClientJourney().getEditQuote().get("mentalHealth"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Mental Health");
                    }
                    journeyAxaEditQuoteFlyout.selectOptionOfDentalAndOpticalToggle(context.getClientJourney().getEditQuote().get("dental"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Dental and Optical");
                    if (context.clientJourneyContext.getProduct().contains("Health for You")){
                        journeyAxaEditQuoteFlyout.selectOptionOfPrivateGPCoverToggle(context.getClientJourney().getEditQuote().get("privateGPCover"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Private GP cover");
                    } else if (context.clientJourneyContext.getProduct().equals("Personal Health")){
                        if(journeyQuotationSummaryPage.getQuotationGuidedCare(journeyQuotationSummaryPage.getProductQuotationIndex(product)).equals("No")){
                            journeyAxaEditQuoteFlyout.selectOptionOfExtendedCoverToggle(context.getClientJourney().getEditQuote().get("extendedCover"));
                            journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Extended Cover");
                        }
                        journeyAxaEditQuoteFlyout.selectOptionOfGuidedOptionToggle(context.getClientJourney().getEditQuote().get("guidedOption"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Guided Option");
                    }
                    break;
                case "the exeter":
                    journeyExeterEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Excess");
                    journeyExeterEditQuoteFlyout.selectOptionOfOutpatientToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Outpatient");
                    if (context.getClientJourney().getEditQuote().get("outpatient").equals("£500") || context.getClientJourney().getEditQuote().get("outpatient").equals("£1000")){
                        journeyExeterEditQuoteFlyout.selectOptionOfUnlimitedOutpatientDiagnosticsToggle(context.getClientJourney().getEditQuote().get("unlimitedOutpatient"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Unlimited Outpatient Diagnostics");
                    }
                    journeyExeterEditQuoteFlyout.selectOptionOfTherapiesCoverToggle(context.getClientJourney().getEditQuote().get("therapies"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit TherapiesCover");
                    journeyExeterEditQuoteFlyout.selectOptionOfMentalHealthToggle(context.getClientJourney().getEditQuote().get("mentalHealth"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Mental Health");
                    if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new")){
                        journeyExeterEditQuoteFlyout.selectOptionOfProtectedNCDToggle(context.getClientJourney().getEditQuote().get("protectedNCD"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Protected NCD");
                    }
                    journeyExeterEditQuoteFlyout.selectOptionOfHospitalListToggle(context.getClientJourney().getEditQuote().get("hospitalList"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Hospital List");
                    break;
                case "vitalityhealth":
                    journeyVitalityEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Excess");
                    journeyVitalityEditQuoteFlyout.selectOptionOfExcessTypeToggle(context.getClientJourney().getEditQuote().get("excessType"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Excess Type");
                    journeyVitalityEditQuoteFlyout.selectOptionOfOutpatientCover(context.getClientJourney().getEditQuote().get("outpatient"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Outpatient Cover");
                    if (!context.getClientJourney().getEditQuote().get("outpatient").equals("None")) {
                        journeyVitalityEditQuoteFlyout.selectOptionOfOutpatientFullDiagnosticsToggle(context.getClientJourney().getEditQuote().get("outpatientFullDiagnostics"));
                        journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Outpatient Full Diagnostics");
                    }
                    journeyVitalityEditQuoteFlyout.selectOptionOfHospitalListToggle(context.getClientJourney().getEditQuote().get("hospitalList"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Hospital List");
                    journeyVitalityEditQuoteFlyout.selectOptionOfTherapiesToggle(context.getClientJourney().getEditQuote().get("therapies"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Therapies");
                    journeyVitalityEditQuoteFlyout.selectOptionOfMentalHealthToggle(context.getClientJourney().getEditQuote().get("mentalHealth"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Mental Health");
                    journeyVitalityEditQuoteFlyout.selectOptionOfOpticalDentalAudiologicalToggle(context.getClientJourney().getEditQuote().get("dental"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Optical, Dental & Audiological");
                    journeyVitalityEditQuoteFlyout.selectOptionOfWorldwideTravelToggle(context.getClientJourney().getEditQuote().get("worldwideTravel"));
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(errorMsgWaitMillis), "[Quotation Summary] Error message is displayed when edit Worldwide Travel");
                    break;
                default:
                    throw new NoSuchElementException("There is no quote from provider "+provider);
            }

            /******** Exclude applicants: ********/
            List<String> excludeApplicantsList = StringArrayUtils.convertStringToArrayList(context.getClientJourney().getEditQuote().get("excludeApplicant"),",");
            if(!excludeApplicantsList.isEmpty()){
                for (String excludeApplicantType:excludeApplicantsList) {
                    String excludeApplicantName;
                    if(excludeApplicantType.equalsIgnoreCase("primary")){
                        excludeApplicantName = context.clientJourneyContext.getPrimaryApplicantName();
                    } else if(excludeApplicantType.equalsIgnoreCase("partner")){
                        excludeApplicantName = context.clientJourneyContext.getPartnerApplicantName();
                    } else if(excludeApplicantType.toLowerCase().contains("dependant")){
                        int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(excludeApplicantType," ").get(1));
                        excludeApplicantName = context.clientJourneyContext.getDependantApplicantName(i-1);
                    } else {
                        throw new NotFoundException("[Quotation Summary][Exclude applicant] Can not found applicant type "+excludeApplicantType);
                    }

                    List<String> listApplicantsOfQuote = new ArrayList<>(context.clientJourneyContext.getAllApplicantsName());      //get list of applicant names show on flyout
                    journeyEditQuoteBaseFlyout.excludeApplicantByApplicantName(excludeApplicantName);
                    journeyEditQuoteBaseFlyout.waitForVisibilityOfElementLocated(journeyEditQuoteBaseFlyout.editQuoteFlyoutHeading, editQuoteWaitMillis);
                    boolean isErrorMessageDisplayed = flashMessage.isErrorFlashMessageDisplayed();
                    context.softAssertion.assertFalse(isErrorMessageDisplayed,
                            "[Quotation Summary][Exclude applicant] Exclude "+excludeApplicantType+" applicant unsuccessful. Error message is displayed.");

                    if (!isErrorMessageDisplayed){
                        //Verify warning message
                        if (journeyEditQuoteBaseFlyout.areAllRemainingMembersChild(context, excludeApplicantName)){         //Child Only
                            boolean isWarningMessageDisplayed = journeyEditQuoteBaseFlyout.isExcludeWarningNotificationDisplayed();
                            context.softAssertion.assertTrue(isWarningMessageDisplayed, "[Quotation Summary][Exclude applicant] Child Only message is not displayed");
                            //Aviva & Axa:
                            if (provider.equalsIgnoreCase("Aviva")){
                                if (isWarningMessageDisplayed) {
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationHeader(), "Child Only Quotation",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Child Only message header is displayed with error");
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationText(),
                                            "This is now a child only quotation so "+context.clientJourneyContext.getPrimaryApplicantFullName()+" will be the Principal Member on the policy.",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Child Only message text is displayed with error");
                                }
                            } else if(provider.equalsIgnoreCase("Axa Health")){
                                if (isWarningMessageDisplayed) {
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationHeader(), "Child Only Quotation",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Child Only message header is displayed with error");
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationText(),
                                            "This is now a child only quotation so "+context.clientJourneyContext.getPrimaryApplicantName()+" will be the Principal Member on the policy.",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Child Only message text is displayed with error");
                                }
                            } else {    //Bupa, Exeter, Vitality
                                if (isWarningMessageDisplayed) {
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationHeader(), "Child Only Quotation",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Child Only message header is displayed with error");
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationText(),
                                            "This provider does not offer child only policies.",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Child Only message text is displayed with error");
                                }
                            }
                        } else{
                            if(journeyEditQuoteBaseFlyout.areAllRemainingMembersDependant(context, excludeApplicantName)){  //Dependant Only:
                                boolean isWarningMessageDisplayed = journeyEditQuoteBaseFlyout.isExcludeWarningNotificationDisplayed();
                                context.softAssertion.assertTrue(isWarningMessageDisplayed, "[Quotation Summary][Exclude applicant] Dependant-Only message is not displayed");
                                if (isWarningMessageDisplayed) {
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationHeader(), "Dependant-Only Policy",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Dependant-Only message header is displayed with error");
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationText(),
                                            "The quotation only includes dependants so "+context.clientJourneyContext.getPrimaryApplicantFullName()+" will be the Principal Member on the policy.",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Dependant-Only message text is displayed with error");
                                }
                            } //Exclude Primary, remaining Partner:
                            else if(excludeApplicantName.equals(context.clientJourneyContext.getPrimaryApplicantName()) && journeyEditQuoteBaseFlyout.isPartnerStillRemainingInQuote(context, excludeApplicantName)){
                                boolean isWarningMessageDisplayed = journeyEditQuoteBaseFlyout.isExcludeWarningNotificationDisplayed();
                                context.softAssertion.assertTrue(isWarningMessageDisplayed, "[Quotation Summary][Exclude applicant] Primary Applicant Removed message is not displayed");
                                if (isWarningMessageDisplayed) {
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationHeader(), "Primary Applicant Removed",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Primary Applicant Removed message header is displayed with error");
                                    context.softAssertion.assertEquals(journeyEditQuoteBaseFlyout.getWarningErrorNotificationText(),
                                            "The primary applicant has been removed from the quotation so "+context.clientJourneyContext.getPartnerApplicantName()+" will be the Principal Member on the policy.",
                                            "[Quotation Summary][Exclude applicant]["+provider+"] Primary Applicant Removed message text is displayed with error");
                                }
                            }
                        }
                    }
                    //AXA - Child Only: Primary must be included in policy
                    if (provider.equalsIgnoreCase("Axa Health") && journeyEditQuoteBaseFlyout.areAllRemainingMembersChild(context, excludeApplicantName)){    //If Child Only case:
                        //Verify if primary applicant's checkbox is checked or not:
                        context.softAssertion.assertTrue(journeyEditQuoteBaseFlyout.isCheckboxOfApplicantNameChecked(context.clientJourneyContext.getPrimaryApplicantName()),
                                "[Quotation Summary][Exclude applicant] "+context.clientJourneyContext.getPrimaryApplicantName()+ " is Principal Member on the policy but not be selected.");
                    } else {
                        context.softAssertion.assertFalse(journeyEditQuoteBaseFlyout.isExcludeErrorNotificationDisplayed() || journeyEditQuoteBaseFlyout.isCheckboxOfApplicantNameChecked(excludeApplicantName),
                                "[Quotation Summary][Exclude applicant] Exclude applicant "+excludeApplicantType+" unsuccessful.");
                        listApplicantsOfQuote.remove(excludeApplicantName);
                    }
                    context.clientJourneyContext.setAllApplicantsName(listApplicantsOfQuote);
                }
            }

            /******** Click confirm button: ********/
            journeyEditQuoteBaseFlyout.clickConfirmButton();
            Assert.assertTrue(journeyEditQuoteBaseFlyout.isEditQuoteFlyoutDisappeared(), "[Quotation Summary] Edit Quote flyout is NOT disappeared after click Confirm button");

            /******** Verify Quotation details after editing: ********/
            quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
            if(!context.getClientJourney().getEditQuote().get("underwritingStyle").isEmpty()) {     //new Underwriting Style
                context.clientJourneyContext.setUnderwritingStyle(context.getClientJourney().getEditQuote().get("underwritingStyle"));       //reset underwriting style
            }
            if(!context.getClientJourney().getEditQuote().get("underwritingType").isEmpty()) {     //new Underwriting Type
                context.clientJourneyContext.setUnderwritingTypeShortName(context.getClientJourney().getEditQuote().get("underwritingType").toUpperCase());       //reset underwriting type short name
                context.clientJourneyContext.setUnderwritingTypeFullName(context.underwritingTypeName.getUnderwritingTypeName(context.getClientJourney().getEditQuote().get("underwritingType")));      //reset underwriting type full name
            }
            //Verify Underwriting type:
            if (provider.equals("VitalityHealth") && context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new") &&
                    context.clientJourneyContext.getUnderwritingTypeFullName().equalsIgnoreCase("Moratorium") &&
                    context.getClientJourney().getPrimaryVitalityQuestionsAnyoneBeInsuredLast3Years().equalsIgnoreCase("No")){
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getProductQuotationUnderwriting(quotationIndex),
                        "New Moratorium+", "[Quotation Summary] Edited underwriting items of "+product+" Quotation are displayed with ERROR");
            } else {
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getProductQuotationUnderwriting(quotationIndex),
                    context.clientJourneyContext.getUnderwritingStyle() +" "+context.clientJourneyContext.getUnderwritingTypeFullName(),
                    "[Quotation Summary] Edited underwriting items of "+product+" Quotation are displayed with ERROR");
            }
            //Verify members' name:
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationMembers(quotationIndex), String.join(", ",context.clientJourneyContext.getAllApplicantsName()),
                    "[Quotation Summary] Edited members name of "+product+" Quotation are displayed with ERROR");
            //Verify payment frequency:
            if(context.getClientJourney().getEditQuote().get("paymentFrequency").equals("Annually")){
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPaymentFrequency(quotationIndex), "Yearly",
                        "[Quotation Summary] Edited payment frequency of "+product+" Quotation are displayed with ERROR");
            }else {
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPaymentFrequency(quotationIndex), context.getClientJourney().getEditQuote().get("paymentFrequency"),
                    "[Quotation Summary] Edited payment frequency of "+product+" Quotation are displayed with ERROR");}
            //Verify hospital list:
            if(context.getClientJourney().getEditQuote().containsKey("hospitalList")){
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationHospitalList(quotationIndex), context.getClientJourney().getEditQuote().get("hospitalList"),
                    "[Quotation Summary] Edited hospital list of "+product+" Quotation are displayed with ERROR");
            }
            //Verify excess:
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationExcess(quotationIndex), context.getClientJourney().getEditQuote().get("excess"),
                    "[Quotation Summary] Edited excess of "+product+" Quotation are displayed with ERROR");
            //Verify outpatient limit:
            context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationOutpatientLimit(quotationIndex), context.getClientJourney().getEditQuote().get("outpatient"),
                    "[Quotation Summary] Edited outpatient limit of "+product+" Quotation are displayed with ERROR");
            //Verify cancer cover:
            if(context.getClientJourney().getEditQuote().containsKey("cancer")){
                if(context.getClientJourney().getEditQuote().get("cancer").equals("No")){
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationCancerCover(quotationIndex), "None",
                            "[Quotation Summary] Edited cancer cover of "+product+" Quotation are displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationCancerCover(quotationIndex), context.getClientJourney().getEditQuote().get("cancer"),
                        "[Quotation Summary] Edited cancer cover of "+product+" Quotation are displayed with ERROR");
                }
            }
            //Verify dental cover:
            if(context.getClientJourney().getEditQuote().containsKey("dental")){
                if(context.getClientJourney().getEditQuote().get("dental").equals("No")){
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationDentalCover(quotationIndex), "None",
                            "[Quotation Summary] Edited dental cover of "+product+" Quotation are displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationDentalCover(quotationIndex), context.getClientJourney().getEditQuote().get("dental"),
                        "[Quotation Summary] Edited dental cover of "+product+" Quotation are displayed with ERROR");
                }
            }
            //Verify therapies cover:
            if(context.getClientJourney().getEditQuote().containsKey("therapies")){
                if(context.getClientJourney().getEditQuote().get("therapies").equals("No")){
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTherapiesCover(quotationIndex), "None",
                            "[Quotation Summary] Edited therapies cover of "+product+" Quotation are displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTherapiesCover(quotationIndex), context.getClientJourney().getEditQuote().get("therapies"),
                        "[Quotation Summary] Edited therapies cover of "+product+" Quotation are displayed with ERROR");
                }
            } else if(context.getClientJourney().getEditQuote().containsKey("gpReferredServices")){
                if(context.getClientJourney().getEditQuote().get("gpReferredServices").equals("No")){
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTherapiesCover(quotationIndex), "None",
                            "[Quotation Summary] Edited therapies cover of "+product+" Quotation are displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTherapiesCover(quotationIndex), context.getClientJourney().getEditQuote().get("gpReferredServices"),
                            "[Quotation Summary] Edited therapies cover of "+product+" Quotation are displayed with ERROR");
                }
            }
            //Verify psychiatric cover:
            if (context.getClientJourney().getEditQuote().containsKey("psychiatric")){
                if(context.getClientJourney().getEditQuote().get("psychiatric").equals("No")){
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPsychiatricCover(quotationIndex), "None",
                            "[Quotation Summary] Edited psychiatric cover of "+product+" Quotation are displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPsychiatricCover(quotationIndex), context.getClientJourney().getEditQuote().get("psychiatric"),
                        "[Quotation Summary] Edited psychiatric cover of "+product+" Quotation are displayed with ERROR");
                }
            } else if (context.getClientJourney().getEditQuote().containsKey("mentalHealth")){
                if(context.getClientJourney().getEditQuote().get("mentalHealth").equals("No")){
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPsychiatricCover(quotationIndex), "None",
                            "[Quotation Summary] Edited psychiatric cover of "+product+" Quotation are displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationPsychiatricCover(quotationIndex), context.getClientJourney().getEditQuote().get("mentalHealth"),
                            "[Quotation Summary] Edited psychiatric cover of "+product+" Quotation are displayed with ERROR");
                }
            }
            //Verify travel cover:
            if(context.getClientJourney().getEditQuote().containsKey("travelCover")){
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationTravelCover(quotationIndex), context.getClientJourney().getEditQuote().get("travelCover"),
                    "[Quotation Summary] Edited travel cover of "+product+" Quotation are displayed with ERROR");
            }
            //Verify protected NCD:
            if (context.getClientJourney().getEditQuote().containsKey("protectedNCD")){
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotationProtectedNCD(quotationIndex), context.getClientJourney().getEditQuote().get("protectedNCD"),
                    "[Quotation Summary] Edited protected NCD of "+product+" Quotation are displayed with ERROR");
            }
            //Verify Six week option cover:
            if (context.getClientJourney().getEditQuote().containsKey("sixWeekOption")){
                context.softAssertion.assertEquals(journeyQuotationSummaryPage.getQuotation6WeekOptions(quotationIndex), context.getClientJourney().getEditQuote().get("sixWeekOption"),
                    "[Quotation Summary] Edited 6 Week Options of "+product+" Quotation are displayed with ERROR");
            }
        }
    }

    @And("I click on Push To Portal of all quotation and see success message without any error")
    public void iClickOnPushToPortalOfAllQuotationAndSeeSuccessMessageWithoutAnyError() {
        QuotationSummaryApi quotationSummaryApi = new QuotationSummaryApi(context);
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfQuotesDisplayed = journeyQuotationSummaryPage.getNumberOfQuotationsDisplayed();
        List<String> productPushedToPortal = new ArrayList<>();
        HashMap<String, HashMap<String, String>> allDetailsOfAllPushedQuotesMap = new HashMap<>();
        //Click Push To Portal all quotations:
        for (int i = 0; i < numberOfQuotesDisplayed; i++) {
            HashMap<String,String> quoteDetails =new HashMap<>();
            journeyQuotationSummaryPage.clickOnPushToPortalButton(i);
            quoteDetails.put("quotedOn", DateTimeUtils.getStringCurrentDate("dd/MM/yyyy HH:mm"));
            boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed(3000);
            context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click Push To Portal of "+journeyQuotationSummaryPage.getProductNamePfQuotationByIndex(i));
            if (!isErrorShown){
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Quote successfully pushed to client.");
                flashMessage.clickCloseSuccessMsgButton();
                System.out.println(journeyQuotationSummaryPage.getProductNamePfQuotationByIndex(i)+" push to client portal successfully. Email is: "+context.clientJourneyContext.getPrimaryEmailAddress());
                productPushedToPortal.add(journeyQuotationSummaryPage.getProductNamePfQuotationByIndex(i));
            }
                String suffix;
                if(journeyQuotationSummaryPage.getQuotationStartDate(i).contains("1st")){
                    suffix = "st";
                } else if(journeyQuotationSummaryPage.getQuotationStartDate(i).contains("2nd")){
                    suffix = "nd";
                } else if(journeyQuotationSummaryPage.getQuotationStartDate(i).contains("3rd")){
                    suffix = "rd";
                } else suffix = "th";
                quoteDetails.put("startDate", DateTimeUtils.convertDateStringToDateStringByFormat(journeyQuotationSummaryPage.getQuotationStartDate(i),"d'"+suffix+"' MMMM yyyy","dd/MM/yyyy"));
                quoteDetails.put("quoteReference", journeyQuotationSummaryPage.getProductQuotationReferenceNumber(i));
                quoteDetails.put("underwriting", journeyQuotationSummaryPage.getProductQuotationUnderwriting(i));
                quoteDetails.put("monthly", "£"+journeyQuotationSummaryPage.getQuotationMonthlyCost(i));
                quoteDetails.put("annually", "£"+journeyQuotationSummaryPage.getQuotationAnnuallyCost(i));
                HashMap<String, String> specificDetails = quotationSummaryApi.getProductQuoteDetails(journeyQuotationSummaryPage.getProductQuotationReferenceNumber(i));
                quoteDetails.putAll(specificDetails);       //save quote detail into Hashmap (key: quotation details title, value: value details)
                //save quote detail into Hashmap (key: product name, value: hashmap details):
                allDetailsOfAllPushedQuotesMap.put(journeyQuotationSummaryPage.getProductNamePfQuotationByIndex(i),quoteDetails);
        }
        context.clientJourneyContext.setListQuotePushedToPortalSuccessful(productPushedToPortal);
        context.clientJourneyContext.setDetailsOfPushedQuote(allDetailsOfAllPushedQuotesMap);
    }

    @And("I click on Push To Portal of {string} quotation and see success message without any error")
    public void iClickOnPushToPortalOfQuotationAndSeeSuccessMessageWithoutAnyError(String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        //Click Push To Portal button:
        journeyQuotationSummaryPage.clickOnPushToPortalButton(quotationIndex);
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click Push To Portal");
        if (!isErrorShown){
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Quote successfully pushed to client.");
            flashMessage.clickCloseSuccessMsgButton();
            System.out.println("Push to client portal successfully. Email is: "+context.clientJourneyContext.getPrimaryEmailAddress());
        }
    }

    @And("I click on View Brochure of {string} quotation then see and download brochure successfully")
    public void iClickOnViewBrochureOfQuotationThenSeeAndDownloadBrochureDocumentsSuccessfully(String product) throws IOException {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = journeyQuotationSummaryPage.getNumberOfCurrentTab();
        //Click View brochure button:
        journeyQuotationSummaryPage.clickOnViewBrochureButton(quotationIndex);
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click View brochure on Quotation Summary page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            journeyQuotationSummaryPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Brochure Url: "+journeyQuotationSummaryPage.getCurrentUrl());
            String[] dataFile = context.clientJourneyContext.getJourneyDataFile().replace(".json","").split("/");
            DownloadUtils.downloadFile("download-results/quotation-summary/brochure/","PMI-Brochure-"+dataFile[dataFile.length-1]+".pdf",journeyQuotationSummaryPage.getCurrentUrl());
            journeyQuotationSummaryPage.closeCurrentTab();
            journeyQuotationSummaryPage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click on View Demands & needs of {string} quotation then see and download Demands & needs documents successfully")
    public void iClickOnViewDemandsNeedsOfQuotationThenSeeAndDownloadDemandsNeedsDocumentsSuccessfully(String product) throws IOException{
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = journeyQuotationSummaryPage.getNumberOfCurrentTab();
        //Click View Demands & needs button:
        journeyQuotationSummaryPage.clickOnViewDemandsAndNeedsButton(quotationIndex);
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click View Demands & needs on Quotation Summary page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            journeyQuotationSummaryPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Demands & needs Url: "+journeyQuotationSummaryPage.getCurrentUrl());
            String[] dataFile = context.clientJourneyContext.getJourneyDataFile().replace(".json","").split("/");
            DownloadUtils.downloadFile("download-results/quotation-summary/demands-needs/","PMI-DemandsAndNeeds-"+dataFile[dataFile.length-1]+".pdf",journeyQuotationSummaryPage.getCurrentUrl());
            journeyQuotationSummaryPage.closeCurrentTab();
            journeyQuotationSummaryPage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click on Select button to select {string} quotation")
    public void iClickOnSelectButtonToSelectQuotation(String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        //Click Select button:
        journeyQuotationSummaryPage.clickOnSelectQuoteButton(quotationIndex);
        //Save Quotation details:
        context.clientJourneyContext.setQuotationHospitalList(journeyQuotationSummaryPage.getQuotationHospitalList(quotationIndex));
        if(journeyQuotationSummaryPage.getQuotationExcess(quotationIndex).equals("zero")){
            context.clientJourneyContext.setQuotationExcess("£0");
        } else {
            context.clientJourneyContext.setQuotationExcess(journeyQuotationSummaryPage.getQuotationExcess(quotationIndex));
        }
        context.clientJourneyContext.setQuotationPaymentFrequency(journeyQuotationSummaryPage.getQuotationPaymentFrequency(quotationIndex));
        context.clientJourneyContext.setQuotationMonthlyCost(journeyQuotationSummaryPage.getQuotationMonthlyCost(quotationIndex));
        context.clientJourneyContext.setQuotationAnnuallyCost(journeyQuotationSummaryPage.getQuotationAnnuallyCost(quotationIndex));
    }

    @And("I click on Application form of selected quotation then see and download Application form documents successfully")
    public void iClickOnApplicationFormOfQuotationAndSeeApplicationFormDocumentsSuccessfully() throws IOException{
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = journeyQuotationSummaryPage.getNumberOfCurrentTab();
        //Click Application form button:
        journeyQuotationSummaryPage.clickOnApplicationFormButton();
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click View Application form on Quotation Summary page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            journeyQuotationSummaryPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Application form Url: "+journeyQuotationSummaryPage.getCurrentUrl());
            String[] dataFile = context.clientJourneyContext.getJourneyDataFile().replace(".json","").split("/");
            DownloadUtils.downloadFile("download-results/quotation-summary/application-form/","PMI-ApplicationForm-"+dataFile[dataFile.length-1]+".pdf",journeyQuotationSummaryPage.getCurrentUrl());
            journeyQuotationSummaryPage.closeCurrentTab();
            journeyQuotationSummaryPage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I copy {string} {string} quote successfully")
    public void iCopyQuote(String provider, String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        String referenceNumberOfQuote = journeyQuotationSummaryPage.getProductQuotationReferenceNumber(quotationIndex);
        //Copy quote:
        journeyQuotationSummaryPage.clickOnCopyQuoteButton(quotationIndex);
        //Verify copied quote
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Quote successfully copied.",
                "[Quotation Summary] Copy quote successfully flash message displayed with ERROR");
        flashMessage.clickCloseSuccessMsgButton();
        context.softAssertion.assertTrue(journeyQuotationSummaryPage.isCopiedQuotationDisplayed(referenceNumberOfQuote),
                "[Quotation Summary] Copied quote is not displayed.");
        context.softAssertion.assertTrue(journeyQuotationSummaryPage.isCopiedQuotationItemsDisplayed(referenceNumberOfQuote),
                "[Quotation Summary] Copied quote items are displayed with ERROR.");
    }

    @And("I delete {string} {string} quote successfully")
    public void iDeleteQuote(String provider, String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        String referenceNumberOfQuote = journeyQuotationSummaryPage.getProductQuotationReferenceNumber(quotationIndex);
        int numberOfQuotesDisplayed = journeyQuotationSummaryPage.getNumberOfQuotationsDisplayed();
        //Delete quote:
        journeyQuotationSummaryPage.clickOnDeleteQuoteButton(quotationIndex);
        confirmationPopup.clickConfirmButton();
        //Verify deleted quote
        if(numberOfQuotesDisplayed > 1){
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Quote successfully deleted.",
                    "[Quotation Summary] Delete quote successfully flash message displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertTrue(journeyQuotationSummaryPage.isDeletedQuotationDisappeared(referenceNumberOfQuote),
                    "[Quotation Summary] The quote is not disappeared after being deleted.");
        } else {
            context.softAssertion.assertTrue(journeyQuotationSummaryPage.isBackToQuoteComparisonPageButtonDisplayed(),
                    "[Quotation Summary] Back to Quote comparison Button is not displayed.");
        }
    }

    @And("I copy {string} {string} quote successfully and delete the copied quote successfully")
    public void iCopyQuoteSuccessfullyAndDeleteTheCopiedQuoteSuccessfully(String provider, String product) {
        int originalQuotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        String referenceNumberOfQuote = journeyQuotationSummaryPage.getProductQuotationReferenceNumber(originalQuotationIndex);
        //Copy quote:
        journeyQuotationSummaryPage.clickOnCopyQuoteButton(originalQuotationIndex);
        //Verify copied quote
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click Copy quote");
        if(!isErrorShown){
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Quote successfully copied.");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertTrue(journeyQuotationSummaryPage.isCopiedQuotationDisplayed(referenceNumberOfQuote),
                    "[Quotation Summary] Copied quote is not displayed.");
            context.softAssertion.assertTrue(journeyQuotationSummaryPage.isCopiedQuotationItemsDisplayed(referenceNumberOfQuote),
                    "[Quotation Summary] Copied quote items are displayed with ERROR.");

            //Delete the copied quote
            int copiedQuotationIndex = journeyQuotationSummaryPage.getQuotationIndexByReferenceNumber("COPY OF "+referenceNumberOfQuote);
            journeyQuotationSummaryPage.clickOnDeleteQuoteButton(copiedQuotationIndex);
            confirmationPopup.clickConfirmButton();
            //Verify after delete quote
            boolean isErrorShownAfterDelete = flashMessage.isErrorFlashMessageDisplayed();
            context.softAssertion.assertFalse(isErrorShownAfterDelete, "[Quotation Summary] Error message is displayed when click Copy quote");
            if (!isErrorShownAfterDelete){
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Quote successfully deleted.");
                flashMessage.clickCloseSuccessMsgButton();
                context.softAssertion.assertFalse(journeyQuotationSummaryPage.isCopiedQuotationDisplayed(referenceNumberOfQuote),
                        "[Quotation Summary] Copied quote is not disappeared after being deleted.");
                }
            }
    }

    @And("I click on View Brochure of {string} quotation and see brochure successfully")
    public void iClickOnViewBrochureOfQuotationAndSeeBrochureSuccessfully(String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = journeyQuotationSummaryPage.getNumberOfCurrentTab();
        //Click View brochure button:
        journeyQuotationSummaryPage.clickOnViewBrochureButton(quotationIndex);
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click View brochure on Quotation Summary page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            journeyQuotationSummaryPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Brochure Url: "+journeyQuotationSummaryPage.getCurrentUrl());
            journeyQuotationSummaryPage.closeCurrentTab();
            journeyQuotationSummaryPage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click on View Demands & needs of {string} quotation and see Demands & needs documents successfully")
    public void iClickOnViewDemandsNeedsOfQuotationAndSeeDemandsNeedsDocumentsSuccessfully(String product) {
        quotationIndex = journeyQuotationSummaryPage.getProductQuotationIndex(product);
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = journeyQuotationSummaryPage.getNumberOfCurrentTab();
        //Click View Demands & needs button:
        journeyQuotationSummaryPage.clickOnViewDemandsAndNeedsButton(quotationIndex);
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click View Demands & needs on Quotation Summary page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            journeyQuotationSummaryPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Demands & needs Url: "+journeyQuotationSummaryPage.getCurrentUrl());
            journeyQuotationSummaryPage.closeCurrentTab();
            journeyQuotationSummaryPage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click on Application form of selected quotation and see Application form documents successfully")
    public void iClickOnApplicationFormOfSelectedQuotationAndSeeApplicationFormDocumentsSuccessfully() {
        context.platform4cWindow = journeyQuotationSummaryPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = journeyQuotationSummaryPage.getNumberOfCurrentTab();
        //Click Application form button:
        journeyQuotationSummaryPage.clickOnApplicationFormButton();
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "[Quotation Summary] Error message is displayed when click View Application form on Quotation Summary page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            journeyQuotationSummaryPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Application form Url: "+journeyQuotationSummaryPage.getCurrentUrl());
            journeyQuotationSummaryPage.closeCurrentTab();
            journeyQuotationSummaryPage.switchToTab(context.platform4cWindow);
        }
    }
}
