package core.pages.Journey.policy;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyStartApplicationFormPage extends BasePage {
    private ToggleButton toggleButton;

    private final By startApplicationFormPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Start application form']");
    private final By startApplicationFormIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfCompleteApplicationOnlineLocator = "//div[@data-testid='complete_application_online-toggle-options']";

    public JourneyStartApplicationFormPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isStartApplicationFormPageDisplayed
     '  Purpose:          This function returns Start Application Form page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Start Application Form page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isStartApplicationFormPageDisplayed() {
        waitForVisibilityOfElementLocated(startApplicationFormPageHeading);
        return (findElement("xpath", toggleButtonOfCompleteApplicationOnlineLocator).isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    getStartApplicationFormIntroducedText
     '  Purpose:		  get Start Application Form introduced text displayed on Start Application Form page
     '  Returns:          String of Start Application Form introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getStartApplicationFormIntroducedText(){
        return getElementText(startApplicationFormIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCompleteApplicationOnlineQuestion
     '  Purpose:          Select option Yes/No of Complete application online Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyStartApplicationFormPage selectOptionOfCompleteApplicationOnlineQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCompleteApplicationOnlineLocator, option);
        return this;
    }
}
