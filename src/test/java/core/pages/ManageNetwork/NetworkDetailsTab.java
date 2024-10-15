package core.pages.ManageNetwork;

import core.enums.ElementColor;
import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class NetworkDetailsTab extends BasePage {

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageNetworkPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-details']/a")
    private WebElement detailsTab;

    @FindBy(xpath = "//label[text()='Network name']/following-sibling::div/span")
    private WebElement networkNameLabel;

    @FindBy(xpath = "//label[text()='Network name']/following-sibling::div/span")
    private WebElement descriptionLabel;

    @FindAll (@FindBy(xpath = "//label[text()='Address']/following-sibling::div/p"))
    private List<WebElement> addressLabel;

    @FindBy(xpath = "//label[text()='Phone number']/following-sibling::div/span")
    private WebElement phoneNumberLabel;

    @FindBy(xpath = "//label[text()='Company Registration Number']/following-sibling::div/span")
    private WebElement registrationNumberLabel;

    @FindBy(xpath = "//label[text()='FCA Reference']/following-sibling::div/span")
    private WebElement fcaReferenceLabel;

    @FindBy(xpath = "//label[text()='Primary contact name']/following-sibling::div/span")
    private WebElement primaryContactNameLabel;

    @FindBy(xpath = "//label[text()='Primary contact email']/following-sibling::div/span")
    private WebElement primaryContactEmailLabel;

    @FindBy(xpath = "//button[@data-testid='update_network_information-button']")
    private WebElement updateNetworkInformationButton;

    public NetworkDetailsTab(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isNetworkDetailsPageDisplayed
     '  Purpose:          This function returns Network page > Details tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Network page > Details tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isNetworkDetailsPageDisplayed() {
        waitForElementVisibility(manageNetworkPageHeading);
        return (isDetailsTabSelected() &&
                networkNameLabel.isDisplayed() &&
                descriptionLabel.isDisplayed() &&
                addressLabel.size() != 0 &&
                phoneNumberLabel.isDisplayed() &&
                registrationNumberLabel.isDisplayed() &&
                fcaReferenceLabel.isDisplayed() &&
                primaryContactNameLabel.isDisplayed() &&
                primaryContactEmailLabel.isDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isDetailsTabSelected
     '  Purpose:          This function returns Details tab that it is SELECTED or NOT
     '  Returns:		  true if Details tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDetailsTabSelected() {
        return (isElementDisplayedWithColor(detailsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}