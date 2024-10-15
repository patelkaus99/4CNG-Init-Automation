package core.pages.Journey.Aviva;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAvivaPolicyDetailsPage extends BasePage {

    private final By avivaPolicyDetailsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Aviva policy details']");

    private final By policyNumberTextbox = By.id("aviva_policy_number");
    private final By memberNumberTextbox = By.id("aviva_member_number");

    public JourneyAvivaPolicyDetailsPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAvivaPolicyDetailsPageDisplayed
     '  Purpose:          This function returns Aviva Policy Details page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Aviva Policy Details page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAvivaPolicyDetailsPageDisplayed() {
        waitForVisibilityOfElementLocated(avivaPolicyDetailsPageHeading);
        return (isElementDisplayed(policyNumberTextbox) && isElementDisplayed(memberNumberTextbox));
    }

    /*********************************************************************************
     '  Function Name:    enterPolicyNumber
     '  Purpose:		  enter policy number of last policy in Policy number textbox
     '  Params:			  policyNumber - last policy's policy number
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaPolicyDetailsPage enterPolicyNumber(String policyNumber){
        clearAndSendKeys(policyNumberTextbox, policyNumber);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterMemberNumber
     '  Purpose:		  enter member number of last policy in Member number textbox (if applicable)
     '  Params:			  memberNumber - last policy's member number
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaPolicyDetailsPage enterMemberNumber(String memberNumber){
        clearAndSendKeys(memberNumberTextbox, memberNumber);
        return this;
    }
}
