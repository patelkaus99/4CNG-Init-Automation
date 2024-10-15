package core.pages.Journey.policy;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyPaymentSetupPage extends BasePage {
    private ToggleButton toggleButton;

    private final By paymentSetupPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Payment setup']");
    private final By paymentFrequencyLabel = By.xpath("//h3[@data-testid='payment_frequency-h3']");
    private final By paymentAmountLabel = By.xpath("//h3[@data-testid='payment_amount-h3']");

    private String toggleButtonOfWillUsePersonalAccountPayPolicy = "//div[@data-testid='policy_holder_paying-toggle-options']";

    public JourneyPaymentSetupPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPaymentSetupPageDisplayed
     '  Purpose:          This function returns Payment Setup page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Payment Setup page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPaymentSetupPageDisplayed() {
        waitForVisibilityOfElementLocated(paymentSetupPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfWillUsePersonalAccountPayPolicy)));
    }

    /*********************************************************************************
     '  Function Name:    getPaymentFrequency
     '  Purpose:          This function returns String of Payment frequency displayed on Payment set up page
     '  Returns:		  String of Payment frequency
     '  Updated History:
    /*********************************************************************************/
    public String getPaymentFrequency(){
        return getElementText(paymentFrequencyLabel);
    }

    /*********************************************************************************
     '  Function Name:    getPaymentAmount
     '  Purpose:          This function returns String of Payment amount displayed on Payment set up page
     '  Returns:		  String of Payment amount
     '  Updated History:
    /*********************************************************************************/
    public String getPaymentAmount(){
        return getElementText(paymentAmountLabel);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfWillUsePersonalAccountPayPolicyQuestion
     '  Purpose:          Select option Yes/No of Will use personal account to pay policy Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyPaymentSetupPage selectOptionOfWillUsePersonalAccountPayPolicyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfWillUsePersonalAccountPayPolicy, option);
        return this;
    }
}
