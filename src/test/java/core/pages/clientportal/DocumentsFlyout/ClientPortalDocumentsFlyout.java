package core.pages.clientportal.DocumentsFlyout;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalDocumentsFlyout extends BasePage {
    private final By documentFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Documents']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By networkDocumentButtonList = By.xpath("//button[contains(@data-testid,'timeline-timeline-button')]");
    private final By applicationFormButton = By.xpath("//a[text()='Application Form']");
    private final By brochureButton = By.xpath("//a[text()='Brochure']");
    private final By demandsAndNeedsButton = By.xpath("//a[text()='Demands & Needs']");
    private final By ipidButton = By.xpath("//a[text()='IPID']");
    private final By hospitalListButton = By.xpath("//a[text()='Hospital List']");


    public ClientPortalDocumentsFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isClientPortalDocumentsPageDisplayed
     '  Purpose:          This function returns Documents flyout that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of the flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientPortalDocumentsPageDisplayed() {
        waitForVisibilityOfElementLocated(documentFlyoutHeading);
        return (true);
    }

    /*********************************************************************************
     '  Function Name:    clickOnCloseButton
     '  Purpose:		  click on 'X' Button of the Flyout to close it
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNetworkDocumentButton
     '  Purpose:		  click on Network document in Flyout
     '  Params:           documentIndex - document order
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnNetworkDocumentButton(int documentIndex){
        waitForVisibilityOfElementLocated(documentFlyoutHeading);
        click(networkDocumentButtonList, documentIndex);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnApplicationFormButton
     '  Purpose:		  click on Application Form Button in Flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnApplicationFormButton(){
        click(applicationFormButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnBrochureButton
     '  Purpose:		  click on Brochure Button in Flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnBrochureButton(){
        click(brochureButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnDemandsAndNeedsButton
     '  Purpose:		  click on Demands & Needs Button in Flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnDemandsAndNeedsButton(){
        click(demandsAndNeedsButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnIPIDButton
     '  Purpose:		  click on IPID Button in Flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnIPIDButton(){
        click(ipidButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnHospitalListButton
     '  Purpose:		  click on Hospital List Button in Flyout
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalDocumentsFlyout clickOnHospitalListButton(){
        click(hospitalListButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getNumberOfNetworkDocuments
     '  Purpose:		  get number of network document displayed in flyout
     '  Updated History:
    /*********************************************************************************/
    public int getNumberOfNetworkDocuments(){
        return findElements(networkDocumentButtonList).size();
    }

    /*********************************************************************************
     '  Function Name:    getNameOfNetworkDocument
     '  Purpose:		  get name of specific network document displayed in flyout
     '  Params:           documentIndex - document order
     '  Updated History:
    /*********************************************************************************/
    public String getNameOfNetworkDocument(int documentIndex){
        waitForVisibilityOfElementLocated(documentFlyoutHeading);
        return getElementText(networkDocumentButtonList,documentIndex);
    }
}
