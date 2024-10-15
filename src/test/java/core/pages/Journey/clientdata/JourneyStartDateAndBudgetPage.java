package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.domainobjects.journey.ClientJourney;
import core.pages.BasePage;
import core.pages.generic.DatePopup;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static core.constants.FrameworkConstants.DATE_FORMAT;

public class JourneyStartDateAndBudgetPage extends BasePage {
    private final DatePopup datePopup;

    private final By startDateAndBudgetPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Start date & budget']");
    private final By startDateAndBudgetHelperText = By.xpath("//p[@data-testid='journey_page-subtitle']");

    private final By affordableMonthlyBudgetTextbox = By.id("affordable_budget");
    private final By affordableMonthlyBudgetHelperTextIcon = By.xpath("//*[@data-testid='affordable_budget-helper_text-icon']");
    private final By startDateCalendar = By.xpath("//button[contains(@data-testid,'start_date-input')]");
    private final By startDateTextbox = By.id("start_date");
    private final By startDateHelperText = By.xpath("//p[@data-testid='small_text-small_text']");

    public JourneyStartDateAndBudgetPage(WebDriver driver){
        super(driver);
        datePopup = new DatePopup(driver);
    }

    /*********************************************************************************
     '  Function Name:    isStartDateAndBudgetPageDisplayed
     '  Purpose:          This function returns Start Date & Budget page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Start Date & Budget page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isStartDateAndBudgetPageDisplayed() {
        waitForVisibilityOfElementLocated(startDateAndBudgetPageHeading);
        return (isElementDisplayed(startDateCalendar) );
    }

    /*********************************************************************************
     '  Function Name:    getStartDateAndBudgetHelperText
     '  Purpose:		  get Start date & budget helper text displayed on Start date & budget page
     '  Returns:          String of Start date & budget helper text
     '  Updated History:
    /*********************************************************************************/
    public String getStartDateAndBudgetHelperText(){
        return getElementText(startDateAndBudgetHelperText);
    }

    /*********************************************************************************
     '  Function Name:    clickAffordableMonthlyBudgetHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Affordable monthly budget title
     '  Updated History:
    /*********************************************************************************/
    public JourneyStartDateAndBudgetPage clickAffordableMonthlyBudgetHelperTextIcon(){
        click(affordableMonthlyBudgetHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    enterAffordableMonthlyBudget
     '  Purpose:		  Enter client's postcode in Postcode textbox
     '  Params:			  postcode - client's postcode
     '  Updated History:
    /*********************************************************************************/
    public JourneyStartDateAndBudgetPage enterAffordableMonthlyBudget(String postcode) {
        clearAndSendKeys(affordableMonthlyBudgetTextbox, postcode);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectStartDate
     '  Purpose:		  Select start date with current date for insurance policy in Start Date calendar
     '  Params: 		  startDate - Start date for the insurance policy
                          (String types: "Future", "Current")
     '  Updated History:
    /*********************************************************************************/
    public JourneyStartDateAndBudgetPage selectStartDate(TestContext context, String startDate) throws Exception{
        click(startDateCalendar);
        if(startDate.equalsIgnoreCase("future")){
            datePopup.selectDate(DateTimeUtils.getStringTargetDate(DATE_FORMAT, 2));
        } else if(startDate.equalsIgnoreCase("current")){
            datePopup.selectDate(DateTimeUtils.getStringCurrentDate(DATE_FORMAT));
        } else if(startDate.equalsIgnoreCase("past")){
            throw new Exception("The Start Date cannot be set as a Past date. Please set Start Date as Future or Current date.");
        } else {
            throw new Exception("Please set Start Date as Future or Current date.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getStartDateHelperText
     '  Purpose:		  get Start date text displayed below Start date calendar
     '  Returns:          String of Start date text
     '  Updated History:
    /*********************************************************************************/
    public String getStartDateHelperText(){
        return getElementText(startDateHelperText);
    }

    /*********************************************************************************
     '  Function Name:    enterValuesIntoAllRequiredFields
     '  Purpose:		  enter data in all required fields on Start Date & Budget page
     '  Params:			  context - test context shared with client journey's data
     '  Updated History:
    /*********************************************************************************/
    public JourneyStartDateAndBudgetPage enterValuesIntoAllRequiredFields(TestContext context) throws Exception{
        waitForVisibilityOfElementLocated(startDateAndBudgetPageHeading);
        ClientJourney data = context.getClientJourney();
        if (!context.clientJourneyContext.getSkipAffordableBudget()){
            enterAffordableMonthlyBudget(data.getAffordableMonthlyBudget());
        }
        //If underwriting Style is New or underwriting Style is Switch and renewal date is 'Past'
        // -> User able to select Start date, otherwise user NOT able to select Start date.
        if(context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("New")){    //underwriting Style is New
            selectStartDate(context, data.getStartDate());
        } else if (context.getClientJourney().getCurrentPolicy().get("renewalDate").equalsIgnoreCase("Past")){  //underwriting Style is Switch and renewal date is 'Past'
            //selectStartDate(context, data.getStartDate());             //-> clarify if underwriting Style is Switch and renewal date is 'Past' user can select Data or not?
        }
        waitForAttributeOfElementNotToBe(startDateTextbox,"value","");
        context.clientJourneyContext.setDateOfStartDate(getElementAttributeValue(startDateTextbox));
        return this;
    }
}