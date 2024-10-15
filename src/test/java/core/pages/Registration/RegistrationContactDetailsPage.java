package core.pages.Registration;

import core.context.TestContext;
import core.domainobjects.Registration;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationContactDetailsPage extends BasePage {

	private final By registerContactDetailsPageHeading = By.xpath("//h3[@data-testid='heading_3-h3' and text()='Contact details']");

	private final By titleDropDown = By.id("contact_title");
	private final By firstNameTextbox = By.id("contact_first_name");
	private final By lastNameTextbox = By.id("contact_last_name");
	private final By emailAddressTextbox = By.id("contact_email_address");
	private final By phoneTypeDropDown = By.id("//select[contains(@data-testid,'phone_numbers')]");
	private final By phoneNumbersTextbox = By.xpath("//input[contains(@data-testid,'phone_numbers')]");

	private final By nextButton = By.xpath("//button[@type='submit']");

	public RegistrationContactDetailsPage(WebDriver driver) {
		super(driver);
	}

	/*********************************************************************************
	 '  Function Name:    isRegistrationContactDetailsPageDisplayed
	 '  Purpose:          This function returns Registration Contact Details page that it is DISPLAYED or NOT
	 '  Returns:		  true if all elements of Registration Contact Details page is displayed, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isRegistrationContactDetailsPageDisplayed() {
		waitForVisibilityOfElementLocated(registerContactDetailsPageHeading);
		return (isElementDisplayed(titleDropDown) &&
				isElementDisplayed(firstNameTextbox) &&
				isElementDisplayed(lastNameTextbox) &&
				isElementDisplayed(emailAddressTextbox) &&
				isElementDisplayed(phoneNumbersTextbox) &&
				isElementDisplayed(nextButton));
	}

	/*********************************************************************************
	 '  Function Name:    selectTitle
	 '  Purpose:		  Select register's title in Title dropdown list
	 '  Params:			  title - register's title
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage selectTitle(String title){
		selectDropdownOption(titleDropDown, title);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterFirstName
	 '  Purpose:		  Enter register's first name in First Name textbox
	 '  Params:			  firstName - register's first name
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage enterFirstName(String firstName) {
		clearAndSendKeys(firstNameTextbox, firstName);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterLastName
	 '  Purpose:		  Enter register's last name in Last Name textbox
	 '  Params:			  lastName - register's last name
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage enterLastName(String lastName) {
		clearAndSendKeys(lastNameTextbox, lastName);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterEmailAddress
	 '  Purpose:		  Enter register's email address in Email Address textbox
	 '  Params:			  emailAddress - register's email address
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage enterEmailAddress(String emailAddress) {
		clearAndSendKeys(emailAddressTextbox, emailAddress);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterPhoneNumbers
	 '  Purpose:		  Enter register's phone numbers in Phone Numbers textbox
	 '  Params:			  phoneNumbers - register's phone numbers
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage enterPhoneNumbers(String phoneNumbers) {
		clearAndSendKeys(phoneNumbersTextbox, phoneNumbers);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickNextButton
	 '  Purpose:		  click on Next Button at the bottom of page
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage clickNextButton() {
		click(nextButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterValuesIntoAllRequiredFieldsAndClickNextButton
	 '  Purpose:		  enter all register's information in all required fields on Registration Contact Details page and click Next button
	 '  Params:			  context - test context shared with lead's data
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationContactDetailsPage enterValuesIntoAllRequiredFieldsAndClickNextButton(TestContext context) {
		Registration data = context.registrationsData;
		selectTitle(data.getRegisTitle());
		enterFirstName(data.getRegisFirstName());
		enterLastName(data.getRegisLastName());
		enterEmailAddress(data.getRegisEmailAddress());
		enterPhoneNumbers(data.getRegisPhoneNumbers());
		clickNextButton();
		return this;
	}
}
