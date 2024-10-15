package core.pages.AddNetwork;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNetworkPage extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()='Add network']")
    private WebElement addNetworkPageHeading;

    @FindBy(id = "name")
    private WebElement networkNameTextbox;

    @FindBy(id = "description")
    private WebElement descriptionTextarea;

    @FindBy(id = "address.postcode")
    private WebElement postCodeTextbox;

    @FindBy(xpath = "//button[contains(@data-testid,'address')]")
    private WebElement searchButton;

    @FindBy(xpath = "//button[@data-testid='enter_manually-button']")
    private WebElement enterManuallyButton;

    @FindBy(id = "phone_number")
    private WebElement phoneNumberTextbox;

    @FindBy(id = "company_registration_number")
    private WebElement registrationNumberTextbox;

    @FindBy(id = "fca_reference")
    private WebElement fcaReferenceTextbox;

    @FindBy(id = "contact_first_name")
    private WebElement contactFirstNameTextbox;

    @FindBy(id = "contact_last_name")
    private WebElement contactLastNameTextbox;

    @FindBy(id = "contact_email_address")
    private WebElement contactEmailTextbox;

    @FindBy(xpath = "//button[contains(@data-testid,'create_network')]")
    private WebElement createNetworkButton;

    @FindBy(xpath = "//button[contains(@data-testid,'cancel')]")
    private WebElement cancelButton;

    @FindBy(id = "address_address_select")
    private WebElement addressDropdown;

    @FindBy(id = "address.line_one")
    private WebElement lineOneTextbox;

    @FindBy(id = "address.line_two")
    private WebElement lineTwoTextbox;

    @FindBy(id = "address.city")
    private WebElement cityTextbox;

    @FindBy(id = "address.county")
    private WebElement countyTextbox;

    public AddNetworkPage (WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAddNetworkPageDisplayed
     '  Purpose:          This function returns Add Network page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Add Network page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAddNetworkPageDisplayed() {
        waitForElementVisibility(addNetworkPageHeading);
        return (networkNameTextbox.isDisplayed() &&
                descriptionTextarea.isDisplayed() &&
                postCodeTextbox.isDisplayed() &&
                enterManuallyButton.isDisplayed() &&
                phoneNumberTextbox.isDisplayed() &&
                registrationNumberTextbox.isDisplayed() &&
                fcaReferenceTextbox.isDisplayed() &&
                contactFirstNameTextbox.isDisplayed() &&
                contactLastNameTextbox.isDisplayed() &&
                contactEmailTextbox.isDisplayed() &&
                createNetworkButton.isDisplayed() &&
                cancelButton.isDisplayed());
    }
}
