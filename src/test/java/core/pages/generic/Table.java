package core.pages.generic;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Table extends BasePage {

    public final By tableHeadersList = By.xpath("//div[contains(@data-testid,'test-header')]//label");
    public final By tableBody = By.xpath("//div[@data-testid='test-table-body']");
    public final By tableBodyEmptyData = By.xpath("//div[text()='No data is available for display']");
    private final By meatballsIconList = By.xpath("//button[contains(@data-testid,'actions_button')]/*[local-name()='svg']");
    private final By paginationPreviousButton = By.xpath("//button[contains(@data-testid,'previous')]");
    private final By paginationNextButton = By.xpath("//button[contains(@data-testid,'next')]");

    private WebElement paginationButton(int pageNumber){
        return findElement("xpath","//button[contains(@data-testid,'pagination-button_"+pageNumber+"')]");
    }

    public Table (WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isTableDisplayed
     '  Purpose:          This function returns table that it is DISPLAYED or NOT
     '  Returns:		  true if table is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isTableDisplayed(){
        return (findElements(tableHeadersList).size() > 0 &&
                (isElementDisplayed(tableBody,500) || isElementDisplayed(tableBodyEmptyData,500)));
    }

    /*********************************************************************************
     '  Function Name:    waitForTableReady
     '  Purpose:		  Wait for text of all rows visibility
     '  Updated History:
    /*********************************************************************************/
    public Table waitForTableReady(By cellsTableLocator, int expectedNumberOfElements){
        waitForNumberOfElementsToBeMoreThan(cellsTableLocator, expectedNumberOfElements);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    waitForTableReady
     '  Purpose:		  Wait for table finish loading
     '  Updated History:
    /*********************************************************************************/
    public Table waitForTableReady(){
        ExpectedCondition<Boolean> tableIsReady = arg0 -> {
            try {
                return (isElementDisplayed(tableBody,500) || isElementDisplayed(tableBodyEmptyData,500));
            } catch (StaleElementReferenceException stale) {
                return false;
            }
        };
        wait.until(tableIsReady);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnMeatballsIcon
     '  Purpose:		  click on the meatballs menu (...) at the end of the row
     '  Updated History:
    /*********************************************************************************/
    public Table clickOnMeatballsIcon(int row){
        click(findElements(meatballsIconList).get(row));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getTableHeaderByIndex
     '  Purpose:		  get table header name and its index column
     '  Results:          HashMap with key is table header and value is index of that column
     '  Updated History:
     /*********************************************************************************/
    public String getTableHeaderByIndex(int index){
        return getElementText(findElements(tableHeadersList).get(index - 1));
    }

    /*********************************************************************************
     '  Function Name:    getTableHeaderAndIndex
     '  Purpose:		  get table header name and its index column
     '  Results:          HashMap with key is table header and value is index of that column
     '  Updated History:
    /*********************************************************************************/
    public HashMap<String, String> getTableHeaderAndIndex(List<WebElement> tableColumnHeaders){
        HashMap<String, String> tableColumn = new HashMap<>();
        for (int i = 0; i < tableColumnHeaders.size(); i++){
            tableColumn.put(tableColumnHeaders.get(i).getText().toLowerCase(), Integer.toString(i+1));
        }
        return tableColumn;
    }

    /*********************************************************************************
     '  Function Name:    getCellsValueOfColumn
     '  Purpose:		  get list string of cell values of a column
     '  Results:          list string of cell values of a column
     '  Updated History:
    /*********************************************************************************/
    public List<String> getCellsValueOfColumn(List<WebElement> cellsOfColumn){
        List<String> data = new ArrayList<>();
        ExpectedCondition<Boolean> cellAbleToGetValue = arg0 -> {
            try {
                cellsOfColumn.forEach(value -> data.add(value.getText()));
                return true;
            } catch (StaleElementReferenceException stale) {
                return false;
            }
        };
        wait.until(cellAbleToGetValue);
        return data;
    }

    /*********************************************************************************
     '  Function Name:    getCellsValueOfColumn
     '  Purpose:		  get list string of cell values of a column
     '  Results:          list string of cell values of a column
     '  Updated History:
    /*********************************************************************************/
    public List<String> getCellsValueOfColumn(By cellsOfColumnLocator){
        List<String> data = new ArrayList<>();
        ExpectedCondition<Boolean> cellAbleToGetValue = arg0 -> {
            try {
                List<WebElement> cellsOfColumn = findElements(cellsOfColumnLocator);
                cellsOfColumn.forEach(value -> data.add(value.getText()));
                return !cellsOfColumn.contains("");
            } catch (StaleElementReferenceException stale) {
                return false;
            }
        };
        wait.until(cellAbleToGetValue);
        return data;
    }
}
