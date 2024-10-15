package core.pages.Journey.Bupa;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyBupaHealthDeclarationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By bupaHealthDeclarationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Bupa Health Declaration']");
    private final By bupaHealthDeclarationNoteIntroducedText1 = By.xpath("(//div[@data-testid='compliance-wrapper' and @type='info'])[1]");
    private final By bupaHealthDeclarationNoteIntroducedText2 = By.xpath("(//div[@data-testid='compliance-wrapper' and @type='info'])[2]");

    private String toggleButtonOfWishedToSeeMedicalReportXpathLocator = "//div[@data-testid='client_wished_to_see_medical_report_from_their_doctor-toggle-options']";
    private String toggleButtonOfConfirmedBupaCanObtainMedicalReportsXpathLocator = "//div[@data-testid='client_confirmed_bupa_can_obtain_medical_reports-toggle-options']";

    public JourneyBupaHealthDeclarationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaHealthDeclarationPageDisplayed
     '  Purpose:          This function returns Bupa health declaration page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Bupa health declaration page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isBupaHealthDeclarationPageDisplayed() {
        waitForVisibilityOfElementLocated(bupaHealthDeclarationPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfWishedToSeeMedicalReportXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfConfirmedBupaCanObtainMedicalReportsXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getBupaHealthDeclarationNoteIntroducedText1
     '  Purpose:		  get Bupa Health Declaration introduced text displayed on Bupa Switch Disclosures Note page
     '  Returns:          String of Bupa Health Declaration Note introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getBupaHealthDeclarationNoteIntroducedText1(){
        return getElementText(bupaHealthDeclarationNoteIntroducedText1);
    }

    /*********************************************************************************
     '  Function Name:    getBupaHealthDeclarationNoteIntroducedText2
     '  Purpose:		  get Bupa Health Declaration introduced text displayed on Bupa Switch Disclosures Note page
     '  Returns:          String of Bupa Health Declaration Note introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getBupaHealthDeclarationNoteIntroducedText2(){
        return getElementText(bupaHealthDeclarationNoteIntroducedText2);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfWishedToSeeMedicalReportQuestion
     '  Purpose:          Select option Yes/No of Client wished to see medical report Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaHealthDeclarationPage selectOptionOfWishedToSeeMedicalReportQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfWishedToSeeMedicalReportXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfConfirmedBupaCanObtainMedicalReportsQuestion
     '  Purpose:          Select option Yes/No of Client confirmed Bupa can obtain medical reports Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaHealthDeclarationPage selectOptionOfConfirmedBupaCanObtainMedicalReportsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfConfirmedBupaCanObtainMedicalReportsXpathLocator, option);
        return this;
    }
}
