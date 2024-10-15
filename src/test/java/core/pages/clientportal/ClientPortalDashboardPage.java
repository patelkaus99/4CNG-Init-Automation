package core.pages.clientportal;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalDashboardPage extends BasePage {
    private final By dashboardPageHeading = By.xpath("//h1[@data-testid='dashboard_heading' and text()='Welcome to your Client Portal']");
    private final By logoutButton = By.xpath("//div[@data-testid='logout-button']");

    private final By policiesButton = By.xpath("//a[@data-testid='policies-button']");
    private final By quotesButton = By.xpath("//a[@data-testid='quotes-button']");

    public ClientPortalDashboardPage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isClientPortalDashboardPageDisplayed
     '  Purpose:          This function returns Dashboard page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Dashboard page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientPortalDashboardPageDisplayed() {
        waitForVisibilityOfElementLocated(dashboardPageHeading);
        return (isElementDisplayed(policiesButton) &&
                isElementDisplayed(quotesButton));
    }

    /*********************************************************************************
     '  Function Name:    clickLogoutButton
     '  Purpose:		  click on Logout button
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDashboardPage clickLogoutButton(){
        click(logoutButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickPoliciesButton
     '  Purpose:		  click on Policies user button
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDashboardPage clickPoliciesButton(){
        click(policiesButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickQuotesButton
     '  Purpose:		  click on Quotes button
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDashboardPage clickQuotesButton(){
        click(quotesButton);
        return this;
    }
}
