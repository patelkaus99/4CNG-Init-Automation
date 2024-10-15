package core.pages.Reports;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReportQuotationAndConversionsTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Reports']")
    private WebElement reportsPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-quotation_and_conversions____']/a")
    private WebElement quotationAndConversionsTab;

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
    private WebElement quotationAndConversionsReportChart;

    @FindBy(xpath = "//button[@data-testid='export_as_pdf-button']")
    private WebElement exportAsPdfButton;

    @FindBy(xpath = "//button[@data-testid='print_webpage-button']")
    private WebElement printWebpageButton;

    public ReportQuotationAndConversionsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isReportQuotationAndConversionsPageDisplayed
     '  Purpose:          This function returns Reports page > Quotation And Conversions tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Reports page > Quotation And Conversions tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isReportQuotationAndConversionsPageDisplayed() {
        waitForElementVisibility(reportsPageHeading);
        waitForElementVisibility(quotationAndConversionsTab);
        return (isQuotationAndConversionsTabSelected() &&
                dateRangeModule.isDisplayed() &&
                annualTotalModule.isDisplayed() &&
                monthlyAverageModule.isDisplayed() &&
                bestMonthModule.isDisplayed() &&
                policiesSoldModule.isDisplayed() &&
                moreFilterOptionsButton.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isQuotationAndConversionsTabSelected
     '  Purpose:          This function returns Quotation And Conversions tab that it is SELECTED or NOT
     '  Returns:		  true if Quotation And Conversions tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuotationAndConversionsTabSelected() {
        return (isElementDisplayedWithColor(quotationAndConversionsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}
