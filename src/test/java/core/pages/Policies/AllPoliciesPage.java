package core.pages.Policies;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AllPoliciesPage extends BasePage {
    private Table table;

    private final By allPoliciesPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='All policies']");

    private final By showSimulatedPoliciesCheckbox = By.xpath("//div[@data-testid='showSimulated-checkbox-checkbox']");
    private  final By filterStatusDropdown = By.id("filter_status");
    private final By filterSearchDropdown = By.id("filter_search");
    private final By searchTermTextbox = By.id("search_policies");

    public AllPoliciesPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAllPoliciesPageDisplayed
     '  Purpose:          This function returns All Policies page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of All Policies page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAllPoliciesPageDisplayed() {
        waitForVisibilityOfElementLocated(allPoliciesPageHeading);
        return (isElementDisplayed(showSimulatedPoliciesCheckbox) &&
                isElementDisplayed(filterStatusDropdown) &&
                isElementDisplayed(filterSearchDropdown) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }
}
