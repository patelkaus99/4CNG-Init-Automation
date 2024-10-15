package core.pages.ManageMyOrganisation;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyOrganisationUsersTab extends BasePage {
    private Table table;

    private final By manageOrganisationPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()]");
    private final By usersTab = By.xpath("//li[@data-testid='tab-users']/a");

    private final By showDeletedUsersCheckbox = By.xpath("//div[@data-testid='show_deleted-checkbox-checkbox']");
    private final By searchTermTextbox = By.id("search_users");
    private final By addUserButton = By.xpath("//a[@data-testid='add_user-button']");

    public MyOrganisationUsersTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isOrganisationUsersPageDisplayed
     '  Purpose:          This function returns Organisation page > Users tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Organisation page > Users tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOrganisationUsersPageDisplayed() {
        waitForVisibilityOfElementLocated(manageOrganisationPageHeading);
        return (isUsersTabSelected() &&
                isElementDisplayed(showDeletedUsersCheckbox) &&
                isElementDisplayed(searchTermTextbox) &&
                isElementDisplayed(addUserButton) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isUsersTabSelected
     '  Purpose:          This function returns Users tab that it is SELECTED or NOT
     '  Returns:		  true if Users tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUsersTabSelected() {
        return (isElementDisplayedWithColor(findElement(usersTab), ElementColor.SELECTED_TAB_LABEL.color));
    }
}