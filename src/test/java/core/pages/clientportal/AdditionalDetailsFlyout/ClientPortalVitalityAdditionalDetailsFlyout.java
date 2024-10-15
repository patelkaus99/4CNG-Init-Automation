package core.pages.clientportal.AdditionalDetailsFlyout;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalVitalityAdditionalDetailsFlyout extends BasePage {
    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your quote']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");

    private final By excessDetails = By.xpath("//label[text()='Excess']/following-sibling::div/span");
    private final By excessTypeDetails = By.xpath("//label[text()='Excess Type']/following-sibling::div/span");
    private final By outpatientCoverDetails = By.xpath("//label[text()='Out-patient Cover']/following-sibling::div/span");
    private final By hospitalListDetails = By.xpath("//label[text()='Hospital List']/following-sibling::div/span");
    private final By cancerCoverDetails = By.xpath("//label[text()='Cancer Cover']/following-sibling::div/span");
    private final By therapiesDetails = By.xpath("//label[text()='Therapies']/following-sibling::div/span");
    private final By mentalHealthDetails = By.xpath("//label[text()='Mental Health']/following-sibling::div/span");
    private final By opticalDentalAudiologicalDetails = By.xpath("//label[text()='Optical, Dental & Audiological']/following-sibling::div/span");
    private final By worldwideTravelDetails = By.xpath("//label[text()='Worldwide Travel']/following-sibling::div/span");
    private final By outpatientFullDiagnosticsDetails = By.xpath("//label[text()='Out-patient Full Diagnostics']/following-sibling::div/span");
    private final By moratoriumPlusDetails = By.xpath("//label[text()='Moratorium Plus']/following-sibling::div/span");

    public ClientPortalVitalityAdditionalDetailsFlyout(WebDriver driver){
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
    public ClientPortalVitalityAdditionalDetailsFlyout clickOnCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getExcessDetails
     '  Purpose:		  get Excess of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExcessDetails(){
        return getElementText(excessDetails);
    }

    /*********************************************************************************
     '  Function Name:    getExcessTypeDetails
     '  Purpose:		  get Excess Type details of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExcessTypeDetails(){
        return getElementText(excessTypeDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatientCoverDetails
     '  Purpose:		  get Out-patient Cover of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatientCoverDetails(){
        return getElementText(outpatientCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getHospitalListDetails
     '  Purpose:		  get Hospital list of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalListDetails(){
        return getElementText(hospitalListDetails);
    }

    /*********************************************************************************
     '  Function Name:    getCancerCoverDetails
     '  Purpose:		  get Cancer cover of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getCancerCoverDetails(){
        return getElementText(cancerCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getTherapiesDetails
     '  Purpose:		  get Therapies of the quote in Vitality quote flyout
     '  Updated History:
     /*********************************************************************************/
    public String getTherapiesDetails(){
        return getElementText(therapiesDetails);
    }

    /*********************************************************************************
     '  Function Name:    getMentalHealthDetails
     '  Purpose:		  get Mental health of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getMentalHealthDetails(){
        return getElementText(mentalHealthDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOpticalDentalAudiologicalDetails
     '  Purpose:		  get Optical, Dental and Audiological details of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOpticalDentalAudiologicalDetails(){
        return getElementText(opticalDentalAudiologicalDetails);
    }

    /*********************************************************************************
     '  Function Name:    getWorldWideTravelDetails
     '  Purpose:		  get WorldWide Travel of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getWorldWideTravelDetails(){
        return getElementText(worldwideTravelDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatientFullDiagnosticsDetails
     '  Purpose:		  get Out-patient Full Diagnostics details of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatientFullDiagnosticsDetails(){
        return getElementText(outpatientFullDiagnosticsDetails);
    }

    /*********************************************************************************
     '  Function Name:    getMoratoriumPlusDetails
     '  Purpose:		  get Moratorium plus details of the quote in Vitality quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getMoratoriumPlusDetails(){
        return getElementText(moratoriumPlusDetails);
    }


}
