package core.pages.Journey.policy;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.Table;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyOnboardPolicyPage extends BasePage {
    private Table table;

    public final By onboardPolicyPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Onboard policy']");

    private final By onboardPolicyNoteText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");
    private final By onboardPolicySuccessNoteText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='success']");

    private final By submitApplicationButton = By.xpath("//button[@data-testid='submit-button']");
    private final By viewPolicyButton = By.xpath("//a[@data-testid='view_policy-button']");
    private final By printApplicationButton = By.xpath("//button[@data-testid='view_policy-button']");
    private final By backToClientsButton = By.xpath("//a[@data-testid='back_to_clients-button']");

    private final By onboardPolicyErrorTableTitle = By.xpath("//h4[text()='Onboarding errors']");
    private String onboardPolicyErrorTableCellsLocator = "//div[contains(@data-testid,'test-row')]/%s/span";

    public JourneyOnboardPolicyPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isOnboardPolicyPageDisplayed
     '  Purpose:          This function returns Onboard Policy page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Onboard Policy page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOnboardPolicyPageDisplayed() {
        waitForVisibilityOfElementLocated(onboardPolicyPageHeading);
        return (isOnboardPolicyTextDisplayed() && isElementDisplayed(submitApplicationButton));
    }

    /*********************************************************************************
     '  Function Name:    isOnboardPolicyTextDisplayed
     '  Purpose:          This function returns Onboard Policy text that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Onboard Policy text is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOnboardPolicyTextDisplayed() {
        String onboardPolicyNote = "Purchase the policy\n" +
                "Press the button below to onboard the policy with the provider";
        return (getElementText(onboardPolicyNoteText).equals(onboardPolicyNote));
    }

    /*********************************************************************************
     '  Function Name:    clickSubmitApplicationButton
     '  Purpose:		  click on Submit Application button
     '  Updated History:
    /*********************************************************************************/
    public JourneyOnboardPolicyPage clickSubmitApplicationButton(){
        click(submitApplicationButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickViewPolicyButton
     '  Purpose:		  click on View policy button
     '  Updated History:
    /*********************************************************************************/
    public JourneyOnboardPolicyPage clickViewPolicyButton(){
        waitForVisibilityOfElementLocated(onboardPolicyPageHeading);
        click(viewPolicyButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickViewPolicyButton
     '  Purpose:		  click on View policy button
     '  Updated History:
    /*********************************************************************************/
    public JourneyOnboardPolicyPage clickPrintApplicationButton(){
        waitForVisibilityOfElementLocated(onboardPolicyPageHeading);
        click(printApplicationButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickBackToClientButton
     '  Purpose:		  click on Back to client button
     '  Updated History:
    /*********************************************************************************/
    public JourneyOnboardPolicyPage clickBackToClientButton(){
        click(backToClientsButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getOnboardPolicySuccessfulText
     '  Purpose:          This function returns string of Onboard successful displayed on success text message after onboard successfully
     '  Returns:		  String of Onboard successfully
     '  Updated History:
    /*********************************************************************************/
    public String getOnboardPolicySuccessfulText() {
        return getElementText(onboardPolicySuccessNoteText);
    }

    /*********************************************************************************
     '  Function Name:    getPolicyReferenceID
     '  Purpose:          This function returns string of policy reference ID displayed on success text message after onboard successfully
     '  Returns:		  String of policy reference ID
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyReferenceID() {
        waitForVisibilityOfElementLocated(onboardPolicySuccessNoteText);
        String policyReferenceNumber = getElementText(onboardPolicySuccessNoteText).split("ref is ")[1];
        if (policyReferenceNumber.endsWith(".")){
            return StringArrayUtils.removeLastChar(policyReferenceNumber);
        } else {
            return policyReferenceNumber;
        }
    }

    /*********************************************************************************
     '  Function Name:    isOnboardPolicySuccessfulMessageDisplayed
     '  Purpose:          This function returns Onboard Policy successful text that it is DISPLAYED or NOT
     '  Returns:		  true if Text of Onboard Policy successful message is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOnboardPolicySuccessfulMessageDisplayed() {
        waitForVisibilityOfElementLocated(onboardPolicyPageHeading);
        waitForVisibilityOfElementLocated(onboardPolicySuccessNoteText,50000);       //wait for 50s
        System.out.println("Success message: "+getElementText(onboardPolicySuccessNoteText));
        return isElementDisplayed(onboardPolicySuccessNoteText);
    }

    /*********************************************************************************
     '  Function Name:    isOnboardPolicySuccessfulTextDisplayed
     '  Purpose:          This function returns Onboard Policy successful text that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Onboard Policy successful text is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOnboardPolicySuccessfulTextDisplayed(TestContext context) {
        waitForVisibilityOfElementLocated(onboardPolicyPageHeading);
        waitForVisibilityOfElementLocated(onboardPolicySuccessNoteText,50000);       //wait for 50s
        String onboardPolicyNote = "Policy successfully onboarded\n" +
//                "This policy has already been successfully onboarded.";
                "Successfully onboarded your policy with "+context.clientJourneyContext.getProvider()+", ref is ";
        return (getElementText(onboardPolicySuccessNoteText).contains(onboardPolicyNote));
    }

    /*********************************************************************************
     '  Function Name:    isOnboardPolicyErrorTableDisplayed
     '  Purpose:          This function returns Onboard error table that it is DISPLAYED or NOT
     '  Returns:		  true if table of Onboard Policy error is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOnboardPolicyErrorTableDisplayed() {
        waitForVisibilityOfElementLocated(onboardPolicyPageHeading);
        return isElementDisplayed(onboardPolicyErrorTableTitle,1000) && table.isTableDisplayed();
    }

    /*********************************************************************************
     '  Function Name:    getErrorDescription
     '  Purpose:		  get string of error description shown in last row of Onboard Error table
     '  Results:          list string of error description shown in last row
     '  Updated History:
    /*********************************************************************************/
    public String getErrorDescription(){
        table.waitForTableReady(By.xpath(String.format(onboardPolicyErrorTableCellsLocator, "")), 0);
        return getElementText(By.xpath("("+String.format(onboardPolicyErrorTableCellsLocator,"div[2]")+")[last()]"));
    }
}
