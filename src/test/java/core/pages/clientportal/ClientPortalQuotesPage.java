package core.pages.clientportal;

import core.context.TestContext;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;

public class ClientPortalQuotesPage extends BasePage {
    private final By quotesPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Your quotes']");

    private final By sortDropdown = By.id("sort_products");
    private final By printQuoteButton = By.xpath("//button[@data-testid='print_quote-button']");

    private final By productHeaderList = By.xpath("//article/div[1]//h3/following-sibling::p");
    private final By additionalProductDetailsButtonList = By.xpath("//button[@data-testid='additional_product_details-button']");
    private final By documentsButtonList = By.xpath("//button[@data-testid='documents-button']");
    private final By brochureButtonList = By.xpath("//button[@data-testid='brochure-button']");

    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your quote']");
    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By monthlyCostDetails = By.xpath("//p[text()='Monthly']/following-sibling::p");
    private final By annuallyCostDetails = By.xpath("//p[text()='Annual']/following-sibling::p");
    private final By quotedOnTimeDetails = By.xpath("//p[text()='Quoted on']/following-sibling::p");
    private final By underwritingDetails = By.xpath("//p[text()='Underwriting']/following-sibling::p");
    private final By quotedByDetails = By.xpath("//p[text()='Quoted by']/following-sibling::p");
    private final By startDateTimeDetails = By.xpath("//p[text()='Start Date']/following-sibling::p");
    private final By quoteReferenceDetails = By.xpath("//p[text()=' reference']/following-sibling::p");


    public ClientPortalQuotesPage (WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isClientPortalQuotesPageDisplayed
     '  Purpose:          This function returns Quotes page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quotes page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientPortalQuotesPageDisplayed() {
        waitForVisibilityOfElementLocated(quotesPageHeading);
        return (isElementDisplayed(sortDropdown));
    }

    /*********************************************************************************
     '  Function Name:    isAdditionalDetailsFlyoutDisplayed
     '  Purpose:          This function returns Additional details flyout that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of the flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAdditionalDetailsFlyoutDisplayed() {
        waitForVisibilityOfElementLocated(quotesFlyoutHeading);
        return (isElementDisplayed(productNameHeading));
    }

    /*********************************************************************************
     '  Function Name:    clickPrintQuoteButton
     '  Purpose:		  click on Print quote button
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalQuotesPage clickPrintQuoteButton(){
        click(printQuoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getProductHeaderList
     '  Purpose:		  get list Product's header name displayed on UI
     '  Returns:          list String of Product's header name
     '  Updated History:
    /*********************************************************************************/
    public List<String> getProductHeaderList(){
        waitForNumberOfElementsToBeMoreThan(productHeaderList,0);
        return getListElementText(productHeaderList);
    }

    /*********************************************************************************
     '  Function Name:    getProductQuotePackageIndex
     '  Purpose:		  get index of the quotation in Quotation Summary Table
     '  Params:           product - product name of the quotation
     '  Updated History:
    /*********************************************************************************/
    public int getProductQuotePackageIndex(String product){
        return getProductHeaderList().indexOf(product);
    }

    /*********************************************************************************
     '  Function Name:    clickOnAdditionalProductDetailsButton
     '  Purpose:		  click on Delete Button of the Quotes you want to delete
     '  Params:           quotationIndex - index of quotation want to delete
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalQuotesPage clickOnAdditionalProductDetailsButton(int quotationIndex){
        click(additionalProductDetailsButtonList,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDocumentsButton
     '  Purpose:		  click on Documents Button of the Quotes you want to view documents
     '  Params:           quotationIndex - index of quotation want to view documents
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalQuotesPage clickOnDocumentsButton(int quotationIndex){
        click(documentsButtonList,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnBrochureButton
     '  Purpose:		  click on Brochure Button of the Quotes you want to view brochure
     '  Params:           quotationIndex - index of quotation want to view brochure
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalQuotesPage clickOnBrochureButton(int quotationIndex){
        click(brochureButtonList,quotationIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getMonthlyDetails
     '  Purpose:		  get monthly cost of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get monthly cost
     '  Updated History:
    /*********************************************************************************/
    public String getMonthlyDetails(int quotationIndex){
        return getElementText(monthlyCostDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getAnnuallyCostDetails
     '  Purpose:		  get annually cost of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get annually cost
     '  Updated History:
    /*********************************************************************************/
    public String getAnnuallyCostDetails(int quotationIndex){
        return getElementText(annuallyCostDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotedOnDetails
     '  Purpose:		  get Quoted on time of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get quoted on time
     '  Updated History:
    /*********************************************************************************/
    public String getQuotedOnDetails(int quotationIndex){
        return getElementText(quotedOnTimeDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingDetails
     '  Purpose:		  get underwriting details of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get underwriting details
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingDetails(int quotationIndex){
        return getElementText(underwritingDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuotedByDetails
     '  Purpose:		  get quoted by details of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get quoted by details
     '  Updated History:
    /*********************************************************************************/
    public String getQuotedByDetails(int quotationIndex){
        return getElementText(quotedByDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getStartDateDetails
     '  Purpose:		  get start date details of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get start date details
     '  Updated History:
     /*********************************************************************************/
    public String getStartDateDetails(int quotationIndex){
        return getElementText(startDateTimeDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    getQuoteReferenceDetails
     '  Purpose:		  get reference number of the quote's package in Your quotes page
     '  Params:           quotationIndex - index of quote package you want to get reference number
     '  Updated History:
    /*********************************************************************************/
    public String getQuoteReferenceDetails(int quotationIndex){
        return getElementText(quoteReferenceDetails,quotationIndex);
    }

    /*********************************************************************************
     '  Function Name:    clickOnCloseFlyoutButton
     '  Purpose:		  click on 'X' Button of the flyout to close the flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalQuotesPage clickOnCloseFlyoutButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isAllPushedQuotesDisplayed
     '  Purpose:		  verify if all pushed quotes are showing enough or any quotes are missing
     '  Params:           context - test context shared with products' data
     '  Returns:          true if all pushed quote package are displayed, no one is missing, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAllPushedQuotesDisplayed(TestContext context){
        //Get list of Products displayed on Your quote page
        List<String> listProductDisplayed = getProductHeaderList();
        //Get list of Products, which user pushed to portal successfully
        List<String> listProductPushedToPortalSuccessful = context.clientJourneyContext.getListQuotePushedToPortalSuccessful();

        List<String> listProductNotDisplayed = listProductPushedToPortalSuccessful.stream().filter(element -> !listProductDisplayed.contains(element)).collect(Collectors.toList());
        if (listProductNotDisplayed.isEmpty()){
            return true;
        }else {
            System.out.println("Product "+listProductNotDisplayed.toString().replace("[","").replace("]","")+" NOT displayed");
            return false;
        }
    }
}
