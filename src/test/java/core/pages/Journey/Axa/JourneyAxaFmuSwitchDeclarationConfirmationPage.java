package core.pages.Journey.Axa;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAxaFmuSwitchDeclarationConfirmationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By axaFmuSwitchDeclarationConfirmationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='AXA FMU or Switch FMU Declaration Confirmation']");
    private final By axaFmuSwitchDeclarationConfirmationIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfClientConfirmsDeclarationXpathLocator = "//div[@data-testid='axa_fmu_or_switch_declaration_confirmation-toggle-options']";

    public JourneyAxaFmuSwitchDeclarationConfirmationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAxaFmuOrSwitchDeclarationConfirmationPageDisplayed
     '  Purpose:          This function returns Declaration confirmation page (journey Axa FMU or Switch) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Declaration confirmation page (journey Axa FMU or Switch) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAxaFmuOrSwitchDeclarationConfirmationPageDisplayed() {
        waitForVisibilityOfElementLocated(axaFmuSwitchDeclarationConfirmationPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfClientConfirmsDeclarationXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getAxaFmuSwitchDeclarationConfirmationIntroducedText
     '  Purpose:		  get Declaration Confirmation introduced text displayed on Axa Fmu/Switch Declaration Confirmation page
     '  Returns:          String of Axa Fmu/Switch Declaration Confirmation introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getAxaFmuSwitchDeclarationConfirmationIntroducedText(){
        return getElementText(axaFmuSwitchDeclarationConfirmationIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientConfirmsDeclarationQuestion
     '  Purpose:          Select option Yes/No of Client confirms declaration Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaFmuSwitchDeclarationConfirmationPage selectOptionOfClientConfirmsDeclarationQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConfirmsDeclarationXpathLocator, option);
        return this;
    }
}
