package core.pages.Journey.Axa;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAxaMoriDeclarationConfirmationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By declarationConfirmationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='AXA Moratorium Declaration Confirmation']");
    private final By axaMoriDeclarationConfirmationIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfClientConfirmsDeclarationXpathLocator = "//div[@data-testid='client_confirms_axa_mori_declaration_confirmation-toggle-options']";

    public JourneyAxaMoriDeclarationConfirmationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isDeclarationConfirmationPageDisplayed
     '  Purpose:          This function returns Declaration confirmation page (journey Axa Mori) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Declaration confirmation page (journey Axa Mori) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDeclarationConfirmationPageDisplayed() {
        waitForVisibilityOfElementLocated(declarationConfirmationPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfClientConfirmsDeclarationXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getAxaMoriDeclarationConfirmationIntroducedText
     '  Purpose:		  get Declaration Confirmation introduced text displayed on Axa Mori Declaration Confirmation page
     '  Returns:          String of Axa Mori Declaration Confirmation introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getAxaMoriDeclarationConfirmationIntroducedText(){
        return getElementText(axaMoriDeclarationConfirmationIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientConfirmsDeclarationQuestion
     '  Purpose:          Select option Yes/No of Client confirms declaration Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaMoriDeclarationConfirmationPage selectOptionOfClientConfirmsDeclarationQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConfirmsDeclarationXpathLocator, option);
        return this;
    }
}
