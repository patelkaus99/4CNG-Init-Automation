package core.pages.clientportal.AdditionalDetailsFlyout;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalAxaAdditionalDetailsFlyout extends BasePage {
    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your quote']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");

    private final By excessDetails = By.xpath("//label[text()='Excess']/following-sibling::div/span");
    private final By outpatientCoverDetails = By.xpath("//label[text()='Out-patient Cover']/following-sibling::div/span");
    private final By protectedNCDDetails = By.xpath("//label[text()='Protected NCD']/following-sibling::div/span");
    private final By travelCoverDetails = By.xpath("//label[text()='Travel Cover']/following-sibling::div/span");
    private final By therapyCoverDetails = By.xpath("//label[text()='Therapy Cover']/following-sibling::div/span");
    private final By mentalHealthDetails = By.xpath("//label[text()='Mental Health']/following-sibling::div/span");
    private final By dentalAndOpticalDetails = By.xpath("//label[text()='Dental and Optical']/following-sibling::div/span");
    private final By cancerCoverDetails = By.xpath("//label[text()='Cancer Cover']/following-sibling::div/span");
    private final By privateGPCoverDetails = By.xpath("//label[text()='Private GP Cover']/following-sibling::div/span");
    private final By guidedOptionDetails = By.xpath("//label[text()='Guided Option']/following-sibling::div/span");
    private final By extendedCoverDetails = By.xpath("//label[text()='Extended Cover']/following-sibling::div/span");
    private final By hospitalListDetails = By.xpath("//label[text()='Hospital List']/following-sibling::div/span");

    public ClientPortalAxaAdditionalDetailsFlyout(WebDriver driver){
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
    public ClientPortalAxaAdditionalDetailsFlyout clickOnCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getExcessDetails
     '  Purpose:		  get Excess of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExcessDetails(){
        return getElementText(excessDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatientCoverDetails
     '  Purpose:		  get Out-patient Cover of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatientCoverDetails(){
        return getElementText(outpatientCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getProtectedNCDDetails
     '  Purpose:		  get Protected NCD of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getProtectedNCDDetails(){
        return getElementText(protectedNCDDetails);
    }

    /*********************************************************************************
     '  Function Name:    getTravelCoverDDetails
     '  Purpose:		  get Travel cover of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getTravelCoverDetails(){
        return getElementText(travelCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getTherapyCoverDetails
     '  Purpose:		  get Therapy cover of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getTherapyCoverDetails(){
        return getElementText(therapyCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getMentalHealthDetails
     '  Purpose:		  get Mental health of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getMentalHealthDetails(){
        return getElementText(mentalHealthDetails);
    }

    /*********************************************************************************
     '  Function Name:    getDentalAndOpticalDetails
     '  Purpose:		  get Dental and Optical of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getDentalAndOpticalDetails(){
        return getElementText(dentalAndOpticalDetails);
    }

    /*********************************************************************************
     '  Function Name:    getCancerCoverDetails
     '  Purpose:		  get Cancer cover of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getCancerCoverDetails(){
        return getElementText(cancerCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getPrivateGPCoverDetails
     '  Purpose:		  get Private GP cover of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPrivateGPCoverDetails(){
        return getElementText(privateGPCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getGuidedOptionDetails
     '  Purpose:		  get guided option of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getGuidedOptionDetails(){
        return getElementText(guidedOptionDetails);
    }

    /*********************************************************************************
     '  Function Name:    getExtendedCoverDetails
     '  Purpose:		  get Extended cover of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExtendedCoverDetails(){
        return getElementText(extendedCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getHospitalListDetails
     '  Purpose:		  get Hospital list of the quote in Axa quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalListDetails(){
        return getElementText(hospitalListDetails);
    }
}
