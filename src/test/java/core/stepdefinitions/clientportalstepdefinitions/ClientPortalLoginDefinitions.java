package core.stepdefinitions.clientportalstepdefinitions;

import core.context.TestContext;
import core.enums.EndPoint;
import core.pages.clientportal.ClientPortalLoginPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ClientPortalLoginDefinitions {
    private final FlashMessage flashMessage;
    private final ClientPortalLoginPage clientPortalLoginPage;
    private final TestContext context;

    public ClientPortalLoginDefinitions(TestContext context) {
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        clientPortalLoginPage = new ClientPortalLoginPage(context.driver);
    }

    @When("I open Client portal in new tab")
    public void iOpenClientPortalInNewTab() {
        clientPortalLoginPage.openNewTab();
        clientPortalLoginPage.loadClientPortal(EndPoint.LOGIN_PAGE.url);
    }

    @Then("I should see Client portal Login page without any error")
    public void iShouldSeeClientPortalLoginPageWithoutAnyError() {
        context.softAssertion.assertTrue(clientPortalLoginPage.isLoginPageDisplayed(), "Client portal Login page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed when navigate to Client portal Login page");
    }

    @And("I login with activated account successfully")
    public void iLoginWithActivatedAccountSuccessfully(){
        clientPortalLoginPage.loginWithACredential(context.clientJourneyContext.getPrimaryEmailAddress(), "Secret123456!");
        Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Login unsuccessful. Error message is displayed");
    }

}
