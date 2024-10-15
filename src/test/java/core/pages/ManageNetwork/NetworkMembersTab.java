package core.pages.ManageNetwork;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NetworkMembersTab extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageNetworkPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-members']/a")
    private WebElement membersTab;

    @FindBy(id = "search_network_organisations")
    private WebElement searchTermTextbox;

    public NetworkMembersTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isNetworkMembersPageDisplayed
     '  Purpose:          This function returns Network page > Members tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Network page > Members tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isNetworkMembersPageDisplayed() {
        waitForElementVisibility(manageNetworkPageHeading);
        return (isMembersTabSelected() &&
                searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isMembersTabSelected
     '  Purpose:          This function returns Members tab that it is SELECTED or NOT
     '  Returns:		  true if Members tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMembersTabSelected() {
        return (isElementDisplayedWithColor(membersTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}