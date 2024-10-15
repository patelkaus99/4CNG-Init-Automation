package core.pages.QuickQuote;

import core.context.TestContext;
import core.api.AgencyCode.AgencyCodeApi;
import core.pages.BasePage;
import core.pages.generic.DataList;
import core.utils.StringArrayUtils;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.FindBy;

import java.io.ByteArrayInputStream;
import java.util.*;
import java.util.stream.Collectors;

public class QuickQuoteProviderSection extends BasePage {
    private AgencyCodeApi agencyCodeApi;

    @FindBy(xpath = "//img/following-sibling::h3")
    private List<WebElement> providerHeader;

    private String quoteResultsListLocator = "//main[@id='page-content']/div[4]/div/div[2]";

    private String quoteContainersLocator = "//img/following-sibling::h3[contains(text(),'%s')]/parent::div/parent::div";

    private String quickQuoteDetailLocator = "//img/following-sibling::h3[text()='%s']/parent::div/following-sibling::div";

    private String indicatorOfQuickQuoteLocator = quickQuoteDetailLocator + "//div[text()='%s']";

    private String policyPackagesLocator = quickQuoteDetailLocator + "//h3[text()='%s']";

    private String respondQuoteErrorMessage = quickQuoteDetailLocator + "//strong[text()]";

    @FindBy(xpath = "//h3[text()='Standard Policy']/parent::div/following-sibling::div//h2")
    private List<WebElement> standardPoliciesPrice;

    private DataList dataList;

    public QuickQuoteProviderSection(WebDriver driver){
        super(driver);
        dataList = new DataList(driver);
    }

    /*********************************************************************************
     '  Function Name:    isQuickQuoteOfProviderWithKeywordDisplayed
     '  Purpose:		  verify Quick Quote package of Provider, which contains or equals keyword, is displayed without any error
     '  Params:     fullProductName - Fullname of Product (format: Provider full name - Product full name)
                    frequency - payment frequency
     '  Returns:
                    true if all elements of Quick Quote package is displayed, otherwise false
                    throw Error if there is no quick quote matching with keyword
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuickQuoteOfProviderWithKeywordDisplayed(String fullProductName, String frequency){
        try {
            //scroll to Quick Quote package of provider
            WebElement quickQuotePackage = findElement("xpath", String.format(quoteContainersLocator, fullProductName));
            scrollFromElementByGivenAmount(findElement("xpath", String.format(quoteContainersLocator+"/div[2]/div[1]/div[last()]", fullProductName)),new Point(0,100));
            //scrollToElement(quickQuotePackage);
            Allure.addAttachment("Quick quote result of " +fullProductName+":",
                    new ByteArrayInputStream(quickQuotePackage.getScreenshotAs(OutputType.BYTES)));
            return isIndicatorOfQuickQuoteDisplayed(fullProductName, frequency) && isPolicyPackagesDisplayed(fullProductName)
                    && (!isRespondQuoteErrorMessageDisplayed(fullProductName));
        } catch (Exception e){
            throw new IllegalStateException("There is no quick quote from " + fullProductName);
        }
    }

    /*********************************************************************************
     '  Function Name:    isAnyQuickQuoteDisplayed
     '  Purpose:		  verify that is there any Quick Quote package result displayed
     '  Returns:          true if There is any Quote package displayed, otherwise false
     '  Updated History:
     /*********************************************************************************/
    public boolean isAnyQuickQuoteDisplayed(){
        return isElementDisplayed(By.xpath(quoteResultsListLocator));
    }

