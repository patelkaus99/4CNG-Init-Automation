package core.stepdefinitions;

import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.SystemSettingsPage.SystemSettingsPage;
import core.pages.generic.ConfirmationPopup;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SystemSettingsDefinitions {
    private final TestContext context;
    private final SystemSettingsPage systemSettingsPage;
    private final ConfirmationPopup confirmationPopup;
    private final FlashMessage flashMessage;

    public SystemSettingsDefinitions(TestContext context) {
        this.context = context;
        systemSettingsPage = PageFactoryManager.getSystemSettingsPage(context.driver);
        confirmationPopup = PageFactoryManager.getConfirmationPopup(context.driver);
        flashMessage = PageFactoryManager.getFlashMessage(context.driver);
    }

    @When("I click on Enabled of Maintenance Mode toggle switch")
    public void iClickOnEnabledOfMaintenanceModeToggleSwitch() {
        systemSettingsPage.clickOnEnabledMaintenanceModeToggleSwitch();
    }

    @When("I click on Disabled of Maintenance Mode toggle switch")
    public void iClickOnDisabledOfMaintenanceModeToggleSwitch() {
        systemSettingsPage.clickOnDisabledMaintenanceModeToggleSwitch();
    }

    @And("I click on Enabled button in Confirmation popup")
    public void iClickOnEnabledButtonInConfirmationPopup() {
        confirmationPopup.clickConfirmButton();
    }

    @And("I click on Disabled button in Confirmation popup")
    public void iClickOnDisabledButtonInConfirmationPopup() {
        confirmationPopup.clickConfirmButton();
    }

    @Then("I verify Maintenance mode is Enabled successfully text message")
    public void iVerifyMaintenanceModeIsEnabledSuccessfullyTextMessage() {
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Maintenance mode has been successfully enabled on the platform",
                "Flash message is displayed with ERROR");
    }

    @Then("I verify Maintenance mode is Disable successfully text message")
    public void iVerifyMaintenanceModeIsDisableSuccessfullyTextMessage() {
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Maintenance mode has been successfully disabled on the platform",
                "Flash message is displayed with ERROR");
    }

    @And("I should see Maintenance Mode switched to Enabled")
    public void iShouldSeeMaintenanceModeSwitchedToEnabled() {
        Assert.assertTrue(systemSettingsPage.isMaintenanceModeEnabled(), "Maintenance Mode is not Enable");
    }

    @And("I should see Maintenance Mode switched to Disabled")
    public void iShouldSeeMaintenanceModeSwitchedToDisabled() {
        Assert.assertTrue(systemSettingsPage.isMaintenanceModeDisabled(), "Maintenance Mode is not Disable");
    }
}
