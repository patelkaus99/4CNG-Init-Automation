package core.pages.Journey.quotes;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyQuoteOverBudgetPage extends BasePage {
    private ToggleButton toggleButton;

    private final By quoteOverBudgetPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Quote over budget']");
    private final By quoteOverBudgetHelperText = By.xpath("//h2[@data-testid='journey_page-title']/following-sibling::div//div[@data-testid='compliance-wrapper']");

    private String toggleButtonOfClientHappyToProceed = "//div[contains(@data-testid,'confirmed_quote_over_budget-toggle-options')]";

    public JourneyQuoteOverBudgetPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isQuoteOverBudgetPageDisplayed
     '  Purpose:          This function returns Quote Over Budget page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quote Over Budget page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuoteOverBudgetPageDisplayed() {
        waitForVisibilityOfElementLocated(quoteOverBudgetPageHeading);
        return isElementDisplayed(By.xpath(toggleButtonOfClientHappyToProceed));
    }

    /*********************************************************************************
     '  Function Name:    getQuoteOverBudgetHelperText
     '  Purpose:		  get helper text displayed on Quote Over Budget page
     '  Returns:          String of Quote Over Budget helper text
     '  Updated History:
    /*********************************************************************************/
    public String getQuoteOverBudgetHelperText(){
        return getElementText(quoteOverBudgetHelperText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientHappyToProceedQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Client Happy To Proceed Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteOverBudgetPage selectOptionOfClientHappyToProceedQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientHappyToProceed, option);
        return this;
    }
}
