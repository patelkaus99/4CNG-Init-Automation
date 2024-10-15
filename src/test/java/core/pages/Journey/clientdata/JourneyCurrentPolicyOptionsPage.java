package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

public class JourneyCurrentPolicyOptionsPage extends BasePage {
    private final ToggleButton toggleButton;

    private final By currentPolicyOptionsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Current policy options']");

    private final By underwritingTypeDropDown = By.id("cp_underwriting");
    private final By underwritingTypeHelperTextIcon = By.xpath("//*[@data-testid='cp_underwriting-helper_text-icon']");
    private final By excessDropDown = By.id("cp_excess");
    private final By outpatientTreatmentDropDown = By.id("cp_outpatient");
    private final By outpatientDiagnosticsDropDown = By.id("cp_outpatient_diagnostics");
    private final By therapiesDropDown = By.id("cp_therapies");
    private final By dentalOpticalDropDown = By.id("cp_dental_and_optical");
    private final By cancerCoverDropDown = By.id("cp_cancer_cover");
    private final By travelCoverDropDown = By.id("cp_travel_cover");
    private final By privateGPDropDown = By.id("cp_private_gp");
    private final By hospitalListDropDown = By.id("cp_hospital_list");

    private String toggleButtonOfPaymentFrequencyLocator = "//div[@data-testid='cp_payment_frequency-toggle-options']";
    private String toggleButtonOfExcessTypeLocator = "//div[@data-testid='cp_excess_type-toggle-options']";
    private String toggleButtonOfMentalHealthLocator = "//div[@data-testid='cp_mental_health-toggle-options']";
    private String toggleButtonOfProtectedNoClaimsLocator = "//div[@data-testid='cp_protected_no_claims-toggle-options']";
    private String toggleButtonOf6WeekOptionLocator = "//div[@data-testid='cp_six_week-toggle-options']";
    private String toggleButtonOfExtendedCoverLocator = "//div[@data-testid='cp_extended_cover-toggle-options']";


    public JourneyCurrentPolicyOptionsPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isCurrentPolicyOptionsPageDisplayed
     '  Purpose:          This function returns Current Policy Options page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Current Policy Options page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCurrentPolicyOptionsPageDisplayed() {
        waitForVisibilityOfElementLocated(currentPolicyOptionsPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfPaymentFrequencyLocator)) &&
                isElementDisplayed(underwritingTypeDropDown) &&
                isElementDisplayed(excessDropDown) &&
                isElementDisplayed(By.xpath(toggleButtonOfExcessTypeLocator)) &&
                isElementDisplayed(outpatientTreatmentDropDown) &&
                isElementDisplayed(outpatientDiagnosticsDropDown) &&
                isElementDisplayed(therapiesDropDown) &&
                isElementDisplayed(By.xpath(toggleButtonOfMentalHealthLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfProtectedNoClaimsLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOf6WeekOptionLocator)) &&
                isElementDisplayed(dentalOpticalDropDown) &&
                isElementDisplayed(cancerCoverDropDown) &&
                isElementDisplayed(travelCoverDropDown) &&
                isElementDisplayed(privateGPDropDown) &&
                isElementDisplayed(By.xpath(toggleButtonOfExtendedCoverLocator)) &&
                isElementDisplayed(hospitalListDropDown));
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPaymentFrequency
     '  Purpose:          Select option Monthly/ Yearly/ Don't know/ Other of Payment Frequency Question
     '  Param:            option - Monthly/ Yearly/ Don't know/ Other
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOptionOfPaymentFrequency(String option){
        toggleButton.selectOptionOfMonthlyYearlyDontKnowOtherToggleButton(toggleButtonOfPaymentFrequencyLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectUnderwritingTypeProvider
     '  Purpose:		Select provider of current insurer in Current insurer dropdown list
     '  Params:			currentUnderwritingType - Current Underwriting type
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectUnderwritingTypeProvider(String currentUnderwritingType){
        selectDropdownOption(underwritingTypeDropDown, currentUnderwritingType);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickUnderwritingTypeHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Underwriting type title
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage clickUnderwritingTypeHelperTextIcon(){
        click(underwritingTypeHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectExcess
     '  Purpose:		Select current excess in Excess dropdown list
     '  Params:			excess - Current excess
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectExcess(String excess){
        selectDropdownOption(excessDropDown, excess);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcessType
     '  Purpose:          Select option Don't know/ PerClaim/ PerYear/ Other of Excess Type Question
     '  Param:            option - Don't know/ PerClaim/ PerYear/ Other
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOptionOfExcessType(String option){
        toggleButton.selectOptionOfDontKnowPerClaimPerYearOtherToggleButton(toggleButtonOfExcessTypeLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOutpatientTreatment
     '  Purpose:		Select current outpatient treatment in Outpatient Treatment dropdown list
     '  Params:			outpatientTreatment - Current Outpatient Treatment
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOutpatientTreatment(String outpatientTreatment){
        selectDropdownOption(outpatientTreatmentDropDown, outpatientTreatment);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOutpatientDiagnostics
     '  Purpose:		Select current outpatient diagnostics in Outpatient Diagnostics dropdown list
     '  Params:			outpatientDiagnostics - Current Outpatient Diagnostics
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOutpatientDiagnostics(String outpatientDiagnostics){
        selectDropdownOption(outpatientDiagnosticsDropDown, outpatientDiagnostics);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectTherapies
     '  Purpose:		Select current therapies in therapies dropdown list
     '  Params:			therapies - Current therapies
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectTherapies(String therapies){
        selectDropdownOption(therapiesDropDown, therapies);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMentalHealth
     '  Purpose:          Select option Don't know/Yes/No/Other of Mental Health Question
     '  Param:            option - Don't know/Yes/No/Other
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOptionOfMentalHealth(String option){
        toggleButton.selectOptionOfDontKnowYesNoOtherToggleButton(toggleButtonOfMentalHealthLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfProtectedNoClaims
     '  Purpose:          Select option Don't know/Yes/No/Other of Protected No Claims Question
     '  Param:            option - Don't know/Yes/No/Other
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOptionOfProtectedNoClaims(String option){
        toggleButton.selectOptionOfDontKnowYesNoOtherToggleButton(toggleButtonOfProtectedNoClaimsLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOf6WeekOption
     '  Purpose:          Select option Don't know/Yes/No/Other of 6 Week Option Question
     '  Param:            option - Don't know/Yes/No/Other
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOptionOf6WeekOption(String option){
        toggleButton.selectOptionOfDontKnowYesNoOtherToggleButton(toggleButtonOf6WeekOptionLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDentalAndOptical
     '  Purpose:		Select current dental and optical in Dental and Optical dropdown list
     '  Params:			dentalOptical - Current dental and optical
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectDentalAndOptical(String dentalOptical){
        selectDropdownOption(dentalOpticalDropDown, dentalOptical);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCancerCover
     '  Purpose:		Select current cancer cover in Cancer Cover dropdown list
     '  Params:			cancerCover - Current cancer cover
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectCancerCover(String cancerCover){
        selectDropdownOption(cancerCoverDropDown, cancerCover);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectTravelCover
     '  Purpose:		Select current travel cover in Travel Cover dropdown list
     '  Params:			travelCover - Current travel cover
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectTravelCover(String travelCover){
        selectDropdownOption(travelCoverDropDown, travelCover);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectPrivateGP
     '  Purpose:		Select current private GP in Private GP dropdown list
     '  Params:			privateGP - Current private GP
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectPrivateGP(String privateGP){
        selectDropdownOption(privateGPDropDown, privateGP);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExtendedCover
     '  Purpose:          Select option Don't know/Yes/No/Other of Extended Cover Question
     '  Param:            option - Don't know/Yes/No/Other
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectOptionOfExtendedCover(String option){
        toggleButton.selectOptionOfDontKnowYesNoOtherToggleButton(toggleButtonOfExtendedCoverLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectHospitalList
     '  Purpose:		Select current hospital in Hospital List dropdown list
     '  Params:			hospital - Current hospital
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage selectHospitalList (String hospital){
        selectDropdownOption(hospitalListDropDown, hospital);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterValuesIntoAllRequiredFields
     '  Purpose:		  enter all current policy's information in all required fields on Current Policy Options page
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyCurrentPolicyOptionsPage enterValuesIntoAllRequiredFields(TestContext context){
        HashMap<String, String> currentPolicyData = context.getClientJourney().getCurrentPolicy();
        selectOptionOfPaymentFrequency(currentPolicyData.get("paymentFrequency"));
        selectUnderwritingTypeProvider(currentPolicyData.get("underwritingType"));
        selectExcess(currentPolicyData.get("excess"));
        selectOptionOfExcessType(currentPolicyData.get("excessType"));
        selectOutpatientTreatment(currentPolicyData.get("outpatientTreatment"));
        selectOutpatientDiagnostics(currentPolicyData.get("outpatientDiagnostics"));
        selectTherapies(currentPolicyData.get("therapies"));
        selectOptionOfMentalHealth(currentPolicyData.get("mentalHealth"));
        selectOptionOfProtectedNoClaims(currentPolicyData.get("protectedNoClaims"));
        selectOptionOf6WeekOption(currentPolicyData.get("sixWeekOption"));
        selectDentalAndOptical(currentPolicyData.get("dentalOptical"));
        selectCancerCover(currentPolicyData.get("cancerCover"));
        selectTravelCover(currentPolicyData.get("travelCover"));
        selectPrivateGP(currentPolicyData.get("privateGP"));
        selectOptionOfExtendedCover(currentPolicyData.get("extendedCover"));
        selectHospitalList(currentPolicyData.get("hospitalList"));
        return this;
    }
}