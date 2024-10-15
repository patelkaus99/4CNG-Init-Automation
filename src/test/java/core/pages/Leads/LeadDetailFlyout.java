package core.pages.Leads;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LeadDetailFlyout extends BasePage {

    private final By leadNameLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//h2[contains(@data-testid,'heading')and text()]");

    private final By createdDateTimeLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//p[contains(@data-testid,'small_text')]");

    private final By leadTypeAndSourceLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div/div[1]/div[1]//span");
    private final By leadGenderAtBirthLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div/div[1]/div[2]//span");
    private final By leadEmailLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div/div[1]/div[3]//span");
    private final By leadPrimaryPhoneLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]/div[1]/div/div[1]/div[4]//span");
    private final By leadDispositionLabel = By.xpath("//div[contains(@data-testid,'flyout_panel-body')]//label[text()='Disposition']/following-sibling::div/span");

    private String startJourneyButtonXpathLocator = "//button[@data-testid='start_journey-button']";

    private final By closeButton = By.xpath("//button[contains(@data-testid,'flyout_panel-body_close')]");

    public LeadDetailFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    getLeadNameLabel
     '  Purpose:          get Lead's name displayed on UI
     '  Returns:          Lead's name on UI
     '  Updated History:
    /*********************************************************************************/
    public String getLeadNameLabel(){
        return getElementText(leadNameLabel);
    }

    /*********************************************************************************
     '  Function Name:    getLeadTypeAndSourceLabel
     '  Purpose:          get Lead's type and source displayed on UI
     '  Returns:          Lead's type and source on UI
     '  Updated History:
    /*********************************************************************************/
    public String getLeadTypeAndSourceLabel(){
        return getElementTextAndScrollUpToElement(leadTypeAndSourceLabel);
    }

    /*********************************************************************************
     '  Function Name:    getLeadGenderAtBirthLabel
     '  Purpose:          get Lead's gender at birth displayed on UI
     '  Returns:          Lead's gender at birth on UI
     '  Updated History:
    /*********************************************************************************/
    public String getLeadGenderAtBirthLabel(){
        return getElementTextAndScrollUpToElement(leadGenderAtBirthLabel);
    }

    /*********************************************************************************
     '  Function Name:    getLeadEmailLabel
     '  Purpose:          get Lead's email address displayed on UI
     '  Returns:          Lead's email address on UI
     '  Updated History:
    /*********************************************************************************/
    public String getLeadEmailLabel(){
        return getElementTextAndScrollUpToElement(leadEmailLabel);
    }

    /*********************************************************************************
     '  Function Name:    getLeadPrimaryPhoneNumberLabel
     '  Purpose:          get Lead's primary phone number displayed on UI
     '  Returns:          Lead's primary phone number on UI
     '  Updated History:
    /*********************************************************************************/
    public String getLeadPrimaryPhoneNumberLabel(){
        String[] phoneString = getElementTextAndScrollUpToElement(leadPrimaryPhoneLabel).split(" "); //Phone label format is 'xxxxxxxxxxx (Primary)'
        return phoneString[0];
    }

    /*********************************************************************************
     '  Function Name:    clickStartJourneyButton
     '  Purpose:          click on Start Journey button on flyout panel
     '  Updated History:
    /*********************************************************************************/
    public LeadDetailFlyout clickStartJourneyButton(){
        waitForElementToBeClickable(By.xpath(startJourneyButtonXpathLocator));
        click(By.xpath(startJourneyButtonXpathLocator));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCloseButton
     '  Purpose:          click on 'X' button to close the flyout
     '  Updated History:
    /*********************************************************************************/
    public LeadDetailFlyout clickCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isAccountSDetailMatchedWithCreatedLeadSDetail
     '  Purpose:         This function verify that displayed information of created lead on Flyout is matched with inputted data
     '  Params:
                leadType - Lead's type data
                leadSource - Lead's source data
                leadGender - Lead's gender at birth data
                title - Lead's title data
                firstName - Lead's first name data
                lastName - Lead's last name data
                leadEmail - Lead's email address data
                leadPhone - Lead's phone number data
     '  Returns:
                true if all displayed information of created lead on Flyout is matched with inputted data, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAccountSDetailMatchedWithCreatedLeadSDetail(String leadType, String leadSource, String leadGender, String title,
                                                                 String firstName, String lastName, String leadEmail, String leadPhone){
        String expectedLeadNameLabel;
        waitForVisibilityOfElementLocated(leadNameLabel);
        if (title.equalsIgnoreCase("other")){
            expectedLeadNameLabel = firstName+" "+lastName;
        } else {
            expectedLeadNameLabel = title+" "+firstName+" "+lastName;
        }
        return (getLeadNameLabel().equals(expectedLeadNameLabel) &&
                getLeadTypeAndSourceLabel().equals(leadType+", "+leadSource) &&
                getLeadGenderAtBirthLabel().equals(leadGender) &&
                getLeadEmailLabel().equals(leadEmail) &&
                getLeadPrimaryPhoneNumberLabel().equals(leadPhone));
    }
}
