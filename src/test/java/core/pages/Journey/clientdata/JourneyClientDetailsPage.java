package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.domainobjects.journey.ClientJourney;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.EmailPhoneFormatUtils;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.List;

public class JourneyClientDetailsPage extends BasePage {
    private ToggleButton toggleButton;

    private final By clientDetailsTabPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Client details']");

    private final By clientEmailAddressTextbox = By.id("client.email_address");
    private final By clientFirstNameTextbox = By.id("client.first_name");
    private final By clientMiddleNameTextbox = By.id("client.middle_names");
    private final By clientLastNameTextbox = By.id("client.last_name");
    private final By clientDateOfBirthCarlendar = By.id("client.date_of_birth");
    private final By clientGenderAtBirth = By.id("client.gender_at_birth");
    private final By clientTitleDropdown = By.id("client.title");
    private final By clientOccupationDropdown = By.id("client.occupation");
    private final By clientOccupationHelperTextIcon = By.xpath("//*[@data-testid='client_occupation-helper_text-icon']");
    private final By clientPrimaryPhoneNumberTextbox = By.id("phone_numbers.0.number");
    private final By addNewPhoneNumberButton = By.xpath("//button[@data-testid='phone_numbers_add_new-button']");
    private final By newPhoneNumberTypeDropdown = By.xpath("(//select[contains(@id,'phone_numbers') and contains(@id,'type')])[last()]");
    private final By newPhoneNumberTextbox = By.xpath("(//input[contains(@id,'phone_numbers') and contains(@id,'number')])[last()]");
    private final By cancelNewPhoneNumberButton = By.xpath("(//div[contains(@data-testid,'phone_numbers-cancel')])[last()]");

    private final By clientPostcodeTextbox = By.id("address.postcode");
    private final By searchAddressButton = By.xpath("//button[contains(@data-testid,'address.postcode')]");
    private final By postCodeErrorMsg = By.xpath("//p[@data-testid='address.postcode-error-message']");
    private final By enterManuallyButton = By.xpath("//button[@data-testid='enter_manually-button']");
    private final By addressDropdown = By.id("address_address_select");
    private final By lineOneTextbox = By.id("address.line_one");
    private final By lineTwoTextbox = By.id("address.line_two");
    private final By cityTextbox = By.id("address.city");
    private final By countyTextbox = By.id("address.county");

    private String toggleButtonOfPermanentUkResidentLocator = "//div[contains(@data-testid,'uk_resident-toggle-option')]";
    private String toggleButtonOfCoveredWithGPRegisterLocator = "//div[contains(@data-testid,'gp_and_access_to_medical_records-toggle-option')]";
    private String toggleButtonOfPmiRequiredOrVisaLocator = "//div[contains(@data-testid,'fulfil_reqs_or_visa-toggle-option')]";
    private String toggleButtonOfTobaccoProductsLocator = "//div[contains(@data-testid,'tobacco_products_within_last_2_years-toggle-option')]";
    private String toggleButtonOfParticipatingInSportLocator = "//div[contains(@data-testid,'participating_in_sport-toggle-option')]";
    private final By questionCoveredWithGPRegisterHelperTextIcon = By.xpath("//*[contains(@data-testid,'a_gp_and_access_to_medical_records-helper_text-icon')]");

    private final By confirmationModalPopup = By.xpath("(//div[contains(@data-testid,'confirmation_modal-modal-wrapper')])[last()]");
    private final By confirmationModalConfirmButton = By.xpath("(//button[contains(@data-testid,'confirmation_modal_confirm-button')])[last()]");
    private final By confirmationModalCancelButton = By.xpath("(//button[contains(@data-testid,'confirmation_modal_cancel-button')])[last()]");

    private final By helperTextHeader = By.xpath("//div[@data-testid='modal-modal-header']");
    private final By helperTextBody = By.xpath("//div[@data-testid='modal-modal-body']");
    private final By closeHelperTextButton = By.xpath("//button[@data-testid='modal-modal-close']");

