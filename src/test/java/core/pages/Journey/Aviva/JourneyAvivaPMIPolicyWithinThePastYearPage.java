package core.pages.Journey.Aviva;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAvivaPMIPolicyWithinThePastYearPage extends BasePage {
    private ToggleButton toggleButton;

    private final By avivaPMIPolicyWithinThePastYearPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Aviva PMI Policy within last year']");

    private String toggleButtonOfAnyoneCoveredAvivaInsured = "//div[@data-testid='anyone_covered_insured_under_an_aviva_pmi_policy_within_the_past_twelve_months-toggle-options']";

    public JourneyAvivaPMIPolicyWithinThePastYearPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAvivaPMIPolicyWithinThePastYearPageDisplayed
     '  Purpose:          This function returns Aviva PMI Policy Within The Past Year page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Aviva PMI Policy Within The Past Year page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAvivaPMIPolicyWithinThePastYearPageDisplayed() {
        waitForVisibilityOfElementLocated(avivaPMIPolicyWithinThePastYearPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfAnyoneCoveredAvivaInsured)));
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneCoveredAvivaInsuredQuestion
     '  Param:            option - Yes/No
     '  Purpose:          Select option Yes/No of Has anyone covered insured under an Aviva PMI policy within the past 12 months
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaPMIPolicyWithinThePastYearPage selectOptionOfAnyoneCoveredAvivaInsuredQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneCoveredAvivaInsured, option);
        return this;
    }
}
