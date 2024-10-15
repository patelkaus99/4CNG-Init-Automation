package core.pages.Leads;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.Table;
import core.pages.generic.DataList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.List;

import static core.constants.FrameworkConstants.DATE_TIME_FORMAT;

public class ManageLeadsPage extends BasePage {
    private LeadDetailFlyout leadDetailFlyout;
    private Table table;
    private DataList dataList;

    private final By manageLeadsPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Leads']");
    private final By showDeletedLeadsCheckbox = By.xpath("//div[@data-testid='show_deleted-checkbox-checkbox']");
    private final By searchTermTextbox = By.id("search_leads");
    private final By addLeadButton = By.xpath("//a[@data-testid='add_lead-button']");

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/%s/span[@data-testid = 'test-span']";
    private List<WebElement> leadTypeCells() {
        return findElements("xpath", defineLeadTableCellsLocatorByHeaders("type"));
    }
    private List<WebElement> leadFirstNameCells() {
        return findElements("xpath", defineLeadTableCellsLocatorByHeaders("first name"));
    }
    private List<WebElement> leadLastNameCells() {
        return findElements("xpath", defineLeadTableCellsLocatorByHeaders("last name"));
    }
    private List<WebElement> leadDispositionCells() {
        return findElements("xpath", defineLeadTableCellsLocatorByHeaders("disposition"));
    }
    private List<WebElement> salesAgentCells() {
        return findElements("xpath", defineLeadTableCellsLocatorByHeaders("sales agent"));
    }
    private List<WebElement> createdDateCells() {
        return findElements("xpath", defineLeadTableCellsLocatorByHeaders("created"));
    }

    private final By pageSizeDropdown = By.id("leads_per_page");
    private final By TotalNumberOfLeadsLabel = By.xpath("//div[contains(@data-testid,'pagination-outer')]/p");

    public ManageLeadsPage(WebDriver driver) {
        super(driver);
        leadDetailFlyout = new LeadDetailFlyout(driver);
        table = new Table(driver);
        dataList = new DataList(driver);
    }

    /*********************************************************************************
     '  Function Name:    isManageLeadPageDisplayed
     '  Purpose:          This function returns Leads page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Leads page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isManageLeadPageDisplayed() {
        waitForVisibilityOfElementLocated(manageLeadsPageHeading);
        return (isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    defineLeadTableCellsLocatorByHeaders
     '  Purpose:		define locator of cells in the same column by its header name
     '  Params:			header - header label of cells want to get locator
     '  Return:         String locator of cells in the same column by its header name
     '  Updated History:
    /*********************************************************************************/
    public String defineLeadTableCellsLocatorByHeaders(String header){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        HashMap<String, String> headersAndIndexs = table.getTableHeaderAndIndex(findElements(table.tableHeadersList));
        String index = headersAndIndexs.get(header.toLowerCase());
        return String.format(cellsTableLocator, "div["+ index +"]");
    }

    /*********************************************************************************
     '  Function Name:    clickMeatBallIconAtTheEndOfFirstLeadInfoSRow
     '  Purpose:		click on the meatballs menu (...) at the end of first lead info's row
     '  Updated History:
     /*********************************************************************************/
    public ManageLeadsPage clickMeatBallIconAtTheEndOfFirstLeadInfoSRow(){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        table.clickOnMeatballsIcon(0);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isCreatedLeadAccountDisplayWithCorrectDetails
     '  Purpose:		This function verify that displayed information of created lead on Leads page is matched with inputted data
     '  Params:			context - test context shared with lead's data
     '  Return:         true if all displayed information of created lead on Leads page is matched with inputted data, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCreatedLeadAccountDisplayWithCorrectDetails(TestContext context){
        List<String> createdDateList = table.getCellsValueOfColumn(createdDateCells());
        List<Integer> listRowWithSuitableCreatedPeriod = dataList.filterDataListByCondition(createdDateList, 2, "minute", DATE_TIME_FORMAT);
        boolean result = false;
        for (int i = 0; i < listRowWithSuitableCreatedPeriod.size(); i++){
            table.clickOnMeatballsIcon(i);
            if (leadDetailFlyout.isAccountSDetailMatchedWithCreatedLeadSDetail(context.leadDetails.getLeadType(),
                                                                                context.leadDetails.getLeadSource(),
                                                                                context.leadDetails.getLeadGenderAtBirth(),
                                                                                context.leadDetails.getLeadTitle(),
                                                                                context.leadDetails.getLeadFirstName(),
                                                                                context.leadDetails.getLeadLastName(),
                                                                                context.leadDetails.getLeadEmailAddress(),
                                                                                context.leadDetails.getLeadPhoneNumber())){
                result = true;
                break;
            }
            leadDetailFlyout.clickCloseButton();
        }
        return result;
    }
}
