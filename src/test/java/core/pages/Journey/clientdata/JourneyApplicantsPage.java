package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.domainobjects.journey.ClientJourney;
import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.pages.generic.Table;
import core.pages.generic.ToggleButton;
import core.utils.EmailPhoneFormatUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyApplicantsPage extends BasePage {
    private Table table;
    private DatePopup datePopup;
    private ToggleButton toggleButton;

    private final By applicantsPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Applicants']");
    private final By complianceNoteBox = By.xpath("//h4[text()='Compliance note']/parent::div[@data-testid='compliance-wrapper']");

    public final By detailsOfAllPersonsBeQuotedTableHeadersList = By.xpath("//h3[text()='Collect details of all persons to be quoted']/following-sibling::div[1]//div[contains(@data-testid,'test-header')]//label[1]");
    public final By detailsOfAllPersonsBeQuotedTableBody = By.xpath("//h3[text()='Collect details of all persons to be quoted']/following-sibling::div[1]//div[@data-testid='test-table-body']");
    private String detailsOfAllPersonsBeQuotedTableCellsLocator = "//h3[text()='Collect details of all persons to be quoted']/following-sibling::div[1]//div[contains(@data-testid,'test-row')]/%s/span";
    private String detailsOfAllPersonsBeQuotedTableLastRowCellsLocator = "//h3[text()='Collect details of all persons to be quoted']/following-sibling::div[1]//div[contains(@data-testid,'test-row')][last()]/%s/span";

    private final By greenCheckIconLocator = By.xpath("//*[local-name()='path' and @fill='#19B446']");
    private final By redCrossIconLocator = By.xpath("//*[local-name()='path' and @fill='#CC0135']");

    private final By addPartnerButton = By.xpath("//button[@data-testid='add_partner-button']");
    private final By addPartnerModalHeading = By.xpath("//h2[@data-testid='custom-modal-title' and text()='Add partner']");

    private final By addDependantButton = By.xpath("//button[@data-testid='add_dependant-button']");
    private final By addDependantModalHeading = By.xpath("//h2[@data-testid='custom-modal-title' and text()='Add dependant']");

    private final By genderAtBirthDropDown = By.id("applicant.gender_at_birth");
    private final By titleDropDown = By.id("applicant.title");
    private final By firstNameTextbox = By.id("applicant.first_name");
    private final By middleNameTextbox = By.id("applicant.middle_names");
    private final By lastNameTextbox = By.id("applicant.last_name");
    private final By emailAddressTextbox = By.id("applicant.email_address");
    private final By occupationDropDown = By.id("applicant.occupation");
    private final By dateOfBirthCalendar = By.xpath("//button[contains(@data-testid,'applicant.date_of_birth-input')]");
    private final By childCheckbox = By.xpath("//div[@data-testid='applicant.child-checkbox-checkbox']");

    private String toggleButtonOfPermanentUkResidentLocator = "//div[contains(@data-testid,'uk_resident-toggle-option')]";
    private String toggleButtonOfCoveredWithGPRegisterLocator = "//div[contains(@data-testid,'gp_and_access_to_medical_records-toggle-option')]";
    private String toggleButtonOfPmiRequiredOrVisaLocator = "//div[contains(@data-testid,'fulfil_reqs_or_visa-toggle-option')]";
    private String toggleButtonOfTobaccoProductsLocator = "//div[contains(@data-testid,'tobacco_products_within_last_2_years-toggle-option')]";
    private String toggleButtonOfPermissionToAddMemberLocator = "//div[contains(@data-testid,'permission_to_add_member-toggle-option')]";

    private final By modalPreviousButton = By.xpath("//button[@data-testid='previous-button']");
    private final By modalNextButton = By.xpath("//button[@data-testid='next-button']");
    private final By modalSaveButton = By.xpath("//button[@data-testid='save-button']");

    public final By applicantsBeQuotedTableHeadersList = By.xpath("//h3[text()='Applicants to be quoted']/following-sibling::div[1]//div[contains(@data-testid,'test-header')]//label");
    public final By applicantsBeQuotedTableBody = By.xpath("//h3[text()='Applicants to be quoted']/following-sibling::div[1]//div[@data-testid='test-table-body']");

    private String applicantsBeQuotedCellsTableLocator = "//h3[text()='Applicants to be quoted']/following-sibling::div[1]//div[contains(@data-testid,'test-row')]/%s/span";

    public JourneyApplicantsPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
        datePopup = new DatePopup(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isApplicantsPageDisplayed
     '  Purpose:          This function returns Applicants page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Applicants page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isApplicantsPageDisplayed() {
        waitForVisibilityOfElementLocated(applicantsPageHeading);
        return (isDetailsOfAllPersonsBeQuotedTableDisplayed() &&
                isElementDisplayed(addPartnerButton) &&
                isElementDisplayed(addDependantButton) &&
                isApplicantsBeQuotedTableDisplayed());
    }

    /*********************************************************************************
     '  Function Name:    getComplianceNoteText
     '  Purpose:		  get Compliance Note text displayed on Applicants page
     '  Returns:          String of Compliance Note text
     '  Updated History:
    /*********************************************************************************/
    public String getComplianceNoteText(){
        return getElementText(complianceNoteBox);
    }

    /*********************************************************************************
     '  Function Name:    isDetailsOfAllPersonsBeQuotedTableDisplayed
     '  Purpose:          This function returns Collect Details Of All Persons To Be Quoted table that it is DISPLAYED or NOT
     '  Returns:		  true if Collect Details Of All Persons To Be Quoted table is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isDetailsOfAllPersonsBeQuotedTableDisplayed(){
        return (findElements(detailsOfAllPersonsBeQuotedTableHeadersList).size() > 0 &&
                isElementDisplayed(detailsOfAllPersonsBeQuotedTableBody));
    }

    /*********************************************************************************
     '  Function Name:    isApplicantsBeQuotedTableDisplayed
     '  Purpose:          This function returns Applicants To Be Quoted table that it is DISPLAYED or NOT
     '  Returns:		  true if Applicants To Be Quoted table is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isApplicantsBeQuotedTableDisplayed(){
        return (findElements(applicantsBeQuotedTableHeadersList).size() > 0 &&
                isElementDisplayed(applicantsBeQuotedTableBody));
    }

    /*********************************************************************************
     '  Function Name:    getApplicantNameInDetailsOfAllPersonsBeQuotedTable
     '  Purpose:		  get string of an applicant name shown in row of Details Of All Persons Be Quoted table
     '  Params:           row - row of applicant details
     '  Results:          list string of an applicant name shown in row
     '  Updated History:
    /*********************************************************************************/
    public String getApplicantNameInDetailsOfAllPersonsBeQuotedTable(int row){
        table.waitForTableReady(By.xpath(String.format(detailsOfAllPersonsBeQuotedTableCellsLocator, "")), 0);
        return table.getCellsValueOfColumn(By.xpath(String.format(detailsOfAllPersonsBeQuotedTableCellsLocator,"div[2]")+"[1]")).get(row-1);
    }

    /*********************************************************************************
     '  Function Name:    getRecentlyAddedApplicantName
     '  Purpose:		  get name of recently added applicant displayed on Details of all persons be quoted table
     '  Returns:          String of name of recently added applicant
     '  Updated History:
    /*********************************************************************************/
    public String getRecentlyAddedApplicantName(){
        table.waitForTableReady(By.xpath(String.format(detailsOfAllPersonsBeQuotedTableCellsLocator, "")), 0);
        waitForElementTextNotEmpty(By.xpath(String.format(detailsOfAllPersonsBeQuotedTableLastRowCellsLocator,"div[2]")+"[1]"));
        sleep(1500);            //add hard-code wait for table reset data
        table.getCellsValueOfColumn(By.xpath(String.format(detailsOfAllPersonsBeQuotedTableCellsLocator,"div[2]")+"[1]"));
        return getElementText(By.xpath(String.format(detailsOfAllPersonsBeQuotedTableLastRowCellsLocator,"div[2]")+"[1]"));
    }

    /*********************************************************************************
     '  Function Name:    clickOnAddPartnerButton
     '  Purpose:		  click on Add partner button
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage clickOnAddPartnerButton(){
        click(addPartnerButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnAddDependantButton
     '  Purpose:		  click on Add dependant button
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage clickOnAddDependantButton(){
        click(addDependantButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectGenderAtBirth
     '  Purpose:		  Select applicant's gender at birth in Gender at birth dropdown list
     '  Params:			  genderAtBirth - Applicant's gender at birth
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectGenderAtBirth(String genderAtBirth){
        selectDropdownOption(genderAtBirthDropDown, genderAtBirth);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectTitle
     '  Purpose:		  Select applicant's title in Title dropdown list
     '  Params:			  title - Applicant's title
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectTitle(String title){
        selectDropdownOption(titleDropDown, title);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterFirstName
     '  Purpose:		  enter applicant's first name in First name textbox
     '  Params:			  firstName - Applicant's first name
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage enterFirstName(String firstName){
        clearAndSendKeys(firstNameTextbox, firstName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterMiddleName
     '  Purpose:		  enter applicant's middle name in Middle name textbox
     '  Params:			  middleName - Applicant's middle name
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage enterMiddleName(String middleName){
        clearAndSendKeys(middleNameTextbox, middleName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterLastName
     '  Purpose:		  enter applicant's last name in Last name textbox
     '  Params:			  lastname - Applicant's last name
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage enterLastName(String lastName){
        clearAndSendKeys(lastNameTextbox, lastName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterEmailAddress
     '  Purpose:		  enter applicant's email address in Email address textbox
     '  Params:			  emailAddress - Applicant's email address
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage enterEmailAddress(String emailAddress) throws Exception{
        clearAndSendKeys(emailAddressTextbox, emailAddress);
        if (!emailAddress.equals("")){
            if(!EmailPhoneFormatUtils.isEmailValid(emailAddress)){
                throw new Exception("Email address is invalid!");
            }
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOccupation
     '  Purpose:		  Select applicant's occupation in Occupation dropdown list
     '  Params:			  occupation - Applicant's occupation
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectOccupation(String occupation){
        if (!occupation.isEmpty()){
            selectDropdownOption(occupationDropDown, occupation);
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDateOfBirth
     '  Purpose:		  Select applicant's date of birth in Date of Birth calendar
     '  Params: 		  date - Applicant's date of birth
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectDateOfBirth(String date){
        click(dateOfBirthCalendar);
        datePopup.selectDate(date);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnChildCheckbox
     '  Purpose:		  tick on Child Checkbox
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage clickOnChildCheckbox(){
        click(childCheckbox);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPermanentUkResidentQuestion
     '  Purpose:          Select option Yes/No of Permanent Uk Resident Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectOptionOfPermanentUkResidentQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPermanentUkResidentLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfCoveredWithGPRegisterQuestion
     '  Purpose:          Select option Yes/No of Covered With A GP Register Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectOptionOfCoveredWithGPRegisterQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfCoveredWithGPRegisterLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfPmiRequiredOrVisaQuestion
     '  Purpose:          Select option Yes/No of Pmi Required Or Visa Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectOptionOfPmiRequiredOrVisaQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPmiRequiredOrVisaLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfTobaccoProductsQuestion
     '  Purpose:          Select option Yes/No of Tobacco Products Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectOptionOfTobaccoProductsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfTobaccoProductsLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickOnNoButtonOfPaymentForParticipatingInSportQuestion
     '  Purpose:          Select option Yes/No of Payment For Participating In Sport Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage selectOptionOfPermissionToAddMember(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfPermissionToAddMemberLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickPreviousButton
     '  Purpose:		  click on Previous button at the bottom of the modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage clickPreviousButton(){
        click(modalPreviousButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickNextButton
     '  Purpose:		  click on Next button at the bottom of the modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage clickNextButton(){
        click(modalNextButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSaveButton
     '  Purpose:		  click on Save button at the bottom of the modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage clickSaveButton(){
        click(modalSaveButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAllRequiredDataForPartner
     '  Purpose:		  enter all partner's information in all required fields on Add partner modal and Save
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage enterAllRequiredDataForPartner(TestContext context,String partnerFirstName,String partnerMiddleName,String partnerLastName,String partnerEmailAddress) throws Exception{
        ClientJourney data = context.getClientJourney();
        selectGenderAtBirth(data.getPartnerGenderAtBirth());
        selectTitle(data.getPartnerTitle());
        enterFirstName(partnerFirstName);
        enterMiddleName(partnerMiddleName);
        enterLastName(partnerLastName);
        enterEmailAddress(partnerEmailAddress);
        selectOccupation(data.getPartnerOccupation());
        selectDateOfBirth(data.getPartnerDateOfBirth());
        clickNextButton();
        selectOptionOfPermanentUkResidentQuestion(data.getPartnerOtherQuestionUKResident());
        selectOptionOfCoveredWithGPRegisterQuestion(data.getPartnerOtherQuestionGPRegister());
        selectOptionOfPmiRequiredOrVisaQuestion(data.getPartnerOtherQuestionVisaApplication());
        selectOptionOfTobaccoProductsQuestion(data.getPartnerOtherQuestionTobaccoProduct());
        selectOptionOfPermissionToAddMember("Yes");
        clickSaveButton();
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAllRequiredDataForDependant
     '  Purpose:		  enter all dependant's information in all required fields on Add dependant modal and Save
     '  Params:			  context - test context shared with client journey's data
                          dependantIndex - dependants's ordinal index
     '  Updated History:
    /*********************************************************************************/
    public JourneyApplicantsPage enterAllRequiredDataForDependant(TestContext context, int dependantIndex, String dependantFirstName, String dependantMiddleName, String dependantLastName, String dependantEmailAddress) throws Exception{
        ClientJourney data = context.getClientJourney();
        selectGenderAtBirth(data.getDependantGenderAtBirth(dependantIndex));
        selectTitle(data.getDependantTitle(dependantIndex));
        enterFirstName(dependantFirstName);
        enterMiddleName(dependantMiddleName);
        enterLastName(dependantLastName);
        enterEmailAddress(dependantEmailAddress);
        if(!data.getDependantChildStatus(dependantIndex).equalsIgnoreCase("yes")){        //if dependant is not child
            clickOnChildCheckbox();
            selectOccupation(data.getDependantOccupation(dependantIndex));
        }
        selectDateOfBirth(data.getDependantDateOfBirth(dependantIndex));
        clickNextButton();
        selectOptionOfPermanentUkResidentQuestion(data.getDependantOtherQuestionUKResident(dependantIndex));
        selectOptionOfCoveredWithGPRegisterQuestion(data.getDependantOtherQuestionGPRegister(dependantIndex));
        selectOptionOfPmiRequiredOrVisaQuestion(data.getDependantOtherQuestionVisaApplication(dependantIndex));
        selectOptionOfTobaccoProductsQuestion(data.getDependantOtherQuestionTobaccoProduct(dependantIndex));
        selectOptionOfPermissionToAddMember("Yes");
        clickSaveButton();
        return this;
    }
}
