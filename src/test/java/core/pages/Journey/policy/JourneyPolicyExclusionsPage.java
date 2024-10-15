package core.pages.Journey.policy;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyPolicyExclusionsPage extends BasePage {
    private ToggleButton toggleButton;

    private final By policyExclusionsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Policy exclusions']");
    private final By policyExclusionsComplianceNote = By.xpath("//h4[text()='Compliance note']/parent::div[@data-testid='compliance-wrapper']");

    private final By limitedProductDisclosuresHelperTextIcon = By.xpath("//*[@data-testid='limit_product_disclosures-helper_text-icon']");
    private final By accidentAndEmergencyHelperTextIcon = By.xpath("//*[@data-testid='accident_and_emergency-helper_text-icon']");
    private final By warRiotsAndTerrorismHelperTextIcon = By.xpath("//*[@data-testid='war_riots_and_terrorism-helper_text-icon']");
    private final By professionalSportsHelperTextIcon = By.xpath("//*[@data-testid='professional_sports-helper_text-icon']");
    private final By hivAidsHelperTextIcon = By.xpath("//*[@data-testid='hiv_aids_and_addiction-helper_text-icon']");
    private final By chronicConditionsHelperTextIcon = By.xpath("//*[@data-testid='chronic_conditions-helper_text-icon']");
    private final By cosmeticTreatmentHelperTextIcon = By.xpath("//*[@data-testid='cosmetic_treatment-helper_text-icon']");
    private final By pregnancyAndChildbirthHelperTextIcon = By.xpath("//*[@data-testid='pregnancy_and_child_birth-helper_text-icon']");
    private final By changeOfDetailsHelperTextIcon = By.xpath("//*[@data-testid='change_of_details-helper_text-icon']");

    private String toggleButtonOfLimitedProductDisclosures = "//div[@data-testid='limit_product_disclosures-toggle-options']";
    private String toggleButtonOfAccidentAndEmergency = "//div[@data-testid='accident_and_emergency-toggle-options']";
    private String toggleButtonOfWarRiotsAndTerrorism = "//div[@data-testid='war_riots_and_terrorism-toggle-options']";
    private String toggleButtonOfProfessionalSports = "//div[@data-testid='professional_sports-toggle-options']";
    private String toggleButtonOfHIVAids = "//div[@data-testid='hiv_aids_and_addiction-toggle-options']";
    private String toggleButtonOfChronicConditions = "//div[@data-testid='chronic_conditions-toggle-options']";
    private String toggleButtonOfCosmeticTreatment = "//div[@data-testid='cosmetic_treatment-toggle-options']";
    private String toggleButtonOfPregnancyAndChildbirth = "//div[@data-testid='pregnancy_and_child_birth-toggle-options']";
    private String toggleButtonOfChangeOfDetails = "//div[@data-testid='change_of_details-toggle-options']";

    public JourneyPolicyExclusionsPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isPolicyExclusionsPageDisplayed
     '  Purpose:          This function returns Policy Exclusions page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Policy Exclusions page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPolicyExclusionsPageDisplayed() {
        waitForVisibilityOfElementLocated(policyExclusionsPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfLimitedProductDisclosures)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAccidentAndEmergency)) &&
                isElementDisplayed(By.xpath(toggleButtonOfWarRiotsAndTerrorism)) &&
                isElementDisplayed(By.xpath(toggleButtonOfProfessionalSports)) &&
                isElementDisplayed(By.xpath(toggleButtonOfHIVAids)) &&
                isElementDisplayed(By.xpath(toggleButtonOfChronicConditions)) &&
                isElementDisplayed(By.xpath(toggleButtonOfCosmeticTreatment)) &&
                isElementDisplayed(By.xpath(toggleButtonOfPregnancyAndChildbirth)) &&
                isElementDisplayed(By.xpath(toggleButtonOfChangeOfDetails)));
    }

    /*********************************************************************************
     '  Function Name:    getComplianceNote
     '  Purpose:		  get Compliance Note displayed on Medical History page
     '  Returns:          String of Compliance Note text
     '  Updated History:
    /*********************************************************************************/
    public String getComplianceNote(){
        return getElementText(policyExclusionsComplianceNote);
    }

    /*********************************************************************************
     '  Function Name:    clickLimitedProductDisclosuresHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Limited product disclosures question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickLimitedProductDisclosuresHelperTextIcon(){
        click(limitedProductDisclosuresHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAccidentAndEmergencyHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Accident and emergency question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickAccidentAndEmergencyHelperTextIcon(){
        click(accidentAndEmergencyHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickWarRiotsAndTerrorismHelperTextIcon
     '  Purpose:		  click on helper text Icon next to War riots and terrorism question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickWarRiotsAndTerrorismHelperTextIcon(){
        click(warRiotsAndTerrorismHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickProfessionalSportsHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Professional sports question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickProfessionalSportsHelperTextIcon(){
        click(professionalSportsHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickHivAidsHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Hiv Aids question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickHivAidsHelperTextIcon(){
        click(hivAidsHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickChronicConditionsHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Chronic conditions question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickChronicConditionsHelperTextIcon(){
        click(chronicConditionsHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCosmeticTreatmentHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Cosmetic treatment question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickCosmeticTreatmentHelperTextIcon(){
        click(cosmeticTreatmentHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickPregnancyAndChildbirthHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Pregnancy and childbirth title
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickPregnancyAndChildbirthHelperTextIcon(){
        click(pregnancyAndChildbirthHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickChangeOfDetailsHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Change of details question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage clickChangeOfDetailsHelperTextIcon(){
        click(changeOfDetailsHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfLimitedProductDisclosuresQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Limited product disclosures Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfLimitedProductDisclosuresQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfLimitedProductDisclosures, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAccidentAndEmergencyQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Accident and Emergency
     '  Updated History:
     /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfAccidentAndEmergencyQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAccidentAndEmergency, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfWarRiotsAndTerrorismQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of War, riots and terrorism Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfWarRiotsAndTerrorismQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfWarRiotsAndTerrorism, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfProfessionalSportsQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Professional sports Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfProfessionalSportsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfProfessionalSports, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfHIVAidsAndAddictionQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of HIV/Aids and addiction Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfHIVAidsAndAddictionQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfHIVAids, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfChronicConditionsQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Chronic conditions Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfChronicConditionsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfChronicConditions, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCosmeticTreatmentQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Cosmetic treatment Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfCosmeticTreatmentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCosmeticTreatment, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPregnancyAndChildbirthQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Pregnancy and childbirth Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfPregnancyAndChildbirthQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPregnancyAndChildbirth, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfChangeOfDetailsQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Change of details Question
     '  Updated History:
    /*********************************************************************************/
    public JourneyPolicyExclusionsPage selectOptionOfChangeOfDetailsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfChangeOfDetails, option);
        return this;
    }
}
