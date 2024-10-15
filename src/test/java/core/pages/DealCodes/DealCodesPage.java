package core.pages.DealCodes;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DealCodesPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Deal codes']")
    private WebElement dealCodesPageHeading;

    @FindBy(id = "search_deal_codes")
    private WebElement searchTermTextbox;

    @FindBy(xpath = "//a[@data-testid='add_deal_code-button']")
    private WebElement addDealCodesButton;

    public DealCodesPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isDealCodesPageDisplayed
     '  Purpose:          This function returns Deal Codes page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Deal Codes page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDealCodesPageDisplayed() {
        waitForElementVisibility(dealCodesPageHeading);
        return (searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }
}
