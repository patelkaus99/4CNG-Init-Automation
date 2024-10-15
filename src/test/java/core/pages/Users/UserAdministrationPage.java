package core.pages.Users;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserAdministrationPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Users']")
    private WebElement userAdministrationPageHeading;

    @FindBy(xpath = "//div[@data-testid='show_deleted-checkbox-checkbox']")
    private WebElement showDeletedUsersCheckbox;

    @FindBy(id = "filter_parent_type")
    private  WebElement filterParentTypeDropdown;

    @FindBy(id = "filter_role")
    private WebElement filterRoleDropdown;

    @FindBy(id = "search_users")
    private WebElement searchTermTextbox;

    @FindBy(xpath = "//a[@data-testid='add_user-button']")
    private WebElement addUserButton;

    public UserAdministrationPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isUserAdministrationPageDisplayed
     '  Purpose:          This function returns User Administration page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of User Administration page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUserAdministrationPageDisplayed() {
        waitForElementVisibility(userAdministrationPageHeading);
        return (showDeletedUsersCheckbox.isDisplayed() &&
                filterParentTypeDropdown.isDisplayed() &&
                filterRoleDropdown.isDisplayed() &&
                searchTermTextbox.isDisplayed() &&
                addUserButton.isDisplayed() &&
                table.isTableDisplayed());
    }
}