package core.pages.ManageNetwork;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NetworkApplicationsTab extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageNetworkPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-applications']/a")
    private WebElement applicationsTab;

    @FindBy(id = "search_network_applications")
    private WebElement searchTermTextbox;

    public NetworkApplicationsTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isNetworkApplicationsPageDisplayed
     '  Purpose:          This function returns Network page > Applications tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Network page > Applications tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isNetworkApplicationsPageDisplayed() {
        waitForElementVisibility(manageNetworkPageHeading);
        return (isApplicationsTabSelected() &&
                searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isApplicationsTabSelected
     '  Purpose:          This function returns Applications tab that it is SELECTED or NOT
     '  Returns:		  true if Applications tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isApplicationsTabSelected() {
        return (isElementDisplayedWithColor(applicationsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}
