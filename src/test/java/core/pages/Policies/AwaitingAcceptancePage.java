package core.pages.Policies;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class AwaitingAcceptancePage extends BasePage {
    private Table table;

    private final By awaitingAcceptancePageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Awaiting acceptance']");

    private final By showSimulatedPoliciesCheckbox = By.xpath("//div[@data-testid='showSimulated-checkbox-checkbox']");
    private  final By filterStatusDropdown = By.id("filter_status");
    private final By filterSearchDropdown = By.id("filter_search");
    private final By searchTermTextbox = By.id("search_policies");

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/%s/span[@data-testid='test-span']";

    public AwaitingAcceptancePage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAwaitingAcceptancePageDisplayed
     '  Purpose:          This function returns Awaiting Acceptance page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Awaiting Acceptance page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAwaitingAcceptancePageDisplayed() {
        waitForVisibilityOfElementLocated(awaitingAcceptancePageHeading);
        return (isElementDisplayed(showSimulatedPoliciesCheckbox) &&
                isElementDisplayed(filterStatusDropdown) &&
                isElementDisplayed(filterSearchDropdown) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    clickOnShowSimulatedPoliciesCheckbox
     '  Purpose:		  tick on Show Simulated Policies Checkbox
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptancePage clickOnShowSimulatedPoliciesCheckbox(){
        table.waitForTableReady();
        sleep(1000);        //add hard-code wait time because simulated checkbox not work correctly when tick fast (intermittent issue)
        click(showSimulatedPoliciesCheckbox);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectFilterStatus
     '  Purpose:		Select policy status in Filter status dropdown list
     '  Params:			status - policy's status
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptancePage selectFilterStatus(String status){
        selectDropdownOption(filterStatusDropdown, status);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickMeatBallIconAtRowOfPolicy
     '  Purpose:		  click on the meatballs menu (...) at the row of policy of client
     '  Param:            policyReferenceID - Policy Reference ID of the policy want to select
     '  Updated History:
    /*********************************************************************************/
    public AwaitingAcceptancePage clickMeatBallIconAtRowOfPolicy(String policyReferenceID){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        List<String> policiesList = table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator, "div[1]")));
        int rowIndex = policiesList.indexOf(policyReferenceID);
        table.clickOnMeatballsIcon(rowIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isPolicyDisplayed
     '  Purpose:          This function verify that is the policy which has the policy reference ID DISPLAYED or NOT
     '  Returns:		  true if the policy which has the policy reference ID is displayed, otherwise false
     '  Param:            policyReferenceID - Policy Reference ID of the policy want to verify
     '  Updated History:
    /*********************************************************************************/
    public boolean isPolicyDisplayed(String policyReferenceID) {
        sleep(1000);        //add hard-code wait for table reset data
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        List<String> policiesList = table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator, "div[1]")));
        return policiesList.contains(policyReferenceID);
    }
}
