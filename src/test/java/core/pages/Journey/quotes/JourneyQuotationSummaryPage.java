package core.pages.Journey.quotes;

import core.context.TestContext;
import core.pages.BasePage;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JourneyQuotationSummaryPage extends BasePage {

    private final By quotationSummaryPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Quotation summary']");

    private final By quotationSummaryTable = By.xpath("//div[@data-testid='summary_quotation_table']");
    private final By quotationSummaryTableRowHeaderCells = By.xpath("//div[@data-testid='summary_quotation_table']/div[1]/div");
    private final By quotationSummaryTableColumnHeaderCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_header']");
    private final By quotationSummaryTableBodyColumns = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']");

    private final By quotationItemProductNameCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_header']/div/div[1]/div//p[2]");
    private final By quotationItemReferenceNumberCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_header']/div/div[2]//span");
    private final By quotationItemUnderwritingCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_header']/div/div[3]/div");

    private final By quotationItemInsuranceTypeCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[1]/div");
    private final By quotationItemMembersCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[2]/div");
    private final By quotationItemStartDateCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[3]/div");
    private final By quotationItemPaymentFrequencyCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[4]/div");
    private final By quotationItemBrochureViewButtonCells = By.xpath("//a[@data-testid='quotation_summary_table_quote_brochure']");
    private final By quotationItemDemandsEditButtonCells = By.xpath("//button[@data-testid='demands_needs_edit-button']");
    private final By quotationItemDemandsViewButtonCells = By.xpath("//a[@data-testid='quotation_summary_table_quote_demands_and_needs']");
    private final By quotationItemHospitalListCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[7]/div");
    private final By quotationItemExcessCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[8]/div");
    private final By quotationItemOutpatientLimitCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[9]/div");
    private final By quotationItemCancerCoverCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[10]/div");
    private final By quotationItemDentalCoverCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[11]/div");
    private final By quotationItemTherapiesCoverCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[12]/div");
    private final By quotationItemPsychiatricCoverCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[13]/div");
    private final By quotationItemTravelCoverCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[14]/div");
    private final By quotationItemProtectedNCDCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[15]/div");
    private final By quotationItem6WeekOptionsCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[16]/div");
    private final By quotationItemGuidedCareCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[17]/div");

    private final String quotationItemInBudgetCellsLocator = "//div[@data-testid='quotation_summary_table_quote_body']/div[18]";
    private final String greenCheckIconLocator = "//*[local-name()='path' and @fill='#19B446']";
    private final String redCrossIconLocator = "//*[local-name()='path' and @fill='#CC0135']";

    private final By quotationItemMonthlyCostCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[19]//span");
    private final By quotationItemAnnuallyCostCells = By.xpath("//div[@data-testid='quotation_summary_table_quote_body']/div[20]//span");
    private final By quotationItemPushToPortalButtonCells = By.xpath("//div[contains(@data-testid,'push_to_portal') and contains(@data-testid,'toggle-options')]/button[2]");
    private final By quotationItemSelectButtonCells = By.xpath("//button[@data-testid='select_quote-button']");
    private final By quotationItemApplicationFormButton = By.xpath("//a[@data-testid='quotation_summary_table_quote_application_form']");
    private final By quotationItemEditQuoteButtonCells = By.xpath("//button[@data-testid='edit_quote-button']");
    private final By quotationItemCopyQuoteButtonCells = By.xpath("//button[@data-testid='copy_quote-button']");
    private final By quotationItemDeleteQuoteButtonCells = By.xpath("//button[@data-testid='delete_quote-button']");
    private final By quotationItemNetworkDocumentViewButtonCells = By.xpath("//button[@data-testid='quote_network_documents-button']");

    private final By backToQuoteComparisonButton = By.xpath("//button[@data-testid='back_to_qc-button']");

    public JourneyQuotationSummaryPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPMIJourneyQuotationSummaryPageDisplayed
     '  Purpose:          This function returns Quotation Summary page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quotation Summary page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPMIJourneyQuotationSummaryPageDisplayed() {
        waitForVisibilityOfElementLocated(quotationSummaryPageHeading);
        return (isElementDisplayed(quotationSummaryTable));
    }

    /*********************************************************************************
     '  Function Name:    isBackToQuoteComparisonPageButtonDisplayed
     '  Purpose:          This function back to Quote comparison Button that it is DISPLAYED or NOT
     '  Returns:		  true if back to Quote comparison Button is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBackToQuoteComparisonPageButtonDisplayed() {
        waitForVisibilityOfElementLocated(quotationSummaryPageHeading);
        return isElementDisplayed(backToQuoteComparisonButton);
    }

    /*********************************************************************************
     '  Function Name:    getNumberOfQuotationsDisplayed
     '  Purpose:		  get number of all quotations displayed in Quotation Summary page
     '  Updated History:
    /*********************************************************************************/
    public int getNumberOfQuotationsDisplayed(){
        waitForVisibilityOfElementLocated(quotationSummaryPageHeading);
        return findElements(quotationSummaryTableBodyColumns).size();
    }

    /*********************************************************************************
     '  Function Name:    clickOnViewBrochureButton
     '  Purpose:		  click on View brochure Button of the Quotes you want to view brochure
     '  Params:           quotationIndex - index of quotation want to view brochure
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnViewBrochureButton(int quotationIndex){
        scrollToElement(quotationSummaryPageHeading);
        click(quotationItemBrochureViewButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnViewDemandsAndNeedsButton
     '  Purpose:		  click on View Demands & needs Button of the Quotes you want to view Demands & needs
     '  Params:           quotationIndex - index of quotation want to view Demands & needs
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnViewDemandsAndNeedsButton(int quotationIndex){
        scrollToElement(quotationSummaryPageHeading);
        click(quotationItemDemandsViewButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnApplicationFormButton
     '  Purpose:		  click on Application Form Button of the Quotes you want to view Application form
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnApplicationFormButton(){
        scrollToElement(quotationItemApplicationFormButton);
        click(quotationItemApplicationFormButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnPushToPortalButton
     '  Purpose:		  click on Push to portal Button of the Quotes you want to push to portal
     '  Params:           quotationIndex - index of quotation want to select
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnPushToPortalButton(int quotationIndex){
        click(quotationItemPushToPortalButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnSelectQuoteButton
     '  Purpose:		  click on Select Button of the Quotes you want to choose
     '  Params:           quotationIndex - index of quotation want to select
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnSelectQuoteButton(int quotationIndex){
        click(quotationItemSelectButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnEditQuoteButton
     '  Purpose:		  click on Edit Button of the Quotes you want to edit
     '  Params:           quotationIndex - index of quotation want to select
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnEditQuoteButton(int quotationIndex){
        click(quotationItemEditQuoteButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnCopyQuoteButton
     '  Purpose:		  click on Copy Button of the Quotes you want to copy
     '  Params:           quotationIndex - index of quotation want to copy
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnCopyQuoteButton(int quotationIndex){
        click(quotationItemCopyQuoteButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDeleteQuoteButton
     '  Purpose:		  click on Delete Button of the Quotes you want to delete
     '  Params:           quotationIndex - index of quotation want to delete
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuotationSummaryPage clickOnDeleteQuoteButton(int quotationIndex){
        click(quotationItemDeleteQuoteButtonCells,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getProductQuotationIndex
     '  Purpose:		  get index of the quotation in Quotation Summary Table
     '  Params:           product - product name of the quotation
     '  Updated History:
    /*********************************************************************************/
    public int getProductQuotationIndex(String product){
        List<String> quotationProductNameList = getListElementText(quotationItemProductNameCells);
        return quotationProductNameList.indexOf(product);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationIndexByReferenceNumber
     '  Purpose:		  get index of the quotation in Quotation Summary Table
     '  Params:           referenceNumber - Reference number of the quotation
     '  Updated History:
    /*********************************************************************************/
    public int getQuotationIndexByReferenceNumber(String referenceNumber){
        List<String> quotationReferenceNumberList = getListElementText(quotationItemReferenceNumberCells);
        return quotationReferenceNumberList.indexOf(referenceNumber);
    }

    /*********************************************************************************
     '  Function Name:    getProductNamePfQuotationByIndex
     '  Purpose:		  get product name of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get reference number
     '  Updated History:
    /*********************************************************************************/
    public String getProductNamePfQuotationByIndex(int quotationIndex){
        return getElementText(quotationItemProductNameCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getProductQuotationReferenceNumber
     '  Purpose:		  get reference number of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get reference number
     '  Updated History:
    /*********************************************************************************/
    public String getProductQuotationReferenceNumber(int quotationIndex){
        return getElementText(quotationItemReferenceNumberCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getProductQuotationUnderwriting
     '  Purpose:		  get underwriting style & type of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get underwriting style & type
     '  Updated History:
    /*********************************************************************************/
    public String getProductQuotationUnderwriting(int quotationIndex){
        return getElementText(quotationItemUnderwritingCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationInsuranceType
     '  Purpose:		  get Insurance type of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get Insurance type
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationInsuranceType(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemInsuranceTypeCells,0);
        return getElementTextAndScrollUpToElement(quotationItemInsuranceTypeCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationMembers
     '  Purpose:		  get all members name of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationMembers(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemMembersCells,0);
        return getElementTextAndScrollUpToElement(quotationItemMembersCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationStartDate
     '  Purpose:		  get start date of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationStartDate(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemStartDateCells,0);
        return getElementTextAndScrollUpToElement(quotationItemStartDateCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationPaymentFrequency
     '  Purpose:		  get Payment frequency of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationPaymentFrequency(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemPaymentFrequencyCells,0);
        return getElementTextAndScrollUpToElement(quotationItemPaymentFrequencyCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationHospitalList
     '  Purpose:		  get hospital list info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationHospitalList(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemHospitalListCells,0);
        return getElementTextAndScrollUpToElement(quotationItemHospitalListCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationExcess
     '  Purpose:		  get Excess info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationExcess(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemExcessCells,0);
        return getElementTextAndScrollUpToElement(quotationItemExcessCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationOutpatientLimit
     '  Purpose:		  get outpatient limit info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationOutpatientLimit(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemOutpatientLimitCells,0);
        return getElementTextAndScrollUpToElement(quotationItemOutpatientLimitCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationCancerCover
     '  Purpose:		  get Cancer cover info the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationCancerCover(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemCancerCoverCells,0);
        return getElementTextAndScrollUpToElement(quotationItemCancerCoverCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationDentalCover
     '  Purpose:		  get Dental cover info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationDentalCover(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemDentalCoverCells,0);
        return getElementTextAndScrollUpToElement(quotationItemDentalCoverCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationTherapiesCover
     '  Purpose:		  get Therapies cover info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationTherapiesCover(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemTherapiesCoverCells,0);
        return getElementTextAndScrollUpToElement(quotationItemTherapiesCoverCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationPsychiatricCover
     '  Purpose:		  get Psychiatric cover info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationPsychiatricCover(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemPsychiatricCoverCells,0);
        return getElementTextAndScrollUpToElement(quotationItemPsychiatricCoverCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationTravelCover
     '  Purpose:		  get Travel cover info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationTravelCover(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemTravelCoverCells,0);
        return getElementTextAndScrollUpToElement(quotationItemTravelCoverCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationProtectedNCD
     '  Purpose:		  get Protected NCD info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationProtectedNCD(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemProtectedNCDCells,0);
        return getElementTextAndScrollUpToElement(quotationItemProtectedNCDCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotation6WeekOptions
     '  Purpose:		  get 6 weeks option info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotation6WeekOptions(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItem6WeekOptionsCells,0);
        return getElementTextAndScrollUpToElement(quotationItem6WeekOptionsCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationGuidedCare
     '  Purpose:		  get Guided care info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationGuidedCare(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemGuidedCareCells,0);
        return getElementTextAndScrollUpToElement(quotationItemGuidedCareCells,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotationGuidedCare
     '  Purpose:		  get Guided care info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationMonthlyCost(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemMonthlyCostCells,0);
        String monthlyCost =  getElementTextAndScrollUpToElement(quotationItemMonthlyCostCells,quotationIndex);
        return monthlyCost.replace("£","");
    }

    /*********************************************************************************
     '  Function Name:    getQuotationGuidedCare
     '  Purpose:		  get Guided care info of the quotation in Quotation Summary Table
     '  Params:           quotationIndex - index of quotation want to get
     '  Updated History:
    /*********************************************************************************/
    public String getQuotationAnnuallyCost(int quotationIndex){
        waitForNumberOfElementsToBeMoreThan(quotationItemAnnuallyCostCells,0);
        String annuallyCost = getElementTextAndScrollUpToElement(quotationItemAnnuallyCostCells,quotationIndex);
        return annuallyCost.replace("£","");
    }

    /*********************************************************************************
     '  Function Name:    isCopiedQuotationDisplayed
     '  Purpose:		  verify that copied quote is displayed without any error
     '  Params:           originalQuoteReferenceNumber - Reference number of the original quotation
     '  Returns:          true if copied quote is displayed without any ERROR, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCopiedQuotationDisplayed(String originalQuoteReferenceNumber){
        List<String> quotationReferenceNumberList = getListElementText(quotationItemReferenceNumberCells);
        return quotationReferenceNumberList.contains("COPY OF "+originalQuoteReferenceNumber);
    }

    /*********************************************************************************
     '  Function Name:    isDeletedQuotationDisappeared
     '  Purpose:		  verify that deleted quote is disappeared or not
     '  Params:           deletedQuoteReferenceNumber - Reference number of the deleted quotation
     '  Returns:          true if copied quote is displayed without any ERROR, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDeletedQuotationDisappeared(String deletedQuoteReferenceNumber){
        List<String> quotationReferenceNumberList = getListElementText(quotationItemReferenceNumberCells);
        return !quotationReferenceNumberList.contains(deletedQuoteReferenceNumber);
    }

    /*********************************************************************************
     '  Function Name:    isCopiedQuotationItemsDisplayed
     '  Purpose:		  verify all items of copied quote are displayed the same with original quote
     '  Params:           originalQuoteReferenceNumber - provider name of the quotation
     '  Returns:          true if all items of copied quote are displayed the same with original quote without any ERROR, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCopiedQuotationItemsDisplayed(String originalQuoteReferenceNumber){
        if (isCopiedQuotationDisplayed(originalQuoteReferenceNumber)){
            int originalQuoteIndex = getQuotationIndexByReferenceNumber(originalQuoteReferenceNumber);
            int copiedQuoteIndex = getQuotationIndexByReferenceNumber("COPY OF "+originalQuoteReferenceNumber);

            return (getElementText(quotationItemProductNameCells,copiedQuoteIndex).equals(getElementText(quotationItemProductNameCells,originalQuoteIndex)) &&
                    getElementText(quotationItemUnderwritingCells,copiedQuoteIndex).equals(getElementText(quotationItemUnderwritingCells,originalQuoteIndex)) &&
                    getElementText(quotationItemInsuranceTypeCells,copiedQuoteIndex).equals("Private Medical Insurance"));
        } else {
            return false;
        }
    }
}
