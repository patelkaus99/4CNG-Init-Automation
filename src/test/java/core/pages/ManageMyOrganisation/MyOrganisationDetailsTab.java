package core.pages.ManageMyOrganisation;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyOrganisationDetailsTab extends BasePage {

    private final By manageOrganisationPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()]");
    private final By detailsTab = By.xpath("//li[@data-testid='tab-details']/a");

    private final By companyNameLabel = By.xpath("//label[text()='Company name']/following-sibling::div/span");
    private final By descriptionLabel = By.xpath("//label[text()='Description']/following-sibling::div/span");
    private final By addressListLabel = By.xpath("//label[text()='Address']/following-sibling::div/p");
    private final By phoneNumberLabel = By.xpath("//label[text()='Phone number']/following-sibling::div/span");
    private final By registrationNumberLabel = By.xpath("//label[text()='Registration number']/following-sibling::div/span");
    private final By fcaReferenceLabel = By.xpath("//label[text()='FCA reference']/following-sibling::div/span");
    private final By companyWebsiteLabel = By.xpath("//label[text()='Company website']/following-sibling::div/span");
    private final By primaryContactNameLabel = By.xpath("//label[text()='Primary contact name']/following-sibling::div/span");
    private final By primaryContactEmailLabel = By.xpath("//label[text()='Primary contact email']/following-sibling::div/span");
    private final By updateOrganisationInformationButton = By.xpath("//button[@data-testid='update_organisation_information-button']");

    public MyOrganisationDetailsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isOrganisationDetailsPageDisplayed
     '  Purpose:          This function returns Organisation page > Details tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Organisation page > Details tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isOrganisationDetailsPageDisplayed() {
        waitForVisibilityOfElementLocated(manageOrganisationPageHeading);
        return (isDetailsTabSelected() &&
                isElementDisplayed(companyNameLabel) &&
                isElementDisplayed(descriptionLabel) &&
                findElements(addressListLabel).size() != 0 &&
                isElementDisplayed(phoneNumberLabel) &&
                isElementDisplayed(fcaReferenceLabel) &&
                isElementDisplayed(companyWebsiteLabel) &&
                isElementDisplayed(primaryContactNameLabel) &&
                isElementDisplayed(primaryContactEmailLabel) &&
                isElementDisplayed(updateOrganisationInformationButton));
    }

    /*********************************************************************************
     '  Function Name:    isDetailsTabSelected
     '  Purpose:          This function returns Details tab that it is SELECTED or NOT
     '  Returns:		  true if Details tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDetailsTabSelected() {
        return (isElementDisplayedWithColor(findElement(detailsTab), ElementColor.SELECTED_TAB_LABEL.color));
    }
}