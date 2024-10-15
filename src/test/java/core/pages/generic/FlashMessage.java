package core.pages.generic;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlashMessage extends BasePage {

    private final By successFlashMessage = By.xpath("//div[contains(@class,'Toastify__toast--success')]");
    private final By errorFlashMessage = By.xpath("//div[contains(@class,'Toastify__toast--error')]");
    private final By successTextMessage = By.xpath("//div[contains(@class,'Toastify__toast--success')]/div[1]");
    private final By errorTextMessage = By.xpath("//div[contains(@class,'Toastify__toast--error')]/div[1]");
    private final By closeSuccessMsgButton = By.xpath("//div[contains(@class,'Toastify__toast--success')]/button");
    private final By closeErrorMsgButton = By.xpath("//div[contains(@class,'Toastify__toast--error')]/button");

    public FlashMessage(WebDriver driver) {
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isErrorFlashMessageDisplayed
     '  Purpose:		  This function returns Error flash message that it is DISPLAYED or NOT
     '  Returns:          true if Error flash message is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isErrorFlashMessageDisplayed(){
        return isElementDisplayed(errorFlashMessage, 2000);
    }

    /*********************************************************************************
     '  Function Name:    isErrorFlashMessageDisplayed
     '  Purpose:		  This function returns Error flash message that it is DISPLAYED or NOT
     '  Params:           waitingMillis - waiting time (millis)
     '  Returns:          true if Error flash message is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isErrorFlashMessageDisplayed(int waitingMillis){
        return isElementDisplayed(errorFlashMessage, waitingMillis);
    }

    /*********************************************************************************
     '  Function Name:    clickCloseSuccessMsgButton
     '  Purpose:		  click 'X' Button to close the Success flash message
     '  Updated History:
    /*********************************************************************************/
    public FlashMessage clickCloseSuccessMsgButton(){
        click(closeSuccessMsgButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCloseErrorMsgButton
     '  Purpose:		  click 'X' Button to close the Error flash message
     '  Updated History:
    /*********************************************************************************/
    public FlashMessage clickCloseErrorMsgButton(){
        click(closeErrorMsgButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getTextMessage
     '  Purpose:		  get text displayed on flash message
     '  Returns:          flash message text
     '  Updated History:
    /*********************************************************************************/
    public String getSuccessTextMessage(){
        return getElementText(successTextMessage);
    }

    /*********************************************************************************
     '  Function Name:    getErrorTextMessage
     '  Purpose:		  get text displayed on Error flash message
     '  Returns:          error flash message text
     '  Updated History:
    /*********************************************************************************/
    public String getErrorTextMessage(){
        return getElementText(errorTextMessage);
    }
}
