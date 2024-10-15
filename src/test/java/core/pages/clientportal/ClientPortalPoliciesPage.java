package core.pages.clientportal;

import core.context.TestContext;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalPoliciesPage extends BasePage {
    private final By policiesPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Your policies']");

    private final By sortDropdown = By.id("sort_products");
    private final By printQuoteButton = By.xpath("//button[@data-testid='print_quote-button']");

    private final By productHeader = By.xpath("//article/div[1]//h3/following-sibling::p");
    private final By additionalProductDetailsButton = By.xpath("//button[@data-testid='additional_product_details-button']");
    private final By documentsButton = By.xpath("//button[@data-testid='documents-button']");
    private final By demandsAndNeedsButton = By.xpath("//button[@data-testid='demands___needs-button']");

    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your policy']");
    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'policies_panel-flyout_panel')]");

    private final By monthlyCostDetails = By.xpath("//p[text()='Monthly']/following-sibling::p");
    private final By annuallyCostDetails = By.xpath("//p[text()='Annual']/following-sibling::p");
    private final By quotedOnTimeDetails = By.xpath("//p[text()='Quoted on']/following-sibling::p");
    private final By underwritingDetails = By.xpath("//p[text()='Underwriting']/following-sibling::p");
    private final By quotedByDetails = By.xpath("//p[text()='Quoted by']/following-sibling::p");
    private final By startDateTimeDetails = By.xpath("//p[text()='Start Date']/following-sibling::p");
    private final By policyReferenceDetails = By.xpath("//p[text()=' reference']/following-sibling::p");

    public ClientPortalPoliciesPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isClientPortalPoliciesPageDisplayed
     '  Purpose:          This function returns Policies page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Policies page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientPortalPoliciesPageDisplayed() {
        waitForVisibilityOfElementLocated(policiesPageHeading);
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
    public ClientPortalPoliciesPage clickPrintQuoteButton(){
        click(printQuoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getProductHeaderList
     '  Purpose:		  get Product's header name displayed on UI
     '  Returns:          String of Product's header name
     '  Updated History:
    /*********************************************************************************/
    public String getProductHeader(){
        waitForNumberOfElementsToBeMoreThan(productHeader,0);
        return getElementText(productHeader);
    }

    /*********************************************************************************
     '  Function Name:    clickOnAdditionalProductDetailsButton
     '  Purpose:		  click on Additional Product Details Button of the Policiy you want to view details
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalPoliciesPage clickOnAdditionalProductDetailsButton(){
        click(additionalProductDetailsButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDocumentsButton
     '  Purpose:		  click on Documents Button of the Policy you want to view documents
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalPoliciesPage clickOnDocumentsButton(){
        click(documentsButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDemandsAndNeedsButton
     '  Purpose:		  click on Demands & Needs Button of the Policy you want to view Demands & Needs
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalPoliciesPage clickOnDemandsAndNeedsButton(){
        click(demandsAndNeedsButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getMonthlyDetails
     '  Purpose:		  get monthly cost of the quote's package in Your policies page
     '  Updated History:
    /*********************************************************************************/
    public String getMonthlyDetails(){
        return getElementText(monthlyCostDetails);
    }

    /*********************************************************************************
     '  Function Name:    getAnnuallyCostDetails
     '  Purpose:		  get annually cost of the quote's package in Your policies page
     '  Updated History:
    /*********************************************************************************/
    public String getAnnuallyCostDetails(){
        return getElementText(annuallyCostDetails);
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
     '  Purpose:		  get underwriting details of the quote's package in Your policies page
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingDetails(){
        return getElementText(underwritingDetails);
    }

    /*********************************************************************************
     '  Function Name:    getQuotedByDetails
     '  Purpose:		  get quoted by details of the quote's package in Your polcies page
     '  Updated History:
    /*********************************************************************************/
    public String getQuotedByDetails(){
        return getElementText(quotedByDetails);
    }

    /*********************************************************************************
     '  Function Name:    getStartDateDetails
     '  Purpose:		  get start date details of the quote's package in Your policies page
     '  Updated History:
    /*********************************************************************************/
    public String getStartDateDetails(){
        return getElementText(startDateTimeDetails);
    }

    /*********************************************************************************
     '  Function Name:    getQuoteReferenceDetails
     '  Purpose:		  get reference number of the quote's package in Your policies page
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyReferenceDetails(){
        return getElementText(policyReferenceDetails);
    }

    /*********************************************************************************
     '  Function Name:    clickOnCloseFlyoutButton
     '  Purpose:		  click on 'X' Button of the flyout to close the flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalPoliciesPage clickOnCloseFlyoutButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isOnboardedPolicyDisplayed
     '  Purpose:		  verify if onboarded policy is showing or NOT
     '  Params:           context - test context shared with products' data
     '  Returns:          true if onboarded policy package are displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOnboardedPolicyDisplayed(TestContext context){
        //Get Products name displayed on Your policy page
        String productDisplayed = getProductHeader();
        //Get Products name of which onboarded successfully
        String productOnboardedSuccessful = context.clientJourneyContext.getProduct();

        if (productOnboardedSuccessful.equals(productDisplayed)){
            return true;
        }else {
            System.out.println("Onboarded product "+productOnboardedSuccessful+" NOT displayed");
            return false;
        }
    }

}
