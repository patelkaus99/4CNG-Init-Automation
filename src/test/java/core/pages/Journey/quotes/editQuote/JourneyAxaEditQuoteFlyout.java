package core.pages.Journey.quotes.editQuote;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class JourneyAxaEditQuoteFlyout extends BasePage {
    private ToggleButton toggleButton;

    private String productNameLabelXpathLocator = "//h2[@data-testid='heading_2-h2' and text()='%s']";
    private String toggleButtonOfExcessXpathLocator = "//div[@data-testid='options.Excess-toggle-options']";
    private final By excessDropdown = By.id("options.Excess");
    private String toggleButtonOfOutpatientCoverXpathLocator = "//div[@data-testid='options.Out-patient_Cover-toggle-options']";
    private String toggleButtonOfProtectedNCDXpathLocator = "//div[@data-testid='options.Protected_NCD-toggle-options']";
    private String toggleButtonOfTherapyCoverXpathLocator = "//div[@data-testid='options.Therapy_Cover-toggle-options']";
    private final By travelCoverDropdown = By.id("options.Travel_Cover");
    private String toggleButtonOfMentalHealthXpathLocator = "//div[@data-testid='options.Mental_Health-toggle-options']";
    private String toggleButtonOfDentalAndOpticalXpathLocator = "//div[@data-testid='options.Dental_and_Optical-toggle-options']";
    private String toggleButtonOfPrivateGPCoverXpathLocator = "//div[@data-testid='options.Private_GP_Cover-toggle-options']";
    private String toggleButtonOfExtendedCoverXpathLocator = "//div[@data-testid='options.Extended_Cover-toggle-options']";
    private String toggleButtonOfGuidedOptionXpathLocator = "//div[@data-testid='options.Guided_Option-toggle-options']";

    public JourneyAxaEditQuoteFlyout(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExcessToggle
     '  Purpose:          Select option of Excess toggle
     '  Param:            excess - Excess (Nil/£100/£250/£500)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfExcessToggle(String excess){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfExcessXpathLocator));
        switch(excess){
            case "nil":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'nil')]"));
                break;
            case "£100":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'_100')]"));
                break;
            case "£250":
                click(By.xpath(toggleButtonOfExcessXpathLocator + "/button[contains(@data-testid,'_250')]"));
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
     '  Param:            excess - Excess (nil/£100/£200/£500/£1000/£3000/£5000)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfExcess(String excess){
        waitForVisibilityOfElementLocated(excessDropdown);
        selectDropdownOption(excessDropdown, excess.toLowerCase());
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientCoverToggle
     '  Purpose:          Select option of Out-patient Cover toggle
     '  Param:            outpatientCover - Out-patient Cover (None/Standard/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfOutpatientCoverToggle(String outpatientCover){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfOutpatientCoverXpathLocator));
        switch(outpatientCover.toLowerCase()){
            case "none":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'none')]"));
                break;
            case "standard":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'standard')]"));
                break;
            case "full":
                click(By.xpath(toggleButtonOfOutpatientCoverXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This Outpatient limit toggle button NOT have " + outpatientCover + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfProtectedNCDToggle
     '  Purpose:          Select option Yes/No of Protected NCD Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfProtectedNCDToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfProtectedNCDXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfProtectedNCDXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTherapyCoverToggle
     '  Purpose:          Select option Yes/No of Therapy Cover Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfTherapyCoverToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfTherapyCoverXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTherapyCoverXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTravelCover
     '  Purpose:          Select travelCover in Travel Cover dropdown list
     '  Param:            travelCover - Travel Cover option (European/European plus adventure sports/Worldwide/Worldwide plus adventure sports/No)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfTravelCover(String travelCover){
        waitForVisibilityOfElementLocated(travelCoverDropdown);
        selectDropdownOption(travelCoverDropdown, travelCover);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMentalHealthToggle
     '  Purpose:          Select option Yes/No of Mental Health Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfMentalHealthToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfMentalHealthXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMentalHealthXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDentalAndOpticalToggle
     '  Purpose:          Select option Yes/No of Dental and Optical Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfDentalAndOpticalToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfDentalAndOpticalXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfDentalAndOpticalXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPrivateGPCoverToggle
     '  Purpose:          Select option Yes/No of Private GP Cover Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfPrivateGPCoverToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfPrivateGPCoverXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPrivateGPCoverXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfExtendedCoverToggle
     '  Purpose:          Select option Yes/No of Extended Cover Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfExtendedCoverToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfExtendedCoverXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfExtendedCoverXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfGuidedOptionToggle
     '  Purpose:          Select option Yes/No of Guided Option Toggle
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaEditQuoteFlyout selectOptionOfGuidedOptionToggle(String option){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfGuidedOptionXpathLocator));
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfGuidedOptionXpathLocator, option);
        return this;
    }
}
