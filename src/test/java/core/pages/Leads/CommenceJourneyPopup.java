package core.pages.Leads;

import core.pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CommenceJourneyPopup extends BasePage {

    @FindBy(id = "product_type")
    private WebElement productTypeDropdown;

    @FindBy(xpath = "//button[@data-testid='new_journey-button']")
    private WebElement yesButton;

    @FindBy(xpath = "//button[@data-testid='cancel_journey_modal-button']")
    private WebElement noButton;

    public CommenceJourneyPopup(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectProductType
     '  Purpose:		  Select product type in Product Type dropdown list
     '  Params:			  productType - Product type
     '  Updated History:
    /*********************************************************************************/
    public CommenceJourneyPopup selectProductType(String productType){
        selectDropdownOption(productTypeDropdown, productType);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnYesButton
     '  Purpose:		  click on Yes button at the bottom of the popup
     '  Updated History:
    /*********************************************************************************/
    public CommenceJourneyPopup clickOnYesButton(){
        click(yesButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNosButton
     '  Purpose:		  click on no button at the bottom of the popup
     '  Updated History:
    /*********************************************************************************/
    public CommenceJourneyPopup clickOnNosButton(){
        click(noButton);
        return this;
    }
}
