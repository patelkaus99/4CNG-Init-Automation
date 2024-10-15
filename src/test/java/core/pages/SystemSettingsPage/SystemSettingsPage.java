package core.pages.SystemSettingsPage;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SystemSettingsPage extends BasePage {

    private final By systemSettingsPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='System settings']");

    private final By maintenanceModeToggleSwitch = By.xpath("//div[@data-testid='maintenance_mode-toggle-options']");
    private final By maintenanceModeDisabledToggleSwitch = By.xpath("//button[contains(@data-testid,'toggle-option_disable')]");
    private final By maintenanceModeEnabledToggleSwitch = By.xpath("//button[contains(@data-testid,'toggle-option_enable')]");

    private final By addDueDiligenceButton = By.xpath("//button[contains(@data-testid,'add_due_diligence')]");

    public SystemSettingsPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isSystemSettingsPageDisplayed
     '  Purpose:          This function returns System Settings page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of System Settings page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSystemSettingsPageDisplayed() {
        waitForVisibilityOfElementLocated(systemSettingsPageHeading);
        waitForVisibilityOfElementLocated(maintenanceModeToggleSwitch);
        return (isElementDisplayed(maintenanceModeDisabledToggleSwitch) &&
                isElementDisplayed(maintenanceModeEnabledToggleSwitch) &&
                isElementDisplayed(addDueDiligenceButton));
    }

    /*********************************************************************************
     '  Function Name:    clickOnEnabledMaintenanceModeToggleSwitch
     '  Purpose:          Click on Enabled button of Maintenance Mode Toggle Switch
     '  Updated History:
     /*********************************************************************************/
    public SystemSettingsPage clickOnEnabledMaintenanceModeToggleSwitch(){
        click(maintenanceModeEnabledToggleSwitch);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDisabledMaintenanceModeToggleSwitch
     '  Purpose:          Click on Disabled button of Maintenance Mode Toggle Switch
     '  Updated History:
     /*********************************************************************************/
    public SystemSettingsPage clickOnDisabledMaintenanceModeToggleSwitch(){
        click(maintenanceModeDisabledToggleSwitch);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isMaintenanceModeEnabled
     '  Purpose:          Verify Maintenance Mode that it is switched to Enabled or not
     '  Returns:		  true if Maintenance Mode is Enabled, else false
     '  Updated History:
     /*********************************************************************************/
    public boolean isMaintenanceModeEnabled(){
        waitForVisibilityOfElementLocated(maintenanceModeEnabledToggleSwitch);
        return isElementDisplayedWithBackgroundColor(findElement(maintenanceModeEnabledToggleSwitch), ElementColor.SELECTED_TOGGLE_SWITCH_BACKGROUND.color);
    }

    /*********************************************************************************
     '  Function Name:    isMaintenanceModeDisabled
     '  Purpose:          Verify Maintenance Mode that it is switched to Disabled or not
     '  Returns:		  true if Maintenance Mode is Disabled, else false
     '  Updated History:
     /*********************************************************************************/
    public boolean isMaintenanceModeDisabled(){
        waitForVisibilityOfElementLocated(maintenanceModeDisabledToggleSwitch);
        return isElementDisplayedWithBackgroundColor(findElement(maintenanceModeDisabledToggleSwitch), ElementColor.SELECTED_TOGGLE_SWITCH_BACKGROUND.color);
    }
}
