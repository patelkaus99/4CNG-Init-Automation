package core.pages.generic;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HelperTextPopup extends BasePage {

    private final By helperTextHeader = By.xpath("//div[@data-testid='modal-modal-header']");
    private final By helperTextBody = By.xpath("//div[@data-testid='modal-modal-body']");
    private final By closeHelperTextButton = By.xpath("//button[@data-testid='modal-modal-close']");

    public HelperTextPopup(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    getHelperTextHeader
     '  Purpose:		  get header of helper text displayed on Helper text popup
     '  Returns:          String of header ofhelper text
     '  Updated History:
    /*********************************************************************************/
    public String getHelperTextHeader(){
        return getElementText(helperTextHeader);
    }

    /*********************************************************************************
     '  Function Name:    getHelperText
     '  Purpose:		  get helper text displayed on Helper text popup
     '  Returns:          String of helper text
     '  Updated History:
    /*********************************************************************************/
    public String getHelperTextBody(){
        return getElementText(helperTextBody);
    }

    /*********************************************************************************
     '  Function Name:    clickCloseHelperTextPopup
     '  Purpose:		  click on 'X' icon on Helper text popup
     '  Updated History:
    /*********************************************************************************/
    public HelperTextPopup clickCloseHelperTextPopup(){
        click(closeHelperTextButton);
        return this;
    }
}
