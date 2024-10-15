package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.pages.generic.ToggleButton;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyCurrentPolicyPage extends BasePage {
    private final DatePopup datePopup;
    private final ToggleButton toggleButton;

    private final By currentPolicyPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Current policy']");

    private String toggleButtonOfClientHasCurrentPolicyLocator = "//div[@data-testid='cp_current_policy-toggle-options']";
    private final By currentPolicyHelperTextIcon = By.xpath("//*[@data-testid='cp_current_policy-helper_text-icon']");

    private final By complianceNoteBox = By.xpath("//h4[text()='Compliance note']/parent::div[@data-testid='compliance-wrapper']");
    private final By currentPolicyDetailsHelperTextIcon = By.xpath("//*[@data-testid='heading_3-helper_text-icon']");
    private final By underwritingTypeHelperText = By.xpath("//div[@type='info' and @data-testid='compliance-wrapper']");
    private final By underwritingTypeDropDown = By.id("cp_underwriting");
    private String toggleButtonOfCompanyGroupPolicyLocator = "//div[@data-testid='cp_company_or_group_policy-toggle-options']";
    private String toggleButtonOfUnderwrittenInUKLocator = "//div[@data-testid='cp_underwritten_in_uk-toggle-options']";
    private final By renewalDateCalendar = By.xpath("//button[contains(@data-testid,'cp_renewal_date-input')]");
    private final By currentMonthlyCostTextbox = By.id("cp_monthly_cost");
    private final By currentExcessTextbox = By.id("cp_excess");
    private final By currentInsurerDropDown = By.id("cp_current_insurer");
    private final By currentProductDropdown = By.id("cp_current_product");

    private final By currentProductVariantDropdown = By.id("cp_current_product_variant");
    private final By currentHospitalListDropdown = By.id("cp_current_hospital_variant");

    public JourneyCurrentPolicyPage(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isCurrentPolicyPageDisplayed
     '  Purpose:          This function returns Current Policy page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Current Policy page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCurrentPolicyPageDisplayed() {
        waitForVisibilityOfElementLocated(currentPolicyPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfClientHasCurrentPolicyLocator)));
    }

    /*********************************************************************************
     '  Function Name:    clickOnYesButtonOfClientHasCurrentPolicyQuestion
     '  Purpose:          Select option Yes/No of Client Has Current Policy Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectOptionOfOfClientHasCurrentPolicyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientHasCurrentPolicyLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCurrentPolicyHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Does the client have a current policy in place? Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage clickCurrentPolicyHelperTextIcon(){
        click(currentPolicyHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getComplianceNoteText
     '  Purpose:		  get Compliance Note text displayed on Current policy page
     '  Returns:          String of Compliance Note text
     '  Updated History:
    /*********************************************************************************/
    public String getComplianceNoteText(){
        return getElementText(complianceNoteBox);
    }

    /*********************************************************************************
     '  Function Name:    clickCurrentPolicyDetailsHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Current policy details title
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage clickCurrentPolicyDetailsHelperTextIcon(){
        click(currentPolicyDetailsHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingTypeHelperText
     '  Purpose:		  get Underwriting Type helper text displayed on Current policy option page
     '  Returns:          String of Underwriting Type helper text
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingTypeHelperText(){
        return getElementText(complianceNoteBox);
    }

    /*********************************************************************************
     '  Function Name:    selectUnderwritingTypeProvider
     '  Purpose:		Select Current Underwriting Type in Current underwriting type dropdown list
     '  Params:			currentUnderwritingType - Current Underwriting type
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectUnderwritingTypeProvider(String currentUnderwritingType){
        selectDropdownOption(underwritingTypeDropDown, currentUnderwritingType);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOfCompanyGroupPolicyQuestion
     '  Purpose:          Select option Yes/No of Company/Group Policy Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectOptionOfOfCompanyGroupPolicyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCompanyGroupPolicyLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectRenewalDate
     '  Purpose:		  Select Renewal date of existing policy in Renewal date calendar
     '  Params: 		  renewalDate - Renewal date of existing policy
                          (String types: "Future", "Current", "Past")
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectRenewalDate(String renewalDate) throws Exception{
        click(renewalDateCalendar);
        if(renewalDate.equalsIgnoreCase("future")){
            datePopup.selectDate(DateTimeUtils.getStringTargetDate(DATE_FORMAT, 2));
        } else if(renewalDate.equalsIgnoreCase("current")){
            datePopup.selectDate(DateTimeUtils.getStringCurrentDate(DATE_FORMAT));
        } else if(renewalDate.equalsIgnoreCase("past")){
            datePopup.selectDate(DateTimeUtils.getStringTargetDate(DATE_FORMAT, -2));
        } else {
            throw new Exception("Please set Renewal Date as Future/Current/Past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnderwrittenInUKQuestion
     '  Purpose:          Select option Yes/No of Current Policy Underwritten In UK Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectOptionOfUnderwrittenInUKQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfUnderwrittenInUKLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterCurrentMonthlyCost
     '  Purpose:		  enter Current policy's monthly cost in Current Monthly Cost textbox
     '  Params:			  currentMonthlyCost - Current policy's monthly cost (£)
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage enterCurrentMonthlyCost(int currentMonthlyCost){
        clearAndSendKeys(currentMonthlyCostTextbox, String.valueOf(currentMonthlyCost));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterCurrentMonthlyCost
     '  Purpose:		  enter Current policy's excess in Current Excess textbox
     '  Params:			  currentExcess - Current policy's excess (£)
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage enterCurrentExcess(int currentExcess){
        if (isElementDisplayed(currentExcessTextbox, 500)){
        clearAndSendKeys(currentExcessTextbox, String.valueOf(currentExcess));}
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCurrentInsurerProvider
     '  Purpose:		  Select provider of current insurer in Current insurer dropdown list
     '  Params:			  provider - Current insurer's provider
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectCurrentInsurerProvider(String provider){
        selectDropdownOption(currentInsurerDropDown, provider);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCurrentProduct
     '  Purpose:		  select Name of current product (if known) in Current product dropdown list
     '  Params:			  currentProductName - Current product's name
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectCurrentProduct(String currentProductName){
        selectDropdownOption(currentProductDropdown, currentProductName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCurrentVariant
     '  Purpose:		  select Name of current product variant in Current Product Variant dropdown list
     '  Params:			  currentProductVariant - Current product variant
     '  Updated History:
     /*********************************************************************************/
    public JourneyCurrentPolicyPage selectCurrentVariant(String currentProductVariant){
        selectDropdownOption(currentProductVariantDropdown, currentProductVariant);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCurrentHospitalList
     '  Purpose:		  select Name of current hospital list in Current Hospital List dropdown list
     '  Params:			  currentHospitalList - Current product's hospital list
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage selectCurrentHospitalList(String currentHospitalList){
        selectDropdownOption(currentHospitalListDropdown, currentHospitalList);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterValuesIntoAllRequiredFields
     '  Purpose:		  enter all current policy's information in all required fields on Current Policy page
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyPage enterValuesIntoAllRequiredFields(TestContext context) throws Exception{
        HashMap<String, String> currentPolicyData = context.getClientJourney().getCurrentPolicy();
        selectOptionOfOfCompanyGroupPolicyQuestion(currentPolicyData.get("groupCompanyPolicy"));
        selectOptionOfUnderwrittenInUKQuestion("Yes");
        scrollToBottomOfPage();
        selectRenewalDate(currentPolicyData.get("renewalDate"));
        selectOptionOfUnderwrittenInUKQuestion("Yes");
        enterCurrentMonthlyCost(Integer.parseInt(currentPolicyData.get("currentMonthlyCost")));
        enterCurrentExcess(Integer.parseInt(currentPolicyData.get("currentExcess")));
        selectCurrentInsurerProvider(currentPolicyData.get("currentInsurerProvider"));
        if (!currentPolicyData.get("currentInsurerProvider").equalsIgnoreCase("other")){
            selectCurrentProduct(currentPolicyData.get("currentProduct"));
            selectCurrentVariant(currentPolicyData.get("currentProductVariant"));
            selectCurrentHospitalList(currentPolicyData.get("currentHospitalList"));
        }
        return this;
    }
}
