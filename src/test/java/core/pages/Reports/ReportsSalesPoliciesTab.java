package core.pages.Reports;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReportsSalesPoliciesTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Reports']")
    private WebElement reportsPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-sales']/a")
    private WebElement salesTab;

    @FindBy(xpath = "//li[@data-testid='tab-policies']/a")
    private WebElement policiesTab;

    @FindBy(xpath = "//h4[@data-testid='heading_4-h4' and text()='Date range']/parent::div/parent::div")
    private WebElement dateRangeModule;

    @FindBy(xpath = "//h3[@data-testid='heading_3-h3' and text()='Annual Total']/parent::div/parent::div")
    private WebElement annualTotalModule;

    @FindBy(xpath = "//h3[@data-testid='heading_3-h3' and text()='Monthly Average']/parent::div/parent::div")
    private WebElement monthlyAverageModule;

    @FindBy(xpath = "//h3[@data-testid='heading_3-h3' and text()='Best Month']/parent::div/parent::div")
    private WebElement bestMonthModule;

    @FindBy(xpath = "//h3[@data-testid='heading_3-h3' and text()='Policies Sold']/parent::div/parent::div")
    private WebElement policiesSoldModule;

    @FindBy(xpath = "//button[@data-testid='more_filter_options-button']")
    private WebElement moreFilterOptionsButton;

    @FindBy(xpath = "//h3[@data-testid='heading_3-h3' and text()='policies']/following-sibling::div//canvas ")
    private WebElement policiesReportChart;

    @FindBy(xpath = "//button[@data-testid='export_as_pdf-button']")
    private WebElement exportAsPdfButton;

    @FindBy(xpath = "//button[@data-testid='print_webpage-button']")
    private WebElement printWebpageButton;

    public ReportsSalesPoliciesTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isReportsSalesPoliciesPageDisplayed
     '  Purpose:          This function returns Reports page > Sales tab > Policies that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Reports page > Sales tab > Policies is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isReportsSalesPoliciesPageDisplayed() {
        waitForElementVisibility(reportsPageHeading);
        waitForElementVisibility(salesTab);
        return (isSalesTabSelected() && isPoliciesTabSelected() &&
                dateRangeModule.isDisplayed() &&
                annualTotalModule.isDisplayed() &&
                monthlyAverageModule.isDisplayed() &&
                bestMonthModule.isDisplayed() &&
                policiesSoldModule.isDisplayed() &&
                moreFilterOptionsButton.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isSalesTabSelected
     '  Purpose:          This function returns Sales tab that it is SELECTED or NOT
     '  Returns:		  true if Sales tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSalesTabSelected() {
        return (isElementDisplayedWithColor(salesTab, ElementColor.SELECTED_TAB_LABEL.color));
    }

    /*********************************************************************************
     '  Function Name:    isPoliciesTabSelected
     '  Purpose:          This function returns Policies tab that it is SELECTED or NOT
     '  Returns:		  true if Policies tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPoliciesTabSelected() {
        return (isElementDisplayedWithColor(policiesTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}
