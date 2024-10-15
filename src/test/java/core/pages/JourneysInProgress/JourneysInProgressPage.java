package core.pages.JourneysInProgress;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class JourneysInProgressPage extends BasePage {
    private Table table;

    private final By journeysInProgressPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Journeys in progress']");

    private final By showSimulatedPoliciesCheckbox = By.xpath("//div[@data-testid='showSimulated-checkbox-checkbox']");
    private final By filterSearchDropdown = By.id("filter_search");
    private final By searchTermTextbox = By.id("search_journeys");

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/div[2]/span[@data-testid = 'test-span'][1]";

    private final By referenceIDCellsList = By.xpath("//div[contains(@data-testid,'test-row')]/div[1]/span[@data-testid = 'test-span']");

    public JourneysInProgressPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isJourneysInProgressPageDisplayed
     '  Purpose:          This function returns Journeys In Progress page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Journeys In Progress page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isJourneysInProgressPageDisplayed() {
        waitForVisibilityOfElementLocated(journeysInProgressPageHeading);
        return (isElementDisplayed(showSimulatedPoliciesCheckbox) &&
                isElementDisplayed(filterSearchDropdown) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    clickOnShowSimulatedPoliciesCheckbox
     '  Purpose:		  tick on Show Simulated Policies Checkbox
     '  Updated History:
    /*********************************************************************************/
    public JourneysInProgressPage clickOnShowSimulatedPoliciesCheckbox(){
        table.waitForTableReady();
        sleep(1000);        //add hard-code wait time because simulated checkbox not work correctly when tick fast (intermittent issue)
        click(showSimulatedPoliciesCheckbox);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickMeatBallIconAtTheRowOfJourneyOfClient
     '  Purpose:		  click on the meatballs menu (...) at the row of journey in progress of client
     '  Param:            quoteReferenceID - Quote reference ID of the journey want to select
     '  Updated History:
    /*********************************************************************************/
    public JourneysInProgressPage clickMeatBallIconAtTheRowOfJourneyOfClient(String quoteReferenceID){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        List<String> createdDateList = table.getCellsValueOfColumn(referenceIDCellsList);
        int rowIndex = createdDateList.indexOf(quoteReferenceID);
        table.clickOnMeatballsIcon(rowIndex);
        return this;
    }
}