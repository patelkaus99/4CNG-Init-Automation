package core.pages.Journey.Bupa;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JourneyBupaCompanyThirdPartyPayerPage extends BasePage {
    private ToggleButton toggleButton;

    private final By companyThirdPartyPayerPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Company Third Party Payer']");

    private final By sendNewDocumentNotificationToClientButton = By.xpath("//button[@data-testid='send_new_document_notification_to_client-button']");

    private String toggleButtonOfApplicationFormReceivedFromClientXpathLocator = "//div[@data-testid='application_form_received_from_client-toggle-options']";

    private String toggleButtonOfFormFilledOutCorrectlyXpathLocator = "//div[@data-testid='form_filled_out_correctly-toggle-options']";

    private final By uploadThirdPartyPayerFormButton = By.xpath("//button[@data-testid='or_choose_a_file_from_your_computer-button']");
    private final By uploadThirdPartyPayerFormInput = By.xpath("//input[@data-testid='company_third_party_payer_files-file_select-input']");

    private String uploadedFileContainerListXpathLocator = "//h3[text()='Uploaded File']/following-sibling::div/div";

    public JourneyBupaCompanyThirdPartyPayerPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaCompanyThirdPartyPayerPageDisplayed
     '  Purpose:          This function returns Company Third Party Payer page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Company Third Party Payer page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBupaCompanyThirdPartyPayerPageDisplayed() {
        waitForVisibilityOfElementLocated(companyThirdPartyPayerPageHeading);
        return (isElementDisplayed(sendNewDocumentNotificationToClientButton) &&
                isElementDisplayed(By.xpath(toggleButtonOfApplicationFormReceivedFromClientXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFormFilledOutCorrectlyXpathLocator)) &&
                isElementDisplayed(uploadThirdPartyPayerFormButton));
    }

    /*********************************************************************************
     '  Function Name:    clickSendNewDocumentNotificationToClientButton
     '  Purpose:		  click on Send New Document notificationToClient button at the bottom of page
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaCompanyThirdPartyPayerPage clickSendNewDocumentNotificationToClientButton(){
        click(sendNewDocumentNotificationToClientButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApplicationFormReceivedFromClientQuestion
     '  Purpose:          Select option Yes/No of Company Third Party Payer form received from client? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaCompanyThirdPartyPayerPage selectOptionOfApplicationFormReceivedFromClientQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicationFormReceivedFromClientXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfFormFilledOutCorrectlyQuestion
     '  Purpose:          Select option Yes/No of Form filled out correctly? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaCompanyThirdPartyPayerPage selectOptionOfFormFilledOutCorrectlyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfFormFilledOutCorrectlyXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    uploadThirdPartyPayerForm
     '  Purpose:          Select and upload Third Party Payer form file
     '  Param:            zipFileName - zipped filename of Third Party Payer form file
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaCompanyThirdPartyPayerPage uploadThirdPartyPayerForm(String zipFileName){
        uploadFile(uploadThirdPartyPayerFormInput, "src/test/resources/data/uploaddata/"+zipFileName);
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
