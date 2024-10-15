package core.pages.ManageMyOrganisation;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyOrganisationApprovalTab extends BasePage {

    private final By myOrganisationPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()]");
    private final By approvalTab = By.xpath("//li[@data-testid='tab-approval']/a");

    private final By bypassDueDiligenceCheckbox = By.xpath("//div[@data-testid='bypass_due_diligence-checkbox-checkbox']");

    private final By activateButton = By.xpath("//button[@data-testid='activate-button']");

    private String toggleButtonOfCompletedOnlineApplicationReceivedXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[1]";
    private String toggleButtonOfCompaniesHouseCheckXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[2]";
    private String toggleButtonOfFCARegistrationNumberCheckXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[3]";
    private String toggleButtonOfAgencyCodeCheckXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[4]";
    private String toggleButtonOfReviewCheckXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[5]";
    private String toggleButtonOfGeneralInternetChecksXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[6]";
    private String toggleButtonOfCreditChecksXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[7]";
    private String toggleButtonOfFinalChecksXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[8]";
    private String toggleButtonOfConfirmationAndCountersignatureXpathLocator = "(//div[contains(@data-testid,'due_diligence_item') and contains(@data-testid,'-toggle-options')])[9]";

    public MyOrganisationApprovalTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isOrganisationApprovalPageDisplayed
     '  Purpose:          This function returns Organisation page > Approval tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Organisation page > Approval tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOrganisationApprovalPageDisplayed() {
        waitForVisibilityOfElementLocated(myOrganisationPageHeading);
        return (isElementDisplayed(bypassDueDiligenceCheckbox) &&
                isElementDisplayed(By.xpath(toggleButtonOfCompletedOnlineApplicationReceivedXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfCompaniesHouseCheckXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFCARegistrationNumberCheckXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAgencyCodeCheckXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfReviewCheckXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfGeneralInternetChecksXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfCreditChecksXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFinalChecksXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfConfirmationAndCountersignatureXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    isApprovalTabSelected
     '  Purpose:          This function returns Approval tab that it is SELECTED or NOT
     '  Returns:		  true if Approval tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isApprovalTabSelected() {
        return (isElementDisplayedWithColor(findElement(approvalTab), ElementColor.SELECTED_TAB_LABEL.color));
    }

    /*********************************************************************************
     '  Function Name:    clickBypassDueDiligenceCheckbox
     '  Purpose:		  tick on Bypass Due Diligence checkbox
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationApprovalTab clickBypassDueDiligenceCheckbox(){
        click(bypassDueDiligenceCheckbox);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickActivateButton
     '  Purpose:		  click on Activate button
     '  Updated History:
    /*********************************************************************************/
    public MyOrganisationApprovalTab clickActivateButton(){
        click(activateButton);
        return this;
    }
}
