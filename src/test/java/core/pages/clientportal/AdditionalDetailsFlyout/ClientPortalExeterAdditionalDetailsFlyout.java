package core.pages.clientportal.AdditionalDetailsFlyout;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientPortalExeterAdditionalDetailsFlyout extends BasePage {
    private final By quotesFlyoutHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Your quote']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'quotes_panel-flyout_panel')]");

    private final By productNameHeading = By.xpath("(//h4[@data-testid='heading_4-h4'])[1]");

    private final By excessDetails = By.xpath("//label[text()='Excess']/following-sibling::div/span");
    private final By outpatientDetails = By.xpath("//label[text()='Out-Patient']/following-sibling::div/span");
    private final By unlimitedOutpatientDiagnosticsDetails = By.xpath("//label[text()='Unlimited Out-Patient Diagnostics']/following-sibling::div/span");
    private final By therapiesCoverDetails = By.xpath("//label[text()='Therapies Cover']/following-sibling::div/span");
    private final By mentalHealthDetails = By.xpath("//label[text()='Mental Health']/following-sibling::div/span");
    private final By ncdRequestedDetails = By.xpath("//label[text()='NCD Requested']/following-sibling::div/span");
    private final By protectedNCDDetails = By.xpath("//label[text()='Protected NCD']/following-sibling::div/span");
    private final By hospitalListDetails = By.xpath("//label[text()='Hospital List']/following-sibling::div/span");

    public ClientPortalExeterAdditionalDetailsFlyout(WebDriver driver){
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
    public ClientPortalExeterAdditionalDetailsFlyout clickOnCloseButton(){
        click(closeButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getExcessDetails
     '  Purpose:		  get Excess of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getExcessDetails(){
        return getElementText(excessDetails);
    }

    /*********************************************************************************
     '  Function Name:    getOutpatientCoverDetails
     '  Purpose:		  get Out-patient Cover of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getOutpatientDetails(){
        return getElementText(outpatientDetails);
    }

    /*********************************************************************************
     '  Function Name:    getUnlimitedOutpatientDiagnosticsDetails
     '  Purpose:		  get Unlimited Out-patient Diagnostics details of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getUnlimitedOutpatientDiagnosticsDetails(){
        return getElementText(unlimitedOutpatientDiagnosticsDetails);
    }

    /*********************************************************************************
     '  Function Name:    getTherapiesCoverDetails
     '  Purpose:		  get Therapies Cover details of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getTherapiesCoverDetails(){
        return getElementText(therapiesCoverDetails);
    }

    /*********************************************************************************
     '  Function Name:    getMentalHealthDetails
     '  Purpose:		  get Mental health details of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getMentalHealthDetails(){
        return getElementText(mentalHealthDetails);
    }

    /*********************************************************************************
     '  Function Name:    getNCDRequestedDetails
     '  Purpose:		  get NCD Requested details of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getNCDRequestedDetails(){
        return getElementText(ncdRequestedDetails);
    }

    /*********************************************************************************
     '  Function Name:    getProtectedNCDDetails
     '  Purpose:		  get Protected NCD details of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getProtectedNCDDetails(){
        return getElementText(protectedNCDDetails);
    }

    /*********************************************************************************
     '  Function Name:    getHospitalListDetails
     '  Purpose:		  get Hospital list details of the quote in Exeter quote flyout
     '  Updated History:
    /*********************************************************************************/
    public String getHospitalListDetails(){
        return getElementText(hospitalListDetails);
    }
}
