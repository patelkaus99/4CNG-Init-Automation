package core.pages.Journey.quotes.editQuote;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class JourneyBupaEditQuoteFlyout extends BasePage {
    private ToggleButton toggleButton;

    private String productNameLabelXpathLocator = "//h2[@data-testid='heading_2-h2' and text()='%s']";
    private final By excessDropdown = By.id("options.Excess");
    private final By outpatientCoverDropdown = By.id("options.Out-patient_Cover");
    private final By hospitalNetworkDropdown = By.id("options.Hospital_Network");
    private String toggleButtonOfOutpatientCoverXpathLocator = "//div[@data-testid='options.Out-patient_Cover-toggle-options']";
    private String toggleButtonOfDentalXpathLocator = "//div[@data-testid='options.Dental-toggle-options']";
    private String toggleButtonOfCancerXpathLocator = "//div[@data-testid='options.Cancer-toggle-options']";
    private String toggleButtonOfGuidedCareXpathLocator = "//div[@data-testid='options.Guided_Care-toggle-options']";
    public JourneyBupaEditQuoteFlyout(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcess
     '  Purpose:          Select excess in Excess dropdown list
     '  Param:            excess - Excess (£0/£100/£150/£200/£250/£500/£1000/£2000)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfExcess(String excess){
        waitForVisibilityOfElementLocated(excessDropdown);
        selectDropdownOption(excessDropdown, excess);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientCover
     '  Purpose:          Select out-patient cover of Out-patient Cover dropdown list
     '  Param:            outpatient - Out-patient Cover (Limited/£500/£750/£1000/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfOutpatientCover(String outpatient){
        waitForVisibilityOfElementLocated(outpatientCoverDropdown);
        selectDropdownOption(outpatientCoverDropdown,outpatient);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientCoverToggle
     '  Purpose:          Select option of Out-patient Cover Toggle
     '  Param:            option - Out-patient Cover (£500/£750/£1000/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfOutpatientCoverToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfOutpatientCoverXpathLocator));
        switch(option){
            case "£500":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'_500')]"));
                break;
            case "£750":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'_750')]"));
                break;
            case "£1000":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'_1000')]"));
                break;
            case "Full":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This Out-patient Cover toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHospitalNetwork
     '  Purpose:          Select option of Hospital Network dropdown list
     '  Param:            hospitalNetwork - Hospital network option (Essential/Extended/Extended & Central London)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfHospitalNetwork(String hospitalNetwork){
        waitForVisibilityOfElementLocated(hospitalNetworkDropdown);
        selectDropdownOption(hospitalNetworkDropdown,hospitalNetwork);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDentalToggle
     '  Purpose:          Select option of Dental Toggle
     '  Param:            option - Dental option (No/Dental 20)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfDentalToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfDentalXpathLocator));
        switch(option.toLowerCase()){
            case "no":
                click(By.xpath(toggleButtonOfDentalXpathLocator + "/button[contains(@data-testid,'no')]"));
                break;
            case "dental 20":
                click(By.xpath(toggleButtonOfDentalXpathLocator + "/button[contains(@data-testid,'dental_20')]"));
                break;
            default:
                throw new NoSuchElementException("This Dental toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCancerToggle
     '  Purpose:          Select option of Cancer Toggle
     '  Param:            option - Cancer option (No/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfCancerToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfCancerXpathLocator));
        switch(option.toLowerCase()){
            case "no":
                click(By.xpath(toggleButtonOfCancerXpathLocator + "/button[contains(@data-testid,'no')]"));
                break;
            case "full":
                click(By.xpath(toggleButtonOfCancerXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This Cancer toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfGuidedCareToggle
     '  Purpose:          Select option Yes/No of Guided Care Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaEditQuoteFlyout selectOptionOfGuidedCareToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfGuidedCareXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfGuidedCareXpathLocator, option);
        return this;
    }
}
