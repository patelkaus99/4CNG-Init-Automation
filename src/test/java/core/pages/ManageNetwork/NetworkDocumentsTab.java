package core.pages.ManageNetwork;

import core.enums.ElementColor;
import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NetworkDocumentsTab extends BasePage {
    private Table table;

    @FindBy(xpath = "//h1[@data-testid='heading_1-h1' and text()]")
    private WebElement manageNetworkPageHeading;

    @FindBy(xpath = "//li[@data-testid='tab-documents']/a")
    private WebElement documentsTab;

    @FindBy(xpath = "//button[@data-testid='add_document-button']")
    private WebElement addDocumentButton;

    public NetworkDocumentsTab(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isNetworkDocumentsPageDisplayed
     '  Purpose:          This function returns Network page > Documents tab that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Network page > Documents tab is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isNetworkDocumentsPageDisplayed() {
        waitForElementVisibility(manageNetworkPageHeading);
        return (isDocumentsTabSelected() &&
                addDocumentButton.isDisplayed() &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isDocumentsTabSelected
     '  Purpose:          This function returns Documents tab that it is SELECTED or NOT
     '  Returns:		  true if Documents tab is selected, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDocumentsTabSelected() {
        return (isElementDisplayedWithColor(documentsTab, ElementColor.SELECTED_TAB_LABEL.color));
    }
}