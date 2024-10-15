package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.Bupa.JourneyBupaCompanyThirdPartyPayerPage;
import core.pages.Journey.Bupa.JourneyBupaSoleThirdPartyPayerPage;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.policy.*;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;

public class JourneyThirdPartyPayerDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBasePage journeyBasePage;
    private final JourneyThirdPartyPayerAccountTypePage journeyThirdPartyPayerAccountTypePage;
    private final JourneyThirdPartyPayerApprovalPage journeyThirdPartyPayerApprovalPage;
    private final JourneyThirdPartyPayerDetailsPage journeyThirdPartyPayerDetailsPage;
    private final JourneyBupaSoleThirdPartyPayerPage journeyBupaSoleThirdPartyPayerPage;
    private final JourneyBupaCompanyThirdPartyPayerPage journeyBupaCompanyThirdPartyPayerPage;

    public JourneyThirdPartyPayerDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyThirdPartyPayerAccountTypePage = new JourneyThirdPartyPayerAccountTypePage(context.driver);
        journeyThirdPartyPayerApprovalPage = new JourneyThirdPartyPayerApprovalPage(context.driver);
        journeyThirdPartyPayerDetailsPage = new JourneyThirdPartyPayerDetailsPage(context.driver);
        journeyBupaSoleThirdPartyPayerPage = new JourneyBupaSoleThirdPartyPayerPage(context.driver);
        journeyBupaCompanyThirdPartyPayerPage = new JourneyBupaCompanyThirdPartyPayerPage(context.driver);
    }

    @And("I enter third party details in case third party pays for policy")
    public void iEnterThirdPartyDetailsInCaseThirdPartyPaysForPolicy() {
        if (context.getClientJourney().getPaymentDetail().get("personalAccount").equalsIgnoreCase("no")) {
            journeyBasePage.clickSaveAndContinueButton();

            //Third party payer account type page:
            context.softAssertion.assertTrue(journeyThirdPartyPayerAccountTypePage.isThirdPartyPayerAccountTypePageDisplayed(),
                    "Third party payer account type page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer account type] Error message is displayed when navigating to page");
            journeyThirdPartyPayerAccountTypePage.selectOptionOfAccountType(context.getClientJourney().getPaymentDetail().get("payerAccountType"));
            journeyBasePage.clickSaveAndContinueButton();

            //Third party payer approval page:
            context.softAssertion.assertTrue(journeyThirdPartyPayerApprovalPage.isThirdPartyPayerApprovalPageDisplayed(),
                    "Third party payer approval page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer approval] Error message is displayed when navigating to page");
            journeyThirdPartyPayerApprovalPage.selectOptionOfApprovalByThirdPartyPayerQuestion("Yes");
            journeyBasePage.clickSaveAndContinueButton();

            //Third party payer details page:
            if (context.clientJourneyContext.getProvider().equalsIgnoreCase("bupa")){
                 if (context.getClientJourney().getPaymentDetail().get("payerAccountType").equalsIgnoreCase("company")){
                    context.softAssertion.assertTrue(journeyBupaCompanyThirdPartyPayerPage.isBupaCompanyThirdPartyPayerPageDisplayed(),
                            "Company Third Party Payer page is displayed with ERROR");
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Company Third Party Payer] Error message is displayed when navigating to page");
                    journeyBupaCompanyThirdPartyPayerPage.clickSendNewDocumentNotificationToClientButton();
                     for (String thirdPartyPayerForm:context.getClientJourney().getThirdPartyPayerFormZip()) {
                        journeyBupaCompanyThirdPartyPayerPage.uploadThirdPartyPayerForm(thirdPartyPayerForm);
                        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Upload completed! Your file has been uploaded successfully.");
                        flashMessage.clickCloseSuccessMsgButton();
                        context.softAssertion.assertTrue(journeyBupaCompanyThirdPartyPayerPage.isUploadedFileDisplayed(thirdPartyPayerForm),
                                 "Uploaded file is not displayed on Company Third Party payer page");
                     }
                    journeyBupaCompanyThirdPartyPayerPage.selectOptionOfApplicationFormReceivedFromClientQuestion("Yes");
                    journeyBupaCompanyThirdPartyPayerPage.selectOptionOfFormFilledOutCorrectlyQuestion("Yes");

                 } else if (context.getClientJourney().getPaymentDetail().get("payerAccountType").equalsIgnoreCase("sole")){
                    context.softAssertion.assertTrue(journeyThirdPartyPayerDetailsPage.isThirdPartyPayerDetailsPageDisplayed(),
                             "Third party payer details page is displayed with ERROR");
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer details] Error message is displayed when navigating to page");
                    journeyThirdPartyPayerDetailsPage.enterAllRequiredDataForPayer(context);
                    journeyBasePage.clickSaveAndContinueButton();
                    context.softAssertion.assertTrue(journeyBupaSoleThirdPartyPayerPage.isBupaSoleThirdPartyPayerPageDisplayed(),
                            "Sole Third Party Payer page is displayed with ERROR");
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Sole Third Party Payer] Error message is displayed when navigating to page");
                    journeyBupaSoleThirdPartyPayerPage.clickSendNewDocumentNotificationToClientButton();
                }
            }else {
                context.softAssertion.assertTrue(journeyThirdPartyPayerDetailsPage.isThirdPartyPayerDetailsPageDisplayed(),
                        "Third party payer details page is displayed with ERROR");
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer details] Error message is displayed when navigating to page");
                journeyThirdPartyPayerDetailsPage.enterAllRequiredDataForPayer(context);
            }
        }
    }

    @And("I verify elements and enter third party details in case third party pays for policy")
    public void iVerifyElementsAndEnterThirdPartyDetailsInCaseThirdPartyPaysForPolicy() {
        if (context.getClientJourney().getPaymentDetail().get("personalAccount").equalsIgnoreCase("no")) {
            journeyBasePage.clickSaveAndContinueButton();

            //Third party payer account type page:
            context.softAssertion.assertTrue(journeyThirdPartyPayerAccountTypePage.isThirdPartyPayerAccountTypePageDisplayed(),
                    "Third party payer account type page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer account type] Error message is displayed when navigating to page");
            journeyThirdPartyPayerAccountTypePage.selectOptionOfAccountType(context.getClientJourney().getPaymentDetail().get("payerAccountType"));
            journeyBasePage.clickSaveAndContinueButton();

            //Third party payer approval page:
            context.softAssertion.assertTrue(journeyThirdPartyPayerApprovalPage.isThirdPartyPayerApprovalPageDisplayed(),
                    "Third party payer approval page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer approval] Error message is displayed when navigating to page");
            //Verify introduced text:
            context.softAssertion.assertEquals(journeyThirdPartyPayerApprovalPage.getThirdPartyPayerApprovalIntroducedText(),
                    "Approval by third party payer is required\n" +
                            "As the policy holder is not paying the premiums on the policy, approval is required from the third party payer before you can proceed. By answering " +
                            "yes to the below question you are confirming that you have spoken to the third party payer, with the appropriate authority, who in turn has authorised " +
                            "payments to be debited from the account.",
                    "[Third party payer approval] Third party payer approval introduced text is displayed with ERROR");
            journeyThirdPartyPayerApprovalPage.selectOptionOfApprovalByThirdPartyPayerQuestion("Yes");
            journeyBasePage.clickSaveAndContinueButton();

            //Third party payer details page:
            if (context.clientJourneyContext.getProvider().equalsIgnoreCase("bupa")){
                if (context.getClientJourney().getPaymentDetail().get("payerAccountType").equalsIgnoreCase("company")){
                    context.softAssertion.assertTrue(journeyBupaCompanyThirdPartyPayerPage.isBupaCompanyThirdPartyPayerPageDisplayed(),
                            "Company Third Party Payer page is displayed with ERROR");
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Company Third Party Payer] Error message is displayed when navigating to page");
                    journeyBupaCompanyThirdPartyPayerPage.clickSendNewDocumentNotificationToClientButton();
                    for (String thirdPartyPayerForm:context.getClientJourney().getThirdPartyPayerFormZip()) {
                        journeyBupaCompanyThirdPartyPayerPage.uploadThirdPartyPayerForm(thirdPartyPayerForm);
                        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(),"Upload completed! Your file has been uploaded successfully.");
                        flashMessage.clickCloseSuccessMsgButton();
                        context.softAssertion.assertTrue(journeyBupaCompanyThirdPartyPayerPage.isUploadedFileDisplayed(thirdPartyPayerForm),
                                "Uploaded file is not displayed on Company Third Party payer page");
                    }
                    journeyBupaCompanyThirdPartyPayerPage.selectOptionOfApplicationFormReceivedFromClientQuestion("Yes");
                    journeyBupaCompanyThirdPartyPayerPage.selectOptionOfFormFilledOutCorrectlyQuestion("Yes");

                } else if (context.getClientJourney().getPaymentDetail().get("payerAccountType").equalsIgnoreCase("sole")){
                    context.softAssertion.assertTrue(journeyThirdPartyPayerDetailsPage.isThirdPartyPayerDetailsPageDisplayed(),
                            "Third party payer details page is displayed with ERROR");
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer details] Error message is displayed when navigating to page");
                    journeyThirdPartyPayerDetailsPage.enterAllRequiredDataForPayer(context);
                    journeyBasePage.clickSaveAndContinueButton();
                    context.softAssertion.assertTrue(journeyBupaSoleThirdPartyPayerPage.isBupaSoleThirdPartyPayerPageDisplayed(),
                            "Sole Third Party Payer page is displayed with ERROR");
                    context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Sole Third Party Payer] Error message is displayed when navigating to page");
                    journeyBupaSoleThirdPartyPayerPage.clickSendNewDocumentNotificationToClientButton();
                }
            }else {
                context.softAssertion.assertTrue(journeyThirdPartyPayerDetailsPage.isThirdPartyPayerDetailsPageDisplayed(),
                        "Third party payer details page is displayed with ERROR");
                context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Third party payer details] Error message is displayed when navigating to page");
                journeyThirdPartyPayerDetailsPage.enterAllRequiredDataForPayer(context);
            }
        }
    }
}
