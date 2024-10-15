package core.pages.Clients;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ManageClientsPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Clients']")
    private WebElement manageClientsPageHeading;

    @FindBy(id = "search_clients")
    private WebElement searchTermTextbox;

    public ManageClientsPage(WebDriver driver) {
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isManageClientsPageDisplayed
     '  Purpose:          This function returns Clients page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Clients page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isManageClientsPageDisplayed() {
        waitForElementVisibility(manageClientsPageHeading);
        return (searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }
}
