package core.pages.Journey.quotes;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class JourneyConfigureQuoteFlyout extends BasePage {

    private final By configureQuotesFlyoutPanel = By.xpath("//div[@data-testid='configure_quotes_panel-flyout_panel-wide_body_wrapper']");
    private final By configureQuotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Configure quotes']");

    private String toggleButtonOfUnderwritingStyleXpathLocator = "//div[contains(@data-testid,'UW_STYLE-toggle-options')]";
    private String toggleButtonOfUnderwritingTypeXpathLocator = "//div[contains(@data-testid,'UW_TYPE-toggle-options')]";
    private String toggleButtonOfHospitalListXpathLocator = "//div[contains(@data-testid,'HOSPITAL_LIST-toggle-options')]";
    private String toggleButtonOfOutpatientXpathLocator = "//div[contains(@data-testid,'OUTPATIENT-toggle-options')]";
    private final By excessDropdown = By.id("EXCESS");

    private final By regenerateQuotesButton = By.xpath("//button[@data-testid='regenerate_quotes-button']");
    private final By closeButton = By.xpath("//button[@data-testid='configure_quotes_panel-flyout_panel-wide_close']");

    public JourneyConfigureQuoteFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isConfigureQuotesFlyoutDisplayed
     '  Purpose:          This function returns Configure quotes flyout that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Configure quotes flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isConfigureQuotesFlyoutDisplayed() {
        waitForVisibilityOfElementLocated(configureQuotesFlyoutPanel);
        waitForVisibilityOfElementLocated(configureQuotesFlyoutHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfUnderwritingStyleXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfHospitalListXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfOutpatientXpathLocator)) &&
                isElementDisplayed(excessDropdown));
    }

    /*********************************************************************************
     '  Function Name:    isConfigureQuotesFlyoutDisappeared
     '  Purpose:          This function returns Configure quotes flyout that it is DISAPPEARED or NOT
     '  Returns:		  true if Configure quotes flyout is disappeared, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isConfigureQuotesFlyoutDisappeared() {
        return isElementDisappeared(configureQuotesFlyoutPanel);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnderwritingStyleToggle
     '  Purpose:          Select option of Underwriting Style toggle
     '  Param:            underwritingStyle - underwriting Style (New/Switch)
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout selectOptionOfUnderwritingStyleToggle(String underwritingStyle){
        waitForVisibilityOfElementLocated(configureQuotesFlyoutHeading);
        switch(underwritingStyle.toLowerCase()){
            case "":
                break;
            case "new":
                click(By.xpath(toggleButtonOfUnderwritingStyleXpathLocator + "/button[contains(@data-testid,'new')]"));
                break;
            case "switch":
                click(By.xpath(toggleButtonOfUnderwritingStyleXpathLocator + "/button[contains(@data-testid,'switch')]"));
                break;
            default:
                throw new NoSuchElementException("This toggle button NOT have " + underwritingStyle + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnderwritingTypeToggle
     '  Purpose:          Select option of Underwriting Type toggle
     '  Param:            underwritingTypeShortName - underwriting type short name (MORI/FMU)
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout selectOptionOfUnderwritingTypeToggle(String underwritingTypeShortName){
        waitForVisibilityOfElementLocated(configureQuotesFlyoutHeading);
        switch(underwritingTypeShortName.toLowerCase()){
            case "":
                break;
            case "fmu":
                click(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator + "/button[contains(@data-testid,'full_medical_underwriting')]"));
                break;
            case "mori":
                click(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator + "/button[contains(@data-testid,'moratorium')]"));
                break;
            default:
                throw new NoSuchElementException("This toggle button NOT have " + underwritingTypeShortName + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHospitalListToggle
     '  Purpose:          Select option of Hospital list toggle
     '  Param:            hospitalListOption - hospital list option (Reduced/Standard/Extended/Guided Option)
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout selectOptionOfHospitalListToggle(String hospitalListOption){
        waitForVisibilityOfElementLocated(configureQuotesFlyoutHeading);
        switch(hospitalListOption.toLowerCase()){
            case "":
                break;
            case "reduced":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'reduced')]"));
                break;
            case "standard":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'standard')]"));
                break;
            case "extended":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'extended')]"));
                break;
            case "guided option":
                click(By.xpath(toggleButtonOfHospitalListXpathLocator + "/button[contains(@data-testid,'guided_option')]"));
                break;
            default:
                throw new NoSuchElementException("This toggle button NOT have " + hospitalListOption + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOutpatientToggle
     '  Purpose:          Select option of Outpatient toggle
     '  Param:            outpatientOption - outpatient option (Zero/Low/Medium/Full)
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout selectOptionOfOutpatientToggle(String outpatientOption){
        waitForVisibilityOfElementLocated(configureQuotesFlyoutHeading);
        switch(outpatientOption.toLowerCase()){
            case "":
                break;
            case "zero":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'zero')]"));
                break;
            case "low":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'low')]"));
                break;
            case "medium":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'medium')]"));
                break;
            case "full":
                click(By.xpath(toggleButtonOfOutpatientXpathLocator + "/button[contains(@data-testid,'full')]"));
                break;
            default:
                throw new NoSuchElementException("This toggle button NOT have " + outpatientOption + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectExcessInExcessDropdownList
     '  Purpose:		  Select excess in Excess dropdown list
     '  Params:           excess - excess amount agree to pay
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout selectExcessInExcessDropdownList(String excess){
        waitForVisibilityOfElementLocated(configureQuotesFlyoutHeading);
        selectDropdownOption(excessDropdown, excess);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickRegenerateQuotesButton
     '  Purpose:		  click on Regenerate quotes at the bottom of the flyout
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout clickRegenerateQuotesButton(){
        click(regenerateQuotesButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCloseButton
     '  Purpose:		  click on 'X' in the top right corner of the flyout
     '  Updated History:
    /*********************************************************************************/
    public JourneyConfigureQuoteFlyout clickCloseButton(){
        click(closeButton);
        return this;
    }
}
