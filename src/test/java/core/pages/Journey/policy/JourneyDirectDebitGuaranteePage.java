package core.pages.Journey.policy;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyDirectDebitGuaranteePage extends BasePage {
    DatePopup datePopup;

    private final By directDebitGuaranteePageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Direct debit guarantee']");
    private final By directDebitGuaranteeIntroducedText = By.xpath("//ul[@data-testid='list-list_wrapper']");
    private final By directDebitGuaranteeComplianceNote = By.xpath("//h4[text()='Compliance note']/parent::div[@data-testid='compliance-wrapper']");

    private final By nameOnAccountTextbox = By.id("name_on_account");
    private final By accountNumberTextbox = By.id("account_number_hydrated_input");
    private final By sortCodeTexbox = By.id("sort_code_hydrated_input");
    private final By searchBankAddressButton = By.xpath("//button[@data-testid='sort_code-input-trailing_icon']");

    private final By declarationAgreedByTextbox = By.id("exeter_direct_debit.declaration_agreed_by");
    private final By declarationAgreedAtCalendar = By.xpath("//button[contains(@data-testid,'exeter_direct_debit.declaration_agreed_at-input')]");
    private final By preferredPaymentDayTextbox = By.id("exeter_direct_debit.preferred_payment_day");

    private final By bankNameTextbox = By.id("bank_address.name");
    private final By bankLineOneTextbox = By.id("bank_address.line_one");
    private final By bankLineTwoTextbox = By.id("bank_address.line_two");
    private final By bankCityTextbox = By.id("bank_address.city");
    private final By bankPostcodesTexbox = By.id("bank_address.postcode");

    public JourneyDirectDebitGuaranteePage(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isDirectDebitGuaranteePageDisplayed
     '  Purpose:          This function returns Direct Debit Guarantee page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Direct Debit Guarantee page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDirectDebitGuaranteePageDisplayed(TestContext context) {
        waitForVisibilityOfElementLocated(directDebitGuaranteePageHeading);
        if(context.clientJourneyContext.getProvider().equalsIgnoreCase("The Exeter")){
            return (isElementDisplayed(declarationAgreedByTextbox) &&
                    isElementDisplayed(declarationAgreedAtCalendar) &&
                    isElementDisplayed(preferredPaymentDayTextbox) &&
                    isElementDisplayed(nameOnAccountTextbox) &&
                    isElementDisplayed(accountNumberTextbox) &&
                    isElementDisplayed(sortCodeTexbox) &&
                    isElementDisplayed(searchBankAddressButton));
        } else {
            return (isElementDisplayed(nameOnAccountTextbox) &&
                    isElementDisplayed(accountNumberTextbox) &&
                    isElementDisplayed(sortCodeTexbox) &&
                    isElementDisplayed(searchBankAddressButton));
        }
    }

    /*********************************************************************************
     '  Function Name:    getDirectDebitGuaranteeIntroducedText
     '  Purpose:		  get introduced text displayed on Direct debit guarantee page
     '  Returns:          String of Direct debit guarantee introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getDirectDebitGuaranteeIntroducedText() {
        return getElementText(directDebitGuaranteeIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    getComplianceNote
     '  Purpose:		  get Compliance Note displayed on Direct debit guarantee page
     '  Returns:          String of Compliance Note text
     '  Updated History:
    /*********************************************************************************/
    public String getComplianceNote(){
        return getElementText(directDebitGuaranteeComplianceNote);
    }

    /*********************************************************************************
     '  Function Name:    enterDeclarationAgreedBy
     '  Purpose:		  Enter name of who agree debit declaration in Direct Debit Declaration Agreed By textbox
     '  Params:			  name - name of who agree debit declaration
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage enterDeclarationAgreedBy(String name) {
        clearAndSendKeys(declarationAgreedByTextbox, name);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDeclarationAgreeDate
     '  Purpose:		  Select declaration agree date with current date of the Direct debit account in Declaration Agree At calendar
     '  Params: 		  declarationAgreedDate - Declaration agree date of the Direct debit account
                          (String types: "Future", "Current", "Past)
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage selectDeclarationAgreeDate(String declarationAgreedDate){
        click(declarationAgreedAtCalendar);
        if(declarationAgreedDate.equalsIgnoreCase("future")){
            datePopup.selectDate(DateTimeUtils.getStringTargetDate(DATE_FORMAT, 2));
        } else if(declarationAgreedDate.equalsIgnoreCase("current")){
            datePopup.selectDate(DateTimeUtils.getStringCurrentDate(DATE_FORMAT));
        } else if(declarationAgreedDate.equalsIgnoreCase("past")){
            datePopup.selectDate(DateTimeUtils.getStringTargetDate(DATE_FORMAT, -2));
        } else {
            throw new NotFoundException("Please set Declaration Agree Date as Future, Current or Past date.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPreferredPaymentDay
     '  Purpose:		  Enter Preferred payment day in Preferred Payment Day textbox
     '  Params:			  name - name on debit account
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage enterPreferredPaymentDay(String day) {
        clearAndSendKeys(preferredPaymentDayTextbox, day);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterNameOnAccount
     '  Purpose:		  Enter name on debit account in Name on Account textbox
     '  Params:			  name - name on debit account
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage enterNameOnAccount(String name) {
        clearAndSendKeys(nameOnAccountTextbox, name);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterNameOnAccount
     '  Purpose:		  Enter account's number in Account number textbox
     '  Params:			  accountNumber - account's number
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage enterAccountNumber(String accountNumber) {
        clearAndSendKeys(accountNumberTextbox, accountNumber);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterClientPostcode
     '  Purpose:		  Enter account's sort code in Sort code textbox
     '  Params:			  sortCode - account's sort code
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage enterSortCode(String sortCode) {
        clearAndSendKeys(sortCodeTexbox, sortCode);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSearchBankAddressButton
     '  Purpose:		  click on Search icon next to Sort code texbox
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage clickSearchBankAddressButton(){
        click(searchBankAddressButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterBankAccountAndSelectAutoBankAddress
     '  Purpose:		  enter debit account's details and search address of bank automatically
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyDirectDebitGuaranteePage enterDebitAccountAndSelectAutoBankAddress(TestContext context) {
        HashMap<String, String> debitDetail = context.getClientJourney().getDirectDebitGuaranteeDetail();
        if (context.clientJourneyContext.getProvider().equalsIgnoreCase("The Exeter")){
            enterDeclarationAgreedBy(debitDetail.get("declarationAgreedBy"));
            selectDeclarationAgreeDate(debitDetail.get("declarationAgreeDate"));
            enterPreferredPaymentDay(debitDetail.get("preferredPaymentDay"));
        }
        enterNameOnAccount(debitDetail.get("nameOnAccount"));
        enterAccountNumber(debitDetail.get("accountNumber"));
        enterSortCode(debitDetail.get("sortCode"));
        clickSearchBankAddressButton();
        waitForAttributeOfElementNotToBe(bankNameTextbox,"value","");       //wait for required fields not blank
        waitForAttributeOfElementNotToBe(bankLineOneTextbox,"value","");    //wait for required fields not blank
        waitForAttributeOfElementNotToBe(bankCityTextbox,"value","");       //wait for required fields not blank
        waitForAttributeOfElementNotToBe(bankPostcodesTexbox,"value","");   //wait for required fields not blank
        return this;
    }
}
