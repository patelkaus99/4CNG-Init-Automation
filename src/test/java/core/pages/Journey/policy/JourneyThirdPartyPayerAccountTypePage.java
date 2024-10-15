package core.pages.Journey.policy;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JourneyThirdPartyPayerAccountTypePage extends BasePage {

    @FindBy(xpath = "//h2[@data-testid='journey_page-title' and text()='Third party Payer account type']")
    private WebElement thirdPartyPayerAccountTypePageHeading;

    @FindBy(id = "third_party_payer_account_type")
    private WebElement accountTypeDropdown;

    public JourneyThirdPartyPayerAccountTypePage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isThirdPartyPayerAccountTypePageDisplayed
     '  Purpose:          This function returns Third party Payer account type page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Third party Payer account type page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isThirdPartyPayerAccountTypePageDisplayed() {
        waitForElementVisibility(thirdPartyPayerAccountTypePageHeading);
        return (accountTypeDropdown.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAccountType
     '  Purpose:          Select Payer account type in Account type dropdown list
     '  Param:            payerAccountType - Payer account type
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerAccountTypePage selectOptionOfAccountType(String payerAccountType){
        selectDropdownOption(accountTypeDropdown, payerAccountType);
        return this;
    }
}
