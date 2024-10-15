package core.pages.Providers;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ManageProvidersPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Providers']")
    private WebElement manageProvidersPageHeading;

    @FindBy(xpath = "//div[@data-testid='show_deleted_providers-checkbox-checkbox']")
    private WebElement showDeletedProvidersCheckbox;

    @FindBy(id = "search_providers")
    private WebElement searchTermTextbox;

    @FindBy(xpath = "//a[@data-testid='add_provider-button']")
    private WebElement addProviderButton;

    public ManageProvidersPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isManageProvidersPageDisplayed
     '  Purpose:          This function returns Manage Providers page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Manage Providers page is displayed, otherwise false
     '  Updated History:
     /*********************************************************************************/
    public boolean isManageProvidersPageDisplayed() {
        waitForElementVisibility(manageProvidersPageHeading);
        return (showDeletedProvidersCheckbox.isDisplayed() &&
                searchTermTextbox.isDisplayed() &&
                addProviderButton.isDisplayed() &&
                table.isTableDisplayed());
    }
}
