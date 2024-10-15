package core.pages.CommissionRates;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommissionRatesPage extends BasePage {

    private final By commissionRatesPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Commission Rates']");

    private final String providerBlock = "//h3[text()='%s']/parent::div";
    private final String addCommissionRatesButton = "//h3[text()='%s']/following-sibling::div/button[@data-testid='add-button']";
    private final String providerBlockExtendButton = "//h3[text()='%s']/following-sibling::div/*[2]";

    public CommissionRatesPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isCommissionRatesPageDisplayed
     '  Purpose:          This function returns Commission Rates page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Commission Rates page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCommissionRatesPageDisplayed() {
        waitForVisibilityOfElementLocated(commissionRatesPageHeading);
        return (true);
    }

    /*********************************************************************************
     '  Function Name:    clickAddButton
     '  Purpose:		  click on Add+ button in provider block
     '  Param:            provider - String provider name (Aviva/Bupa/AXA Health/The Exeter/VitalityHealth)
     '  Updated History:
    /*********************************************************************************/
    public CommissionRatesPage clickAddButton(String provider){
        waitForVisibilityOfElementLocated(By.xpath(String.format(providerBlock,provider)));
        click(By.xpath(String.format(addCommissionRatesButton,provider)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickExtendButtonOnProviderBlock
     '  Purpose:		  click on extend button in provider block
     '  Param:            provider - String provider name (Aviva/Bupa/AXA Health/The Exeter/VitalityHealth)
     '  Updated History:
    /*********************************************************************************/
    public CommissionRatesPage clickExtendButtonOnProviderBlock(String provider){
        waitForVisibilityOfElementLocated(By.xpath(String.format(providerBlock,provider)));
        click(By.xpath(String.format(providerBlockExtendButton,provider)));
        return this;
    }

}