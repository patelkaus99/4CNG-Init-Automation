package core.stepdefinitions;

import core.context.TestContext;
import core.domainobjects.Credential;
import core.enums.EndPoint;
import core.factory.PageFactoryManager;
import core.pages.Login.LoginPage;
import core.pages.Dashboard.DashboardPage;

import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

import java.util.HashMap;

public class LoginDefinitions {
    private final FlashMessage flashMessage;
    private final LoginPage loginPage;
    private final DashboardPage dashboardPage;
    private final TestContext context;

    public LoginDefinitions(TestContext context) {
        this.context = context;
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
        loginPage = PageFactoryManager.getLoginPage(context.driver);
        dashboardPage = PageFactoryManager.getDashboardPage(context.driver);
    }

    @Given("I am on the Login page")
    public void iMOnTheLoginPage() {
        loginPage.load(EndPoint.LOGIN_PAGE.url);
    }

    @And("I select a credential with {user_role_name} to login")
    public void iSelectCredentialToLogin(Credential userRoleName) throws Exception {
        HashMap<String, String> account = context.credentialsList.getCredentialByUserRoleName(userRoleName.getFullName());
        context.email = account.get("email");
        context.password = account.get("password");
        context.fullName = account.get("fullName");
        context.userName = account.get("userName");
    }

    @When("I login with valid credential successfully")
    public void iLoginWithValidCredentialSuccessfully() {
        loginPage.loginWithACredential(context.email, context.password);
        Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Login unsuccessful. Error message is displayed");
    }

    @Then("I should see Dashboard page with correct dashboard heading {dashboard_heading} is displayed")
    public void iShouldSeeDashboardPageWithCorrectDashboardHeadingIsDisplayed(String dashboardHeading) {
        Assert.assertEquals(dashboardPage.getDashboardPageHeading(), dashboardHeading,
                "The dashboard heading is not correct");
    }

    @When("I login with credential {user_role_name} successfully")
    public void iLoginWithCredentialSuccessfully(Credential userRoleName) throws Exception{
        HashMap<String, String> account = context.credentialsList.getCredentialByUserRoleName(userRoleName.getFullName());
        loginPage.loginWithACredential(account.get("email"), account.get("password"));
        Assert.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Login unsuccessful. Error message is displayed");
    }
}
