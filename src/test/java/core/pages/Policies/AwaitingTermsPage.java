package core.pages.Policies;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class AwaitingTermsPage extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Awaiting terms']")
    private WebElement awaitingTermsPageHeading;

    @FindBy(xpath = "//div[@data-testid='showSimulated-checkbox-checkbox']")
    private WebElement showSimulatedPoliciesCheckbox;

    @FindBy(id = "filter_status")
    private  WebElement filterStatusDropdown;

    @FindBy(id = "filter_search")
    private WebElement filterSearchDropdown;

    @FindBy(id = "search_policies")
    private WebElement searchTermTextbox;

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/%s/span[@data-testid='test-span']";

    public AwaitingTermsPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAwaitingTermsPageDisplayed
     '  Purpose:          This function returns Awaiting Terms page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Awaiting Terms page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAwaitingTermsPageDisplayed() {
        waitForElementVisibility(awaitingTermsPageHeading);
        return (showSimulatedPoliciesCheckbox.isDisplayed() &&
                filterStatusDropdown.isDisplayed() &&
                filterSearchDropdown.isDisplayed() &&
                searchTermTextbox.isDisplayed() &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    clickOnShowSimulatedPoliciesCheckbox
     '  Purpose:		  tick on Show Simulated Policies Checkbox
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsPage clickOnShowSimulatedPoliciesCheckbox(){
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
    public AwaitingTermsPage selectFilterStatus(String status){
        selectDropdownOption(filterStatusDropdown, status);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickMeatBallIconAtRowOfPolicyOfClient
     '  Purpose:		  click on the meatballs menu (...) at the row of policy of client
     '  Param:            clientName - Client name on the policy want to select
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsPage clickMeatBallIconAtRowOfPolicyOfClient(String clientName){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        List<String> createdDateList = table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator, "div[3]")+"[1]"));
        int rowIndex = createdDateList.indexOf(clientName);
        table.clickOnMeatballsIcon(rowIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickMeatBallIconAtRowOfPolicy
     '  Purpose:		  click on the meatballs menu (...) at the row of policy of client
     '  Param:            quoteReferenceID - Quote Reference number of the policy want to select
     '  Updated History:
    /*********************************************************************************/
    public AwaitingTermsPage clickMeatBallIconAtRowOfPolicy(String quoteReferenceID){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        List<String> quotesNumberList = table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator, "div[1]")));
        int rowIndex = quotesNumberList.indexOf(quoteReferenceID);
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
