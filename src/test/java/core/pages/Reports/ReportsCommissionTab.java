package core.pages.Reports;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReportsCommissionTab extends BasePage {;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Reports']")
    private WebElement reportsPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-commission']/a")
    private WebElement commissionTab;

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

    @FindBy(xpath = "//h1[text()='Reports']/following-sibling::div[3]//canvas")
    private WebElement commissionReportChart;

    @FindBy(xpath = "//button[@data-testid='export_as_pdf-button']")
    private WebElement exportAsPdfButton;

    @FindBy(xpath = "//button[@data-testid='print_webpage-button']")
    private WebElement printWebpageButton;

    public ReportsCommissionTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isReportsCommissionPageDisplayed
     '  Purpose:          This function returns Reports page > Commission tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Reports page > Commission tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isReportsCommissionPageDisplayed() {
        waitForElementVisibility(reportsPageHeading);
        waitForElementVisibility(commissionTab);
        return (isCommissionTabSelected() &&
                dateRangeModule.isDisplayed() &&
                annualTotalModule.isDisplayed() &&
                monthlyAverageModule.isDisplayed() &&
                bestMonthModule.isDisplayed() &&
                policiesSoldModule.isDisplayed() &&
                moreFilterOptionsButton.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isCommissionTabSelected
     '  Purpose:          This function returns Commission tab that it is SELECTED or NOT
     '  Returns:		  true if Commission tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCommissionTabSelected() {
        return (isElementDisplayedWithColor(commissionTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}
