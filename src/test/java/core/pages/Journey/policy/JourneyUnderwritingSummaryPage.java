package core.pages.Journey.policy;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class JourneyUnderwritingSummaryPage extends BasePage {

    @FindBy(xpath = "//h2[@data-testid='journey_page-title' and text()='Underwriting summary']")
    private WebElement underwritingSummaryPageHeading;

    @FindBy(xpath = "//ul[@data-testid='additional_data-list_wrapper']")
    private WebElement underwritingSummaryText;

    @FindBy(xpath = "//div[@data-testid='compliance-wrapper' and @type='info']")
    private WebElement underwritingHelperText;

    public JourneyUnderwritingSummaryPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isUnderwritingSummaryPageDisplayed
     '  Purpose:          This function returns Underwriting Summary page that it is DISPLAYED or NOT
     '  Params:           underwritingType - Underwriting Type short name
     '  Returns:		  true if all elements of Underwriting Summary page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUnderwritingSummaryPageDisplayed(String underwritingType) {
        waitForElementVisibility(underwritingSummaryPageHeading);
        if (underwritingType.equals("MORI") || underwritingType.equals("FMU")){
        return (underwritingSummaryText.isDisplayed() &&
                underwritingHelperText.isDisplayed());
        } else return underwritingSummaryText.isDisplayed();
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingSummaryDetails
     '  Purpose:          This function returns Underwriting Summary details which contain client's requested
     '  Returns:		  String of Underwriting Summary details which contain client's requested
     '  Updated History:
     /*********************************************************************************/
    public String getUnderwritingSummaryDetails(){
        return underwritingSummaryText.getText();
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingHelperText
     '  Purpose:          This function returns underwriting helper text of chosen underwriting type and provider
     '  Returns:		  String of underwriting helper text of chosen underwriting type and provider
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingHelperText(){
        return underwritingHelperText.getText();
    }
}
