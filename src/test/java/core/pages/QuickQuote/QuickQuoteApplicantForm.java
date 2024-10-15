package core.pages.QuickQuote;

import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.utils.RandomUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class QuickQuoteApplicantForm extends BasePage {

    private final By quickQuotePageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Quick Quote']");

    private final By frequencyDropDown = By.id("payment_frequency");
    private final By calculateButton = By.xpath("//button[contains(@data-testid,'calculate-button')]");

    private final By applicantDateOfBirthCalendar = By.xpath("(//button[contains(@data-testid,'date_of_birth-input')])[last()]");
    private final By applicantTypeDropDown = By.xpath("(//select[contains(@id,'type')])[last()]");
    private final By primaryApplicantFirstNameTextbox = By.xpath("//input[contains(@id,'first_name')]");
    private final By primaryApplicantLastNameTextbox = By.xpath("//input[contains(@id,'last_name')]");
    private final By primaryApplicantPostcodeTextbox = By.xpath("//input[contains(@id,'postcode')]");

    private final By addNewApplicantButton = By.xpath("//button[contains(@data-testid,'applicants_add_new')]");

    private final By progressBar = By.xpath("//*[@id='page-content']/div[2]/div[3]");
    private final By progressBarPercentText = By.xpath("//*[@id='page-content']/div[2]/div[3]/p");

    public DatePopup datePopup;

    public QuickQuoteApplicantForm(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isQuickQuotePageDisplayed
     '  Purpose:          This function returns Quick Quote page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Quick Quote page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isQuickQuotePageDisplayed(){
        waitForVisibilityOfElementLocated(quickQuotePageHeading);
        return (isElementDisplayed(applicantDateOfBirthCalendar) &&
                isElementDisplayed(applicantTypeDropDown) &&
                isElementDisplayed(frequencyDropDown) && isElementDisplayed(calculateButton) &&
                isElementDisplayed(addNewApplicantButton));
    }

    /*********************************************************************************
     '  Function Name:    selectApplicantDateOfBirth
     '  Purpose:          Select applicant's date of birth in Date of Birth calendar
     '  Params:			  date - Applicant's date of birth
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm selectApplicantDateOfBirth(String date){
        click(applicantDateOfBirthCalendar);
        datePopup.selectDate(date);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectApplicantType
     '  Purpose:          Select applicant's type in Type dropdown list
     '  Params:			  type - Applicant's type
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm selectApplicantType(String type){
        selectDropdownOption(applicantTypeDropDown, type);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPrimaryApplicantFirstName
     '  Purpose:		enter primary applicant's first name in First name textbox
     '  Params:			firstName - Primary applicant's first name
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterPrimaryApplicantFirstName(String firstName){
        clearAndSendKeys(primaryApplicantFirstNameTextbox, firstName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPrimaryApplicantLastName
     '  Purpose:		enter primary applicant's last name in Last name textbox
     '  Params:			lastName - Primary applicant's last name
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterPrimaryApplicantLastName(String lastName){
        clearAndSendKeys(primaryApplicantLastNameTextbox, lastName);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPrimaryApplicantPostcode
     '  Purpose:		enter primary applicant's postcode in Postcode textbox
     '  Params:			postcode - Primary applicant's postcode
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterPrimaryApplicantPostcode(String postcode){
        clearAndSendKeys(primaryApplicantPostcodeTextbox, postcode);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectPaymentFrequency
     '  Purpose:          Select payment frequency in Payment Frequency dropdown list
     '  Params:			  frequency - payment frequency
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm selectPaymentFrequency(String frequency){
        selectDropdownOption(frequencyDropDown, frequency);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickCalculateButton
     '  Purpose:		  click on Calculate Button
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm clickCalculateButton(){
        click(calculateButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickAddNewApplicantButton
     '  Purpose:		  click on Add new applicant Button
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm clickAddNewApplicantButton(){
        click(addNewApplicantButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterApplicantsInfoInRequiredFields
     '  Purpose:		  enter applicant's information in all required fields on Quick Quote form
     '  Params:           postcode - applicant's postcode
                          partnerFlag - true if there is 1 partner, otherwise false
                          dependantFlag - true if there is at least 1 dependant, otherwise false
                          numberOfDependants - number of dependants
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterApplicantsInfoInRequiredFields(String postcode, boolean partnerFlag, boolean dependantFlag, int numberOfDependants){
        enterPrimaryApplicantInfo(postcode);
        if(partnerFlag){
            enterPartnerApplicantInfo();
        }
        if(dependantFlag){
            enterDependantApplicantInfo(numberOfDependants);
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPrimaryApplicantInfo
     '  Purpose:		  enter primary applicant's information in all required fields on Quick Quote form
     '  Params:           postcode - applicant's postcode
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterPrimaryApplicantInfo(String postcode){
        selectApplicantDateOfBirth(RandomUtils.getRandomDateOfBirth(false));
        selectApplicantType("Primary");
        enterPrimaryApplicantFirstName(RandomUtils.getRandomFirstName(RandomUtils.getRandomGender()));
        enterPrimaryApplicantLastName(RandomUtils.getRandomLastName());
        enterPrimaryApplicantPostcode(postcode);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterPartnerApplicantInfo
     '  Purpose:		  add new applicant and enter partner's information in all required fields on Quick Quote form
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterPartnerApplicantInfo(){
        clickAddNewApplicantButton();
        selectApplicantDateOfBirth(RandomUtils.getRandomDateOfBirth(false));
        selectApplicantType("Partner");
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterDependantApplicantInfo
     '  Purpose:		  add new applicant and enter dependant's information in all required fields on Quick Quote form
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm enterDependantApplicantInfo(int numberOfDependencies){
        do{
            clickAddNewApplicantButton();
            selectApplicantDateOfBirth(RandomUtils.getRandomDateOfBirth(true));
            selectApplicantType("Dependant");
            numberOfDependencies--;
        }while (numberOfDependencies > 0);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    waitForProgressBarToFinish
     '  Purpose:		  wait for progress bar to appear and finish loading
     '  Updated History:
    /*********************************************************************************/
    public QuickQuoteApplicantForm waitForProgressBarToFinish(){
        scrollFromElementByGivenAmount(findElement(applicantTypeDropDown), new Point(0,100));
        waitForVisibilityOfElementLocated(progressBar);
        scrollToElement(progressBar);
        try{
            waitForInvisibilityOfElementLocated(progressBar, 50000);
        } catch (TimeoutException timeoutException){
            if (Integer.parseInt(getElementTextAndScrollUpToElement(progressBarPercentText).replace("%","")) < 100){
                throw timeoutException;
            }
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    isProgressBarDisplayed
     '  Purpose:		  This function returns Progress Bar that it is DISPLAYED or NOT
     '  Returns:          true if Progress Bar is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isProgressBarDisplayed(){
        return isElementDisplayed(progressBar);
    }
}
