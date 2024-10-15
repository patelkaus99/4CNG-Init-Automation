package core.pages.Journey.Axa;

import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyAxaAddDisclosureNotePopup extends BasePage {
    private DatePopup datePopup;

    public final By addNotePopupHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Add Note']");

    private final By selectMemberDropdown = By.id("journey_applicant_id");
    private final By illnessTreatmentReceivedTextarea = By.id("illness_disability_treatment_received");
    private final By illnessDisabilityTextarea = By.id("illness_disability");
    public final By treatmentReceivedTextarea = By.id("treatment_received");
    private final By dateOfIllnessBeganCalendar = By.xpath("//button[contains(@data-testid,'date_illness_began-input')]");
    private final By dateOfIllnessEndedCalendar = By.xpath("//button[contains(@data-testid,'date_illness_ended-input')]");
    public final By currentStateOfHealthTextarea = By.id("present_state_of_health");
    public final By plannedConsultationsTextarea = By.id("cont_cover_terms_details");

    private final By addNoteButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");
    private final By cancelButton = By.xpath("//button[@data-testid='confirmation_modal_cancel-button']");

    public JourneyAxaAddDisclosureNotePopup(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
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
                isElementDisplayed(dateOfIllnessBeganCalendar) &&
                isElementDisplayed(currentStateOfHealthTextarea));
    }

    /*********************************************************************************
     '  Function Name:    selectMember
     '  Purpose:		  Select member's name in Select member dropdown list
     '  Params:			  memberName - Member's name
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup selectMember(String memberName){
        selectDropdownOption(selectMemberDropdown, memberName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterIllnessTreatmentReceivedDescription
     '  Purpose:		  enter Illness treatment received in Nature of illness/disability treatment received textbox
     '  Params:			  treatmentReceived - Applicant's illness treatment received
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup enterIllnessTreatmentReceivedDescription(String treatmentReceived){
        clearAndSendKeys(illnessTreatmentReceivedTextarea, treatmentReceived);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterIllnessDisabilityDescription
     '  Purpose:		  enter Illness or disability received in Nature of illness/disability textbox
     '  Params:			  illness - Applicant's illness/disability
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup enterIllnessDisabilityDescription(String illness){
        clearAndSendKeys(illnessDisabilityTextarea, illness);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterTreatmentReceivedDescription
     '  Purpose:		  enter Treatment received in Treatment received textbox
     '  Params:			  treatmentReceived - Applicant's treatment received
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup enterTreatmentReceivedDescription(String treatmentReceived){
        clearAndSendKeys(treatmentReceivedTextarea, treatmentReceived);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfIllnessBegan
     '  Purpose:		  Select date of illness began in Date of illness began calendar
     '  Params: 		  date - Date of illness began (String types: dd/MM/yyyy)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup selectDateOfIllnessBegan(String date) throws Exception{
        click(dateOfIllnessBeganCalendar);
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(date).atStartOfDay(),
                DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay(), "days");
        if(timePeriod > 0){
            datePopup.selectDate(date);
        } else {
            throw new Exception("Please set Date of illness began as a date in the past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfIllnessEnded
     '  Purpose:		  Select date of  illness ended in Date of illness ended calendar
     '  Params: 		  beganDate - Date of illness began (String types: dd/MM/yyyy)
                          endedDate - Date of illness ended (String types: dd/MM/yyyy)
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup selectDateOfIllnessEnded(String beganDate, String endedDate) throws Exception{
        click(dateOfIllnessEndedCalendar);
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(endedDate).atStartOfDay(),
                DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay(), "days");
        if(timePeriod > 0){
            //Check if Date of ended symptom after Date of began symptom or not
            if(DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(beganDate).atStartOfDay(),
                    DateTimeUtils.convertDateStringToLocalDate(endedDate).atStartOfDay(), "days")>0){
                datePopup.selectDate(endedDate);
            } else {
                throw new Exception("Date of ended illness ("+endedDate+") can not set before Date of began illness ("+beganDate+").");
            }
        } else {
            throw new Exception("Please set Date of illness ended as a date in the past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPresentStateOfHealth
     '  Purpose:		  enter Present state of health in Present state of health textbox
     '  Params:			  stateOfHealth - Applicant's present state of health
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup enterPresentStateOfHealth(String stateOfHealth){
        clearAndSendKeys(currentStateOfHealthTextarea, stateOfHealth);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPlannedConsultationsDescription
     '  Purpose:		  enter planned/pending consultations, tests or treatment in textbox
     '  Params:			  plannedConsultations - Applicant's planned/pending consultations, tests or treatment
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup enterPlannedConsultationsDescription(String plannedConsultations){
        clearAndSendKeys(plannedConsultationsTextarea, plannedConsultations);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddNoteButton
     '  Purpose:		  click on Add note Button at the bottom of modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup clickAddNoteButton(){
        click(addNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCancelButton
     '  Purpose:		  click on Cancel Button at the bottom of modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyAxaAddDisclosureNotePopup clickCancelButton(){
        click(cancelButton);
        return this;
    }
}
