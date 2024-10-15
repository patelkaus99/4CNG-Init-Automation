package core.pages.Reports;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReportsSalesPremiumsTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Reports']")
    private WebElement reportsPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-sales']/a")
    private WebElement salesTab;

    @FindBy(xpath = "//li[@data-testid='tab-premiums']/a")
    private WebElement premiumsTab;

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

    @FindBy(xpath = "//h3[@data-testid='heading_3-h3' and text()='premiums']/following-sibling::div//canvas")
    private WebElement salesPremiumsReportChart;

    @FindBy(xpath = "//button[@data-testid='export_as_pdf-button']")
    private WebElement exportAsPdfButton;

    @FindBy(xpath = "//button[@data-testid='print_webpage-button']")
    private WebElement printWebpageButton;

    public ReportsSalesPremiumsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isReportsSalesPremiumsPageDisplayed
     '  Purpose:          This function returns Reports page > Sales tab > Premiums tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Reports page > Sales tab > Premiums tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isReportsSalesPremiumsPageDisplayed() {
        waitForElementVisibility(reportsPageHeading);
        waitForElementVisibility(salesTab);
        return (isSalesTabSelected() && isPremiumsTabSelected() &&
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
     '  Function Name:    isPremiumsTabSelected
     '  Purpose:          This function returns Premiums tab that it is SELECTED or NOT
     '  Returns:		  true if Premiums tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPremiumsTabSelected() {
        return (isElementDisplayedWithColor(premiumsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}
