package core.pages.Quotes;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class QuotesCompletedPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Quotes completed']")
    private WebElement quotesCompletedPageHeading;

    @FindBy(id = "filter_search")
    private WebElement filterSearchDropdown;

    @FindBy(id = "search_journeys")
    private WebElement searchTermTextbox;

    public QuotesCompletedPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isQuotesCompletedPageDisplayed
     '  Purpose:          This function returns Quotes Completed page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quotes Completed is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuotesCompletedPageDisplayed() {
        waitForElementVisibility(quotesCompletedPageHeading);
        return (filterSearchDropdown.isDisplayed() &&
                searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }
}
