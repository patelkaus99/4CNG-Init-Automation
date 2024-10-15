package core.pages.Journey.policy;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JourneyDemandCertificateOfInsurancePage extends BasePage {
    private ToggleButton toggleButton;

    private final By demandCertificateOfInsurancePageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Demand certificate of Insurance']");
    private final By demandCertificateOfInsuranceIntroducedText = By.xpath("//ul[contains(@data-testid,'demand_certificate_of_insurance_criteria')]/ancestor::div[2]");

    private final By uploadPMCButton = By.xpath("//button[@data-testid='or_choose_a_file_from_your_computer-button']");
    private final By uploadPMCInput = By.xpath("//input[@data-testid='pmc_files-file_select-input']");

    private String toggleButtonOfPMCMeetCriteriaLocator = "//div[@data-testid='pmc_received_and_meets_criteria-toggle-options']";

    private String uploadedFileContainerListXpathLocator = "//h3[text()='Uploaded File']/following-sibling::div/div";

    public JourneyDemandCertificateOfInsurancePage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isDemandCertificateOfInsurancePageDisplayed
     '  Purpose:          This function returns Demand certificate of Insurance page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Demand certificate of Insurance page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDemandCertificateOfInsurancePageDisplayed() {
        waitForVisibilityOfElementLocated(demandCertificateOfInsurancePageHeading);
        return (isElementDisplayed(uploadPMCButton) &&
                isElementDisplayed(By.xpath(toggleButtonOfPMCMeetCriteriaLocator)) &&
                isElementDisplayed(uploadPMCButton));
    }

    /*********************************************************************************
     '  Function Name:    getDemandCertificateOfInsuranceIntroducedText
     '  Purpose:		  get introduced text displayed on Demand Certificate Of Insurance page
     '  Returns:          String of Demand Certificate Of Insurance introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getDemandCertificateOfInsuranceIntroducedText() {
        return getElementText(demandCertificateOfInsuranceIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    uploadPMC
     '  Purpose:          Select and upload PMC file
     '  Param:            fileName - filename of PMC file
     '  Updated History:
    /*********************************************************************************/
    public JourneyDemandCertificateOfInsurancePage uploadPMC (String fileName){
        scrollFromElementByGivenAmount(findElement(uploadPMCButton),new Point(0,100));
        uploadFile(uploadPMCInput, "src/test/resources/data/uploaddata/"+fileName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPMCReceivedAndMeetsCriteriaQuestion
     '  Purpose:          Select option Yes/No of PMC received and meets criteria Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyDemandCertificateOfInsurancePage selectOptionOfPMCReceivedAndMeetsCriteriaQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPMCMeetCriteriaLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isUploadedFileDisplayed
     '  Purpose:          This function returns the uploaded file DISPLAYED or NOT
     '  Returns:		  true if the uploaded file is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUploadedFileDisplayed(String fileName){
        scrollToBottomOfPage();
        waitForNumberOfElementsToBeMoreThan(By.xpath(uploadedFileContainerListXpathLocator),0);
        for (WebElement uploadedFile:findElements("xpath",uploadedFileContainerListXpathLocator+"//a")) {
            if (getElementTextAndScrollUpToElement(uploadedFile).equals(fileName)){
                return true;
            }
        }
        return false;
    }
}
