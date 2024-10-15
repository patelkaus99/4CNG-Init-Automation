package core.pages.Journey.Aviva;

import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.pages.generic.ToggleButton;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyAvivaAddDisclosureNotePopup extends BasePage {
    private DatePopup datePopup;
    private ToggleButton toggleButton;

    public final By addNotePopupHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Add Note']");

    private final By selectMemberDropdown = By.id("journey_applicant_id");
    private final By conditionsOrSymptomsTextarea = By.id("conditions_or_symptoms");
    private final By dateOfConsultationCalendar = By.xpath("//button[contains(@data-testid,'date_of_consultation-input')]");
    private final By dateOfLastSymptomOrTreatmentCalendar = By.xpath("//button[contains(@data-testid,'date_of_last_symptom_or_treatment-input')]");
    private final By treatmentReceivedTextarea = By.id("treatment_received");
    private final By currentStateOfHealthTextarea = By.id("present_state_of_health");

    private String toggleButtonOfForeseeableNeedForTreatmentXpathLocator= "//div[@data-testid='foreseeable_consultation_or_treatment-toggle-options']";

    private final By addNoteButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");
    private final By cancelButton = By.xpath("//button[@data-testid='confirmation_modal_cancel-button']");

    public JourneyAvivaAddDisclosureNotePopup(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAddDisclosureNotePopupDisplayed
     '  Purpose:          This function returns Add disclosure note popup that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Add disclosure note popup is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAddDisclosureNotePopupDisplayed() {
        waitForVisibilityOfElementLocated(addNotePopupHeading);
        return (isElementDisplayed(selectMemberDropdown) &&
                isElementDisplayed(conditionsOrSymptomsTextarea) &&
                isElementDisplayed(dateOfConsultationCalendar) &&
                isElementDisplayed(dateOfLastSymptomOrTreatmentCalendar) &&
                isElementDisplayed(treatmentReceivedTextarea) &&
                isElementDisplayed(currentStateOfHealthTextarea) &&
                isElementDisplayed(By.xpath(toggleButtonOfForeseeableNeedForTreatmentXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    selectMember
     '  Purpose:		  Select member's name in Select member dropdown list
     '  Params:			  memberName - Member's name
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup selectMember(String memberName){
        selectDropdownOption(selectMemberDropdown, memberName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterConditionsOrSymptomsDescription
     '  Purpose:		  enter medical condition or symptoms in Condition or symptoms area
     '  Params:			  condition - Applicant's medical condition
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup enterConditionsOrSymptomsDescription(String condition){
        clearAndSendKeys(conditionsOrSymptomsTextarea, condition);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfConsultation
     '  Purpose:		  Select date of consultation in Date of consultation calendar
     '  Params: 		  date - Date of consultation (String types: dd/MM/yyyy)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup selectDateOfConsultation(String date) throws Exception{
        click(dateOfConsultationCalendar);
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(date).atStartOfDay(),
                DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay(), "days");
        if(timePeriod > 0){
            datePopup.selectDate(date);
        } else {
            throw new Exception("Please set Date of consultation as a date in the past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfLastSymptomOrTreatment
     '  Purpose:		  Select lastSymptomDate of last symptom or treatment in Date of last symptom or treatment calendar
     '  Params: 		  consultationDate - Date of consultation (String types: dd/MM/yyyy)
                          lastSymptomDate - Date of last symptom or treatment (String types: dd/MM/yyyy)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup selectDateOfLastSymptomOrTreatment(String consultationDate, String lastSymptomDate) throws Exception{
        click(dateOfLastSymptomOrTreatmentCalendar);
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(lastSymptomDate).atStartOfDay(),
                DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay(), "days");
        if(timePeriod > 0){
            //Check if Date of last symptom or treatment after Date of consultation
            if(DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(consultationDate).atStartOfDay(),
                    DateTimeUtils.convertDateStringToLocalDate(lastSymptomDate).atStartOfDay(), "days")>0){
                datePopup.selectDate(lastSymptomDate);
            } else {
                throw new Exception("Date of last symptom ("+lastSymptomDate+") can not set before Date of consultation ("+consultationDate+").");
            }
        } else {
            throw new Exception(lastSymptomDate+" is not in the past. Please set Date of last symptom as a date in the past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterTreatmentReceived
     '  Purpose:		  enter Treatment received in Treatment received textbox
     '  Params:			  treatmentReceived - Applicant's Treatment received
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup enterTreatmentReceived(String treatmentReceived){
        clearAndSendKeys(treatmentReceivedTextarea, treatmentReceived);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPresentStateOfHealth
     '  Purpose:		  enter Present state of health in Present state of health textbox
     '  Params:			  stateOfHealth - Applicant's present state of health
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup enterPresentStateOfHealth(String stateOfHealth){
        clearAndSendKeys(currentStateOfHealthTextarea, stateOfHealth);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfForeseeableNeedForTreatmentQuestion
     '  Purpose:          Select option Yes/No of Any foreseeable need for any further consultation or treatment Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup selectOptionOfForeseeableNeedForTreatmentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfForeseeableNeedForTreatmentXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddNoteButton
     '  Purpose:		  click on Add note Button at the bottom of modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup clickAddNoteButton(){
        click(addNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCancelButton
     '  Purpose:		  click on Cancel Button at the bottom of modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaAddDisclosureNotePopup clickCancelButton(){
        click(cancelButton);
        return this;
    }
}
