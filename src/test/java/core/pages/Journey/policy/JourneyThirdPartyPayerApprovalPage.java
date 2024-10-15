package core.pages.Journey.policy;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyThirdPartyPayerApprovalPage extends BasePage {
    private ToggleButton toggleButton;

    private final By thirdPartyPayerApprovalPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Third Party Payer Approval']");
    private final By thirdPartyPayerApprovalIntroducedText = By.xpath("//div[@type='info' and @data-testid='compliance-wrapper']");

    private String toggleButtonOfApprovalByThirdPartyPayerXpathLocator = "//div[@data-testid='third_party_payer_approval-toggle-options']";

    public JourneyThirdPartyPayerApprovalPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isThirdPartyPayerApprovalPageDisplayed
     '  Purpose:          This function returns Third Party Payer Approval page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Third Party Payer Approval page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isThirdPartyPayerApprovalPageDisplayed() {
        waitForVisibilityOfElementLocated(thirdPartyPayerApprovalPageHeading);
        return isElementDisplayed(By.xpath(toggleButtonOfApprovalByThirdPartyPayerXpathLocator));
    }

    /*********************************************************************************
     '  Function Name:    getThirdPartyPayerApprovalIntroducedText
     '  Purpose:		  get introduced text displayed on Third Party Payer Approval page
     '  Returns:          String of introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getThirdPartyPayerApprovalIntroducedText(){
        return getElementText(thirdPartyPayerApprovalIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApprovalByThirdPartyPayerQuestion
     '  Purpose:          Select option Yes/No of Approval by third party payer Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyThirdPartyPayerApprovalPage selectOptionOfApprovalByThirdPartyPayerQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApprovalByThirdPartyPayerXpathLocator, option);
        return this;
    }
}
