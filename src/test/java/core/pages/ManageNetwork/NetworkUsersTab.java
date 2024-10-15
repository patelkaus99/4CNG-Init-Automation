package core.pages.ManageNetwork;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NetworkUsersTab extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageNetworkPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-users']/a")
    private WebElement usersTab;

    @FindBy(id = "search_users")
    private WebElement searchTermTextbox;

    @FindBy(xpath = "//a[@data-testid='add_user-button']")
    private WebElement addUserButton;

    public NetworkUsersTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isNetworkUsersPageDisplayed
     '  Purpose:          This function returns Network page > Users tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Network page > Users tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isNetworkUsersPageDisplayed() {
        waitForElementVisibility(manageNetworkPageHeading);
        return (isUsersTabSelected() &&
                searchTermTextbox.isDisplayed() &&
                addUserButton.isDisplayed() &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isUsersTabSelected
     '  Purpose:          This function returns Users tab that it is SELECTED or NOT
     '  Returns:		  true if Users tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUsersTabSelected() {
        return (isElementDisplayedWithColor(usersTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}