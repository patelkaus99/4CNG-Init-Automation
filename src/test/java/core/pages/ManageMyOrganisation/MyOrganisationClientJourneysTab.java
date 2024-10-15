package core.pages.ManageMyOrganisation;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyOrganisationClientJourneysTab extends BasePage {
    private Table table;

    private final By manageOrganisationPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()]");
    private final By clientJourneysTab = By.xpath("//li[@data-testid='tab-client_journeys']/a");

    private final By filterStatusDropdown = By.id("filter_status");
    private final By filterSearchDropdown = By.id("filter_search");
    private final By searchTermTextbox = By.id("search_journeys");

    public MyOrganisationClientJourneysTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isOrganisationClientJourneysPageDisplayed
     '  Purpose:          This function returns Organisation page > Client Journeys tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Organisation page > Client Journeys tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOrganisationClientJourneysPageDisplayed() {
        waitForVisibilityOfElementLocated(manageOrganisationPageHeading);
        return (isClientJourneysTabSelected() &&
                isElementDisplayed(filterStatusDropdown) &&
                isElementDisplayed(filterSearchDropdown) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isClientJourneysTabSelected
     '  Purpose:          This function returns Client Journeys tab that it is SELECTED or NOT
     '  Returns:		  true if Client Journeys tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientJourneysTabSelected() {
        return (isElementDisplayedWithColor(findElement(clientJourneysTab), ElementColor.SELECTED_TAB_LABEL.color));
    }
}