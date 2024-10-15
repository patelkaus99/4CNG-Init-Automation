package core.pages.clientportal.AdditionalDetailsFlyout;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalAvivaAdditionalDetailsFlyout extends BasePage {
    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your quote']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");

    private final By hospitalListDetails = By.xpath("//label[text()='Hospital List']/following-sibling::div/span");
    private final By dentalAndOpticalDetails = By.xpath("//label[text()='Dental and Optical']/following-sibling::div/span");
    private final By gpReferredServicesDetails = By.xpath("//label[text()='GP Referred Services']/following-sibling::div/span");
    private final By sixWeekOptionDetails = By.xpath("//label[text()='Six Week Option']/following-sibling::div/span");
    private final By outpatientLimitDetails = By.xpath("//label[text()='Outpatient Limit']/following-sibling::div/span");
    private final By excessDetails = By.xpath("//label[text()='Excess']/following-sibling::div/span");
    private final By protectedNCDDetails = By.xpath("//label[text()='Protected NCD']/following-sibling::div/span");
    private final By psychiatricDetails = By.xpath("//label[text()='Psychiatric']/following-sibling::div/span");


    public ClientPortalAvivaAdditionalDetailsFlyout(WebDriver driver){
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
    public ClientPortalAvivaAdditionalDetailsFlyout clickOnCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getHospitalListDetails
     '  Purpose:		  get Hospital list of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalListDetails(){
        return getElementText(hospitalListDetails);
    }

    /*********************************************************************************
     '  Function Name:    getDentalAndOpticalDetails
     '  Purpose:		  get Dental and Optical of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getDentalAndOpticalDetails(){
        return getElementText(dentalAndOpticalDetails);
    }

    /*********************************************************************************
     '  Function Name:    getGPReferredServicesDDetails
     '  Purpose:		  get GP Referred Services of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getGPReferredServicesDetails(){
        return getElementText(gpReferredServicesDetails);
    }

    /*********************************************************************************
     '  Function Name:    getSixWeekOptionDetails
     '  Purpose:		  get Six Week Option of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getSixWeekOptionDetails(){
        return getElementText(sixWeekOptionDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatientLimitDetails
     '  Purpose:		  get Outpatient Limit of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatientLimitDetails(){
        return getElementText(outpatientLimitDetails);
    }

    /*********************************************************************************
     '  Function Name:    getExcessDetails
     '  Purpose:		  get Excess of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExcessDetails(){
        return getElementText(excessDetails);
    }

    /*********************************************************************************
     '  Function Name:    getProtectedNCDDetails
     '  Purpose:		  get Protected NCD of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getProtectedNCDDetails(){
        return getElementText(protectedNCDDetails);
    }

    /*********************************************************************************
     '  Function Name:    getPsychiatricDetails
     '  Purpose:		  get Psychiatric of the quote in Aviva quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getPsychiatricDetails(){
        return getElementText(psychiatricDetails);
    }

}
