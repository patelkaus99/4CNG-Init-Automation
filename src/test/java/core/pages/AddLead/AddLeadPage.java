package core.pages.AddLead;

import core.context.TestContext;
import core.domainobjects.Leads;
import core.domainobjects.journey.ClientJourney;
import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.utils.EmailPhoneFormatUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class AddLeadPage extends BasePage {
	private DatePopup datePopup;

	private final By addLeadPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Add lead']");

	private final By leadTypeDropDown = By.id("type");
	private final By leadSourceDropDown = By.id("lead_source");
	private final By genderAtBirthDropDown = By.id("gender_at_birth");
	private final By titleDropDown = By.id("title");
	private final By firstNameTextbox = By.id("first_name");
	private final By lastNameTextbox = By.id("last_name");
	private final By emailAddressTextbox = By.id("email_address");
	private final By phoneTypeDropDown = By.xpath("//select[contains(@data-testid,'phone_numbers')]");
	private final By phoneTextbox = By.xpath("//input[contains(@data-testid,'phone_numbers')]");
	private final By dateOfBirthCalendar = By.xpath("//button[contains(@data-testid,'date_of_birth-input')]");

	private final By leadPostcodeTextbox = By.id("address.postcode");
	private final By searchAddressButton = By.xpath("//button[contains(@data-testid,'address.postcode')]");
	private final By postCodeErrorMsg = By.xpath("//p[@data-testid='address.postcode-error-message']");
	private final By enterManuallyButton = By.xpath("//button[@data-testid='enter_manually-button']");
	private final By addressDropdown = By.id("address_address_select");

	private final By lineOneTextbox = By.id("address.line_one");
	private final By lineTwoTextbox = By.id("address.line_two");
	private final By cityTextbox = By.id("address.city");
	private final By countyTextbox = By.id("address.county");

	private final By createLeadButton = By.xpath("//button[@data-testid='create_lead-button']");
	private final By cancelButton = By.xpath("//button[@data-testid='cancel-button']");

	public AddLeadPage(WebDriver driver) {
		super(driver);
		datePopup = new DatePopup(driver);
	}

    /*********************************************************************************
	 '  Function Name:    isAddLeadPageDisplayed
	 '  Purpose:          This function returns Add Lead page that it is DISPLAYED or NOT
	 '  Returns:		  true if all elements of Add Lead page is displayed, otherwise false
	 '  Updated History:
    /*********************************************************************************/
	public boolean isAddLeadPageDisplayed() {
		waitForVisibilityOfElementLocated(addLeadPageHeading);
		return (isElementDisplayed(leadTypeDropDown) &&
				isElementDisplayed(leadSourceDropDown) &&
				isElementDisplayed(genderAtBirthDropDown) &&
				isElementDisplayed(titleDropDown) &&
				isElementDisplayed(firstNameTextbox) &&
				isElementDisplayed(lastNameTextbox) &&
				isElementDisplayed(emailAddressTextbox) &&
				isElementDisplayed(phoneTypeDropDown) &&
				isElementDisplayed(phoneTextbox) &&
				isElementDisplayed(dateOfBirthCalendar) &&
				isElementDisplayed(createLeadButton) &&
				isElementDisplayed(cancelButton));
	}

	/*********************************************************************************
	 '  Function Name:    selectLeadType
	 '  Purpose:		Select lead's type in Type dropdown list
	 '  Params:			leadType - Lead's type
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage selectLeadType(String leadType){
		selectDropdownOption(leadTypeDropDown, leadType);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    selectLeadSource
	 '  Purpose:		Select lead's source in Source dropdown list
	 '  Params:			leadSource - Lead's source
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage selectLeadSource(String leadSource){
		selectDropdownOption(leadSourceDropDown, leadSource);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    selectGenderAtBirth
	 '  Purpose:		Select lead's gender at birth in Gender at birth dropdown list
	 '  Params:			genderAtBirth - Lead's gender at birth
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage selectGenderAtBirth(String genderAtBirth){
		selectDropdownOption(genderAtBirthDropDown, genderAtBirth);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    selectTitle
	 '  Purpose:		Select lead's title in Title dropdown list
	 '  Params:			title - Lead's title
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage selectTitle(String title){
		selectDropdownOption(titleDropDown, title);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterFirstName
	 '  Purpose:		enter lead's first name in First name textbox
	 '  Params:			firstName - Lead's first name
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage enterFirstName(String firstName){
		clearAndSendKeys(firstNameTextbox, firstName);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterLastName
	 '  Purpose:		enter lead's last name in Last name textbox
	 '  Params:			lastname - Lead's last name
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage enterLastName(String lastName){
		clearAndSendKeys(lastNameTextbox, lastName);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterEmailAddress
	 '  Purpose:		enter lead's email address in Email address textbox
	 '  Params:			emailAddress - Lead's email address
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage enterEmailAddress(String emailAddress) throws Exception{
		clearAndSendKeys(emailAddressTextbox, emailAddress);
		if(!EmailPhoneFormatUtils.isEmailValid(emailAddress)){
			throw new Exception("Email address is invalid!");
		}
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterPhoneNumbers
	 '  Purpose:		enter lead's phone number in Phone number textbox
	 '  Params:			phoneNumbers - Lead's phone numbers
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage enterPhoneNumbers(String phoneNumbers)throws Exception{
		clearAndSendKeys(phoneTextbox, phoneNumbers);
		if(!EmailPhoneFormatUtils.isPhoneValid(phoneNumbers)){
			throw new Exception("Phone number is not UK phone format. Number should be in either of the following UK formats 07876413245 or +447876413245");
		}
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    selectDateOfBirth
	 '  Purpose:		Select lead's date of birth in Date of Birth calendar
	 '  Params: 		date - Lead's date of birth
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage selectDateOfBirth(String date){
		click(dateOfBirthCalendar);
		datePopup.selectDate(date);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickOnCreateLeadButton
	 '  Purpose:		  click on Create Lead Button at the bottom of page
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage clickOnCreateLeadButton(){
		click(createLeadButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterLeadPostcode
	 '  Purpose:		  Enter lead's postcode in Postcode textbox
	 '  Params:			  postcode - lead's postcode
	 '  Updated History:
	/*********************************************************************************/
	public AddLeadPage enterLeadPostcode(String postcode) {
		clearAndSendKeys(leadPostcodeTextbox, postcode);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickSearchAddressButton
	 '  Purpose:		  click on Search icon next to postcode textbox
	 '  Updated History:
	/*********************************************************************************/
	public AddLeadPage clickSearchAddressButton(){
		click(searchAddressButton);
		ExpectedCondition<Boolean> addressDropdownDisplayedAfterClick = arg0 -> {
			try {
				click(searchAddressButton);
				return isElementDisplayed(addressDropdown, 1000);
			} catch (StaleElementReferenceException stale) {
				return false;
			}
		};
		wait.until(addressDropdownDisplayedAfterClick);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    selectFirstAddressInAddressDropdownList
	 '  Purpose:		  Select first address in Address dropdown list
	 '  Updated History:
	/*********************************************************************************/
	public AddLeadPage selectFirstAddressInAddressDropdownList(){
		selectDropdownOption(addressDropdown, 1);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterPostcodeAndSelectAutoAddress
	 '  Purpose:		  enter payer's postcode,search address automatically and select first address in dropdown list
	 '  Params:           postcode - lead's postcode
	 '  Updated History:
	/*********************************************************************************/
	public AddLeadPage enterPostcodeAndSelectAutoAddress(String postcode) {
		enterLeadPostcode(postcode);
		waitForAttributeOfElementToBe(leadPostcodeTextbox,"value",postcode);       //wait for postcode finish inputted
		clickSearchAddressButton();
		selectFirstAddressInAddressDropdownList();
		waitForAttributeOfElementNotToBe(lineOneTextbox,"value","");    //wait for required fields not blank
		waitForAttributeOfElementNotToBe(cityTextbox,"value","");       //wait for required fields not blank
		waitForAttributeOfElementNotToBe(countyTextbox,"value","");     //wait for required fields not blank
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterValuesIntoAllRequiredFields
	 '  Purpose:		  enter all values in all required fields on Add Lead page
	 '  Params:			  leadData - lead data create new lead
	 '  Updated History:
    /*********************************************************************************/
	public AddLeadPage enterValuesIntoAllRequiredFields(Leads leadData) throws Exception{
		selectLeadType(leadData.getLeadType());
		selectLeadSource(leadData.getLeadSource());
		selectGenderAtBirth(leadData.getLeadGenderAtBirth());
		selectTitle(leadData.getLeadTitle());
		enterFirstName(leadData.getLeadFirstName());
		enterLastName(leadData.getLeadLastName());
		enterEmailAddress(leadData.getLeadEmailAddress());
		enterPhoneNumbers(leadData.getLeadPhoneNumber());
		selectDateOfBirth(leadData.getLeadDateOfBirth());
		enterPostcodeAndSelectAutoAddress("WD17 2QY");
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterValuesIntoAllRequiredFields
	 '  Purpose:		  enter all values in all required fields on Add Lead page
	 '  Params:			  clientJourneyData - primary member data of client journey for create lead
	 					  context - test context shared with client journey's data
	 '  Updated History:
	/*********************************************************************************/
	public AddLeadPage enterValuesIntoAllRequiredFields(TestContext context,ClientJourney clientJourneyData) throws Exception{
		selectLeadType(clientJourneyData.getPrimaryLeadType());
		selectLeadSource(clientJourneyData.getPrimaryLeadSource());
		selectGenderAtBirth(clientJourneyData.getPrimaryGenderAtBirth());
		selectTitle(clientJourneyData.getPrimaryTitle());
		enterFirstName(context.clientJourneyContext.getPrimaryFirstName());
		enterLastName(context.clientJourneyContext.getPrimaryLastName());
		enterEmailAddress(context.clientJourneyContext.getPrimaryEmailAddress());
		enterPhoneNumbers(clientJourneyData.getPrimaryPhoneNumber());
		selectDateOfBirth(clientJourneyData.getPrimaryDateOfBirth());
		enterPostcodeAndSelectAutoAddress(clientJourneyData.getPostcode());
		return this;
	}
}
