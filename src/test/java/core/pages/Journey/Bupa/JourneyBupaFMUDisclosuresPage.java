package core.pages.Journey.Bupa;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;

public class JourneyBupaFMUDisclosuresPage extends BasePage {
    private ToggleButton toggleButton;
    private JourneyBupaAddDisclosureNotePopup journeyBupaAddDisclosureNotePopup;

    private final By bupaFMUDisclosuresPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Bupa FMU Disclosures']");
    private final By bupaFMUDisclosuresNoteIntroducedText = By.xpath("//div[@data-testid='compliance-wrapper' and @type='info']");

    private String toggleButtonOfHeartOrCardiovascularDisordersXpathLocator = "//div[@data-testid='heart_or_cardiovascular_disorders-toggle-options']";
    private String toggleButtonOfGlandularDisordersXpathLocator = "//div[@data-testid='glandular_disorders-toggle-options']";
    private String toggleButtonOfBreathingOrRespiratoryDisordersXpathLocator = "//div[@data-testid='breathing_or_respiratory_disorders-toggle-options']";
    private String toggleButtonOfEarsNoseThroatOrEyeProblemsXpathLocator = "//div[@data-testid='ears_nose_throat_or_eye_problems-toggle-options']";
    private String toggleButtonOfStomachIntestinesLiverOrGallbladderXpathLocator = "//div[@data-testid='stomach_intestines_liver_or_gallbladder-toggle-options']";
    private String toggleButtonOfCancerTumoursXpathLocator = "//div[@data-testid='cancer_tumours_growths_cysts_or_moles_that_itch_or_bleed-toggle-options']";
    private String toggleButtonOfSkinProblemsXpathLocator = "//div[@data-testid='skin_problems-toggle-options']";
    private String toggleButtonOfBrainOrNervousSystemDisordersXpathLocator = "//div[@data-testid='brain_or_nervous_system_disorders-toggle-options']";
    private String toggleButtonOfMuscleOrSkeletalProblemsXpathLocator = "//div[@data-testid='muscle_or_skeletal_problems-toggle-options']";
    private String toggleButtonOfUrinaryProblemsXpathLocator = "//div[@data-testid='urinary_problems-toggle-options']";
    private String toggleButtonOfBloodDisordersXpathLocator = "//div[@data-testid='blood_disorders-toggle-options']";
    private String toggleButtonOfReproductiveSystemProblemsXpathLocator = "//div[@data-testid='reproductive_system_problems-toggle-options']";
    private String toggleButtonOfDentalProblemsXpathLocator = "//div[@data-testid='dental_problems-toggle-options']";
    private String toggleButtonOfAllergiesXpathLocator = "//div[@data-testid='allergies-toggle-options']";
    private String toggleButtonOfPsychologicalDisordersXpathLocator = "//div[@data-testid='psychological_disorders-toggle-options'] ";
    private String toggleButtonOfUndiagnosedSymptomsXpathLocator = "//div[@data-testid='undiagnosed_symptoms-toggle-options']";
    private String toggleButtonOfAnyoneTakingMedicinesPrescribedOtherwiseXpathLocator = "//div[@data-testid='applicant_member_taking_any_medicines_prescribed_or_otherwise-toggle-options']";
    private String toggleButtonOfCoveredExperiencedSymptomsXpathLocator = "//div[@data-testid='covered_experienced_symptoms-toggle-options']";
    private String toggleButtonOfHistoryOfJointReplacementsHeartConditionsStrokesXpathLocator = "//div[@data-testid='past_history_of_joint_replacements_heart_conditions_or_strokes-toggle-options']";
    private String toggleButtonOfOtherInformationRelatingXpathLocator = "//div[@data-testid='other_information_relating-toggle-options']";

    private final By addDisclosureNoteButton = By.xpath("(//button[@data-testid='add_new-button'])[last()]");

