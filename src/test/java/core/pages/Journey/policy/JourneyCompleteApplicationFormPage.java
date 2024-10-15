package core.pages.Journey.policy;

import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.pages.generic.ToggleButton;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyCompleteApplicationFormPage extends BasePage {
    private final ToggleButton toggleButton;
    private final DatePopup datePopup;

    private final By completeApplicationFormPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Complete application form']");

    private String toggleButtonOfApplicationFormReceivedFromClientXpathLocator = "//div[@data-testid='application_form_received_from_client-toggle-options']";
    private String toggleButtonOfFormPlatformUnderwritingMatchesXpathLocator = "//div[@data-testid='form_platform_underwriting_matches-toggle-options']";
    private String toggleButtonOfFormPlatformPremiumMatchesXpathLocator = "//div[@data-testid='form_platform_premium_matches-toggle-options']";
    private String toggleButtonOfFormPlatformStartDateMatchesXpathLocator = "//div[@data-testid='form_platform_start_date_matches-toggle-options']";
    private String toggleButtonOfAllRelevantBoxesTickedAsRequiredXpathLocator = "//div[@data-testid='all_relevant_check_boxes_ticked_as_required-toggle-options']";
    private String toggleButtonOfFormSignedAndDatedCorrectlyXpathLocator = "//div[@data-testid='form_signed_and_dated_correctly-toggle-options']";
    private final By signatureDateOnApplicationCalendar = By.xpath("//button[contains(@data-testid,'signature_date_on_application-input'])");

    private final By uploadFileButton = By.xpath("//button[@data-testid='or_choose_a_file_from_your_computer-button']");
    private final By uploadFileInput = By.xpath("//input[@data-testid='paper_application_form-file_select-input']");
    private String uploadedFileContainerListXpathLocator = "//h3[text()='Uploaded File']/following-sibling::div/div";

    public JourneyCompleteApplicationFormPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
        datePopup = new DatePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isCompleteApplicationFormPageDisplayed
     '  Purpose:          This function returns Complete Application Form page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Complete Application Form page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCompleteApplicationFormPageDisplayed() {
        waitForVisibilityOfElementLocated(completeApplicationFormPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfApplicationFormReceivedFromClientXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFormPlatformUnderwritingMatchesXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFormPlatformPremiumMatchesXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFormPlatformStartDateMatchesXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAllRelevantBoxesTickedAsRequiredXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfFormSignedAndDatedCorrectlyXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfApplicationFormReceivedFromClientQuestion
     '  Purpose:          Select option Yes/No of Application form received from client? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectOptionOfCompleteApplicationOnlineQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfApplicationFormReceivedFromClientXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfFormPlatformUnderwritingMatchesQuestion
     '  Purpose:          Select option Yes/No of Form/platform underwriting matches? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectOptionOfFormPlatformUnderwritingMatchesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfFormPlatformUnderwritingMatchesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfFormPlatformPremiumMatchesClientQuestion
     '  Purpose:          Select option Yes/No of Form/platform premium matches? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectOptionOfFormPlatformPremiumMatchesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfFormPlatformPremiumMatchesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfFormPlatformStartDateMatchesQuestion
     '  Purpose:          Select option Yes/No of Form/platform start date matches? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectOptionOfFormPlatformStartDateMatchesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfFormPlatformStartDateMatchesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAllRelevantBoxesTickedAsRequiredQuestion
     '  Purpose:          Select option Yes/No of All relevant boxes ticked as required? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectOptionOfAllRelevantBoxesTickedAsRequiredQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAllRelevantBoxesTickedAsRequiredXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfFormSignedAndDatedCorrectlyQuestion
     '  Purpose:          Select option Yes/No of Form signed and dated correctly? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectOptionOfFormSignedAndDatedCorrectlyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfFormSignedAndDatedCorrectlyXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectSignatureDateOnApplication
     '  Purpose:		  Select signature date on application (Past: 2 days before/or Current: current day)
     '  Params: 		  (String types: "Past", "Current")
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage selectSignatureDateOnApplication(String startDate) throws Exception{
        click(signatureDateOnApplicationCalendar);
        if(startDate.equalsIgnoreCase("past")){
            datePopup.selectDate(DateTimeUtils.getStringTargetDate(DATE_FORMAT, -2));
        } else if(startDate.equalsIgnoreCase("current")){
            datePopup.selectDate(DateTimeUtils.getStringCurrentDate(DATE_FORMAT));
        } else {
            throw new Exception("Please set Signature date on application as Past or Current date.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    uploadCompletedApplicationForm
     '  Purpose:          Select and upload Completed application form file
     '  Param:            fileName - filename of Completed application form file
     '  Updated History:
    /*********************************************************************************/
    public JourneyCompleteApplicationFormPage uploadCompletedApplicationForm(String fileName) {
        scrollFromElementByGivenAmount(findElement(uploadFileButton), new Point(0, 100));
        uploadFile(uploadFileInput, "src/test/resources/data/uploaddata/" + fileName);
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
