package core.stepdefinitions.clientportalstepdefinitions;

import core.context.TestContext;
import core.pages.clientportal.ClientPortalDashboardPage;
import core.pages.clientportal.ClientPortalLoginPage;
import core.pages.clientportal.ClientPortalPoliciesPage;
import core.pages.clientportal.ClientPortalQuotesPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ClientPortalDashboardDefinitions {
    private final FlashMessage flashMessage;
    private final ClientPortalLoginPage clientPortalLoginPage;
    private final ClientPortalDashboardPage clientPortalDashboardPage;
    private final ClientPortalQuotesPage clientPortalQuotesPage;
    private final ClientPortalPoliciesPage clientPortalPoliciesPage;
    private final TestContext context;

    public ClientPortalDashboardDefinitions(TestContext context) {
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        clientPortalLoginPage = new ClientPortalLoginPage(context.driver);
        clientPortalDashboardPage = new ClientPortalDashboardPage(context.driver);
        clientPortalQuotesPage = new ClientPortalQuotesPage(context.driver);
        clientPortalPoliciesPage = new ClientPortalPoliciesPage(context.driver);
    }

    @Then("I should see Client portal Dashboard page without any error")
    public void iShouldSeeClientPortalDashboardPageWithoutAnyError() {
        context.softAssertion.assertTrue(clientPortalDashboardPage.isClientPortalDashboardPageDisplayed(), "[Client portal] Dashboard page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[CLient portal] Error message is displayed when navigate to Dashboard page");
    }

    @When("I click on Quotes button on Dashboard page")
    public void iClickOnQuotesButtonOnDashboardPage() {
        clientPortalDashboardPage.clickQuotesButton();
    }

    @When("I click on Policies button on Dashboard page")
    public void iClickOnPoliciesButtonOnDashboardPage() {
        clientPortalDashboardPage.clickPoliciesButton();
    }

    @Then("I should see Client portal Quotes page without any error")
    public void iShouldSeeClientPortalQuotesPageWithoutAnyError() {
        context.softAssertion.assertTrue(clientPortalQuotesPage.isClientPortalQuotesPageDisplayed(), "[Client portal] Quotes page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Client portal] Error message is displayed when navigate to Quotes page");
    }

    @Then("I should see Client portal Policies page without any error")
    public void iShouldSeeClientPortalPoliciesPageWithoutAnyError() {
        context.softAssertion.assertTrue(clientPortalPoliciesPage.isClientPortalPoliciesPageDisplayed(), "[Client portal] Policies page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Client portal] Error message is displayed when navigate to Policies page");
    }

    @Then("I logout and close client portal tab")
    public void iLogoutAndCloseClientPortalTab() {
        clientPortalDashboardPage.clickLogoutButton();
        context.softAssertion.assertTrue(clientPortalLoginPage.isLoginPageDisplayed(),"[Client portal] Logout unsuccessful");
        clientPortalDashboardPage.closeCurrentTab();
    }
}
