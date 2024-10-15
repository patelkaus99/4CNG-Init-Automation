package core.pages.AgencyCodes;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AgencyCodesPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Agency codes']")
    private WebElement agencyCodesPageHeading;

    @FindBy(id = "filter_search")
    private WebElement filterSearchDropdown;

    @FindBy(id = "search_agency_codes")
    private WebElement searchTermTextbox;

    public AgencyCodesPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAgencyCodesPageDisplayed
     '  Purpose:          This function returns AgencyCodes page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Policies Sold page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAgencyCodesPageDisplayed() {
        waitForElementVisibility(agencyCodesPageHeading);
        return (filterSearchDropdown.isDisplayed() &&
                searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }
}