    /*********************************************************************************
     '  Function Name:    isQuickQuoteOfAllProvidersDisplayed
     '  Purpose:		  verify if all Quick Quotes are showing enough or any quotes are missing
     '  Params:           context - test context shared with products' data
     '  Returns:          true if all Quick Quote package are displayed, no one is missing, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuickQuoteOfAllProvidersDisplayed(TestContext context){
        agencyCodeApi = new AgencyCodeApi(context);
        //Get list of Provider - Products return Quick quote displayed in UI
        List<String> listProductReturnQQ = getProviderHeaderList();
        //Get list of Provider - Products, which valid agency code is assigned to user
        List<String> listProductHasActiveAgencyCodeAssigned = new ArrayList<>(agencyCodeApi.getProductNameWithActiveAgencyCode().keySet());

        List<String> listProductNotDisplayedQQ = listProductHasActiveAgencyCodeAssigned.stream().filter(element -> !listProductReturnQQ.contains(element)).collect(Collectors.toList());
        if (listProductNotDisplayedQQ.isEmpty()){
            return true;
        }else {
            System.out.println("Quick quote of "+listProductNotDisplayedQQ.toString().replace("[","").replace("]","")+" NOT displayed");
            return false;
        }
    }

    /*********************************************************************************
     '  Function Name:    areQuickQuotesSortedInAscendingOrderOfStandardPolicyPrice
     '  Purpose:		  verify Quick Quotes package are sorted by ascending Standard Policy's price or NOT
     '  Returns:          true if Quick Quote package are sorted by ascending Standard Policy's price, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean areQuickQuotesSortedInAscendingOrderOfStandardPolicyPrice() {
        //Get list all Standard Policies' price displayed on UI
        List<Double> standardPoliciesPriceList = getStandardPoliciesPriceList();
        System.out.println("List of Standard Policy prices displayed from top to bottom: "+standardPoliciesPriceList.toString());

        return StringArrayUtils.isSortedAscending(standardPoliciesPriceList);
    }

    /*********************************************************************************
     '  Function Name:    getProviderHeaderList
     '  Purpose:		  get list Provider's header name displayed on UI
     '  Returns:          list String of Provider's header name
     '  Updated History:
    /*********************************************************************************/
    public List<String> getProviderHeaderList(){
        List<String> providerHeaderList = new ArrayList<>();
        providerHeader.forEach(value -> providerHeaderList.add(value.getText()));
        return providerHeaderList;
    }

    /*********************************************************************************
     '  Function Name:    getStandardPolicyPriceList
     '  Purpose:		  get list all Standard Policies' price displayed on UI
     '  Returns:          list Double of all Standard Policies' price
     '  Updated History:
    /*********************************************************************************/
    public List<Double> getStandardPoliciesPriceList(){
        List<Double> standardPoliciesPriceList = new ArrayList<>();
        standardPoliciesPrice.forEach(value -> standardPoliciesPriceList.add(Double.parseDouble(value.getText().replace("£",""))));
        return standardPoliciesPriceList;
    }

    /*********************************************************************************
     '  Function Name:    isIndicatorOfQuickQuoteDisplayed
     '  Purpose:		  verify that 6 indicators of quick quote packages are displayed without any error
     '  Params:
                          providerPackageName - name of provider for quick quote package
                          frequency - payment frequency
     '  Returns:          true if all indicators of quick quote package are displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isIndicatorOfQuickQuoteDisplayed(String providerPackageName, String frequency){
        boolean isFirstIndicatorDisplayed = false;
        if (frequency.equalsIgnoreCase("Monthly")) {
            isFirstIndicatorDisplayed = findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Per month")).isDisplayed();
        } else if (frequency.equalsIgnoreCase("Annually")){
            isFirstIndicatorDisplayed = findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Per year")).isDisplayed();
        }
        return isFirstIndicatorDisplayed &&
                findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Cancer")).isDisplayed() &&
                findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Excess")).isDisplayed() &&
                findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Hospital list")).isDisplayed() &&
                findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Outpatient limit")).isDisplayed() &&
                findElement("xpath", String.format(indicatorOfQuickQuoteLocator, providerPackageName, "Underwriting")).isDisplayed();
    }

    /*********************************************************************************
     '  Function Name:    isPolicyPackagesDisplayed
     '  Purpose:		  verify that 3 policy packages are DISPLAYED or NOT
     '  Params:           providerPackageName - name of provider for quick quote package
     '  Returns:          true if all 3 policy packages are displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPolicyPackagesDisplayed(String providerPackageName){
        return findElement("xpath", String.format(policyPackagesLocator, providerPackageName, "Basic Policy")).isDisplayed() &&
                findElement("xpath", String.format(policyPackagesLocator, providerPackageName, "Standard Policy")).isDisplayed() &&
                findElement("xpath", String.format(policyPackagesLocator, providerPackageName, "Comprehensive Policy")).isDisplayed();
    }

    /*********************************************************************************
     '  Function Name:    isRespondQuoteErrorMessageDisplayed
     '  Purpose:		  verify that response quote error message is DISPLAYED or NOT
     '  Params:           providerPackageName - name of provider for quick quote package
     '  Returns:          true if there is at least 1 response quote error message displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isRespondQuoteErrorMessageDisplayed(String providerPackageName){
        return isElementDisplayed(By.xpath("("+String.format(respondQuoteErrorMessage, providerPackageName)+")[1]"),100);
    }
}
