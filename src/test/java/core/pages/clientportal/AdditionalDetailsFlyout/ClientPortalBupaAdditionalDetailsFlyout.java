package core.pages.clientportal.AdditionalDetailsFlyout;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalBupaAdditionalDetailsFlyout extends BasePage {
    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your quote']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");

    private final By coreCoverDetails = By.xpath("//label[text()='Core Cover']/following-sibling::div/span");
    private final By excessDetails = By.xpath("//label[text()='Excess']/following-sibling::div/span");
    private final By hospitalListDetails = By.xpath("//label[text()='Hospital List']/following-sibling::div/span");
    private final By outpatientCoverDetails = By.xpath("//label[text()='Out-patient Cover']/following-sibling::div/span");
    private final By cancerDetails = By.xpath("//label[text()='Cancer']/following-sibling::div/span");
    private final By dentalDetails = By.xpath("//label[text()='Dental']/following-sibling::div/span");
    private final By guidedCareDetails = By.xpath("//label[text()='Guided Care']/following-sibling::div/span");


    public ClientPortalBupaAdditionalDetailsFlyout(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAdditionalDetailsFlyoutDisplayed
     '  Purpose:          This function returns Additional details flyout that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of the flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClientPortalQuotesPageDisplayed() {
        waitForVisibilityOfElementLocated(quotesFlyoutHeading);
        return (isElementDisplayed(productNameHeading));
    }

    /*********************************************************************************
     '  Function Name:    clickOnCloseButton
     '  Purpose:		  click on 'X' Button of the Flyout to close it
     '  Updated History:
    /*********************************************************************************/
    public ClientPortalBupaAdditionalDetailsFlyout clickOnCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getCoreCoverDetails
     '  Purpose:		  get Core cover of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getCoreCoverDetails(){
        return getElementText(coreCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getExcessDetails
     '  Purpose:		  get Excess of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExcessDetails(){
        return getElementText(excessDetails);
    }

    /*********************************************************************************
     '  Function Name:    getHospitalListDetails
     '  Purpose:		  get Hospital list of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalListDetails(){
        return getElementText(hospitalListDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatientCoverDetails
     '  Purpose:		  get Out-patient Cover of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatientCoverDetails(){
        return getElementText(outpatientCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getCancerDetails
     '  Purpose:		  get Cancer of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getCancerDetails(){
        return getElementText(cancerDetails);
    }

    /*********************************************************************************
     '  Function Name:    getDentalDetails
     '  Purpose:		  get Dental of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getDentalDetails(){
        return getElementText(dentalDetails);
    }

    /*********************************************************************************
     '  Function Name:    getGuidedCareDetails
     '  Purpose:		  get guided care of the quote in Bupa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getGuidedCareDetails(){
        return getElementText(guidedCareDetails);
    }

}
