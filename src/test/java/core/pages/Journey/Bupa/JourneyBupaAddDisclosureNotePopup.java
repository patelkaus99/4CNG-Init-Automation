package core.pages.Journey.Bupa;

import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyBupaAddDisclosureNotePopup extends BasePage {
    private DatePopup datePopup;

    public final By addNotePopupHeading = By.xpath("//h2[@data-testid='heading_2-h2' and text()='Add Note']");

    private final By selectMemberDropdown = By.id("journey_applicant_id");
    private final By describeMedicalProblemTextarea = By.id("illness_or_medical_problem");
    private final By dateOfSymptomsBeganCalendar = By.xpath("//button[contains(@data-testid,'date_of_symptoms_began-input')]");
    private final By dateOfSymptomsEndCalendar = By.xpath("//button[contains(@data-testid,'date_of_symptoms_ended-input')]");
    private final By treatmentTextarea = By.id("treatment");
    private final By currentStateOfConditionDropdown = By.id("current_state_of_condition_or_symptom");
    private final By numberOfConsultsLast2Years = By.id("number_of_consults_in_past_two_years");

    private final By addNoteButton = By.xpath("//button[@data-testid='confirmation_modal_confirm-button']");
    private final By cancelButton = By.xpath("//button[@data-testid='confirmation_modal_cancel-button']");

    public JourneyBupaAddDisclosureNotePopup(WebDriver driver){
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
                isElementDisplayed(describeMedicalProblemTextarea) &&
                isElementDisplayed(dateOfSymptomsBeganCalendar) &&
                isElementDisplayed(dateOfSymptomsEndCalendar) &&
                isElementDisplayed(treatmentTextarea) &&
                isElementDisplayed(numberOfConsultsLast2Years));
    }

    /*********************************************************************************
     '  Function Name:    selectMember
     '  Purpose:		  Select member's name in Select member dropdown list
     '  Params:			  memberName - Member's name
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup selectMember(String memberName){
        selectDropdownOption(selectMemberDropdown, memberName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterMedicalCondition
     '  Purpose:		  enter medical condition in Describe medical condition textbox
     '  Params:			  medicalCondition - Applicant's medical condition
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup enterMedicalProblemDescription(String medicalCondition){
        clearAndSendKeys(describeMedicalProblemTextarea, medicalCondition);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfSymptomsBegan
     '  Purpose:		  Select date of symptoms began in Date of symptoms began calendar
     '  Params: 		  date - Date of symptoms began (String types: dd/MM/yyyy)
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup selectDateOfSymptomsBegan(String date) throws Exception{
        click(dateOfSymptomsBeganCalendar);
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(date).atStartOfDay(),
                DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay(), "days");
        if(timePeriod > 0){
            datePopup.selectDate(date);
        } else {
            throw new Exception("Please set Date of symptoms began as a date in the past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfSymptomsEnded
     '  Purpose:		  Select date of  symptoms ended in Date of symptoms ended calendar
     '  Params: 		  beganDate - Date of symptoms began (String types: dd/MM/yyyy)
                          endedDate - Date of symptoms ended (String types: "Past", "Current")
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup selectDateOfSymptomsEnded(String beganDate, String endedDate) throws Exception{
        click(dateOfSymptomsEndCalendar);
        long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(endedDate).atStartOfDay(),
                DateTimeUtils.getCurrentDateByFormat(DATE_FORMAT).atStartOfDay(), "days");
        if(timePeriod > 0){
            //Check if Date of ended symptom after Date of began symptom or not
            if(DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateStringToLocalDate(beganDate).atStartOfDay(),
                    DateTimeUtils.convertDateStringToLocalDate(endedDate).atStartOfDay(), "days")>0){
                datePopup.selectDate(endedDate);
            } else {
                throw new Exception("Date of ended symptom ("+endedDate+") can not set before Date of began symptom ("+beganDate+").");
            }
        } else {
            throw new Exception("Please set Date of symptoms ended as a date in the past.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterTreatment
     '  Purpose:		  enter treatment in Treatment textbox
     '  Params:			  treatment - Applicant's treatment
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup enterTreatment(String treatment){
        clearAndSendKeys(treatmentTextarea, treatment);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectCurrentStateOfCondition
     '  Purpose:		  select Current state of condition in Current state of condition dropdown
     '  Params:			  stateOfCondition - Applicant's Current state of condition
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup selectCurrentStateOfCondition(String stateOfCondition){
        selectDropdownOption(currentStateOfConditionDropdown, stateOfCondition);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterNumberOfConsultsLast2Years
     '  Purpose:		  enter number of consults in number of consults last 2 years textbox
     '  Params:			  numberOfConsults - Applicant's Number of consults last 2 years
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup enterNumberOfConsultsLast2Years(String numberOfConsults){
        clearAndSendKeys(numberOfConsultsLast2Years, String.valueOf(Integer.parseInt(numberOfConsults)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddNoteButton
     '  Purpose:		  click on Add note Button at the bottom of modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup clickAddNoteButton(){
        click(addNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCancelButton
     '  Purpose:		  click on Cancel Button at the bottom of modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaAddDisclosureNotePopup clickCancelButton(){
        click(cancelButton);
        return this;
    }
}
