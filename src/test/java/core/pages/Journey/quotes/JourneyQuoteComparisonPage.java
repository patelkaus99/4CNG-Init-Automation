package core.pages.Journey.quotes;

import core.api.AgencyCode.AgencyCodeApi;
import core.context.TestContext;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static core.constants.FrameworkConstants.EXPLICIT_WAIT;

public class JourneyQuoteComparisonPage extends BasePage {
    AgencyCodeApi agencyCodeApi;

    private final By quoteComparisonPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Quote comparison']");
    private final By quoteComparisonSubtitle = By.xpath("//p[@data-testid='journey_page-subtitle']");

    private final By configureQuotesButton = By.xpath("//button[@data-testid='configure_quotes-button']");

    private final By quotesContainerScrollLeftButton = By.xpath("//div[@data-testid='quote_container_scroll_left-button-preceding_icon']");
    private final By quotesContainerScrollRightButton = By.xpath("//div[@data-testid='quote_container_scroll_left-button-trailing_icon']");

    private String quotesContainerLocator = "//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div";

    private final By quotePackagesList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div");
    private String listQuotePackagesLocator = quotesContainerLocator + "/div";
    private String quoteDiscountTag = "//div[@class='tag']";        //add for Vitality health quote

    private final By providersOfAllQuotesList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[1]//strong");
    private final By productsOfAllQuotesList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[1]//p[@data-testid='small_text-small_text']");
    private final By contactProviderHelperTextIconList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[1]//*[contains(@data-testid,'helper_text-icon')]");

    private final By underwritingDetailList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[2]//strong");
    private final By hospitalListDetailList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[4]//strong");
    private final By outpatientDetailList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[6]//strong");
    private final By excessDetailList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[8]//strong");
    private String excessHelperTextIconList = "//p[text()='%s']/parent::div/parent::div/following-sibling::div[7]//*[contains(@data-testid,'helper_text-icon')]";
    private final By monthlyCostList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[9]//p[1]/strong");
    private final By annuallyCostList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[9]//p[2]/strong");
    private final By inBudgetDetailList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div/div[9]//span");
    private final By quoteCheckboxList = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[1]/div/div//div[@role='checkbox']");

    private String quotePackageErrorMessage1 = listQuotePackagesLocator + "[%d]//strong[text()='The provider was unable to provide a quote']";
    private String quotePackageErrorMessage2 = listQuotePackagesLocator + "[%d]//strong[text()='The provider did not respond to the request for a quote']";
    private String quotePackageErrorDetail = listQuotePackagesLocator + "[%d]//strong[contains(text(),'The provider ')]/parent::p/following-sibling::p";

    private final By progressBar = By.xpath("//h2[text()='Quote comparison']/following-sibling::div/div/div[2]/div");

    public JourneyQuoteComparisonPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPMIJourneyQuoteComparisonPageDisplayed
     '  Purpose:          This function returns Quote Comparison page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quote Comparison page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPMIJourneyQuoteComparisonPageDisplayed() {
        waitForVisibilityOfElementLocated(quoteComparisonPageHeading);
        return (isElementDisplayed(configureQuotesButton) &&
                isElementDisplayed(quotesContainerScrollLeftButton) &&
                isElementDisplayed(quotesContainerScrollRightButton) &&
                isElementDisplayed(By.xpath(quotesContainerLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingStylePageHelperText
     '  Purpose:		  get helper text displayed on Underwriting Style page
     '  Returns:          String of Underwriting Style helper text
     '  Updated History:
    /*********************************************************************************/
    public String getQuoteComparisonSubtitle(){
        return getElementText(quoteComparisonSubtitle);
    }

    /*********************************************************************************
     '  Function Name:    clickOnConfigureQuotesButton
     '  Purpose:		  click on Configure Quotes Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage clickOnConfigureQuotesButton(){
        waitForElementToBeClickable(configureQuotesButton);
        click(configureQuotesButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnQuotesContainerScrollLeftButton
     '  Purpose:		  click on Scroll Left Button of Quotes container
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage clickOnQuotesContainerScrollLeftButton(){
        click(quotesContainerScrollLeftButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnQuotesContainerScrollRightButton
     '  Purpose:		  click on Scroll Right Button of Quotes container
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage clickOnQuotesContainerScrollRightButton(){
        click(quotesContainerScrollRightButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    scrollLeftToViewQuote
     '  Purpose:		  click on Scroll left Button of Quotes container to view quote
     '  Params:           quoteIndex - index of quote want to view
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage scrollLeftToViewQuote(int quoteIndex){
        ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
            try {
                findElements(quotePackagesList).get(quoteIndex).click();
                return true;
            } catch (Exception e) {
                clickOnQuotesContainerScrollLeftButton();
                return false;
            }
        };
        wait.until(elementIsClickable);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    scrollRightToViewQuote
     '  Purpose:		  click on Scroll Right Button of Quotes container to view quote
     '  Params:           quoteIndex - index of quote want to view
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage scrollRightToViewQuote(int quoteIndex){
        ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
            try {
                findElements(quotePackagesList).get(quoteIndex).click();
                return true;
            } catch (Exception e) {
                clickOnQuotesContainerScrollRightButton();
                return false;
            }
        };
        wait.until(elementIsClickable);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    waitForProgressBarToFinish
     '  Purpose:		  wait for progress bar to appear and finish loading
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage waitForProgressBarToFinish(){
        waitForVisibilityOfElementLocated(progressBar);
        //scrollToElement(progressBar);
        waitForInvisibilityOfElementLocated(progressBar, 120000);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    waitForProgressBarToDisappear
     '  Purpose:		  wait for progress bar to finish loading and disappear
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage waitForProgressBarToDisappear(){
        waitForInvisibilityOfElementLocated(progressBar, 120000);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getProviderNameList
     '  Purpose:		  get list Provider's name of quotes displayed on UI
     '  Returns:          list String of all Provider's name
     '  Updated History:
    /*********************************************************************************/
    public List<String> getProviderNameList(){
        List<String> providerList = new ArrayList<>();
        findElements(providersOfAllQuotesList).forEach(value -> providerList.add(getElementText(value)));
        return providerList;
    }

    /*********************************************************************************
     '  Function Name:    getProductNameList
     '  Purpose:		  get list Product's name of quotes displayed on UI
     '  Returns:          list String of Product's header name
     '  Updated History:
    /*********************************************************************************/
    public List<String> getProductNameList(){
        List<String> productList = new ArrayList<>();
        findElements(productsOfAllQuotesList).forEach(value -> productList.add(getElementText(value)));
        return productList;
    }

    /*********************************************************************************
     '  Function Name:    clickContactProviderHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Provider title of quote
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage clickContactProviderHelperTextIcon(int quoteIndex){
        click(findElements(contactProviderHelperTextIconList).get(quoteIndex));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getProviderNameList
     '  Purpose:		  get list Provider's name of quotes displayed on UI
     '  Returns:          list String of Provider's header name (each object format: "providerName - productName")
     '  Updated History:
    /*********************************************************************************/
    public List<String> getProviderAndProductList(){
        List<String> providerAndProductList = new ArrayList<>();
        for(int i = 0; i<findElements(quotePackagesList).size(); i++){
            providerAndProductList.add(getElementText(providersOfAllQuotesList,i)+" - "+getElementText(productsOfAllQuotesList,i));
        }
        return providerAndProductList;
    }

    /*********************************************************************************
     '  Function Name:    getUnderwriting
     '  Purpose:		  get string Product's underwriting style and type displayed on UI
     '  Params:           quoteIndex - index of quote in  the Quote Container
     '  Returns:          String of string Product's underwriting style and type
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwriting(int quoteIndex){
        return getElementText(underwritingDetailList,quoteIndex);
    }

    /*********************************************************************************
     '  Function Name:    getHospitalList
     '  Purpose:		  get string Product's hospital list displayed on UI
     '  Params:           quoteIndex - index of quote in  the Quote Container
     '  Returns:          String of Product's hospital list
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalList(int quoteIndex){
        return getElementText(hospitalListDetailList,quoteIndex);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatient
     '  Purpose:		  get string Product's outpatient displayed on UI
     '  Params:           quoteIndex - index of quote in  the Quote Container
     '  Returns:          String of Product's outpatient
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatient(int quoteIndex){
        return getElementText(outpatientDetailList,quoteIndex);
    }

    /*********************************************************************************
     '  Function Name:    getExcess
     '  Purpose:		  get string Product's excess displayed on UI
     '  Params:           quoteIndex - index of quote in  the Quote Container
     '  Returns:          String of Product's excess
     '  Updated History:
    /*********************************************************************************/
    public String getExcess(int quoteIndex){
        return getElementText(excessDetailList,quoteIndex);
    }

    /*********************************************************************************
     '  Function Name:    clickExcessHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Excess row of quote
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage clickExcessHelperTextIcon(String product){
        click(By.xpath(String.format(excessHelperTextIconList,product)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getQuoteErrorText
     '  Purpose:		  get text of Quote's error displayed on UI
     '  Params:           quoteIndex - index of quote in  the Quote Container
     '  Returns:          String of Quote's error text
     '  Updated History:
    /*********************************************************************************/
    public String getQuoteErrorText(int quoteIndex){
        return getElementText(By.xpath(String.format(quotePackageErrorDetail, quoteIndex+1)));
    }

    /*********************************************************************************
     '  Function Name:    isQuoteOfProductDisplayed
     '  Purpose:		  verify if the Quote of provider's product is showing or missing
     '  Params:           context - test context shared with journey' data
                          provider_product - Provider and product provide quote (format: "providerName - productName")
     '  Returns:          true if the Quote package is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuoteOfProductDisplayed(TestContext context, String provider_product){
        agencyCodeApi = new AgencyCodeApi(context);

        //Get list of Provider - Products, which valid agency code is assigned to user
        List<String> listProductHasActiveAgencyCodeAssigned = new ArrayList<>(agencyCodeApi.getProductNameWithActiveAgencyCode().keySet());
        waitForNumberOfElementsToBeMoreThan(By.xpath(listQuotePackagesLocator),listProductHasActiveAgencyCodeAssigned.size()-1);

        //Get list of Provider - Products return Quick quote displayed in UI
        List<String> listProductReturnQuote = getProviderAndProductList();
        //
        if(listProductReturnQuote.stream().anyMatch(product -> product.equals(provider_product)) &&
           listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.equals(provider_product))){
            return true;
        }
        else if(listProductReturnQuote.stream().noneMatch(product -> product.equals(provider_product)) &&
                listProductHasActiveAgencyCodeAssigned.stream().noneMatch(product -> product.equals(provider_product))){
            throw new RuntimeException("User cannot get quote form "+provider_product+" because user wasn't assigned active agency code from "+provider_product);
        }
        else if(listProductReturnQuote.stream().noneMatch(product -> product.equals(provider_product)) &&
                listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.equals(provider_product))){
            throw new RuntimeException("Something error! User cannot get quote form "+provider_product+" even user was assigned active agency code from "+provider_product);
        }
        else return false;
    }

    /*********************************************************************************
     '  Function Name:    isRespondQuoteErrorMessageDisplayed
     '  Purpose:		  verify that is the quote displayed error message or NOT
     '  Params:           provider - Provider name of provider provide quote
                          product - Product name of product provide quote
     '  Returns:          true if the quote cannot provide quote and the error message is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isRespondQuoteErrorMessageDisplayed(String provider, String product){
        List<String> providerAndProductOfQuote = getProviderAndProductList();
        int quoteIndex = providerAndProductOfQuote.indexOf(provider+" - "+product);
        System.out.println("Provide quote error detail: "+getQuoteErrorText(quoteIndex));
        return (isElementDisplayed(By.xpath(String.format(quotePackageErrorMessage1, quoteIndex+1))) ||
                isElementDisplayed(By.xpath(String.format(quotePackageErrorMessage2, quoteIndex+1))));
    }

    /*********************************************************************************
     '  Function Name:    isRespondQuoteErrorMessageDisplayed
     '  Purpose:		  verify that is the quote displayed error message or NOT
     '  Params:           quoteIndex - index of quote in the Quote Container
     '  Returns:          true if the quote cannot provide quote and the error message is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isRespondQuoteErrorMessageDisplayed(int quoteIndex){
        ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
            try {
                findElements(quotePackagesList).get(quoteIndex).click();
                return true;
            } catch (Exception e) {
                clickOnQuotesContainerScrollRightButton();
                return false;
            }
        };
        setWaitForMillis(2000).until(elementIsClickable);
        return (isElementDisplayed(By.xpath(String.format(quotePackageErrorMessage1, quoteIndex+1)),100) ||
                isElementDisplayed(By.xpath(String.format(quotePackageErrorMessage2, quoteIndex+1)),100));
    }

    /*********************************************************************************
     '  Function Name:    selectQuoteOfProduct
     '  Purpose:		  Click on the checkbox of the Quote from provider - product
     '  Params:           provider - Provider name of provider provide quote
                          product - Product name of product provide quote
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage selectQuoteOfProduct( String providerName, String productName){
        List<String> providerAndProductOfQuote = getProviderAndProductList();
        int quoteIndex = providerAndProductOfQuote.indexOf(providerName+" - "+productName);
        WebElement quoteCheckbox = waitForElementToBeClickable(findElements(quoteCheckboxList).get(quoteIndex));
        try{
            ExpectedCondition<Boolean> elementIsClickable = arg0 -> {
                try {
                    findElements(quotePackagesList).get(quoteIndex).click();
                    return true;
                } catch (Exception e) {
                    clickOnQuotesContainerScrollRightButton();
                    return false;
                }
            };
            wait.until(elementIsClickable);
        } catch (TimeoutException timeoutException){
            throw new TimeoutException(String.format("Expected condition failed: waiting for clickable of checkbox of %s (tried for %d second(s) with 500 milliseconds interval)",providerName+" - "+productName, Duration.ofSeconds(EXPLICIT_WAIT).getSeconds()));
        }
        tickCheckbox(quoteCheckbox);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectAllAvailableQuotes
     '  Purpose:		  Click on the checkbox of all available quotes displayed on Quotation Comparison page
     '  Updated History:
    /*********************************************************************************/
    public JourneyQuoteComparisonPage selectAllAvailableQuotes(){
        List<String> providerAndProductOfQuote = getProviderAndProductList();
        scrollLeftToViewQuote(0);
        for (int i=0; i<providerAndProductOfQuote.size(); i++) {
            if(!(isElementDisplayed(By.xpath(String.format(quotePackageErrorMessage1, i+1)),100) || isElementDisplayed(By.xpath(String.format(quotePackageErrorMessage2, i+1)),100))){
                //if (!isDiscountTagDisplayed(i)){        //hard code for select the not-discount quote -> remove when everything clarified
                scrollRightToViewQuote(i);
                WebElement quoteCheckbox = waitForElementToBeClickable(findElements(quoteCheckboxList).get(i));
                tickCheckbox(quoteCheckbox);
            }
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isDiscountTagDisplayed
     '  Purpose:          This function returns Discount tag of quote that it is DISPLAYED or NOT
     '  Returns:		  true if Discount tag is displayed on quote, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDiscountTagDisplayed(int index){
        return isElementDisplayed(By.xpath(listQuotePackagesLocator+"["+(index+1)+"]"+quoteDiscountTag),100);
    }
}