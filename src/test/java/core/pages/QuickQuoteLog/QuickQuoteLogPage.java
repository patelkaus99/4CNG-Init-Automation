package core.pages.QuickQuoteLog;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class QuickQuoteLogPage extends BasePage {
    private Table table;

    private final By quickQuoteLogPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Quick Quote log']");
    private final By filterDropdown = By.id("filter_search");
    private final By searchTermTextbox = By.id("search_quick-quote-log");

    public QuickQuoteLogPage (WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isQuickQuoteLogPageDisplayed
     '  Purpose:          This function returns Quick Quote log page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quick Quote log page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuickQuoteLogPageDisplayed() {
        waitForVisibilityOfElementLocated(quickQuoteLogPageHeading);
        return (isElementDisplayed(filterDropdown) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }
}
