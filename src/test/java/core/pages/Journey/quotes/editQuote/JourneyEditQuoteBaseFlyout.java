package core.pages.Journey.quotes.editQuote;

import core.context.TestContext;
import core.pages.BasePage;
import core.pages.generic.Table;
import core.utils.StringArrayUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class JourneyEditQuoteBaseFlyout extends BasePage {
    private Table table;
    private final JourneyAvivaEditQuoteFlyout journeyAvivaEditQuoteFlyout;
    private final JourneyBupaEditQuoteFlyout journeyBupaEditQuoteFlyout;
    private final JourneyAxaEditQuoteFlyout journeyAxaEditQuoteFlyout;
    private final JourneyExeterEditQuoteFlyout journeyExeterEditQuoteFlyout;
    private final JourneyVitalityEditQuoteFlyout journeyVitalityEditQuoteFlyout;

    private final By editQuoteFlyoutPanel = By.xpath("//div[@data-testid='edit_quote_panel-flyout_panel-wide_body_wrapper']");
    public final By editQuoteFlyoutHeading = By.xpath("//h3[@data-testid='heading_3-h3' and text()='Refine quote']");

    private String productNameLabelXpathLocator = "//h2[@data-testid='heading_2-h2' and text()='%s']";

    private String toggleButtonOfUnderwritingStyleXpathLocator = "//div[@data-testid='underwriting_style-toggle-options']";
    private String toggleButtonOfUnderwritingTypeXpathLocator = "//div[@data-testid='underwriting_type-toggle-options']";
    private String toggleButtonOfPaymentFrequencyXpathLocator = "//div[@data-testid='payment_frequency-toggle-options']";

    private String cellsMembersTableLocator = "//h3[text()='Members']/following-sibling::div//div[contains(@data-testid,'test-row')]/%s/span[@data-testid = 'test-span']";
    private String applicantCheckboxLocator = "//span[text()=\"%s\"]/parent::div/parent::div//div[@role='checkbox']";
    private String applicantRole = "//span[text()=\"%s\"]/parent::div/following-sibling::div[3]/span";
    private String applicantStatus = "//span[text()=\"%s\"]/parent::div/following-sibling::div[1]/span";
    private final By excludeErrorNotificationText = By.xpath("//div[@data-testid='edit_quote_panel-flyout_panel-wide_body_wrapper']//div[@data-testid='compliance-wrapper' and @type='error']/p");
    private final By excludeWarningNotificationHeader = By.xpath("//div[@data-testid='edit_quote_panel-flyout_panel-wide_body_wrapper']//div[@data-testid='compliance-wrapper' and @type='warning']/h4");
    private final By excludeWarningNotificationText = By.xpath("//div[@data-testid='edit_quote_panel-flyout_panel-wide_body_wrapper']//div[@data-testid='compliance-wrapper' and @type='warning']/p");

    private String cellsDealCodesTableLocator = "//h3[text()='Deal codes']/following-sibling::div[1]//div[contains(@data-testid,'test-row')]/%s/span[@data-testid = 'test-span']";

    private final By confirmButton = By.xpath("//button[@data-testid='edit_quote_confirm-button']");
    private final By closeButton = By.xpath("//button[contains(@data-testid,'flyout_panel-wide_close')]");

    public JourneyEditQuoteBaseFlyout(WebDriver driver){
        super(driver);
        table = new Table(driver);
        journeyAvivaEditQuoteFlyout = new JourneyAvivaEditQuoteFlyout(driver);
        journeyBupaEditQuoteFlyout = new JourneyBupaEditQuoteFlyout(driver);
        journeyAxaEditQuoteFlyout = new JourneyAxaEditQuoteFlyout(driver);
        journeyExeterEditQuoteFlyout = new JourneyExeterEditQuoteFlyout(driver);
        journeyVitalityEditQuoteFlyout = new JourneyVitalityEditQuoteFlyout(driver);
    }

    /*********************************************************************************
     '  Function Name:    isEditQuoteFlyoutDisplayed
     '  Purpose:          This function returns Edit quote flyout that it is DISPLAYED or NOT
     '  Param:            context - test context shared with client journey's data
                          product - product name of the quotation
     '  Returns:		  true if all elements of Edit quote flyout is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isEditQuotesFlyoutDisplayed(TestContext context, String product) {
        waitForVisibilityOfElementLocated(editQuoteFlyoutPanel);
        waitForVisibilityOfElementLocated(editQuoteFlyoutHeading);
        return (isElementDisplayed(By.xpath(String.format(productNameLabelXpathLocator, product))) &&
                table.isTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    isEditQuoteFlyoutDisappeared
     '  Purpose:          This function returns Edit quote flyout that it is DISAPPEARED or NOT
     '  Returns:		  true if Edit quote flyout is disappeared, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isEditQuoteFlyoutDisappeared() {
        return isElementDisappeared(editQuoteFlyoutPanel);
    }

    /*********************************************************************************
     '  Function Name:    clickConfirmButton
     '  Purpose:		  click on Confirm quotes at the bottom of the flyout
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout clickConfirmButton(){
        waitForVisibilityOfElementLocated(editQuoteFlyoutHeading);
        click(confirmButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnderwritingStyleToggle
     '  Purpose:          Select option of Underwriting Style toggle
     '  Param:            underwritingStyle - underwriting style (New/Switch)
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout selectOptionOfUnderwritingStyleToggle(String underwritingStyle){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator));
        switch(underwritingStyle.toLowerCase()){
            case "":
                break;
            case "new":
                click(By.xpath(toggleButtonOfUnderwritingStyleXpathLocator + "/button[contains(@data-testid,'new')]"));
                break;
            case "switch":
                click(By.xpath(toggleButtonOfUnderwritingStyleXpathLocator + "/button[contains(@data-testid,'switch')]"));
                break;
            default:
                throw new NoSuchElementException("This Underwriting style toggle button NOT have " + underwritingStyle + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfUnderwritingTypeToggle
     '  Purpose:          Select option of Underwriting Type toggle
     '  Param:            underwritingTypeShortName - underwriting type short name (MORI/FMU)
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout selectOptionOfUnderwritingTypeToggle(String underwritingTypeShortName){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator));
        switch(underwritingTypeShortName.toLowerCase()){
            case "":
                break;
            case "fmu":
                click(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator + "/button[contains(@data-testid,'full_medical_underwriting')]"));
                break;
            case "mori":
                click(By.xpath(toggleButtonOfUnderwritingTypeXpathLocator + "/button[contains(@data-testid,'moratorium')]"));
                break;
            default:
                throw new NoSuchElementException("This Underwriting type toggle button NOT have " + underwritingTypeShortName + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPaymentFrequencyToggle
     '  Purpose:          Select option of Payment frequency toggle
     '  Param:            paymentFrequency - Payment Frequency (Monthly/Annually)
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout selectOptionOfPaymentFrequencyToggle(String paymentFrequency){
        waitForVisibilityOfElementLocated(By.xpath(toggleButtonOfPaymentFrequencyXpathLocator));
        switch(paymentFrequency.toLowerCase()){
            case "":
                break;
            case "monthly":
                click(By.xpath(toggleButtonOfPaymentFrequencyXpathLocator + "/button[contains(@data-testid,'monthly')]"));
                break;
            case "annually":
                click(By.xpath(toggleButtonOfPaymentFrequencyXpathLocator + "/button[contains(@data-testid,'annually')]"));
                break;
            default:
                throw new NoSuchElementException("This Payment frequency toggle button NOT have " + paymentFrequency + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isMemberAChild
     '  Purpose:		  This function returns type of applicant that he is a Child or Adult
     '  Params:           applicantName - name of applicant
     '  Returns:          true if Applicant is a Child, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMemberAChild(String applicantName){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        return getElementTextAndScrollUpToElement(By.xpath(String.format(applicantRole,applicantName))).equals("Child");
    }

    /*********************************************************************************
     '  Function Name:    isPrimary
     '  Purpose:		  This function returns type of applicant that he is primary or not
     '  Params:           applicantName - name of applicant
     '  Returns:          true if Applicant is Primary, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPrimary(String applicantName){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        return getElementTextAndScrollUpToElement(By.xpath(String.format(applicantStatus,applicantName))).equals("Primary");
    }

    /*********************************************************************************
     '  Function Name:    isPartner
     '  Purpose:		  This function returns type of applicant that he is partner or not
     '  Params:           applicantName - name of applicant
     '  Returns:          true if Applicant is Partner, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPartner(String applicantName){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        return getElementTextAndScrollUpToElement(By.xpath(String.format(applicantStatus,applicantName))).equals("Partner");
    }

    /*********************************************************************************
     '  Function Name:    isDependant
     '  Purpose:		  This function returns type of applicant that he is dependant or not
     '  Params:           applicantName - name of applicant
     '  Returns:          true if Applicant is Dependant, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDependant(String applicantName){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        return getElementTextAndScrollUpToElement(By.xpath(String.format(applicantStatus,applicantName))).equals("Dependant");
    }

    /*********************************************************************************
     '  Function Name:    excludeApplicantByApplicantName
     '  Purpose:		  exclude applicant who included in the quotation
     '  Params:           applicantName - name of applicant want to exclude
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout excludeApplicantByApplicantName(String applicantName){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        click(By.xpath(String.format(applicantCheckboxLocator,applicantName)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    excludeApplicantByApplicantType
     '  Purpose:		  exclude applicant who included in the quotation
     '  Params:           applicantType - type of applicant want to exclude (primary/partner/dependant i )
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout excludeApplicantByApplicantType(String applicantType){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        if (applicantType.trim().equalsIgnoreCase("primary")){
            click(By.xpath(String.format(applicantCheckboxLocator,"Primary")));
        } else if (applicantType.trim().equalsIgnoreCase("partner")){
            click(By.xpath(String.format(applicantCheckboxLocator,"Partner")));
        } else if (applicantType.toLowerCase().trim().contains("dependant")){
            int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(applicantType," ").get(1));
            click(By.xpath(String.format(applicantCheckboxLocator,"Dependant")),i-1);
        } else {
            throw new NotFoundException("Error: " +applicantType+ " is not exist!");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isExcludeWarningNotificationDisplayed
     '  Purpose:		  This function returns Exclude Warning notification that it is DISPLAYED or NOT
     '  Returns:          true if Exclude Warning notification is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isExcludeWarningNotificationDisplayed(){
        return isElementDisplayed(excludeWarningNotificationText, 500);
    }

    /*********************************************************************************
     '  Function Name:    getWarningErrorNotificationHeader
     '  Purpose:		  This function returns Exclude Warning notification
     '  Returns:          String of Exclude Warning notification header
     '  Updated History:
    /*********************************************************************************/
    public String getWarningErrorNotificationHeader(){
        return getElementTextAndScrollUpToElement(excludeWarningNotificationHeader);
    }

    /*********************************************************************************
     '  Function Name:    getWarningErrorNotificationText
     '  Purpose:		  This function returns Exclude Warning notification
     '  Returns:          String of Exclude Warning notification text
     '  Updated History:
    /*********************************************************************************/
    public String getWarningErrorNotificationText(){
        return getElementTextAndScrollUpToElement(excludeWarningNotificationText);
    }

    /*********************************************************************************
     '  Function Name:    isExcludeErrorNotificationDisplayed
     '  Purpose:		  This function returns Exclude Error notification that it is DISPLAYED or NOT
     '  Returns:          true if Exclude Error notification is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isExcludeErrorNotificationDisplayed(){
        return isElementDisplayed(excludeErrorNotificationText, 500);
    }

    /*********************************************************************************
     '  Function Name:    getExcludeErrorNotification
     '  Purpose:		  This function returns Exclude Error notification
     '  Returns:          String of Exclude Error notification text
     '  Updated History:
    /*********************************************************************************/
    public String getExcludeErrorNotification(){
        return getElementTextAndScrollUpToElement(excludeErrorNotificationText);
    }

    /*********************************************************************************
     '  Function Name:    isCheckboxOfApplicantNameChecked
     '  Purpose:		  This function returns checkbox of applicant that it is Checked or NOT
     '  Params:           applicantName - name of applicant
     '  Returns:          true if Checkbox of applicant is checked, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCheckboxOfApplicantNameChecked(String applicantName){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        return Boolean.parseBoolean(getElementCustomAttribute(By.xpath(String.format(applicantCheckboxLocator,applicantName)), "aria-checked"));
    }

    /*********************************************************************************
     '  Function Name:    isCheckboxOfApplicantTypeChecked
     '  Purpose:		  This function returns checkbox of applicant that it is Checked or NOT
     '  Params:           applicantType - type of applicant (primary/partner/dependant i )
     '  Returns:          true if Checkbox of applicant is checked, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isCheckboxOfApplicantTypeChecked(String applicantType){
        table.waitForTableReady(By.xpath(String.format(cellsMembersTableLocator, "")), 0);
        if (applicantType.trim().equalsIgnoreCase("primary")){
            return Boolean.parseBoolean(getElementCustomAttribute(By.xpath(String.format(applicantCheckboxLocator,"Primary")), "aria-checked"));
        } else if (applicantType.trim().equalsIgnoreCase("partner")){
            return Boolean.parseBoolean(getElementCustomAttribute(By.xpath(String.format(applicantCheckboxLocator,"Partner")), "aria-checked"));
        } else {
            int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(applicantType," ").get(1));
            return Boolean.parseBoolean(getElementCustomAttribute(findElements("xpath",String.format(applicantCheckboxLocator,"Dependant")).get(i-1), "aria-checked"));
        }
    }

    /*********************************************************************************
     '  Function Name:    isPartnerStillRemainingInQuote
     '  Purpose:		  This function check all remaining applicant has partner or not
     '  Params:           context - test context shared with journey' data
                          excludedApplicant - name of excluded applicant
     '  Returns:          true if there is partner remain in quote, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isPartnerStillRemainingInQuote(TestContext context, String excludedApplicant){
        List<String> listApplicantsOfQuote = new ArrayList<>(context.clientJourneyContext.getAllApplicantsName());
        listApplicantsOfQuote.remove(excludedApplicant);
        for(String applicant:listApplicantsOfQuote){
            if (isPartner(applicant)){
                return true;
            }
        }
        return false;
    }

    /*********************************************************************************
     '  Function Name:    areAllRemainingMembersDependant
     '  Purpose:		  This function check all remaining applicant that all dependant or NOT
     '  Params:           context - test context shared with journey' data
                          excludedApplicant - name of excluded applicant
     '  Returns:          true if all remaining member are dependants, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean areAllRemainingMembersDependant(TestContext context, String excludedApplicant){
        List<String> listApplicantsOfQuote = new ArrayList<>(context.clientJourneyContext.getAllApplicantsName());
        listApplicantsOfQuote.remove(excludedApplicant);
        for(String applicant:listApplicantsOfQuote){
            if (!isDependant(applicant)){
                return false;
            }
        }
        return true;
    }

    /*********************************************************************************
     '  Function Name:    areAllRemainingMembersChild
     '  Purpose:		  This function check all remaining applicant that anyone adult or NOT
     '  Params:           context - test context shared with journey' data
                          excludedApplicant - name of excluded applicant
     '  Returns:          true if all remaining member are childs, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean areAllRemainingMembersChild(TestContext context, String excludedApplicant){
        List<String> listApplicantsOfQuote = new ArrayList<>(context.clientJourneyContext.getAllApplicantsName());
        listApplicantsOfQuote.remove(excludedApplicant);
        for(String applicant:listApplicantsOfQuote){
            if (!isMemberAChild(applicant)){
                return false;
            }
        }
        return true;
    }

    /*********************************************************************************
     '  Function Name:    editQuotationDetails
     '  Purpose:		  edit details of quotation of Product
     '  Params:           context - test context shared with journey' data
                          provider - provider name of the quotation
     '  Updated History:
    /*********************************************************************************/
    public JourneyEditQuoteBaseFlyout editQuotationDetails(TestContext context, String provider){
        selectOptionOfUnderwritingTypeToggle(context.getClientJourney().getEditQuote().get("underwritingType"));
        selectOptionOfPaymentFrequencyToggle(context.getClientJourney().getEditQuote().get("paymentFrequency"));
        switch (provider.toLowerCase()){
            case "aviva":
                //if Out-patient detail is configured to Zero or Full -> Excess in Edit quote flyout is in form of a dropdown list.
                if(context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Aviva").get("zero")) ||
                        context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Aviva").get("full"))){
                    journeyAvivaEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                } else{
                    journeyAvivaEditQuoteFlyout.selectOptionOfExcessToggle(context.getClientJourney().getEditQuote().get("excess"));
                }
                journeyAvivaEditQuoteFlyout.selectOptionOfOutpatientLimitToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                if (context.getClientJourney().getCountry().equalsIgnoreCase("Scotland") || context.getClientJourney().getCountry().equalsIgnoreCase("Northern Ireland")){
                    journeyAvivaEditQuoteFlyout.selectOptionOfHospitalOption(context.getClientJourney().getEditQuote().get("hospitalList"));
                } else{
                    journeyAvivaEditQuoteFlyout.selectOptionOfHospitalOptionToggle(context.getClientJourney().getEditQuote().get("hospitalList"));
                }
                journeyAvivaEditQuoteFlyout.selectOptionOfDentalAndOpticalToggle(context.getClientJourney().getEditQuote().get("dental"));
                journeyAvivaEditQuoteFlyout.selectOptionOfPsychiatricToggle(context.getClientJourney().getEditQuote().get("psychiatric"));
                journeyAvivaEditQuoteFlyout.selectOptionOfProtectedNCDToggle(context.getClientJourney().getEditQuote().get("protectedNCD"));
                journeyAvivaEditQuoteFlyout.selectOptionOfGPReferredServicesToggle(context.getClientJourney().getEditQuote().get("gpReferredServices"));
                journeyAvivaEditQuoteFlyout.selectOptionOfSixWeekOptionToggle(context.getClientJourney().getEditQuote().get("sixWeekOption"));
                break;
            case "bupa":
                journeyBupaEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new")){
                    journeyBupaEditQuoteFlyout.selectOptionOfOutpatientCover(context.getClientJourney().getEditQuote().get("outpatient"));
                } else {
                    journeyBupaEditQuoteFlyout.selectOptionOfOutpatientCoverToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                }
                journeyBupaEditQuoteFlyout.selectOptionOfDentalToggle(context.getClientJourney().getEditQuote().get("dental"));
                journeyBupaEditQuoteFlyout.selectOptionOfCancerToggle(context.getClientJourney().getEditQuote().get("cancer"));
                journeyBupaEditQuoteFlyout.selectOptionOfGuidedCareToggle(context.getClientJourney().getEditQuote().get("guidedCare"));
                journeyBupaEditQuoteFlyout.selectOptionOfHospitalNetwork(context.getClientJourney().getEditQuote().get("hospitalList"));
                break;
            case "axa health":
                //if Out-patient detail is configured to Zero or Full -> Excess in Edit quote flyout is in form of a dropdown list.
                if(context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Aviva").get("zero")) ||
                   context.clientJourneyContext.getQuotationOutpatientLimit().equals(context.providerMappingDictionary.getOutpatientMapping("Aviva").get("full"))){
                    journeyAxaEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                } else{
                    journeyAxaEditQuoteFlyout.selectOptionOfExcessToggle(context.getClientJourney().getEditQuote().get("excess"));
                }
                journeyAxaEditQuoteFlyout.selectOptionOfOutpatientCoverToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                journeyAxaEditQuoteFlyout.selectOptionOfProtectedNCDToggle(context.getClientJourney().getEditQuote().get("protectedNCD"));
                journeyAxaEditQuoteFlyout.selectOptionOfTherapyCoverToggle(context.getClientJourney().getEditQuote().get("therapies"));
                journeyAxaEditQuoteFlyout.selectOptionOfTravelCover(context.getClientJourney().getEditQuote().get("travelCover"));
                journeyAxaEditQuoteFlyout.selectOptionOfMentalHealthToggle(context.getClientJourney().getEditQuote().get("mentalHealth"));
                journeyAxaEditQuoteFlyout.selectOptionOfDentalAndOpticalToggle(context.getClientJourney().getEditQuote().get("dental"));
                if (context.clientJourneyContext.getProduct().contains("Health for You")){
                    journeyAxaEditQuoteFlyout.selectOptionOfPrivateGPCoverToggle(context.getClientJourney().getEditQuote().get("privateGPCover"));
                } else if (context.clientJourneyContext.getProduct().equals("Personal Health")){
                    journeyAxaEditQuoteFlyout.selectOptionOfExtendedCoverToggle(context.getClientJourney().getEditQuote().get("extendedCover"));
                    journeyAxaEditQuoteFlyout.selectOptionOfGuidedOptionToggle(context.getClientJourney().getEditQuote().get("guidedOption"));
                }
                break;
            case "the exeter":
                journeyExeterEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                journeyExeterEditQuoteFlyout.selectOptionOfOutpatientToggle(context.getClientJourney().getEditQuote().get("outpatient"));
                journeyExeterEditQuoteFlyout.selectOptionOfUnlimitedOutpatientDiagnosticsToggle(context.getClientJourney().getEditQuote().get("unlimitedOutpatient"));
                journeyExeterEditQuoteFlyout.selectOptionOfTherapiesCoverToggle(context.getClientJourney().getEditQuote().get("therapies"));
                journeyExeterEditQuoteFlyout.selectOptionOfMentalHealthToggle(context.getClientJourney().getEditQuote().get("mentalHealth"));
                journeyExeterEditQuoteFlyout.selectOptionOfNCDRequestedToggle(context.getClientJourney().getEditQuote().get("ncdRequested"));
                journeyExeterEditQuoteFlyout.selectOptionOfProtectedNCDToggle(context.getClientJourney().getEditQuote().get("protectedNCD"));
                journeyExeterEditQuoteFlyout.selectOptionOfHospitalListToggle(context.getClientJourney().getEditQuote().get("hospitalList"));
                break;
            case "vitalityhealth":
                journeyVitalityEditQuoteFlyout.selectOptionOfExcess(context.getClientJourney().getEditQuote().get("excess"));
                journeyVitalityEditQuoteFlyout.selectOptionOfExcessTypeToggle(context.getClientJourney().getEditQuote().get("excessType"));
                journeyVitalityEditQuoteFlyout.selectOptionOfOutpatientCover(context.getClientJourney().getEditQuote().get("outpatient"));
                journeyVitalityEditQuoteFlyout.selectOptionOfOutpatientFullDiagnosticsToggle(context.getClientJourney().getEditQuote().get("outpatientFullDiagnostics"));
                journeyVitalityEditQuoteFlyout.selectOptionOfHospitalListToggle(context.getClientJourney().getEditQuote().get("hospitalList"));
                journeyVitalityEditQuoteFlyout.selectOptionOfTherapiesToggle(context.getClientJourney().getEditQuote().get("therapies"));
                journeyVitalityEditQuoteFlyout.selectOptionOfMentalHealthToggle(context.getClientJourney().getEditQuote().get("mentalHealth"));
                journeyVitalityEditQuoteFlyout.selectOptionOfOpticalDentalAudiologicalToggle(context.getClientJourney().getEditQuote().get("dental"));
                journeyVitalityEditQuoteFlyout.selectOptionOfWorldwideTravelToggle(context.getClientJourney().getEditQuote().get("worldwideTravel"));
                break;
            default:
                throw new NoSuchElementException("There is no quote from provider "+provider);
        }
        return this;
    }
}
