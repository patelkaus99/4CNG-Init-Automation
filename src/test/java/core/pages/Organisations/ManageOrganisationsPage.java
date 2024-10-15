package core.pages.Organisations;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class ManageOrganisationsPage extends BasePage {
    private Table table;

    private final By manageOrganisationsPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Organisations']");

    private final By showDeletedOrganisationsCheckbox = By.xpath("//div[@data-testid='show_deleted-checkbox-checkbox']");
    private final By searchTermTextbox = By.id("search_organisations");

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/%s/span";
    private final By manageOrganisationsTableHeadersList = By.xpath("//div[contains(@data-testid,'test-header')]//label");
    private final By manageOrganisationsSortIDButton = By.id("id-sorting");

    public ManageOrganisationsPage(WebDriver driver) {
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isManageOrganisationsPageDisplayed
     '  Purpose:          This function returns Organisations page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Organisations page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isManageOrganisationsPageDisplayed() {
        waitForVisibilityOfElementLocated(manageOrganisationsPageHeading);
        return (isElementDisplayed(showDeletedOrganisationsCheckbox) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    doubleClickSortID
     '  Purpose:		  click on sort ID button in manage Organisations table
     '  Updated History:
    /*********************************************************************************/
    public ManageOrganisationsPage doubleClickSortID(){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        click(manageOrganisationsSortIDButton);
        click(manageOrganisationsSortIDButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickMeatBallIconAtOrganisationInfoSRow
     '  Purpose:		  click on the meatballs menu (...) at the row of organisation in Organisations page
     '  Param:            organisationEmail - Email of the organisation account want to select
     '  Updated History:
    /*********************************************************************************/
    public ManageOrganisationsPage clickMeatBallIconAtOrganisationInfoSRow(String organisationEmail){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        waitForElementTextNotEmpty(By.xpath(String.format(cellsTableLocator,"div[3]")+"[2]"));
        List<String> organisationEmailList = table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator, "div[3]")+"[2]"));
        int rowIndex = organisationEmailList.indexOf(organisationEmail);
        table.clickOnMeatballsIcon(rowIndex);
        return this;
    }
}
