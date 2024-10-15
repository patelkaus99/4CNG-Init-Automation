package core.stepdefinitions.journeystepdefinitions.policy;

import core.context.TestContext;
import core.pages.Journey.JourneyBasePage;
import core.pages.Journey.policy.JourneyOnboardPolicyPage;
import core.pages.generic.FlashMessage;
import core.utils.DownloadUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.io.IOException;

public class JourneyOnboardPolicyDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBasePage journeyBasePage;
    private final JourneyOnboardPolicyPage journeyOnboardPolicyPage;

    public JourneyOnboardPolicyDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyOnboardPolicyPage = new JourneyOnboardPolicyPage(context.driver);
    }

    @Then("I should see Onboard policy page without any error")
    public void iShouldSeeOnboardPolicyPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyOnboardPolicyPage.isOnboardPolicyPageDisplayed(),
                "Onboard policy page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed");
    }

    @And("I click on Submit application button")
    public void iClickOnSubmitApplicationButton() {
        journeyOnboardPolicyPage.clickSubmitApplicationButton();
    }

    @And("I click on Onboard button")
    public void iClickOnOnboardButton() {
        context.numberOfCurrentTab = journeyOnboardPolicyPage.getNumberOfCurrentTab();
        journeyOnboardPolicyPage.clickSubmitApplicationButton();
        context.platform4cWindow = journeyOnboardPolicyPage.getIDOfOriginalWindow();
    }

    @And("I back to Onboard Policy tab")
    public void iBackToOnboardPolicyTab() {
        journeyOnboardPolicyPage.switchToTab(context.platform4cWindow);
    }

    @Then("I should see Onboard successfully text without any error")
    public void iShouldSeeOnboardSuccessfullyTextWithoutAnyError() throws Exception {
        journeyOnboardPolicyPage.waitForInvisibilityOfElementLocated(journeyOnboardPolicyPage.onboardPolicyPageHeading);
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Onboard policy] Error message displayed when click Submit application button");
        boolean isOnboardFail = journeyOnboardPolicyPage.isOnboardPolicyErrorTableDisplayed();
        if(isOnboardFail){
            context.softAssertion.assertFalse(isOnboardFail, "Policy Failed to Onboard: "+journeyOnboardPolicyPage.getErrorDescription());
            throw new Exception("Policy Failed to Onboard");
        } else {
            context.softAssertion.assertTrue(journeyOnboardPolicyPage.isOnboardPolicySuccessfulMessageDisplayed(),
                    "Onboard policy successfully message is NOT displayed");
            context.clientJourneyContext.onboardJourneySuccessful = true;
            context.clientJourneyContext.setPolicyReferenceID(journeyOnboardPolicyPage.getPolicyReferenceID());
            context.softAssertion.assertTrue(journeyBasePage.isJourneyLockedNotificationDisplayed(), "Journey is not locked after onboard successfully");
        }
    }

    @And("I click on View policy button")
    public void iClickOnViewPolicyButton() {
        journeyOnboardPolicyPage.clickViewPolicyButton();
    }

    @And("I click Print application button on Onboard policy page and see Application form documents successfully")
    public void IClickPrintApplicationButtonOnOnboardPolicyAndSeeApplicationFormDocumentsSuccessfully(){
        int numberOfCurrentTab = journeyOnboardPolicyPage.getNumberOfCurrentTab();
        //Click Application form button:
        journeyOnboardPolicyPage.clickPrintApplicationButton();
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "Error message is displayed when click View Application form on Onboard policy page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            context.platform4cWindow = journeyOnboardPolicyPage.getIDOfOriginalWindow();
            journeyOnboardPolicyPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Application form Url: "+journeyOnboardPolicyPage.getCurrentUrl());
            journeyOnboardPolicyPage.closeCurrentTab();
            journeyOnboardPolicyPage.switchToTab(context.platform4cWindow);
        }
    }

    @And("I click Print application button on Onboard policy page then see and download Application form documents successfully")
    public void IClickPrintApplicationButtonOnOnboardPolicyThenSeeAndDownloadApplicationFormDocumentsSuccessfully() throws IOException {
        int numberOfCurrentTab = journeyOnboardPolicyPage.getNumberOfCurrentTab();
        //Click Application form button:
        journeyOnboardPolicyPage.clickPrintApplicationButton();
        boolean isErrorShown = flashMessage.isErrorFlashMessageDisplayed();
        context.softAssertion.assertFalse(isErrorShown, "Error message is displayed when click View Application form on Onboard policy page");

        //Navigate to next tab to download file:
        if (!isErrorShown){
            context.platform4cWindow = journeyOnboardPolicyPage.getIDOfOriginalWindow();
            journeyOnboardPolicyPage.switchToNextTab(numberOfCurrentTab+1);
            System.out.println("Application form Url: "+journeyOnboardPolicyPage.getCurrentUrl());
            String[] dataFile = context.clientJourneyContext.getJourneyDataFile().replace(".json","").split("/");
            DownloadUtils.downloadFile("download-results/onboard-policy/application-form/","PMI-ApplicationForm-"+dataFile[dataFile.length-1]+".pdf",journeyOnboardPolicyPage.getCurrentUrl());
            journeyOnboardPolicyPage.closeCurrentTab();
            journeyOnboardPolicyPage.switchToTab(context.platform4cWindow);
        }
    }
}
