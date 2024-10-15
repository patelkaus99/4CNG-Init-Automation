package core.stepdefinitions.mailtrap;

import core.context.TestContext;
import core.pages.mailtrap.MailtrapEmailTestingInboxesPage;
import core.pages.mailtrap.MailtrapLoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import org.testng.Assert;

public class MailtrapDefinitions {
    private final TestContext context;
    private final MailtrapLoginPage mailtrapLoginPage;
    private final MailtrapEmailTestingInboxesPage mailtrapEmailTestingInboxesPage;

    public MailtrapDefinitions(TestContext context){
        this.context = context;
        mailtrapLoginPage = new MailtrapLoginPage(context.driver);
        mailtrapEmailTestingInboxesPage = new MailtrapEmailTestingInboxesPage(context.driver);
    }

    @When("I open Mailtrap in new tab and login")
    public void iOpenMailtrapInNewTabAndLogin() {
        mailtrapLoginPage.openNewTab();
        mailtrapLoginPage.loadMailtrap();
        mailtrapLoginPage.loginWithACredential(context.mailtrapCredential.getEmail(), context.mailtrapCredential.getPassword());
//        mailtrapLoginPage.acceptAllPopUp();
    }

    @Then("I should see Email Testing Inboxes page is displayed")
    public void iShouldSeeEmailTestingInboxesPageIsDisplayed() {
        Assert.assertTrue(mailtrapEmailTestingInboxesPage.isMailtrapEmailTestingInboxesDisplayed(), "Email Testing Inboxes page is not displayed");
    }

    @And ("I select the first New portal registration email sent to primary applicant email")
    public void iSelectTheFirstNewPortalRegistrationEmailSentToPrimaryEmail(){
        mailtrapEmailTestingInboxesPage.searchMailTo(context.clientJourneyContext.getPrimaryEmailAddress());
        mailtrapEmailTestingInboxesPage.selectTheFirstMailTo(context.clientJourneyContext.getPrimaryEmailAddress());
        context.mailtrapWindow = mailtrapEmailTestingInboxesPage.getIDOfOriginalWindow();
        int numberOfCurrentTab = mailtrapEmailTestingInboxesPage.getNumberOfCurrentTab();
        mailtrapEmailTestingInboxesPage.clickActivateYourAccountButton();
        mailtrapEmailTestingInboxesPage.switchToNextTab(numberOfCurrentTab+1);
    }

    @Then("I close mailtrap tab")
    public void iCloseMailtrapTab() {
        mailtrapEmailTestingInboxesPage.switchToTab(context.mailtrapWindow);
        mailtrapEmailTestingInboxesPage.closeCurrentTab();
    }
}
