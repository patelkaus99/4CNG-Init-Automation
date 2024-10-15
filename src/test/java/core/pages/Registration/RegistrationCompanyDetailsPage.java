package core.pages.Registration;

import core.context.TestContext;
import core.domainobjects.Registration;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationCompanyDetailsPage extends BasePage {

	private final By registerCompanyDetailsPageHeading = By.xpath("//h3[@data-testid='heading_3-h3' and text()='Company details']");

	private final By companyNameTextbox = By.id("company_name");
	private final By companyNumberTextbox = By.id("company_registration_number");
	private final By fcaReferenceTextbox = By.id("fca_reference");
	private final By webSiteTextbox = By.id("website_hydrated_input");

	private final By backToLoginButton = By.xpath("//a[@data-testid='back_to_login-button']");
	private final By nextButton = By.xpath("//button[@type='submit']");

	public RegistrationCompanyDetailsPage(WebDriver driver) {
		super(driver);
	}

	/*********************************************************************************
	 '  Function Name:    isRegistrationCompanyDetailsPageDisplayed
	 '  Purpose:          This function returns Registration Company Details page that it is DISPLAYED or NOT
	 '  Returns:		  true if all elements of Registration Company Details page is displayed, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isRegistrationCompanyDetailsPageDisplayed() {
		waitForVisibilityOfElementLocated(registerCompanyDetailsPageHeading);
		return (isElementDisplayed(companyNameTextbox) &&
				isElementDisplayed(companyNumberTextbox) &&
				isElementDisplayed(fcaReferenceTextbox) &&
				isElementDisplayed(webSiteTextbox) &&
				isElementDisplayed(backToLoginButton) &&
				isElementDisplayed(nextButton));
	}

	/*********************************************************************************
	 '  Function Name:    enterCompanyName
	 '  Purpose:		enter register's company name in Company Name textbox
	 '  Params:			companyName - register's company name
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage enterCompanyName(String companyName) {
		clearAndSendKeys(companyNameTextbox, companyName);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterCompanyNumber
	 '  Purpose:		enter register's company number in Company Number textbox
	 '  Params:			companyNumber - register's company number
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage enterCompanyNumber(String companyNumber) {
		clearAndSendKeys(companyNumberTextbox, companyNumber);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterFCAReference
	 '  Purpose:		enter register's FCA reference in FCA Reference textbox
	 '  Params:			fcaReference - register's FCA reference
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage enterFCAReference(String fcaReference) {
		clearAndSendKeys(fcaReferenceTextbox, fcaReference);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterWebSite
	 '  Purpose:		enter company's website in Website textbox
	 '  Params:			webSite - company's website
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage enterWebSite(String webSite) {
		clearAndSendKeys(webSiteTextbox, webSite);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickBackToLoginButton
	 '  Purpose:		  click on Back To Login Button at the bottom of page
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage clickBackToLoginButton() {
		click(backToLoginButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickNextButton
	 '  Purpose:		  click on Next Button at the bottom of page
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage clickNextButton() {
		click(nextButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterValuesInAllRequiredFieldsAndClickNextButton
	 '  Purpose:		  enter all register's company details in all required fields on Registration Company Details page and click Next button
	 '  Params:			  context - test context shared with lead's data
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyDetailsPage enterValuesInAllRequiredFieldsAndClickNextButton(TestContext context) {
		Registration data = context.registrationsData;
		enterCompanyName(data.getRegisCompanyName());
        enterCompanyNumber(data.getRegisCompanyNumber());
        enterFCAReference(data.getRegisFcaReference());
        enterWebSite(data.getRegisWebsite());
        clickNextButton();
		return this;
	}
}