    private String noteResultHeader = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-header']";
    private String noteResultMemberName = noteResultHeader + "/div/div[1]/h4";
    private String noteResulExtendButton = noteResultHeader + "/div/div[2]/*[3]";
    private String noteResultBody = "/ancestor::div[contains(@data-testid,'toggle-outer_wrapper')]/following-sibling::div[1]/div[last()-1]/div[@data-testid='collapse-body']";
    private String noteResultBodyNote = noteResultBody + "/%s/p";

    public JourneyBupaFMUDisclosuresPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
        journeyBupaAddDisclosureNotePopup = new JourneyBupaAddDisclosureNotePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaFMUDisclosuresPageDisplayed
     '  Purpose:          This function returns Bupa FMU Disclosures page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Bupa FMU Disclosures page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBupaFMUDisclosuresPageDisplayed() {
        waitForVisibilityOfElementLocated(bupaFMUDisclosuresPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfHeartOrCardiovascularDisordersXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfGlandularDisordersXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfBreathingOrRespiratoryDisordersXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfEarsNoseThroatOrEyeProblemsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfStomachIntestinesLiverOrGallbladderXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfCancerTumoursXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfSkinProblemsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfBrainOrNervousSystemDisordersXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfMuscleOrSkeletalProblemsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfUrinaryProblemsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfBloodDisordersXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfReproductiveSystemProblemsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfDentalProblemsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAllergiesXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfPsychologicalDisordersXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfUndiagnosedSymptomsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAnyoneTakingMedicinesPrescribedOtherwiseXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfCoveredExperiencedSymptomsXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfHistoryOfJointReplacementsHeartConditionsStrokesXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfOtherInformationRelatingXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getBupaFMUDisclosuresIntroducedNoteText
     '  Purpose:		  get Bupa FMU Disclosures Note introduced text displayed on Bupa FMU Disclosures Note page
     '  Returns:          String of Bupa FMU Disclosures Note introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getBupaFMUDisclosuresNoteIntroducedText(){
        return getElementText(bupaFMUDisclosuresNoteIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    clickAddDisclosureNoteButton
     '  Purpose:		  click on Add disclosure note Button
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage clickAddDisclosureNoteButton(){
        click(addDisclosureNoteButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getToggleXpathLocator
     '  Purpose:		  get Xpath Locator of each question
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getToggleXpathLocator(String question){
        String toggleLocator;
        switch (question){
            case "heartConditions":                 //1
                toggleLocator = toggleButtonOfHeartOrCardiovascularDisordersXpathLocator;
                break;
            case "glandularDisorders":              //2
                toggleLocator = toggleButtonOfGlandularDisordersXpathLocator;
                break;
            case "breathingOrRespiratoryDisorders": //3
                toggleLocator = toggleButtonOfBreathingOrRespiratoryDisordersXpathLocator;
                break;
            case "earsNoseThroatOrEye":             //4
                toggleLocator = toggleButtonOfEarsNoseThroatOrEyeProblemsXpathLocator;
                break;
            case "stomachIntestinesLiverGallbladder": //5
                toggleLocator = toggleButtonOfStomachIntestinesLiverOrGallbladderXpathLocator;;
                break;
            case "cancerTumours":                   //6
                toggleLocator = toggleButtonOfCancerTumoursXpathLocator;
                break;
            case "skinProblems":                    //7
                toggleLocator = toggleButtonOfSkinProblemsXpathLocator;
                break;
            case "brainOrNervousSystemDisorders":   //8
                toggleLocator = toggleButtonOfBrainOrNervousSystemDisordersXpathLocator;
                break;
            case "muscleOrSkeletalProblems":        //9
                toggleLocator = toggleButtonOfMuscleOrSkeletalProblemsXpathLocator;
                break;
            case "urinaryProblems":                 //10
                toggleLocator = toggleButtonOfUrinaryProblemsXpathLocator;
                break;
            case "bloodDisorders":                  //11
                toggleLocator = toggleButtonOfBloodDisordersXpathLocator;
                break;
            case "reproductiveSystem":              //12
                toggleLocator = toggleButtonOfReproductiveSystemProblemsXpathLocator;
                break;
            case "dentalProblems":                  //13
                toggleLocator = toggleButtonOfDentalProblemsXpathLocator;
                break;
            case "allergies":                       //14
                toggleLocator = toggleButtonOfAllergiesXpathLocator;
                break;
            case "psychologicalDisorders":          //15
                toggleLocator = toggleButtonOfPsychologicalDisordersXpathLocator;
                break;
            case "undiagnosedSymptoms":             //16
                toggleLocator = toggleButtonOfUndiagnosedSymptomsXpathLocator;
                break;
            case "takingAnyMedicines":              //17
                toggleLocator = toggleButtonOfAnyoneTakingMedicinesPrescribedOtherwiseXpathLocator;
                break;
            case "beCoveredHealthProblems":         //18
                toggleLocator = toggleButtonOfCoveredExperiencedSymptomsXpathLocator;
                break;
            case "historyOfJointReplacementsHeartConditionsStrokes": //19
                toggleLocator = toggleButtonOfHistoryOfJointReplacementsHeartConditionsStrokesXpathLocator;
                break;
            case "otherHealthProblemsNotBeenPrompted": //20
                toggleLocator = toggleButtonOfOtherInformationRelatingXpathLocator;
                break;
            default:
                toggleLocator = null;
        }
        return toggleLocator;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHeartOrCardiovascularDisordersQuestion
     '  Purpose:          Select option Yes/No of Heart or cardiovascular disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfHeartOrCardiovascularDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHeartOrCardiovascularDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfGlandularDisordersQuestion
     '  Purpose:          Select option Yes/No of Glandular disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfGlandularDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfGlandularDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfBreathingOrRespiratoryDisordersQuestion
     '  Purpose:          Select option Yes/No of Breathing or respiratory disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfBreathingOrRespiratoryDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBreathingOrRespiratoryDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfEarsNoseThroatOrEyeProblemsQuestion
     '  Purpose:          Select option Yes/No of Ears,nose, throat or eye problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfEarsNoseThroatOrEyeProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfEarsNoseThroatOrEyeProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfStomachIntestinesLiverOrGallbladderQuestion
     '  Purpose:          Select option Yes/No of Stomach, intestines, liver or gallbladder Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfStomachIntestinesLiverOrGallbladderQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfStomachIntestinesLiverOrGallbladderXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCancerTumoursQuestion
     '  Purpose:          Select option Yes/No of Cancer, tumours, growths, cysts, or moles Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfCancerTumoursQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCancerTumoursXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfSkinProblemsQuestion
     '  Purpose:          Select option Yes/No of Skin problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfSkinProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSkinProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfBrainOrNervousSystemDisordersQuestion
     '  Purpose:          Select option Yes/No of Brain or nervous system disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfBrainOrNervousSystemDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBrainOrNervousSystemDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMuscleOrSkeletalProblemsQuestion
     '  Purpose:          Select option Yes/No of Muscle or skeletal problems  Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfMuscleOrSkeletalProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMuscleOrSkeletalProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUrinaryProblemsQuestion
     '  Purpose:          Select option Yes/No of Urinary problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfUrinaryProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfUrinaryProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfBloodDisordersQuestion
     '  Purpose:          Select option Yes/No of Blood disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfBloodDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBloodDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfReproductiveSystemQuestion
     '  Purpose:          Select option Yes/No of Reproductive system problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfReproductiveSystemQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfReproductiveSystemProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDentalProblemsQuestion
     '  Purpose:          Select option Yes/No of Dental problems Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfDentalProblemsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfDentalProblemsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAllergiesQuestion
     '  Purpose:          Select option Yes/No of Allergies Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfAllergiesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAllergiesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPsychologicalDisordersQuestion
     '  Purpose:          Select option Yes/No of Psychological disorders Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfPsychologicalDisordersQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPsychologicalDisordersXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUndiagnosedSymptomsQuestion
     '  Purpose:          Select option Yes/No of Undiagnosed symptoms Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfUndiagnosedSymptomsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfUndiagnosedSymptomsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneTakingMedicinesPrescribedOtherwiseQuestion
     '  Purpose:          Select option Yes/No of Anyone taking any medicines, prescribed or otherwise Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfAnyoneTakingMedicinesPrescribedOtherwiseQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneTakingMedicinesPrescribedOtherwiseXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCoveredExperiencedSymptomsQuestion
     '  Purpose:          Select option Yes/No of Anyone have any health problems for which medical advice has not yet been sought Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfCoveredExperiencedSymptomsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCoveredExperiencedSymptomsXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHistoryOfJointReplacementsHeartConditionsStrokesQuestion
     '  Purpose:          Select option Yes/No of Anyone had past history of joint replacements, heart conditions, or strokes? Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfHistoryOfJointReplacementsHeartConditionsStrokesQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHistoryOfJointReplacementsHeartConditionsStrokesXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfOtherInformationRelatingQuestion
     '  Purpose:          Select option Yes/No of Anyone has health problems that not yet been prompted Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfOtherInformationRelatingQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfOtherInformationRelatingXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfToggleQuestion
     '  Purpose:		  Select option Yes/No of question
     '  Param:            question - question Code
                          option - Yes/No
     '  Updated History:
     /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage selectOptionOfToggleQuestion(String question, String option){
        switch (question){
            case "heartConditions":                 //1
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHeartOrCardiovascularDisordersXpathLocator,option);
                break;
            case "glandularDisorders":              //2
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfGlandularDisordersXpathLocator,option);
                break;
            case "breathingOrRespiratoryDisorders": //3
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBreathingOrRespiratoryDisordersXpathLocator,option);
                break;
            case "earsNoseThroatOrEye":             //4
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfEarsNoseThroatOrEyeProblemsXpathLocator,option);
                break;
            case "stomachIntestinesLiverGallbladder": //5
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfStomachIntestinesLiverOrGallbladderXpathLocator,option);
                break;
            case "cancerTumours":                   //6
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCancerTumoursXpathLocator,option);
                break;
            case "skinProblems":                    //7
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfSkinProblemsXpathLocator,option);
                break;
            case "brainOrNervousSystemDisorders":   //8
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBrainOrNervousSystemDisordersXpathLocator,option);
                break;
            case "muscleOrSkeletalProblems":        //9
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfMuscleOrSkeletalProblemsXpathLocator,option);
                break;
            case "urinaryProblems":                 //10
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfUrinaryProblemsXpathLocator,option);
                break;
            case "bloodDisorders":                  //11
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfBloodDisordersXpathLocator,option);
                break;
            case "reproductiveSystem":              //12
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfReproductiveSystemProblemsXpathLocator,option);
                break;
            case "dentalProblems":                  //13
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfDentalProblemsXpathLocator,option);
                break;
            case "allergies":                       //14
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAllergiesXpathLocator,option);
                break;
            case "psychologicalDisorders":          //15
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPsychologicalDisordersXpathLocator,option);
                break;
            case "undiagnosedSymptoms":             //16
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfUndiagnosedSymptomsXpathLocator,option);
                break;
            case "takingAnyMedicines":              //17
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneTakingMedicinesPrescribedOtherwiseXpathLocator,option);
                break;
            case "beCoveredHealthProblems":         //18
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCoveredExperiencedSymptomsXpathLocator,option);
                break;
            case "historyOfJointReplacementsHeartConditionsStrokes": //19
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHistoryOfJointReplacementsHeartConditionsStrokesXpathLocator,option);
                break;
            case "otherHealthProblemsNotBeenPrompted": //20
                toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfOtherInformationRelatingXpathLocator,option);
                break;
            default:
                throw new NotFoundException("Not found data of question "+question);
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    addDisclosureNote
     '  Purpose:		  enter member's disclosure note and click add note button
     '  Params:           context - test context shared with client journey's data
                          disclosureData - disclosure note data shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage addDisclosureNote(TestContext context ,HashMap<String, String> disclosureData) throws Exception{
        clickAddDisclosureNoteButton();
        waitForVisibilityOfElementLocated(journeyBupaAddDisclosureNotePopup.addNotePopupHeading);
        //Select member:
        if(disclosureData.get("noteMember").equalsIgnoreCase("primary")){
            journeyBupaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPrimaryApplicantName());
        } else if(disclosureData.get("noteMember").equalsIgnoreCase("partner")){
            journeyBupaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getPartnerApplicantName());
        } else if(disclosureData.get("noteMember").toLowerCase().contains("dependant")){
            int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(disclosureData.get("noteMember")," ").get(1));
            journeyBupaAddDisclosureNotePopup.selectMember(context.clientJourneyContext.getDependantApplicantName(i-1));
        }
        //enter note details:
        journeyBupaAddDisclosureNotePopup.enterMedicalProblemDescription(disclosureData.get("noteMedicalProblem"));
        journeyBupaAddDisclosureNotePopup.selectDateOfSymptomsBegan(disclosureData.get("noteDateOfSymptomsBegan"));
        if(!StringArrayUtils.isBlankString(disclosureData.get("noteDateOfSymptomsEnded"))){
            journeyBupaAddDisclosureNotePopup.selectDateOfSymptomsEnded(disclosureData.get("noteDateOfSymptomsBegan"), disclosureData.get("noteDateOfSymptomsEnded"));
        }
        journeyBupaAddDisclosureNotePopup.enterTreatment(disclosureData.get("noteTreatment"));
        journeyBupaAddDisclosureNotePopup.selectCurrentStateOfCondition(disclosureData.get("noteCurrentStateOfCondition"));
        journeyBupaAddDisclosureNotePopup.enterNumberOfConsultsLast2Years(disclosureData.get("noteNumberOfConsults"));
        journeyBupaAddDisclosureNotePopup.clickAddNoteButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickExtendNoteResultButton
     '  Purpose:		  click on Extended button of the Note result
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaFMUDisclosuresPage clickExtendNoteResultButton(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        click(By.xpath(getToggleXpathLocator(question) + noteResulExtendButton));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getMemberNameOfNoteResult
     '  Purpose:		  get Member Name of the note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getMemberNameOfNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultMemberName));
    }

    /*********************************************************************************
     '  Function Name:    getMedicalProblemDescriptionNoteResult
     '  Purpose:		  get Medical problem description note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getMedicalProblemDescriptionNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[1]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfSymptomsBeganNoteResult
     '  Purpose:		  get Date of symptoms began note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfSymptomsBeganNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[2]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getDateOfSymptomsEndedNoteResult
     '  Purpose:		  get Date of symptoms ended note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getDateOfSymptomsEndedNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[3]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getTreatmentNoteResult
     '  Purpose:		  get Treatment note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getTreatmentNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[4]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getCurrentStateOfConditionNoteResult
     '  Purpose:		  get Current state of condition note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getCurrentStateOfConditionNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[5]/p"));
    }

    /*********************************************************************************
     '  Function Name:    getNumberOfConsultsLast2YearsNoteResult
     '  Purpose:		  get Number of consults last 2 years note
     '  Param:            question - question Code
     '  Updated History:
    /*********************************************************************************/
    public String getNumberOfConsultsLast2YearsNoteResult(String question){
        waitForVisibilityOfElementLocated(By.xpath(getToggleXpathLocator(question) + noteResultHeader));
        return getElementText(By.xpath(getToggleXpathLocator(question) + noteResultBody + "/div[6]/p"));
    }
}
