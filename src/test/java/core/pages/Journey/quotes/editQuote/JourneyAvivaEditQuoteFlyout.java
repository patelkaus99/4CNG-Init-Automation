package core.pages.Journey.quotes.editQuote;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class JourneyAvivaEditQuoteFlyout extends BasePage {
    private ToggleButton toggleButton;

    private String productNameLabelXpathLocator = "//h2[@data-testid='heading_2-h2' and text()='%s']";
    private String toggleButtonOfExcessXpathLocator = "//div[@data-testid='options.Excess-toggle-options']";
    private final By excessDropdown = By.id("options.Excess");
    private String toggleButtonOfOutpatientLimitXpathLocator = "//div[@data-testid='options.Outpatient_Limit-toggle-options']";
    private String toggleButtonOfHospitalOptionXpathLocator = "//div[@data-testid='options.Hospital_Option-toggle-options']";
    private final By hospitalOptionDropdown = By.id("options.Hospital_Option");
    private String toggleButtonOfDentalAndOpticalXpathLocator = "//div[@data-testid='options.Dental_and_Optical-toggle-options']";
    private String toggleButtonOfPsychiatricXpathLocator = "//div[@data-testid='options.Psychiatric-toggle-options']";
    private String toggleButtonOfProtectedNCDXpathLocator = "//div[@data-testid='options.Protected_NCD-toggle-options']";
    private String toggleButtonOfGPReferredServicesXpathLocator = "//div[@data-testid='options.GP_Referred_Services-toggle-options']";
    private String toggleButtonOfSixWeekOptionXpathLocator = "//div[@data-testid='options.Six_Week_Option-toggle-options']";

    public JourneyAvivaEditQuoteFlyout(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcessToggle
     '  Purpose:          Select option of Excess toggle
     '  Param:            excess - Excess (No/£100/£200)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfExcessToggle(String excess){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfExcessXpathLocator));
        switch(excess){
            case "No":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'no')]"));
                break;
            case "£100":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'_100')]"));
                break;
            case "£200":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'_200')]"));
                break;
            case "£500":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'_500')]"));
                break;
            default:
                throw new NoSuchElementException("This Excess toggle button NOT have " + excess + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcess
     '  Purpose:          Select excess in Excess dropdown list
     '  Param:            excess - Excess (No/£100/£200/£500/£1000/£3000/£5000)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfExcess(String excess){
        waitForVisibilityOfElementLocated(excessDropdown);
        selectDropdownOption(excessDropdown, excess);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientLimitToggle
     '  Purpose:          Select option of Outpatient Limit toggle
     '  Param:            outpatientLimit - Outpatient Limit (None/£500/£1000/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfOutpatientLimitToggle(String outpatientLimit){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfOutpatientLimitXpathLocator));
        switch(outpatientLimit){
            case "None":
                click(By.xpath(toggleButtonOfOutpatientLimitXpathLocator + "/button[contains(@data-testid,'none')]"));
                break;
            case "£500":
                click(By.xpath(toggleButtonOfOutpatientLimitXpathLocator + "/button[contains(@data-testid,'_500')]"));
                break;
            case "£1000":
                click(By.xpath(toggleButtonOfOutpatientLimitXpathLocator + "/button[contains(@data-testid,'_1000')]"));
                break;
            case "Full":
                click(By.xpath(toggleButtonOfOutpatientLimitXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This Outpatient limit toggle button NOT have " + outpatientLimit + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHospitalOptionToggle
     '  Purpose:          Select option of Hospital Option toggle
     '  Param:            hospitalOption - Hospital option (Key/Extended/Expert Select/Trust)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfHospitalOptionToggle(String hospitalOption){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfHospitalOptionXpathLocator));
        switch(hospitalOption.toLowerCase()){
            case "key":
                click(By.xpath(toggleButtonOfHospitalOptionXpathLocator + "/button[contains(@data-testid,'key')]"));
                break;
            case "extended":
                click(By.xpath(toggleButtonOfHospitalOptionXpathLocator + "/button[contains(@data-testid,'extended')]"));
                break;
            case "expert select":
                click(By.xpath(toggleButtonOfHospitalOptionXpathLocator + "/button[contains(@data-testid,'expert_select')]"));
                break;
            case "trust":
                click(By.xpath(toggleButtonOfHospitalOptionXpathLocator + "/button[contains(@data-testid,'trust')]"));
                break;
            default:
                throw new NoSuchElementException("This Hospital option toggle button NOT have " + hospitalOption + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHospitalOption
     '  Purpose:          Select option of Hospital Option dropdown list
     '  Param:            hospitalOption - Hospital option (Key/Extended/Expert Select/Signature/Trust)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfHospitalOption(String hospitalOption){
        waitForVisibilityOfElementLocated(hospitalOptionDropdown);
        selectDropdownOption(hospitalOptionDropdown,hospitalOption);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDentalAndOpticalToggle
     '  Purpose:          Select option None/Full of Dental and Optical Toggle
     '  Param:            option - None/Full
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfDentalAndOpticalToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfDentalAndOpticalXpathLocator));
        switch(option.toLowerCase()){
            case "none":
                click(By.xpath(toggleButtonOfDentalAndOpticalXpathLocator + "/button[contains(@data-testid,'none')]"));
                break;
            case "full":
                click(By.xpath(toggleButtonOfDentalAndOpticalXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This Dental & Optical toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPsychiatricToggle
     '  Purpose:          Select option Yes/No of Psychiatric Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfPsychiatricToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfPsychiatricXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPsychiatricXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfProtectedNCDToggle
     '  Purpose:          Select option Yes/No of Protected NCD Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfProtectedNCDToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfProtectedNCDXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfProtectedNCDXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfGPReferredServicesToggle
     '  Purpose:          Select option None/Full of GP Referred Services Toggle
     '  Param:            option - None/Full
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfGPReferredServicesToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfGPReferredServicesXpathLocator));
        switch(option.toLowerCase()){
            case "none":
                click(By.xpath(toggleButtonOfGPReferredServicesXpathLocator + "/button[contains(@data-testid,'none')]"));
                break;
            case "full":
                click(By.xpath(toggleButtonOfGPReferredServicesXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This GP Referred Services toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSixWeekOptionToggle
     '  Purpose:          Select option Yes/No of Six Week Option Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaEditQuoteFlyout selectOptionOfSixWeekOptionToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfSixWeekOptionXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSixWeekOptionXpathLocator, option);
        return this;
    }
}
