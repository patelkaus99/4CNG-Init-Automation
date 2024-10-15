package core.pages.Journey.clientdata;

import core.context.TestContext;
import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyUnderwritingStylePage extends BasePage {

    private final By underwritingStylePageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Underwriting style']");
    private final By underwritingStylePageHelperText = By.xpath("(//div[@data-testid='compliance-wrapper' and @type='info'])[1]");

    private final By underwritingStyleDropdown = By.id("recommended_style");
    private final By underwritingTypeDropdown = By.id("recommended_underwriting");
    private final By underwritingNotesTextarea = By.id("recommended_underwriting_note");

    private final By underwritingStyleHelperTextIcon = By.xpath("//*[@data-testid='recommended_style-helper_text-icon']");
    private final By underwritingStyleHelperText = By.xpath("(//div[@data-testid='compliance-wrapper' and @type='info'])[2]");
    private final By autoSetUnderwritingTypeHelperText = By.xpath("(//div[@data-testid='compliance-wrapper' and @type='info'])[2]");

    private final By saveSwitchDeclarationsButton = By.xpath("//button[@data-testid='modal_save-button']");
    private final By cancelSwitchDeclarationsButton = By.xpath("//button[@data-testid='modal_cancel-button']");

    public JourneyUnderwritingStylePage(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    isUnderwritingStylePageDisplayed
     '  Purpose:          This function returns Underwriting Style page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Underwriting Style page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUnderwritingStylePageDisplayed() {
        waitForVisibilityOfElementLocated(underwritingStylePageHeading);
        return (isElementDisplayed(underwritingStylePageHelperText) &&
                isElementDisplayed(underwritingStyleDropdown) &&
                isElementDisplayed(underwritingTypeDropdown) &&
                isElementDisplayed(underwritingNotesTextarea));
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingStylePageHelperText
     '  Purpose:		  get helper text displayed on Underwriting Style page
     '  Returns:          String of Underwriting Style helper text
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingStylePageHelperText(){
        return getElementText(underwritingStylePageHelperText);
    }

    /*********************************************************************************
     '  Function Name:    clickUnderwritingStyleHelperTextIcon
     '  Purpose:		  click on helper text Icon next to Underwriting Style title
     '  Updated History:
    /*********************************************************************************/
    public JourneyUnderwritingStylePage clickUnderwritingStyleHelperTextIcon(){
        click(underwritingStyleHelperTextIcon);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getUnderwritingStyleHelperText
     '  Purpose:		  get helper text displayed below Underwriting Style field
     '  Returns:          String of Underwriting Style helper text
     '  Updated History:
    /*********************************************************************************/
    public String getUnderwritingStyleHelperText(){
        return getElementText(underwritingStyleHelperText);
    }

    /*********************************************************************************
     '  Function Name:    selectUnderwritingStyle
     '  Purpose:		Select Underwriting style in Underwriting Style dropdown list
     '  Params:			underwritingStyle - Underwriting style
     '  Updated History:
    /*********************************************************************************/
    public JourneyUnderwritingStylePage selectUnderwritingStyle(String underwritingStyle){
        selectDropdownOption(underwritingStyleDropdown, underwritingStyle);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectUnderwritingType
     '  Purpose:		Select Underwriting type in Underwriting Type dropdown list
     '  Params:			underwritingType - Underwriting type
     '  Updated History:
    /*********************************************************************************/
    public JourneyUnderwritingStylePage selectUnderwritingType(String underwritingType){
        selectDropdownOption(underwritingTypeDropdown, underwritingType);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    getAutoSetUnderwritingTypeHelperText
     '  Purpose:		  get Auto set underwriting type helper text displayed on Underwriting Style page
     '  Returns:          String of Auto set underwriting type helper text
     '  Updated History:
    /*********************************************************************************/
    public String getAutoSetUnderwritingTypeHelperText(){
        return getElementText(autoSetUnderwritingTypeHelperText);
    }

    /*********************************************************************************
     '  Function Name:    enterUnderwritingNotesTextarea
     '  Purpose:		enter notes into Notes textarea
     '  Params:			notes - Note for underwriting
     '  Updated History:
    /*********************************************************************************/
    public JourneyUnderwritingStylePage enterUnderwritingNotesTextarea(String notes){
        clearAndSendKeys(underwritingNotesTextarea, notes);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickSaveSwitchDeclarationsButton
     '  Purpose:		  click on Save Switch Declarations button at Switch Declarations modal
     '  Updated History:
    /*********************************************************************************/
    public JourneyUnderwritingStylePage clickSaveSwitchDeclarationsButton(){
        click(saveSwitchDeclarationsButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectUnderwritingStyleUnderwritingTypeAndEnterNote
     '  Purpose:		  select Underwriting Style, Underwriting Type and enter Note on Underwriting Style page
     '  Params:			  underwritingStyle - Underwriting style (New/Switch)
                          underwritingType - Underwriting type (Moratorium/Full Medical Underwriting)
                          notes - Note for underwriting
     '  Updated History:
    /*********************************************************************************/
    public JourneyUnderwritingStylePage selectUnderwritingStyleUnderwritingTypeAndEnterNote(TestContext context, String notes) throws Exception{
        //If user have current policy and the current Underwriting type is not 'Don't know' -> User can select underwriting Style
        if(context.clientJourneyContext.getCurrentPolicy().equalsIgnoreCase("Yes") &&
           !context.getClientJourney().getCurrentPolicy().get("underwritingType").equalsIgnoreCase("Don't know")){
            selectUnderwritingStyle(context.clientJourneyContext.getUnderwritingStyle());
            //if Underwriting style is New -> Select new Underwriting type
            if(context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("New")){
                selectUnderwritingType(context.clientJourneyContext.getUnderwritingTypeFullName());
            }
            //if Underwriting style is Switch -> Verify if underwriting type of current policy the same with switch underwriting type:
            if (context.clientJourneyContext.getUnderwritingTypeShortName().equalsIgnoreCase("Switch")){
                if (!context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase(context.getClientJourney().getCurrentPolicy().get("underwritingType"))){
                    throw new Exception("This journey for Switch "+context.clientJourneyContext.getUnderwritingTypeShortName()+
                            " but client's current policy underwriting type is "+context.getClientJourney().getCurrentPolicy().get("underwritingType"));
                }
            }
        } else {
            selectUnderwritingType(context.clientJourneyContext.getUnderwritingTypeFullName());
        }
        enterUnderwritingNotesTextarea(notes);
        return this;
    }
}