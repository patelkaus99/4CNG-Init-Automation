package core.pages.generic;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPopup extends BasePage {

    private final By confirmationHeader = By.xpath("//div[@data-testid='confirmation_modal-modal-header']/h2");
    private final By confirmationMessage = By.xpath("//div[@data-testid='confirmation_modal-modal-body']/p");
    private final By confirmButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");
    private final By cancelButton = By.xpath("//button[@data-testid='confirmation_modal_cancel-button']");

    public ConfirmationPopup(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    clickConfirmButton
     '  Purpose:          click on Confirm button (ex:Yes, Enable, Disable,...) in Confirmation Popup
     '  Updated History:
    /*********************************************************************************/
    public ConfirmationPopup clickConfirmButton(){
        click(confirmButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCancelButton
     '  Purpose:          click on Cancel button in Confirmation Popup
     '  Updated History:
    /*********************************************************************************/
    public ConfirmationPopup clickCancelButton(){
        click(cancelButton);
        return this;
    }
}
