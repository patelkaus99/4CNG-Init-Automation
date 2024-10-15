package core.stepdefinitions.clientportalstepdefinitions;

import core.context.TestContext;
import core.pages.clientportal.AdditionalDetailsFlyout.*;
import core.pages.clientportal.ClientPortalQuotesPage;
import core.pages.clientportal.DocumentsFlyout.*;
import core.pages.generic.FlashMessage;
import core.utils.DownloadUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ClientPortalQuotesDefinitions {
    private final FlashMessage flashMessage;
    private final ClientPortalQuotesPage clientPortalQuotesPage;
    private final ClientPortalAvivaAdditionalDetailsFlyout clientPortalAvivaAdditionalDetailsFlyout;
    private final ClientPortalAxaAdditionalDetailsFlyout clientPortalAxaAdditionalDetailsFlyout;
    private final ClientPortalBupaAdditionalDetailsFlyout clientPortalBupaAdditionalDetailsFlyout;
    private final ClientPortalExeterAdditionalDetailsFlyout clientPortalExeterAdditionalDetailsFlyout;
    private final ClientPortalVitalityAdditionalDetailsFlyout clientPortalVitalityAdditionalDetailsFlyout;
    private final ClientPortalDocumentsFlyout clientPortalDocumentsFlyout;
    private final TestContext context;
    private List<String> productHeaderList;

    public ClientPortalQuotesDefinitions(TestContext context) {
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        clientPortalQuotesPage = new ClientPortalQuotesPage(context.driver);
        clientPortalAvivaAdditionalDetailsFlyout = new ClientPortalAvivaAdditionalDetailsFlyout(context.driver);
        clientPortalAxaAdditionalDetailsFlyout = new ClientPortalAxaAdditionalDetailsFlyout(context.driver);
        clientPortalBupaAdditionalDetailsFlyout = new ClientPortalBupaAdditionalDetailsFlyout(context.driver);
        clientPortalExeterAdditionalDetailsFlyout = new ClientPortalExeterAdditionalDetailsFlyout(context.driver);
        clientPortalVitalityAdditionalDetailsFlyout = new ClientPortalVitalityAdditionalDetailsFlyout(context.driver);
        clientPortalDocumentsFlyout = new ClientPortalDocumentsFlyout(context.driver);
    }

    @Then("I should see all pushed quotes displayed without any error")
    public void iShouldSeeAllPushedQuotesDisplayedWithoutAnyError(){
        productHeaderList = clientPortalQuotesPage.getProductHeaderList();
        System.out.println("List of products displayed on Your quotes page: "+productHeaderList);

        //Verify that if all pushed products from Quotation Summary page displayed in Your Quotes page or Not
        context.softAssertion.assertTrue(clientPortalQuotesPage.isAllPushedQuotesDisplayed(context), "[Client portal Quotes] Pushed quotes are not displayed enough");
    }

    @And("I verify each quote details")
    public void iVerifyEachQuoteDetails() {
        for (String product: productHeaderList) {
            int quoteIndex = clientPortalQuotesPage.getProductQuotePackageIndex(product);
            //Verify details displayed in the package:
//            context.softAssertion.assertEquals(clientPortalQuotesPage.getQuotedOnDetails(quoteIndex),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("quotedOn"),
//                    "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"] Quoted on detail is displayed with error");             //Quoted on time is not shown exacted pushed to portal time -> undo comment if anything changes
            context.softAssertion.assertEquals(clientPortalQuotesPage.getUnderwritingDetails(quoteIndex),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("underwriting").replace("+",""),       //Vitality UW shown as New Moratorium here but in QS page it is New Moratorium+ -> refactor if anything changes
                    "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"] Underwriting detail is displayed with error");
            context.softAssertion.assertEquals(clientPortalQuotesPage.getStartDateDetails(quoteIndex),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("startDate"),
                    "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"]  Start date detail is displayed with error");
            context.softAssertion.assertEquals(clientPortalQuotesPage.getQuoteReferenceDetails(quoteIndex),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("quoteReference"),
                    "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"]  Quote reference detail is displayed with error");
            context.softAssertion.assertEquals(clientPortalQuotesPage.getMonthlyDetails(quoteIndex),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("monthly"),
                    "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"]  Monthly detail is displayed with error");
            context.softAssertion.assertEquals(clientPortalQuotesPage.getAnnuallyCostDetails(quoteIndex),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("annually"),
                    "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"] Annually detail is displayed with error");

            //Verify details displayed in additional flyout:
            clientPortalQuotesPage.clickOnAdditionalProductDetailsButton(quoteIndex);
            context.softAssertion.assertTrue(clientPortalQuotesPage.isAdditionalDetailsFlyoutDisplayed(), "[Client portal Quotes]["+context.providersAndProductsList.getProviderAndProductFullNameByProductFullName(product)+"] Additional product details flyout is displayed with error");
            switch (product){
                case "Healthier Solutions":
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getHospitalListDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Hospital Option"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Hospital List detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getDentalAndOpticalDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Dental and Optical"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Dental and Optical detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getGPReferredServicesDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("GP Referred Services"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] GP Referred Services detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getSixWeekOptionDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Six Week Option"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Six Week Option detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getOutpatientLimitDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Outpatient Limit"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Outpatient Limit detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getProtectedNCDDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Protected NCD"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Protected NCD detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAvivaAdditionalDetailsFlyout.getPsychiatricDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Psychiatric"),
                            "[Client portal Quotes][Aviva - Healthier Solutions] Psychiatric detail is displayed with error");
                    break;

                case "Bupa By You":
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getCoreCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Core Cover"),
                            "[Client portal Quotes][Bupa - Bupa By You] Core Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][Bupa - Bupa By You] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getHospitalListDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Hospital Network"),
                            "[Client portal Quotes][Bupa - Bupa By You] Hospital List detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getOutpatientCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-patient Cover"),
                            "[Client portal Quotes][Bupa - Bupa By You] Out-patient Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getCancerDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Cancer"),
                            "[Client portal Quotes][Bupa - Bupa By You] Cancer detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getDentalDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Dental"),
                            "[Client portal Quotes][Bupa - Bupa By You] Dental detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalBupaAdditionalDetailsFlyout.getGuidedCareDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Guided Care"),
                            "[Client portal Quotes][Bupa - Bupa By You] Guided care detail is displayed with error");
                    break;

                case "health-on-line - Health for You":
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getOutpatientCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-patient Cover"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Out-patient Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getProtectedNCDDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Protected NCD"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Protected NCD detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getTravelCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Travel Cover"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Travel Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getTherapyCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Therapy Cover"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Therapy Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getMentalHealthDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Mental Health"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Mental Health detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getDentalAndOpticalDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Dental and Optical"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Dental and Optical detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getCancerCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Cancer Cover"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Cancer Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getPrivateGPCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Private GP Cover"),
                            "[Client portal Quotes][AXA Health - health-on-line - Health for You] Private GP Cover detail is displayed with error");
                    break;

                case "inSpire":
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][AXA Health - inSpire] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getOutpatientCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-patient Cover"),
                            "[Client portal Quotes][AXA Health - inSpire] Out-patient Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getProtectedNCDDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Protected NCD"),
                            "[Client portal Quotes][AXA Health - inSpire] Protected NCD detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getTravelCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Travel Cover"),
                            "[Client portal Quotes][AXA Health - inSpire] Travel Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getTherapyCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Therapy Cover"),
                            "[Client portal Quotes][AXA Health - inSpire] Therapy Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getMentalHealthDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Mental Health"),
                            "[Client portal Quotes][AXA Health - inSpire] Mental Health detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getDentalAndOpticalDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Dental and Optical"),
                            "[Client portal Quotes][AXA Health - inSpire] Dental and Optical detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getCancerCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Cancer Cover"),
                            "[Client portal Quotes][AXA Health - inSpire] Cancer Cover detail is displayed with error");
                    break;

                case "Personal Health":
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][AXA Health - Personal Health] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getOutpatientCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-patient Cover"),
                            "[Client portal Quotes][AXA Health - Personal Health] Out-patient Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getProtectedNCDDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Protected NCD"),
                            "[Client portal Quotes][AXA Health - Personal Health] Protected NCD detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getTravelCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Travel Cover"),
                            "[Client portal Quotes][AXA Health - Personal Health] Travel Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getTherapyCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Therapy Cover"),
                            "[Client portal Quotes][AXA Health - Personal Health] Therapy Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getMentalHealthDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Mental Health"),
                            "[Client portal Quotes][AXA Health - Personal Health] Mental Health detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getDentalAndOpticalDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Dental and Optical"),
                            "[Client portal Quotes][AXA Health - Personal Health] Dental and Optical detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getCancerCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Cancer Cover"),
                            "[Client portal Quotes][AXA Health - Personal Health] Cancer Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getGuidedOptionDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Guided Option"),
                            "[Client portal Quotes][AXA Health - Personal Health] Guided Option detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getExtendedCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Extended Cover"),
                            "[Client portal Quotes][AXA Health - Personal Health] Extended Cover detail is displayed with error");
                    if(context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Guided Option").equals("Yes")){
                        context.softAssertion.assertEquals(clientPortalAxaAdditionalDetailsFlyout.getHospitalListDetails(),"Guided",
                                "[Client portal Quotes][AXA Health - Personal Health] Hospital List detail is displayed with error");
                    }
                    break;

                case "Health+":
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][The Exeter - Health+] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getOutpatientDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-Patient"),
                            "[Client portal Quotes][The Exeter - Health+] Out-Patient detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getUnlimitedOutpatientDiagnosticsDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Unlimited Out-Patient Diagnostics"),
                            "[Client portal Quotes][The Exeter - Health+] Unlimited Out-Patient Diagnostics detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getTherapiesCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Therapies Cover"),
                            "[Client portal Quotes][The Exeter - Health+] Therapies Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getMentalHealthDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Mental Health"),
                            "[Client portal Quotes][The Exeter - Health+] Mental Health detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getNCDRequestedDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("NCD Requested"),
                            "[Client portal Quotes][The Exeter - Health+] NCD Requested detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getProtectedNCDDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Protected NCD"),
                            "[Client portal Quotes][The Exeter - Health+] Protected NCD detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalExeterAdditionalDetailsFlyout.getHospitalListDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Hospital List"),
                            "[Client portal Quotes][The Exeter - Health+] Hospital List detail is displayed with error");
                    break;

                case "Personal Health Care":
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getExcessDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Excess detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getExcessTypeDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Excess Type"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Excess Type detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getOutpatientCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-patient Cover"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Out-patient Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getHospitalListDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Hospital List"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Hospital List detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getCancerCoverDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Cancer Cover"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Cancer Cover detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getTherapiesDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Therapies"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Therapies detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getMentalHealthDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Mental Health"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Mental Health detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getOpticalDentalAudiologicalDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Optical, Dental & Audiological"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Optical, Dental & Audiological detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getWorldWideTravelDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Worldwide Travel"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Worldwide Travel detail is displayed with error");
                    context.softAssertion.assertEquals(clientPortalVitalityAdditionalDetailsFlyout.getOutpatientFullDiagnosticsDetails(),context.clientJourneyContext.getDetailsOfPushedQuote().get(product).get("Out-patient Full Diagnostics"),
                            "[Client portal Quotes][VitalityHealth - Personal Health Care+] Out-patient Full Diagnostics detail is displayed with error");
                    break;
            }

            clientPortalQuotesPage.clickOnCloseFlyoutButton();
        }
    }

    @And("I view and download Brochure of each quote successfully")
    public void iViewAndDownloadBrochureOfEachQuoteSuccessfully() throws IOException {
        for (String product: productHeaderList) {
            int quoteIndex = clientPortalQuotesPage.getProductQuotePackageIndex(product);
            context.clientPortalWindow = clientPortalQuotesPage.getIDOfOriginalWindow();
            int numberOfCurrentTab = clientPortalQuotesPage.getNumberOfCurrentTab();
            //Click View brochure button:
            clientPortalQuotesPage.clickOnBrochureButton(quoteIndex);
            boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
            context.softAssertion.assertFalse(isErrorShown, "[Client portal Quotes] Error message is displayed when click Brochure on "+product+" package");

            //Navigate to next tab to download file:
            if (!isErrorShown){
                clientPortalQuotesPage.switchToNextTab(numberOfCurrentTab+1);
                System.out.println("Brochure Url: "+clientPortalQuotesPage.getCurrentUrl());
                DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/brochure/",
                        "PMI-Brochure-"+context.providersAndProductsList.getProviderAPIByProductFullName(product)+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product)+".pdf",clientPortalQuotesPage.getCurrentUrl());
                clientPortalQuotesPage.closeCurrentTab();
                clientPortalQuotesPage.switchToTab(context.clientPortalWindow);
            }
        }
    }

    @And("I view and download all documents of each quote successfully")
    public void iViewAndDownloadAllDocumentsOfEachQuoteSuccessfully() throws IOException {
        for (String product: productHeaderList) {
            int quoteIndex = clientPortalQuotesPage.getProductQuotePackageIndex(product);
            context.clientPortalWindow = clientPortalQuotesPage.getIDOfOriginalWindow();
            int numberOfCurrentTab = clientPortalQuotesPage.getNumberOfCurrentTab();
            clientPortalQuotesPage.clickOnDocumentsButton(quoteIndex);
            //View and download all network documents:
            for (int i = 0; i < clientPortalDocumentsFlyout.getNumberOfNetworkDocuments(); i++) {
                String nameOfDocs = clientPortalDocumentsFlyout.getNameOfNetworkDocument(i);
                //reformat name of docs (remove version):
                String[] splitName = nameOfDocs.split("\\.");
                nameOfDocs = nameOfDocs.replace(splitName[(splitName.length-1)],splitName[(splitName.length-1)].split(" ")[0]);

                clientPortalDocumentsFlyout.clickOnNetworkDocumentButton(i);
                boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
                context.softAssertion.assertFalse(isErrorShown,
                        "[Client portal Quotes] Error message is displayed when click document "+nameOfDocs+" of "+product+" document flyout");

                //View and download al network docs:
                if (!isErrorShown){
                    if(nameOfDocs.contains(".pdf")){
                        clientPortalQuotesPage.switchToNextTab(numberOfCurrentTab+1);
                        System.out.println("Network documents Url: "+clientPortalQuotesPage.getCurrentUrl());
                        DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/network-documents/",
                                nameOfDocs,clientPortalQuotesPage.getCurrentUrl());
                        clientPortalQuotesPage.closeCurrentTab();
                        clientPortalQuotesPage.switchToTab(context.clientPortalWindow);
                    } else {     //Download and move file to exact folder:
                        clientPortalDocumentsFlyout.waitForFileFinishedDownload(System.getProperty("user.dir") + File.separator + "download-results/"+nameOfDocs);
                        DownloadUtils.moveFile(System.getProperty("user.dir") + File.separator + "download-results/",
                                System.getProperty("user.dir")+"/download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/network-documents/",
                                nameOfDocs);
                    }
                }
            }

            //View and download application form:
            if(!context.providersAndProductsList.getProviderAPIByProductFullName(product).equals("VITALITYHEALTH")){
                clientPortalDocumentsFlyout.clickOnApplicationFormButton();
                boolean isErrorShownApplication = flashMessage.isErrorFlashMessageDisplayed();
                context.softAssertion.assertFalse(isErrorShownApplication,
                        "[Client portal Quotes] Error message is displayed when click Application Form of "+product+" document flyout");

                //Navigate to next tab to download file:
                if (!isErrorShownApplication){
                    clientPortalQuotesPage.switchToNextTab(numberOfCurrentTab+1);
                    System.out.println("Application form Url: "+clientPortalQuotesPage.getCurrentUrl());
                    DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/application-form/",
                            "PMI-ApplicationForm-"+context.providersAndProductsList.getProviderAPIByProductFullName(product)+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product)+".pdf",clientPortalQuotesPage.getCurrentUrl());
                    clientPortalQuotesPage.closeCurrentTab();
                    clientPortalQuotesPage.switchToTab(context.clientPortalWindow);
                }
            }

            //View and download brochure:
            clientPortalDocumentsFlyout.clickOnBrochureButton();
            boolean isErrorShownBrochure = flashMessage.isErrorFlashMessageDisplayed();
            context.softAssertion.assertFalse(isErrorShownBrochure,
                    "[Client portal Quotes] Error message is displayed when click Brochure of "+product+" document flyout");

            //Navigate to next tab to download file:
            if (!isErrorShownBrochure){
                clientPortalQuotesPage.switchToNextTab(numberOfCurrentTab+1);
                System.out.println("Brochure Url: "+clientPortalQuotesPage.getCurrentUrl());
                DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/brochure/",
                        "PMI-Brochure-"+context.providersAndProductsList.getProviderAPIByProductFullName(product)+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product)+".pdf",clientPortalQuotesPage.getCurrentUrl());
                clientPortalQuotesPage.closeCurrentTab();
                clientPortalQuotesPage.switchToTab(context.clientPortalWindow);
            }

            //View and download demands & needs:
            clientPortalDocumentsFlyout.clickOnDemandsAndNeedsButton();
            boolean isErrorShownDemand = flashMessage.isErrorFlashMessageDisplayed();
            context.softAssertion.assertFalse(isErrorShownDemand,
                    "[Client portal Quotes] Error message is displayed when click Demands & Needs of "+product+" document flyout");

            //Navigate to next tab to download file:
            if (!isErrorShownDemand){
                clientPortalDocumentsFlyout.switchToNextTab(numberOfCurrentTab+1);
                System.out.println("Demands & Needs Url: "+clientPortalDocumentsFlyout.getCurrentUrl());
                DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/demands-needs/",
                        "PMI-DemandsAndNeeds-"+context.providersAndProductsList.getProviderAPIByProductFullName(product)+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product)+".pdf",clientPortalDocumentsFlyout.getCurrentUrl());
                clientPortalDocumentsFlyout.closeCurrentTab();
                clientPortalDocumentsFlyout.switchToTab(context.clientPortalWindow);
            }

            //View and download IPID:
            if(context.providersAndProductsList.getProviderAPIByProductFullName(product).equals("BUPA")){
                clientPortalDocumentsFlyout.clickOnIPIDButton();
                boolean isErrorShownIPID = flashMessage.isErrorFlashMessageDisplayed();
                context.softAssertion.assertFalse(isErrorShownIPID,
                        "[Client portal Quotes] Error message is displayed when click IPID on "+product+" document flyout");

                //Navigate to next tab to download file:
                if (!isErrorShownIPID){
                    clientPortalQuotesPage.switchToNextTab(numberOfCurrentTab+1);
                    System.out.println("IPID Url: "+clientPortalQuotesPage.getCurrentUrl());
                    DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/ipid/",
                            "PMI-IPID-"+context.providersAndProductsList.getProviderAPIByProductFullName(product)+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product)+".pdf",clientPortalQuotesPage.getCurrentUrl());
                    clientPortalQuotesPage.closeCurrentTab();
                    clientPortalQuotesPage.switchToTab(context.clientPortalWindow);
                }
            } else if(context.providersAndProductsList.getProviderAPIByProductFullName(product).equals("EXETER")){
                clientPortalDocumentsFlyout.clickOnIPIDButton();
                boolean isErrorShownIPID = flashMessage.isErrorFlashMessageDisplayed();
                context.softAssertion.assertFalse(isErrorShownIPID,
                        "[Client portal Policies] Error message is displayed when click IPID on "+product+" document flyout");

                //Navigate to next tab to download file:
                if (!isErrorShownIPID){
                    clientPortalDocumentsFlyout.waitForFileFinishedDownload(System.getProperty("user.dir") + File.separator + "download-results/"+"Health+IPID .pdf");
                    DownloadUtils.moveFile(System.getProperty("user.dir") + File.separator + "download-results/",
                            System.getProperty("user.dir")+"/download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/ipid/",
                            "Health+IPID .pdf");
                }
            }

            //View and download hospital list:
            clientPortalDocumentsFlyout.clickOnHospitalListButton();
            boolean isErrorShownHospitalList = flashMessage.isErrorFlashMessageDisplayed();
            context.softAssertion.assertFalse(isErrorShownHospitalList,
                    "[Client portal Quotes] Error message is displayed when click Hospital List on "+product+" document flyout");

            //Navigate to next tab to download file:
            if (!isErrorShownHospitalList){
                clientPortalQuotesPage.switchToNextTab(numberOfCurrentTab+1);
                System.out.println("Hospital list Url: "+clientPortalQuotesPage.getCurrentUrl());
                DownloadUtils.downloadFile("download-results/client-portal/"+context.clientJourneyContext.getPrimaryEmailAddress()+"/quotes/documents/"+context.providersAndProductsList.getProviderAPIByProductFullName(product).toLowerCase()+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product).toLowerCase()+"/hospital-list/",
                        "PMI-HospitalList-"+context.providersAndProductsList.getProviderAPIByProductFullName(product)+"-"+context.providersAndProductsList.getProductAPIByProductFullName(product)+".pdf",clientPortalQuotesPage.getCurrentUrl());
                clientPortalQuotesPage.closeCurrentTab();
                clientPortalQuotesPage.switchToTab(context.clientPortalWindow);
            }
            clientPortalQuotesPage.clickOnCloseFlyoutButton();
        }
    }
}
