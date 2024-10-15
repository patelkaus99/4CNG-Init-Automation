package core.pages.ApiStatus;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class QuoteAPIStatusPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Quote API Status']")
    private WebElement quoteAPIStatusPageHeading;

    public QuoteAPIStatusPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isQuoteAPIStatusPageDisplayed
     '  Purpose:          This function returns Quote API Status page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quote API Status page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuoteAPIStatusPageDisplayed() {
        waitForElementVisibility(quoteAPIStatusPageHeading);
        return (table.isTableDisplayed());
    }
}
