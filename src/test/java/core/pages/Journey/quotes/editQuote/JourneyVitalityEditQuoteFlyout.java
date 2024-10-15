package core.pages.Journey.quotes.editQuote;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class JourneyVitalityEditQuoteFlyout extends BasePage {
    private ToggleButton toggleButton;

    private String productNameLabelXpathLocator = "//h2[@data-testid='heading_2-h2' and text()='%s']";
    private final By excessDropdown = By.id("options.Excess");
    private final By outpatientCoverDropdown = By.id("options.Out-patient_Cover");
    private String toggleButtonOfHospitalListXpathLocator = "//div[@data-testid='options.Hospital_List-toggle-options']";
    private String toggleButtonOfExcessTypeXpathLocator = "//div[@data-testid='options.Excess_Type-toggle-options']";
    private String toggleButtonOfOutpatientFullDiagnosticsXpathLocator = "//div[@data-testid='options.Out-patient_Full_Diagnostics-toggle-options']";
    private String toggleButtonOfTherapiesXpathLocator = "//div[@data-testid='options.Therapies-toggle-options']";
    private String toggleButtonOfMentalHealthXpathLocator = "//div[@data-testid='options.Mental_Health-toggle-options']";
    private String toggleButtonOfOpticalDentalAudiologicalXpathLocator = "//div[@data-testid='options.Optical,_Dental_&_Audiological-toggle-options']";
    private String toggleButtonOfWorldwideTravelXpathLocator = "//div[@data-testid='options.Worldwide_Travel-toggle-options']";

    public JourneyVitalityEditQuoteFlyout(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcess
     '  Purpose:          Select excess in Excess dropdown list
     '  Param:            excess - Excess (£0/£100/£250/£500/£1000)
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfExcess(String excess){
        waitForVisibilityOfElementLocated(excessDropdown);
        selectDropdownOption(excessDropdown, excess);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientCover
     '  Purpose:          Select out-patient cover of Out-patient Cover dropdown list
     '  Param:            outpatient - Out-patient Cover (Nil/£500/£750/£1000/£1250/£1500/Full Cover)
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfOutpatientCover(String outpatient){
        waitForVisibilityOfElementLocated(outpatientCoverDropdown);
        selectDropdownOption(outpatientCoverDropdown,outpatient);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHospitalListToggle
     '  Purpose:          Select option of Hospital List toggle
     '  Param:            hospitalList - Hospital list option (Countrywide/London Care/Consultant Select)
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfHospitalListToggle(String hospitalList){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfHospitalListXpathLocator));
        switch(hospitalList.toLowerCase()){
            case "countrywide":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'countrywide')]"));
                break;
            case "london care":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'london_care')]"));
                break;
            case "consultant select":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'consultant_select')]"));
                break;
            default:
                throw new NoSuchElementException("This Hospital list toggle button NOT have " + hospitalList + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcessTypeToggle
     '  Purpose:          Select option of Excess Type toggle
     '  Param:            excessType - Excess Type option (Excess per Policy Year/Excess per Claim)
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfExcessTypeToggle(String excessType){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfExcessTypeXpathLocator));
        switch(excessType.toLowerCase()){
            case "excess per policy year":
                click(By.xpath(toggleButtonOfExcessTypeXpathLocator + "/button[contains(@data-testid,'excess_per_policy_year')]"));
                break;
            case "excess per claim":
                click(By.xpath(toggleButtonOfExcessTypeXpathLocator + "/button[contains(@data-testid,'excess_per_claim')]"));
                break;
            default:
                throw new NoSuchElementException("This Excess Type toggle button NOT have " + excessType + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientFullDiagnosticsToggle
     '  Purpose:          Select option Yes/No of Out-patient Full Diagnostics Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfOutpatientFullDiagnosticsToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfOutpatientFullDiagnosticsXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfOutpatientFullDiagnosticsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTherapiesToggle
     '  Purpose:          Select option Yes/No of Therapies Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfTherapiesToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfTherapiesXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTherapiesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMentalHealthToggle
     '  Purpose:          Select option Yes/No of Mental Health Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfMentalHealthToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfMentalHealthXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMentalHealthXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOpticalDentalAudiologicalToggle
     '  Purpose:          Select option Yes/No of Optical, Dental & Audiological Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfOpticalDentalAudiologicalToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfOpticalDentalAudiologicalXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfOpticalDentalAudiologicalXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfWorldwideTravelToggle
     '  Purpose:          Select option Yes/No of Worldwide Travel Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyVitalityEditQuoteFlyout selectOptionOfWorldwideTravelToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfWorldwideTravelXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfWorldwideTravelXpathLocator, option);
        return this;
    }
}
