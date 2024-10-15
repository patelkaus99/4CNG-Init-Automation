package core.pages.Registration;

import core.context.TestContext;
import core.domainobjects.Registration;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationCompanyAddressPage extends BasePage {

	private final By postCodeTextbox = By.id("address.postcode");
	private final By searchButton = By.xpath("//button[contains(@data-testid,'address')]");
	private final By postCodeErrorMsg = By.xpath("//p[@data-testid='address.postcode-error-message']");
	private final By enterManuallyButton = By.xpath("//button[@data-testid='enter_manually-button']");

	private final By backButton = By.xpath("//button[@data-testid='company-address-back-button']");
	private final By nextButton = By.xpath("//button[@type='submit']");

	private final By addressDropdown = By.id("address_address_select");
	private final By lineOneTextbox = By.id("address.line_one");
	private final By lineTwoTextbox = By.id("address.line_two");
	private final By cityTextbox = By.id("address.city");
	private final By countyTextbox = By.id("address.county");

	public RegistrationCompanyAddressPage(WebDriver driver) {
		super(driver);
	}

	/*********************************************************************************
	 '  Function Name:    enterPostcode
	 '  Purpose:		  Enter company's postcode in Postcode textbox
	 '  Params:			  postcode - company's postcode
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage enterPostcode(String postcode) {
		clearAndSendKeys(postCodeTextbox, postcode);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickSearchButton
	 '  Purpose:		  click on Search icon
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage clickSearchButton(){
		click(searchButton);
		if (isElementDisplayed(postCodeErrorMsg, 100)){
			sleep(500);
			click(searchButton);
		}
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickEnterManuallyButton
	 '  Purpose:		  click on Enter Manually Button next to Postcode textbox
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage clickEnterManuallyButton(){
		click(enterManuallyButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    isAddressDropdownListDisplayed
	 '  Purpose:          verify that Address dropdown list is DISPLAYED or NOT
	 '  Returns:		  true if Address dropdown list is displayed, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isAddressDropdownListDisplayed(){
		waitForVisibilityOfElementLocated(addressDropdown);
		return isElementDisplayed(addressDropdown);
	}

	/*********************************************************************************
	 '  Function Name:    isAllAddressDetailFieldsDisplayed
	 '  Purpose:          verify that all Address Detail fields are DISPLAYED or NOT
	 '  Returns:		  true if all Address Detail fields are displayed, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isAllAddressDetailFieldsDisplayed(){
		waitForVisibilityOfElementLocated(lineOneTextbox);
		return (isElementDisplayed(lineOneTextbox)&&
				isElementDisplayed(lineTwoTextbox)&&
				isElementDisplayed(cityTextbox)&&
				isElementDisplayed(countyTextbox));
	}

	/*********************************************************************************
	 '  Function Name:    selectFirstAddressInAddressDropdownList
	 '  Purpose:		  Select first address in Address dropdown list
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage selectFirstAddressInAddressDropdownList(){
		selectDropdownOption(addressDropdown, 1);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterLineOne
	 '  Purpose:		  Enter address line 1 in Line 1 textbox
	 '  Params:			  address - address line 1
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage enterLineOne(String address){
		clearAndSendKeys(lineOneTextbox, address);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterLineTwo
	 '  Purpose:		  Enter address line 2 in Line 2 textbox
	 '  Params:			  address - address line 2
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage enterLineTwo(String address){
		clearAndSendKeys(lineTwoTextbox, address);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterCity
	 '  Purpose:		  Enter company's city in City textbox
	 '  Params:			  city - company's city
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage enterCity(String city){
		clearAndSendKeys(cityTextbox, city);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterCounty
	 '  Purpose:		  Enter company's county in County textbox
	 '  Params:			  county - company's county
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage enterCounty(String county){
		clearAndSendKeys(countyTextbox, county);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickNextButton
	 '  Purpose:		  click on Next Button at the bottom of page
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage clickNextButton(){
		click(nextButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    enterValuesInAllRequiredFieldsAndClickNextButton
	 '  Purpose:		  enter all register's company address in all required fields on Registration Company Address page and click Next button
	 '  Params:			  context - test context shared with lead's data
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationCompanyAddressPage enterValuesInAllRequiredFieldsAndClickNextButton(TestContext context) {
		Registration data = context.registrationsData;
		enterPostcode(data.getRegisPostcode());
		clickSearchButton();
		selectFirstAddressInAddressDropdownList();
		waitForAttributeOfElementNotToBe(lineOneTextbox,"value","");    //wait for required fields not blank
		waitForAttributeOfElementNotToBe(cityTextbox,"value","");       //wait for required fields not blank
		waitForAttributeOfElementNotToBe(countyTextbox,"value","");     //wait for required fields not blank
		clickNextButton();
		return this;
	}
}
