package core.stepdefinitions.clientportalstepdefinitions;

import core.context.TestContext;
import core.pages.clientportal.ClientPortalActivateUserPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class ClientPortalActivateUserDefinitions {
    private final TestContext context;
    public final ClientPortalActivateUserPage clientPortalActivateUserPage;
    public final FlashMessage flashMessage;

    public ClientPortalActivateUserDefinitions(TestContext context){
        this.context = context;
        clientPortalActivateUserPage = new ClientPortalActivateUserPage(context.driver);
        flashMessage = new FlashMessage(context.driver);
    }

    @Then("I should see Activate user page without any error")
    public void iShouldSeeActivateUserPageWithoutAnyError() {
        context.softAssertion.assertTrue(clientPortalActivateUserPage.isActivateUserPageDisplayed(), "Activate user page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed when navigate to Activate user page");
    }

    @And("I enter password and confirm to activate user")
    public void iEnterPasswordAndConfirmToActivateUser() {
        clientPortalActivateUserPage.enterPasswords("Secret123456!");
        clientPortalActivateUserPage.enterConfirmationPassword("Secret123456!");
        clientPortalActivateUserPage.clickActivateUserButton();
    }
}
