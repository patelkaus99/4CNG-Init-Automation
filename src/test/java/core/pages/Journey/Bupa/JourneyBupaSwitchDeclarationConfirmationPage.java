package core.pages.Journey.Bupa;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyBupaSwitchDeclarationConfirmationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By switchDeclarationConfirmationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Switch declaration confirmation']");
    private final By bupaSwitchDeclarationNoteIntroducedText = By.xpath("//h2[@data-testid='journey_page-title']/following-sibling::div/div/div[1]");

    private String toggleButtonOfClientConfirmedBupaCanObtainMedicalReportXpathLocator = "//div[@data-testid='client_confirmed_bupa_can_obtain_medical_reports-toggle-options']";
    private String toggleButtonOfClientWishedToSeeMedicalReportXpathLocator = "//div[@data-testid='client_wished_to_see_medical_report_from_their_doctor-toggle-options']";

    public JourneyBupaSwitchDeclarationConfirmationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isBupaSwitchDeclarationConfirmationPageDisplayed
     '  Purpose:          This function returns Switch declaration confirmation page (journey Bupa) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Switch declaration confirmation page(journey Bupa) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSwitchDeclarationConfirmationPageDisplayed() {
        waitForVisibilityOfElementLocated(switchDeclarationConfirmationPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfClientConfirmedBupaCanObtainMedicalReportXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfClientWishedToSeeMedicalReportXpathLocator)));

    }

    /*********************************************************************************
     '  Function Name:    getBupaSwitchDeclarationNoteIntroducedText
     '  Purpose:		  get Bupa Switch Declaration introduced text displayed on Bupa Switch Declaration Note page
     '  Returns:          String of Bupa Switch Declaration Note introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getBupaSwitchDeclarationNoteIntroducedText(){
        return getElementText(bupaSwitchDeclarationNoteIntroducedText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientConfirmedBupaCanObtainMedicalReportQuestion
     '  Purpose:          Select option Yes/No of Client confirmed Bupa can obtain medical report Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDeclarationConfirmationPage selectOptionOfClientConfirmedBupaCanObtainMedicalReportQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConfirmedBupaCanObtainMedicalReportXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientWishedToSeeMedicalReportQuestion
     '  Purpose:          Select option Yes/No of Client wished to see medical report Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyBupaSwitchDeclarationConfirmationPage selectOptionOfClientWishedToSeeMedicalReportQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientWishedToSeeMedicalReportXpathLocator, option);
        return this;
    }
}
