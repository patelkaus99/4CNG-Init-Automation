package core.pages.Policies;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class AcceptedUnderwritingWithExclusionsPage extends BasePage {
    private Table table;

    private final By acceptedUnderwritingWithExclusionsPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Accepted underwriting with exclusions']");

    private final By showSimulatedPoliciesCheckbox = By.xpath("//div[@data-testid='showSimulated-checkbox-checkbox']");
    private final By filterStatusDropdown = By.id("filter_status");
    private final By filterSearchDropdown = By.id("filter_search");
    private final By searchTermTextbox = By.id("search_policies");

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/%s/span[@data-testid='test-span']";

    public AcceptedUnderwritingWithExclusionsPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAcceptedUnderwritingWithExclusionsPageDisplayed
     '  Purpose:          This function returns Accepted underwriting with exclusions page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Accepted underwriting with exclusions page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAcceptedUnderwritingWithExclusionsPageDisplayed() {
        waitForVisibilityOfElementLocated(acceptedUnderwritingWithExclusionsPageHeading);
        return (isElementDisplayed(showSimulatedPoliciesCheckbox) &&
                isElementDisplayed(filterStatusDropdown) &&
                isElementDisplayed(filterSearchDropdown) &&
                isElementDisplayed(searchTermTextbox) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isAcceptedUnderwritingWithExclusionsPolicyDisplayed
     '  Purpose:          This function verify that is the policy which has the policy reference ID DISPLAYED or NOT
     '  Returns:		  true if the policy which has the policy reference ID is displayed, otherwise false
     '  Param:            policyReferenceID - Policy Reference ID of the policy want to verify
     '  Updated History:
    /*********************************************************************************/
    public boolean isAcceptedUnderwritingWithExclusionsPolicyDisplayed(String policyReferenceID) {
        waitForVisibilityOfElementLocated(acceptedUnderwritingWithExclusionsPageHeading);
        sleep(1000);        //add hard-code wait for table reset data
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        List<String> policiesList = table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator, "div[1]")));
        return policiesList.contains(policyReferenceID);
    }
}
