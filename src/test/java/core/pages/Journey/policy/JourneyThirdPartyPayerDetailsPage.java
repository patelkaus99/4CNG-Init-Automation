package core.pages.Journey.policy;

import core.context.TestContext;
import core.domainobjects.journey.ClientJourney;
import core.pages.BasePage;
import core.pages.generic.DatePopup;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class JourneyThirdPartyPayerDetailsPage extends BasePage {
    private DatePopup datePopup;

    private final By thirdPartyPayerDetailsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and contains(text(),'Third party payer details')]");

    private final By payerCompanyNameTextbox = By.id("company_name");
    private final By payerFirstNameTextbox = By.id("first_name");
    private final By payerLastNameTextbox = By.id("last_name");
    private final By payerMiddleNameTextbox = By.id("middle_names");
    private final By payerDateOfBirthCarlendar = By.xpath("//button[contains(@data-testid,'date_of_birth-input')]");
    private final By payerGenderAtBirth = By.id("gender_at_birth");
    private final By payerTitle = By.id("title");
    private final By payerPhoneNumber = By.id("phone");
    private final By payerEmailAddressTextbox = By.id("email_address");

    private final By payerPostcodeTextbox = By.id("address.postcode");
    private final By searchAddressButton = By.xpath("//button[contains(@data-testid,'address.postcode')]");
    private final By postCodeErrorMsg = By.xpath("//p[@data-testid='address.postcode-error-message']");
    private final By enterManuallyButton = By.xpath("//button[@data-testid='enter_manually-button']");
    private final By addressDropdown = By.id("address_address_select");

    private final By lineOneTextbox = By.id("address.line_one");
    private final By lineTwoTextbox = By.id("address.line_two");
    private final By cityTextbox = By.id("address.city");
    private final By countyTextbox = By.id("address.county");

    public JourneyThirdPartyPayerDetailsPage(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isJourneyThirdPartyPayerDetailsPageDisplayed
     '  Purpose:          This function returns Third party payer details page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Third party payer details page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isThirdPartyPayerDetailsPageDisplayed() {
        waitForVisibilityOfElementLocated(thirdPartyPayerDetailsPageHeading);
        return (isElementDisplayed(payerFirstNameTextbox) &&
                isElementDisplayed(payerLastNameTextbox) &&
                isElementDisplayed(payerMiddleNameTextbox) &&
                isElementDisplayed(payerDateOfBirthCarlendar) &&
                isElementDisplayed(payerGenderAtBirth) &&
                isElementDisplayed(payerTitle) &&
                isElementDisplayed(payerPhoneNumber) &&
                isElementDisplayed(payerEmailAddressTextbox) &&
                isElementDisplayed(payerPostcodeTextbox));
    }

    /*********************************************************************************
     '  Function Name:    enterCompanyName
     '  Purpose:		  enter payer's company name in Company name textbox
     '  Params:			  companyName - Payer's company name
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterCompanyName(String companyName){
        clearAndSendKeys(payerCompanyNameTextbox, companyName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterFirstName
     '  Purpose:		  enter payer's first name in First name textbox
     '  Params:			  firstName - Payer's first name
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterFirstName(String firstName){
        clearAndSendKeys(payerFirstNameTextbox, firstName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterMiddleName
     '  Purpose:		  enter payer's middle name in Middle name textbox
     '  Params:			  middleName - Payer's middle name
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterMiddleName(String middleName){
        clearAndSendKeys(payerMiddleNameTextbox, middleName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterLastName
     '  Purpose:		  enter payer's last name in Last name textbox
     '  Params:			  lastname - Payer's last name
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterLastName(String lastName){
        clearAndSendKeys(payerLastNameTextbox, lastName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfBirth
     '  Purpose:		  Select payer's date of birth in Date of Birth calendar
     '  Params: 		  date - Payer's date of birth
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage selectDateOfBirth(String date){
        click(payerDateOfBirthCarlendar);
        datePopup.selectDate(date);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectGenderAtBirth
     '  Purpose:		  Select payer's gender at birth in Gender at birth dropdown list
     '  Params:			  genderAtBirth - Payer's gender at birth
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage selectGenderAtBirth(String genderAtBirth){
        selectDropdownOption(payerGenderAtBirth, genderAtBirth);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectTitle
     '  Purpose:		  Select payer's title in Title dropdown list
     '  Params:			  title - Payer's title
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage selectTitle(String title){
        selectDropdownOption(payerTitle, title);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPhoneNumber
     '  Purpose:		  enter payer's phone number in Phone number textbox
     '  Params:			  phoneNumber - Payer's phone number
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterPhoneNumber(String phoneNumber){
        clearAndSendKeys(payerPhoneNumber, phoneNumber);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterEmailAddress
     '  Purpose:		  enter payer's email address in Email address textbox
     '  Params:			  emailAddress - Payer's email address
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterEmailAddress(String emailAddress){
        clearAndSendKeys(payerEmailAddressTextbox, emailAddress);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPayerPostcode
     '  Purpose:		  Enter payer's postcode in Postcode textbox
     '  Params:			  postcode - payer's postcode
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterPayerPostcode(String postcode) {
        clearAndSendKeys(payerPostcodeTextbox, postcode);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSearchAddressButton
     '  Purpose:		  click on Search icon next to postcode textbox
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage clickSearchAddressButton(){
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
    public JourneyThirdPartyPayerDetailsPage selectFirstAddressInAddressDropdownList(){
        selectDropdownOption(addressDropdown, 1);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPostcodeAndSelectAutoAddress
     '  Purpose:		  enter payer's postcode,search address automatically and select first address in dropdown list
     '  Params:           postcode - payer's postcode
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterPostcodeAndSelectAutoAddress(String postcode) {
        enterPayerPostcode(postcode);
        waitForAttributeOfElementToBe(payerPostcodeTextbox,"value",postcode);       //wait for postcode finish inputted
        //sleep(500);
        clickSearchAddressButton();
        selectFirstAddressInAddressDropdownList();
        waitForAttributeOfElementNotToBe(lineOneTextbox,"value","");    //wait for required fields not blank
        waitForAttributeOfElementNotToBe(cityTextbox,"value","");       //wait for required fields not blank
        waitForAttributeOfElementNotToBe(countyTextbox,"value","");     //wait for required fields not blank
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAllRequiredDataForPayer
     '  Purpose:		  enter all payer's information in all required fields
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerDetailsPage enterAllRequiredDataForPayer(TestContext context){
        ClientJourney data = context.getClientJourney();
        if (context.getClientJourney().getPaymentDetail().get("payerAccountType").equalsIgnoreCase("company")){
            enterCompanyName(data.getPaymentDetail().get("payerCompany"));
        }
        enterFirstName(data.getPaymentDetail().get("payerFirstName"));
        enterMiddleName(data.getPaymentDetail().get("payerMiddleNames"));
        enterLastName(data.getPaymentDetail().get("payerLastName"));
        selectDateOfBirth(data.getPaymentDetail().get("payerDateOfBirth"));
        selectGenderAtBirth(data.getPaymentDetail().get("payerGenderAtBirth"));
        selectTitle(data.getPaymentDetail().get("payerTitle"));
        enterPhoneNumber(data.getPaymentDetail().get("payerPhoneNumber"));
        enterEmailAddress(data.getPaymentDetail().get("payerEmailAddress"));
        enterPostcodeAndSelectAutoAddress(data.getPaymentDetail().get("payerPostcode"));
        return this;
    }
}
