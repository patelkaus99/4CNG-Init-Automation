package core.pages.Journey.Bupa;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyBupaGMCDMCNumberPage extends BasePage {
    private ToggleButton toggleButton;

    private final By bupaGMCDMCNumberPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='GMC/DMC number']");
    private final By GMCDMCNumberHelperText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private final By GMCDMCNumberTextbox = By.id("bupa_gmc_dmc_number");

    public JourneyBupaGMCDMCNumberPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaGMCDMCNumberPageDisplayed
     '  Purpose:          This function returns Bupa GMC DMC number page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Bupa GMC DMC number page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBupaGMCDMCNumberPageDisplayed() {
        waitForVisibilityOfElementLocated(bupaGMCDMCNumberPageHeading);
        return isElementDisplayed(GMCDMCNumberTextbox);
    }

    /*********************************************************************************
     '  Function Name:    GMCDMCNumberHelperText
     '  Purpose:		  get GMC-DMC Number helper text displayed on GMC-DMC Number page
     '  Returns:          String of GMC-DMC Number helper text
     '  Updated History:
    /*********************************************************************************/
    public String getGMCDMCNumberHelperText(){
        return getElementText(GMCDMCNumberHelperText);
    }

    /*********************************************************************************
     '  Function Name:    enterGMCDMCNumber
     '  Purpose:		  Enter GMC/DMC number textbox
     '  Params:			  gMCDMCNumber - client's GMC/DMC number
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaGMCDMCNumberPage enterGMCDMCNumber(String gMCDMCNumber) {
        clearAndSendKeys(GMCDMCNumberTextbox, gMCDMCNumber);
        return this;
    }
}
