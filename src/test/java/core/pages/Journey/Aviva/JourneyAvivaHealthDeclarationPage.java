package core.pages.Journey.Aviva;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAvivaHealthDeclarationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By avivaHealthDeclarationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Aviva Health Declaration']");
    private final By avivaHealthDeclarationIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfUnderstandHealthDeclaration = "//div[@data-testid='client_confirmed_understood_avivas_health_declaration-toggle-options']";


    public JourneyAvivaHealthDeclarationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAvivaHealthDeclarationPageDisplayed
     '  Purpose:          This function returns Aviva Health Declaration page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Aviva Health Declaration page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAvivaHealthDeclarationPageDisplayed() {
        waitForVisibilityOfElementLocated(avivaHealthDeclarationPageHeading);
        return (findElement("xpath", toggleButtonOfUnderstandHealthDeclaration).isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    getAvivaHealthDeclarationIntroducedText
     '  Purpose:		  get Aviva Health Declaration introduced text displayed on Aviva Health Declaration page
     '  Returns:          String of Aviva Health Declaration introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getAvivaHealthDeclarationIntroducedText(){
        return getElementText(avivaHealthDeclarationIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnderstandHealthDeclarationQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Confirm understand Health Declaration
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaHealthDeclarationPage selectOptionOfUnderstandHealthDeclarationQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfUnderstandHealthDeclaration, option);
        return this;
    }
}
