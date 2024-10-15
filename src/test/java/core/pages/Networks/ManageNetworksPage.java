package core.pages.Networks;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ManageNetworksPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Networks']")
    private WebElement manageNetworksPageHeading;

    @FindBy(xpath = "//div[@data-testid='show_deleted_networks-checkbox-checkbox']")
    private WebElement showDeletedNetworksCheckbox;

    @FindBy(id = "search_networks")
    private WebElement searchTermTextbox;

    @FindBy(xpath = "//a[@data-testid='add_network-button']")
    private WebElement addNetworkButton;

    public ManageNetworksPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isManageNetworksPageDisplayed
     '  Purpose:          This function returns Manage Networks page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Manage Networks page is displayed, otherwise false
     '  Updated History:
     /*********************************************************************************/
    public boolean isManageNetworksPageDisplayed() {
        waitForElementVisibility(manageNetworksPageHeading);
        return (showDeletedNetworksCheckbox.isDisplayed() &&
                searchTermTextbox.isDisplayed() &&
                addNetworkButton.isDisplayed() &&
                table.isTableDisplayed());
    }
}
