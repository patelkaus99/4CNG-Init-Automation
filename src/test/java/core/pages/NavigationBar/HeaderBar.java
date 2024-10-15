package core.pages.NavigationBar;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HeaderBar extends BasePage {

    @FindBy(xpath = "//a[@data-testid='user_info-wrapper']")
    private WebElement userInfoButton;

    @FindBy(xpath = "//div[@data-testid='self-service-notifications']")
    private WebElement notificationBellButton;

    @FindBy(xpath = "//div[@data-testid='logout-button']")
    private WebElement logoutButton;

    @FindBy(id = "notifications_dropdown")
    private WebElement inappNotificationDropdown;

    @FindBy(xpath = "//div[@id='notifications_dropdown']//a[@data-testid='all_notifications-button']")
    private WebElement notificationsButton;

    public HeaderBar(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    clickLogoutButton
     '  Purpose:		  click Logout button in header bar
     '  Updated History:
    /*********************************************************************************/
    public HeaderBar clickLogoutButton() {
        waitForElementVisibility(logoutButton);
        click(logoutButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickNotificationBellButton
     '  Purpose:		  click Bell button in header bar
     '  Updated History:
    /*********************************************************************************/
    public HeaderBar clickNotificationBellButton() {
        waitForElementVisibility(notificationBellButton);
        click(notificationBellButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isInappNotificationDisplayed
     '  Purpose:          This function returns in-app notification dropdown that it is DISPLAYED or NOT
     '  Returns:		  true if in-app notification dropdown is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isInappNotificationDisplayed(){
        return (inappNotificationDropdown.isDisplayed() &&
                notificationsButton.isDisplayed());
    }
}