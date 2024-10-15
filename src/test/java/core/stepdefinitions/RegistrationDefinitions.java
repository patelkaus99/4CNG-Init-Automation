package core.stepdefinitions;

import core.context.TestContext;
import core.enums.EndPoint;
import core.factory.PageFactoryManager;
import core.pages.Registration.*;
import core.pages.generic.FlashMessage;
import core.utils.DateTimeUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RegistrationDefinitions {
    private final TestContext context;
    public final FlashMessage flashMessage;
    private final RegistrationCompanyDetailsPage registrationCompanyDetailsPage;
    private final RegistrationContactDetailsPage registrationContactDetailsPage;
    private final RegistrationCompanyAddressPage registrationCompanyAddressPage;
    private final RegistrationSubmitPage registrationSubmitPage;
    private final RegistrationThankYouPage registrationThankYouPage;

    public RegistrationDefinitions(TestContext context) {
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        registrationCompanyDetailsPage = PageFactoryManager.getRegistrationCompanyDetailsPage(context.driver);
        registrationContactDetailsPage = PageFactoryManager.getRegistrationContactDetailsPage(context.driver);
        registrationCompanyAddressPage = PageFactoryManager.getRegistrationCompanyAddressPage(context.driver);
        registrationSubmitPage = PageFactoryManager.getRegistrationSubmitPage(context.driver);
        registrationThankYouPage = PageFactoryManager.getRegistrationThankYouPage(context.driver);
    }

    @Given("I am on the Registration page")
    public void iMOnTheLoginPage() {
        registrationCompanyDetailsPage.load(EndPoint.REGISTRATION_PAGE.url);
    }

    @And("I click on Back To Login button")
    public void iClickOnBackToLoginButton() {
        registrationCompanyDetailsPage.clickBackToLoginButton();
    }

    @And("I enter Company Name with value {string}")
    public void iEnterCompanyNameWithValue(String companyName) {
        registrationCompanyDetailsPage.enterCompanyName(companyName);
    }

    @And("I enter Company Number with value {string}")
    public void iEnterCompanyNumberWithValue(String companyNumber) {
        registrationCompanyDetailsPage.enterCompanyNumber(companyNumber);
    }

    @And("I enter FCA Reference with value {int}")
    public void iEnterFCAReferenceWithValue(int fcaReference) {
        registrationCompanyDetailsPage.enterFCAReference(Integer.toString(fcaReference));
    }

    @And("I enter Website with value {string}")
    public void iEnterWebsiteWithValue(String url) {
        registrationCompanyDetailsPage.enterWebSite(url);
    }

    @And("I click on Next button to navigate to Register Contact Detail page")
    public void iClickOnNextButtonToNavigateToRegisterContactDetailPage() {
        registrationCompanyDetailsPage.clickNextButton();
    }

    @And("I enter all required fields on Company Details page and click on Next button")
    public void iEnterAllRequiredFieldsOnCompanyDetailsPageAndClickOnNextButton() {
        String timestamp = DateTimeUtils.getStringCurrentDate("ddMMyy");
        context.registrationsData.setRegisCompanyName(String.format(context.registrationsData.getRegisCompanyName(),timestamp));
        registrationCompanyDetailsPage.enterValuesInAllRequiredFieldsAndClickNextButton(context);
    }

    @And("I enter all required fields on Contact Details page and click on Next button")
    public void iEnterAllRequiredFieldsOnContactDetailsPageAndClickOnNextButton() {
        String timestamp = DateTimeUtils.getStringCurrentDate("ddMMyyyyHHmmss");
        context.registrationsData.setRegisEmailAddress(String.format(context.registrationsData.getRegisEmailAddress(),timestamp));
        registrationContactDetailsPage.enterValuesIntoAllRequiredFieldsAndClickNextButton(context);
    }

    @When("I enter Postcode with value {string}")
    public void iEnterPostcodeWithValue(String postcode) {
        registrationCompanyAddressPage.enterPostcode(postcode);
    }

    @And("I click on Search button next to postcode textbox")
    public void iClickOnSearchButtonNextToPostcodeTextbox() {
        registrationCompanyAddressPage.clickSearchButton();
    }

    @Then("I should see an Address dropdown list")
    public void iShouldSeeAnAddressDropdownList() {
        Assert.assertTrue(registrationCompanyAddressPage.isAddressDropdownListDisplayed(),
                "Address Dropdown list is not displayed");
    }

    @When("I select first address in address dropdown list")
    public void iSelectFirstAddressInAddressDropdownList() {
        registrationCompanyAddressPage.selectFirstAddressInAddressDropdownList();
    }

    @And("I click on Enter manually button next to postcode textbox")
    public void iClickOnEnterManuallyButtonNextToPostcodeTextbox() {
        registrationCompanyAddressPage.clickEnterManuallyButton();
    }

    @Then("I should see all fields to populate address details without any error")
    public void iShouldSeeAllFieldsToPopulateAddressDetailsWithoutAnyError() {
        Assert.assertTrue(registrationCompanyAddressPage.isAllAddressDetailFieldsDisplayed(),
                "Address Detail Fields are displayed with ERROR");
    }

    @And("I enter all required field on Company Address page and click on Next button")
    public void iEnterAllRequiredFieldOnCompanyAddressPageAndClickOnNextButton() {
        registrationCompanyAddressPage.enterValuesInAllRequiredFieldsAndClickNextButton(context);
    }

    @Then("I should able to tick Privacy policy and Terms & Conditions checkboxes")
    public void iShouldAbleToTickPrivacyPolicyAndTermsConditionsCheckboxes() {
        context.softAssertion.assertTrue(registrationSubmitPage.isPrivacyPolicyCheckboxEnableToCheck(),
                "Privacy Policy Checkbox can not be checked");
        context.softAssertion.assertTrue(registrationSubmitPage.isTermsAndConditionsCheckboxEnableToCheck(),
                "Terms & Conditions Checkbox can not be checked");
    }

    @And("I tick Privacy policy and Terms & Conditions checkboxes on Register Submit page and click on Submit button")
    public void iTickPrivacyPolicyAndTermsConditionsCheckboxesOnRegisterSubmitPageAndClickOnSubmitButton() {
        registrationSubmitPage.clickOnTwoCheckboxesAndClickSubmitButton();
    }

    @Then("I verify User registration successful text message")
    public void iVerifyUserRegistrationSuccessfulTextMessage() {
        context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "User registration successful",
                "Registration successful flash message is displayed with ERROR");
        flashMessage.clickCloseSuccessMsgButton();
    }

    @And("I should see Thank you for registering page")
    public void iShouldSeeThankYouForRegisteringPage() {
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed");
        Assert.assertTrue(registrationThankYouPage.isThankYouPageDisplayed(),
                "Thank You For Registering Page are displayed with ERROR");
    }
}