    public JourneyClientDetailsPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPMIJourneyClientDetailsPageDisplayed
     '  Purpose:          This function returns Client details page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Client details page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientDetailsPageDisplayed() {
        waitForVisibilityOfElementLocated(clientDetailsTabPageHeading);
        return (isElementDisplayed(clientEmailAddressTextbox) &&
                isElementDisplayed(clientFirstNameTextbox) &&
                isElementDisplayed(clientMiddleNameTextbox) &&
                isElementDisplayed(clientLastNameTextbox) &&
                isElementDisplayed(clientDateOfBirthCarlendar) &&
                isElementDisplayed(clientGenderAtBirth) &&
                isElementDisplayed(clientTitleDropdown) &&
                isElementDisplayed(clientOccupationDropdown) &&
                isElementDisplayed(clientPrimaryPhoneNumberTextbox) &&
                isElementDisplayed(clientPostcodeTextbox) &&
                isElementDisplayed(By.xpath(toggleButtonOfPermanentUkResidentLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfCoveredWithGPRegisterLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfPmiRequiredOrVisaLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfTobaccoProductsLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfParticipatingInSportLocator)));
    }

    /*********************************************************************************
     '  Function Name:    enterClientMiddleNames
     '  Purpose:		  Enter client's middle names in Middle Names textbox
     '  Params:			  middleNames - client's middleNames
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage enterClientMiddleNames(String middleNames) {
        clearAndSendKeys(clientMiddleNameTextbox, middleNames);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOccupation
     '  Purpose:		  Select Client's occupation in Occupation dropdown list
     '  Params:			  occupation - client's occupation
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectOccupation(String occupation){
        selectDropdownOption(clientOccupationDropdown, occupation);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOccupationHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Occupation Dropdown
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickOccupationHelperTextIcon(){
        click(clientOccupationHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddNewPhoneNumberButton
     '  Purpose:		  click on Add new phone number Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickAddNewPhoneNumberButton(){
        click(addNewPhoneNumberButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectNewPhoneNumberType
     '  Purpose:		  Select new phone number type in Phone number type dropdown list
     '  Params:			  phoneNumberType - new phone number's type (Mobile/Home/Work/Reception/Other)
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectNewPhoneNumberType(String phoneNumberType){
        selectDropdownOption(newPhoneNumberTypeDropdown, phoneNumberType);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterNewPhoneNumber
     '  Purpose:		  Enter client's new phone number in Phone number textbox
     '  Params:			  phoneNumber - client's new phone number
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage enterNewPhoneNumber(String phoneNumber) {
        clearAndSendKeys(newPhoneNumberTextbox, phoneNumber);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterClientPostcode
     '  Purpose:		  Enter client's postcode in Postcode textbox
     '  Params:			  postcode - client's postcode
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage enterClientPostcode(String postcode) {
        clearAndSendKeys(clientPostcodeTextbox, postcode);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSearchAddressButton
     '  Purpose:		  click on Search icon next to postcode textbox
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickSearchAddressButton(){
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
    public JourneyClientDetailsPage selectFirstAddressInAddressDropdownList(){
        selectDropdownOption(addressDropdown, 1);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPermanentUkResidentQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Permanent Uk Resident Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectOptionOfPermanentUkResidentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPermanentUkResidentLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCoveredWithGPRegisterQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Covered With A GP Register Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectOptionOfCoveredWithGPRegisterQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCoveredWithGPRegisterLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCoveredWithGPRegisterHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Covered with GP register question
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickCoveredWithGPRegisterHelperTextIcon(){
        click(questionCoveredWithGPRegisterHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPmiRequiredOrVisaQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Pmi Required Or Visa Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectOptionOfPmiRequiredOrVisaQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPmiRequiredOrVisaLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTobaccoProductsQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Tobacco Products Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectOptionOfTobaccoProductsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTobaccoProductsLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNoButtonOfPaymentForParticipatingInSportQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Payment For Participating In Sport Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage selectOptionOfParticipatingInSportQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfParticipatingInSportLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickConfirmButtonOnConfirmationModal
     '  Purpose:		  click on Confirm button in the bottom of confirmation modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickConfirmButtonOnConfirmationModal(){
        waitForVisibilityOfElementLocated(confirmationModalPopup);
        click(confirmationModalConfirmButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCancelButtonOnConfirmationModal
     '  Purpose:		  click on Cancel button in the bottom of confirmation modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickCancelButtonOnConfirmationModal(){
        waitForVisibilityOfElementLocated(confirmationModalPopup);
        click(confirmationModalCancelButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getHelperTextHeader
     '  Purpose:		  get header of helper text displayed on Helper text popup
     '  Returns:          String of header ofhelper text
     '  Updated History:
    /*********************************************************************************/
    public String getHelperTextHeader(){
        return getElementText(helperTextHeader);
    }

    /*********************************************************************************
     '  Function Name:    getHelperText
     '  Purpose:		  get helper text displayed on Helper text popup
     '  Returns:          String of helper text
     '  Updated History:
    /*********************************************************************************/
    public String getHelperTextBody(){
        return getElementText(helperTextBody);
    }

    /*********************************************************************************
     '  Function Name:    clickCloseHelperTextPopup
     '  Purpose:		  click on 'X' icon on Helper text popup
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage clickCloseHelperTextPopup(){
        click(closeHelperTextButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addNewOtherPhoneNumbers
     '  Purpose:		  select client's new phone number type and enter new other phone number
     '  Params:           phoneNumberType - Type of phone number
                          phoneNumber - client's phoneNumber
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage addNewOtherPhoneNumbers( String phoneNumberType, String phoneNumber) {
        clickAddNewPhoneNumberButton();
        selectNewPhoneNumberType(phoneNumberType);
        enterNewPhoneNumber(phoneNumber);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPostcodeAndSelectAutoAddress
     '  Purpose:		  enter client's postcode,search address automatically and select first address in dropdown list
     '  Params:           postcode - client's postcode
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage enterPostcodeAndSelectAutoAddress(String postcode) {
        enterClientPostcode(postcode);
        waitForAttributeOfElementToBe(clientPostcodeTextbox,"value",postcode);       //wait for postcode finish inputted
        clickSearchAddressButton();
        selectFirstAddressInAddressDropdownList();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterOtherPhoneNumbers
     '  Purpose:		  add client's other phone number
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage enterOtherPhoneNumbers(TestContext context) throws Exception{
        ClientJourney data = context.getClientJourney();
        if(!data.getPrimaryMobilePhoneNumbers().isEmpty()){
            List<String> phoneNumbersList = StringArrayUtils.convertStringToArrayList(data.getPrimaryMobilePhoneNumbers(),",");
            for (String phoneNumbers:phoneNumbersList) {
                addNewOtherPhoneNumbers("Mobile",phoneNumbers);
                if(!EmailPhoneFormatUtils.isPhoneValid(phoneNumbers)){
                    throw new Exception("Phone number is not UK phone format. Number should be in either of the following UK formats 07876413245 or +447876413245");
                }
            }
        }
        if(!data.getPrimaryHomePhoneNumbers().isEmpty()){
            List<String> phoneNumbersList = StringArrayUtils.convertStringToArrayList(data.getPrimaryHomePhoneNumbers(),",");
            for (String phoneNumbers:phoneNumbersList) {
                addNewOtherPhoneNumbers("Home",phoneNumbers);
                if(!EmailPhoneFormatUtils.isPhoneValid(phoneNumbers)){
                    throw new Exception("Phone number is not UK phone format. Number should be in either of the following UK formats 07876413245 or +447876413245");
                }
            }
        }
        if(!data.getPrimaryWorkPhoneNumbers().isEmpty()){
            List<String> phoneNumbersList = StringArrayUtils.convertStringToArrayList(data.getPrimaryWorkPhoneNumbers(),",");
            for (String phoneNumbers:phoneNumbersList) {
                addNewOtherPhoneNumbers("Work",phoneNumbers);
                if(!EmailPhoneFormatUtils.isPhoneValid(phoneNumbers)){
                    throw new Exception("Phone number is not UK phone format. Number should be in either of the following UK formats 07876413245 or +447876413245");
                }
            }
        }
        if(!data.getPrimaryReceptionPhoneNumbers().isEmpty()){
            List<String> phoneNumbersList = StringArrayUtils.convertStringToArrayList(data.getPrimaryReceptionPhoneNumbers(),",");
            for (String phoneNumbers:phoneNumbersList) {
                addNewOtherPhoneNumbers("Reception",phoneNumbers);
                if(!EmailPhoneFormatUtils.isPhoneValid(phoneNumbers)){
                    throw new Exception("Phone number is not UK phone format. Number should be in either of the following UK formats 07876413245 or +447876413245");
                }
            }
        }
        if(!data.getPrimaryOtherPhoneNumbers().isEmpty()){
            List<String> phoneNumbersList = StringArrayUtils.convertStringToArrayList(data.getPrimaryOtherPhoneNumbers(),",");
            for (String phoneNumbers:phoneNumbersList) {
                addNewOtherPhoneNumbers("Other",phoneNumbers);
                if(!EmailPhoneFormatUtils.isPhoneValid(phoneNumbers)){
                    throw new Exception("Phone number is not UK phone format. Number should be in either of the following UK formats 07876413245 or +447876413245");
                }
            }
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPostcodeAndSelectAutoAddress
     '  Purpose:		  enter client's postcode,search address automatically and select first address in dropdown list
     '  Params:           context - test context shared with client journey's data
                          listProductHasActiveAgencyCodeAssigned  - List String of all product's active agency code that be assigned to user
     '  Updated History:
    /*********************************************************************************/
    public JourneyClientDetailsPage enterPostcodeAddressAndAnswerAllQuestion(TestContext context) {
        ClientJourney data = context.getClientJourney();
        if(getElementAttributeValue(clientPostcodeTextbox).equals("")){
            enterPostcodeAndSelectAutoAddress(data.getPostcode());
        }
        selectOptionOfPermanentUkResidentQuestion(data.getPrimaryOtherQuestionUKResident());
        selectOptionOfCoveredWithGPRegisterQuestion(data.getPrimaryOtherQuestionGPRegister());
        selectOptionOfPmiRequiredOrVisaQuestion(data.getPrimaryOtherQuestionVisaApplication());
        selectOptionOfTobaccoProductsQuestion(data.getPrimaryOtherQuestionTobaccoProduct());
        selectOptionOfParticipatingInSportQuestion(data.getPrimaryOtherQuestionSportParticipating());
        if (data.getPrimaryOtherQuestionSportParticipating().equalsIgnoreCase("yes")){  //if answer of question - Sport participating is Yes: -> click Confirm on confirmation modal
            clickConfirmButtonOnConfirmationModal();
        }
        sleep(1000);
        return this;
    }

}
