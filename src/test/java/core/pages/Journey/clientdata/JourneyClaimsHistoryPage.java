package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.Table;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class JourneyClaimsHistoryPage extends BasePage {
    private final Table table;
    private final ToggleButton toggleButton;

    private final By claimsHistoryPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Claims history']");

    private String cellsTableLocator = "//div[contains(@data-testid,'test-row')]/%s/span";
    private String yearsCoveredDropdownXpathLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//select[contains(@id,'years_covered')]";
    private String claimsLast5YearsDropdownXpathLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//select[contains(@id,'claims_last_five_years')]";
    private String dateOfLastClaimDropdownXpathLocator = "//p[text()='%s']/parent::span/parent::div/following-sibling::div//select[contains(@id,'date_of_last_claim')]";

    private String toggleButtonOfAnyonePlannedOrPendingLocator = "//div[contains(@data-testid,'planned_or_pending-toggle-options')]";
    private String toggleButtonOfAnyoneTreatmentOrConsultationLocator = "//div[contains(@data-testid,'treatment_or_consultation_in_last_12_months-toggle-options')]";

    public JourneyClaimsHistoryPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isClaimsHistoryPageDisplayed
     '  Purpose:          This function returns Claims History page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Claims History page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isClaimsHistoryPageDisplayed() {
        waitForVisibilityOfElementLocated(claimsHistoryPageHeading);
        return (table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    getApplicantNameClaimHistoryTable
     '  Purpose:		  get list string of applicant shown in Claim history table
     '  Results:          list string of applicant name
     '  Updated History:
    /*********************************************************************************/
    public List<String> getListApplicantNameInClaimHistoryTable(){
        table.waitForTableReady(By.xpath(String.format(cellsTableLocator, "")), 0);
        return table.getCellsValueOfColumn(By.xpath(String.format(cellsTableLocator,"div[1]")+"[1]"));
    }

    /*********************************************************************************
     '  Function Name:    selectLastPolicyYearsCoveredAs
     '  Purpose:		  Select Years covered of last policy in Years covered dropdown list
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          yearsCovered - years covered option
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectLastPolicyYearsCoveredAs(String applicantRole, String yearsCovered){
        selectDropdownOption(By.xpath(String.format(yearsCoveredDropdownXpathLocator,applicantRole)), yearsCovered);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectLastPolicyYearsCoveredAs
     '  Purpose:		  Select Years covered of last policy in Years covered dropdown list
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          applicantIndex - Index of applicant
                          yearsCovered - years covered option
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectLastPolicyYearsCoveredAs(String applicantRole, int applicantIndex, String yearsCovered){
        selectDropdownOption(By.xpath(String.format("("+yearsCoveredDropdownXpathLocator+")["+(applicantIndex+1)+"]",applicantRole)), yearsCovered);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectClaimsLast5YearsAs
     '  Purpose:		  Select number of claims last 5 years in Claims last 5 years dropdown list
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          numberOfClaims - claims last 5 years option
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectClaimsLast5YearsAs(String applicantRole, String numberOfClaims){
        selectDropdownOption(By.xpath(String.format(claimsLast5YearsDropdownXpathLocator,applicantRole)), numberOfClaims);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectClaimsLast5YearsAs
     '  Purpose:		  Select number of claims last 5 years in Claims last 5 years dropdown list
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          applicantIndex - Index of applicant
                          numberOfClaims - claims last 5 years option
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectClaimsLast5YearsAs(String applicantRole, int applicantIndex, String numberOfClaims){
        selectDropdownOption(By.xpath(String.format("("+claimsLast5YearsDropdownXpathLocator+")["+(applicantIndex+1)+"]",applicantRole)), numberOfClaims);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfLastClaimAs
     '  Purpose:		  Select period since last claim in Date of last claim dropdown list
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          periodSinceLastClaim - date of last claim option
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectDateOfLastClaimAs(String applicantRole, String periodSinceLastClaim){
        selectDropdownOption(By.xpath(String.format(dateOfLastClaimDropdownXpathLocator,applicantRole)), periodSinceLastClaim);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfLastClaimAs
     '  Purpose:		  Select period since last claim in Date of last claim dropdown list
     '  Param:            applicantRole - role of applicant (Primary/Partner/Dependant)
                          applicantIndex - Index of applicant
                          periodSinceLastClaim - date of last claim option
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectDateOfLastClaimAs(String applicantRole, int applicantIndex, String periodSinceLastClaim){
        selectDropdownOption(By.xpath(String.format("("+dateOfLastClaimDropdownXpathLocator+")["+(applicantIndex+1)+"]",applicantRole)), periodSinceLastClaim);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyonePlannedOrPendingAXAQuestion
     '  Purpose:          Select option Yes/No of ...Anyone Planned Or Pending... AXA Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectOptionOfAnyonePlannedOrPendingAXAQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyonePlannedOrPendingLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyoneTreatmentOrConsultationAXAQuestion
     '  Purpose:          Select option Yes/No of ...Anyone Treatment Or Consultation... AXA Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectOptionOfAnyoneTreatmentOrConsultationAXAQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneTreatmentOrConsultationLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectClaimsHistoryOfPrimary
     '  Purpose:		  Select claims history details for primary applicant on Claims history page
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectClaimsHistoryOfPrimary(TestContext context){
        if (!context.getClientJourney().getPrimaryClaimHistory().get("yearsCovered").isEmpty()){
            selectLastPolicyYearsCoveredAs("Primary", context.getClientJourney().getPrimaryClaimHistory().get("yearsCovered"));
            if (!context.getClientJourney().getPrimaryClaimHistory().get("yearsCovered").equals("0 years")){
                selectClaimsLast5YearsAs("Primary", context.getClientJourney().getPrimaryClaimHistory().get("claimsLast5Years"));
                if (!context.getClientJourney().getPrimaryClaimHistory().get("claimsLast5Years").equalsIgnoreCase("none")){
                    selectDateOfLastClaimAs("Primary",context.getClientJourney().getPrimaryClaimHistory().get("dateOfLastClaim"));
                }
            }
        } else {
            selectLastPolicyYearsCoveredAs("Primary", "0 years");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectClaimsHistoryOfPartner
     '  Purpose:		  Select claims history details for partner applicant on Claims history page
     '  Params:           context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectClaimsHistoryOfPartner(TestContext context){
        if(!context.getClientJourney().getPartnerClaimHistory().get("yearsCovered").isEmpty()){
            selectLastPolicyYearsCoveredAs("Partner", context.getClientJourney().getPartnerClaimHistory().get("yearsCovered"));
            if(!context.getClientJourney().getPartnerClaimHistory().get("yearsCovered").equals("0 years")){
                selectClaimsLast5YearsAs("Partner", context.getClientJourney().getPartnerClaimHistory().get("claimsLast5Years"));
                if (!context.getClientJourney().getPartnerClaimHistory().get("claimsLast5Years").equalsIgnoreCase("none")){
                    selectDateOfLastClaimAs("Partner",context.getClientJourney().getPartnerClaimHistory().get("dateOfLastClaim"));
                }
            }
        } else {
            selectLastPolicyYearsCoveredAs("Partner", "0 years");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectClaimsHistoryOfDependant
     '  Purpose:		  Select claims history details for dependant applicant on Claims history page
     '  Params:           context - test context shared with client journey's data
                          dependantIndex - Index of dependant
     '  Updated History:
    /*********************************************************************************/
    public JourneyClaimsHistoryPage selectClaimsHistoryOfDependant(TestContext context, int dependantIndex){
        if(!context.getClientJourney().getDependantClaimHistory(dependantIndex).get("yearsCovered").isEmpty()){
            selectLastPolicyYearsCoveredAs("Dependant", dependantIndex, context.getClientJourney().getDependantClaimHistory(dependantIndex).get("yearsCovered"));
            if(!context.getClientJourney().getDependantClaimHistory(dependantIndex).get("yearsCovered").equals("0 years")){
                selectClaimsLast5YearsAs("Dependant", dependantIndex, context.getClientJourney().getDependantClaimHistory(dependantIndex).get("claimsLast5Years"));
                if (!context.getClientJourney().getDependantClaimHistory(dependantIndex).get("claimsLast5Years").equalsIgnoreCase("none")){
                    selectDateOfLastClaimAs("Dependant", dependantIndex, context.getClientJourney().getDependantClaimHistory(dependantIndex).get("dateOfLastClaim"));
                }
            }
        } else {
            selectLastPolicyYearsCoveredAs("Dependant", dependantIndex,"0 years");
        }
        return this;
    }
}