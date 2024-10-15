package core.pages.Journey.quotes.editQuote;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class JourneyExeterEditQuoteFlyout extends BasePage {
    private ToggleButton toggleButton;

    private String productNameLabelXpathLocator = "//h2[@data-testid='heading_2-h2' and text()='%s']";
    private final By excessDropdown = By.id("options.Excess");
    private String toggleButtonOfOutpatientXpathLocator = "//div[@data-testid='options.Out-Patient-toggle-options']";
    private String toggleButtonOfHospitalListXpathLocator = "//div[@data-testid='options.Hospital_List-toggle-options']";
    private String toggleButtonOfUnlimitedOutpatientXpathLocator = "//div[@data-testid='options.Unlimited_Out-Patient_Diagnostics-toggle-options']";
    private String toggleButtonOfTherapiesCoverXpathLocator = "//div[@data-testid='options.Therapies_Cover-toggle-options']";
    private String toggleButtonOfMentalHealthXpathLocator = "//div[@data-testid='options.Mental_Health-toggle-options']";
    private String toggleButtonOfNCDRequestedXpathLocator = "//div[@data-testid='options.NCD_Requested-toggle-options']";
    private String toggleButtonOfProtectedNCDXpathLocator = "//div[@data-testid='options.Protected_NCD-toggle-options']";

    public JourneyExeterEditQuoteFlyout(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcess
     '  Purpose:          Select excess in Excess dropdown list
     '  Param:            excess - Excess (None/£100/£250/£500/£1000/£3000/£5000)
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfExcess(String excess){
        waitForVisibilityOfElementLocated(excessDropdown);
        selectDropdownOption(excessDropdown, excess);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientToggle
     '  Purpose:          Select option of Outpatient toggle
     '  Param:            outpatientLimit - Outpatient (None/£500/£1000/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfOutpatientToggle(String outpatientLimit){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfOutpatientXpathLocator));
        switch(outpatientLimit){
            case "None":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'none')]"));
                break;
            case "£500":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'_500')]"));
                break;
            case "£1000":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'_1000')]"));
                break;
            case "Full":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This Out-Patient toggle button NOT have " + outpatientLimit + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHospitalListToggle
     '  Purpose:          Select option of Hospital List toggle
     '  Param:            hospitalList - Hospital list option (Essential/Standard/Extended)
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfHospitalListToggle(String hospitalList){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfHospitalListXpathLocator));
        switch(hospitalList.toLowerCase()){
            case "essential":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'essential')]"));
                break;
            case "extended":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'extended')]"));
                break;
            case "standard":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'standard')]"));
                break;
            default:
                throw new NoSuchElementException("This Hospital list toggle button NOT have " + hospitalList + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnlimitedOutpatientDiagnosticsToggle
     '  Purpose:          Select option of Unlimited Out-Patient Diagnostics toggle
     '  Param:            unlimitedOutpatient - Unlimited Out-Patient Diagnostics option (No Cover/Unlimited)
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfUnlimitedOutpatientDiagnosticsToggle(String unlimitedOutpatient){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfUnlimitedOutpatientXpathLocator));
        switch(unlimitedOutpatient.toLowerCase()){
            case "no cover":
                click(By.xpath(toggleButtonOfUnlimitedOutpatientXpathLocator + "/button[contains(@data-testid,'no_cover')]"));
                break;
            case "unlimited":
                click(By.xpath(toggleButtonOfUnlimitedOutpatientXpathLocator + "/button[contains(@data-testid,'unlimited')]"));
                break;
            default:
                throw new NoSuchElementException("This Unlimited Out-Patient Diagnostics toggle button NOT have " + unlimitedOutpatient + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTherapies CoverToggle
     '  Purpose:          Select option of Therapies Cover toggle
     '  Param:            therapiesCover - Therapies Cover option (None/£500/£1000/Unlimited)
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfTherapiesCoverToggle(String therapiesCover){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfTherapiesCoverXpathLocator));
        switch(therapiesCover){
            case "None":
                click(By.xpath(toggleButtonOfTherapiesCoverXpathLocator + "/button[contains(@data-testid,'none')]"));
                break;
            case "£500":
                click(By.xpath(toggleButtonOfTherapiesCoverXpathLocator + "/button[contains(@data-testid,'_500')]"));
                break;
            case "£1000":
                click(By.xpath(toggleButtonOfTherapiesCoverXpathLocator + "/button[contains(@data-testid,'_1000')]"));
                break;
            case "Unlimited":
                click(By.xpath(toggleButtonOfTherapiesCoverXpathLocator + "/button[contains(@data-testid,'unlimited')]"));
                break;
            default:
                throw new NoSuchElementException("This Therapies Cover toggle button NOT have " + therapiesCover + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMentalHealthToggle
     '  Purpose:          Select option Yes/No of Mental Health Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfMentalHealthToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfMentalHealthXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMentalHealthXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfNCDRequestedToggle
     '  Purpose:          Select option Yes/No of NCD Requested Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfNCDRequestedToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfNCDRequestedXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfNCDRequestedXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfProtectedNCDToggle
     '  Purpose:          Select option Yes/No of Protected NCD Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyExeterEditQuoteFlyout selectOptionOfProtectedNCDToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfProtectedNCDXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfProtectedNCDXpathLocator, option);
        return this;
    }
}
