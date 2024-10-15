package core.pages.Journey.Aviva;

import core.pages.BasePage;
import core.pages.generic.ToggleButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyAvivaSwitchDeclarationConfirmationPage extends BasePage {
    private ToggleButton toggleButton;

    private final By switchDeclarationConfirmationPageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Switch declaration confirmation']");
    private final By switchDeclarationConfirmationFirstDescriptionText = By.xpath("//h2[@data-testid='journey_page-title']/following-sibling::div/div/div[1]");
    private final By switchDeclarationConfirmationSecondDescriptionText = By.xpath("//h2[@data-testid='journey_page-title']/following-sibling::div/div/div[3]");
    private final By switchDeclarationConfirmationThirdDescriptionText = By.xpath("//h2[@data-testid='journey_page-title']/following-sibling::div/div/div[5]");

    private String toggleButtonOfClientConsentsReleaseMedicalInfoXpathLocator = "//div[@data-testid='client_consents_to_obtaining_medical_report-toggle-options']";
    private String toggleButtonOfAnyoneWishToSeeMedicalReportXpathLocator = "//div[@data-testid='do_any_members_wish_to_see_medical_report-toggle-options']";
    private String toggleButtonOfClientConsentsGetOtherProductsInfoXpathLocator = "//div[@data-testid='client_consents_to_communications_about_other_products-toggle-options']";
    private String toggleButtonOfClientConsentsMarketingXpathLocator = "//div[@data-testid='client_consents_to_marketing-toggle-options']";
    private String toggleButtonOfClientCompliesWithDeclarationsXpathLocator = "//div[@data-testid='client_complies_with_the_declarations-toggle-options']";

    public JourneyAvivaSwitchDeclarationConfirmationPage(WebDriver driver){
        super(driver);
        toggleButton = new ToggleButton(driver);
    }

    /*********************************************************************************
     '  Function Name:    isAvivaSwitchDeclarationConfirmationPageDisplayed
     '  Purpose:          This function returns Switch declaration confirmation page (journey Aviva) that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Switch declaration confirmation page (journey Aviva) is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAvivaSwitchDeclarationConfirmationPageDisplayed() {
        waitForVisibilityOfElementLocated(switchDeclarationConfirmationPageHeading);
        return (isElementDisplayed(By.xpath(toggleButtonOfClientConsentsReleaseMedicalInfoXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfAnyoneWishToSeeMedicalReportXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfClientConsentsGetOtherProductsInfoXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfClientConsentsMarketingXpathLocator)) &&
                isElementDisplayed(By.xpath(toggleButtonOfClientCompliesWithDeclarationsXpathLocator)));
    }

    /*********************************************************************************
     '  Function Name:    getSwitchDeclarationConfirmationFirstDescriptionText
     '  Purpose:		  get Switch declaration confirmation description text displayed on Switch declaration confirmation page
     '  Returns:          String of Switch declaration confirmation introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getSwitchDeclarationConfirmationFirstDescriptionText(){
        return getElementText(switchDeclarationConfirmationFirstDescriptionText);
    }

    /*********************************************************************************
     '  Function Name:    getSwitchDeclarationConfirmationSecondDescriptionText
     '  Purpose:		  get Switch declaration confirmation description text displayed on Switch declaration confirmation page
     '  Returns:          String of Switch declaration confirmation introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getSwitchDeclarationConfirmationSecondDescriptionText(){
        return getElementText(switchDeclarationConfirmationSecondDescriptionText);
    }

    /*********************************************************************************
     '  Function Name:    getSwitchDeclarationConfirmationThirdDescriptionText
     '  Purpose:		  get Switch declaration confirmation description text displayed on Switch declaration confirmation page
     '  Returns:          String of Switch declaration confirmation introduced text
     '  Updated History:
    /*********************************************************************************/
    public String getSwitchDeclarationConfirmationThirdDescriptionText(){
        return getElementText(switchDeclarationConfirmationThirdDescriptionText);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientConsentsReleaseMedicalInfoQuestion
     '  Purpose:          Select option Yes/No of Client consents to release medical info Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDeclarationConfirmationPage selectOptionOfClientConsentsReleaseMedicalInfoQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConsentsReleaseMedicalInfoXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfAnyMembersWishToSeeMedicalReportQuestion
     '  Purpose:          Select option Yes/No of Any members wish to see medical report Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDeclarationConfirmationPage selectOptionOfAnyMembersWishToSeeMedicalReportQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfAnyoneWishToSeeMedicalReportXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientConsentsGetOtherProductsInfoQuestion
     '  Purpose:          Select option Yes/No of Client consents to get other  products info Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDeclarationConfirmationPage selectOptionOfClientConsentsGetOtherProductsInfoQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConsentsGetOtherProductsInfoXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientConsentsMarketingQuestion
     '  Purpose:          Select option Yes/No of Client consents to marketing Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDeclarationConfirmationPage selectOptionOfClientConsentsMarketingQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientConsentsMarketingXpathLocator, option);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfClientCompliesWithDeclarationsQuestion
     '  Purpose:          Select option Yes/No of Client complies with declarations Question
     '  Param:            option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public JourneyAvivaSwitchDeclarationConfirmationPage selectOptionOfClientCompliesWithDeclarationsQuestion(String option){
        toggleButton.selectOptionOfYesNoToggleButton(toggleButtonOfClientCompliesWithDeclarationsXpathLocator, option);
        return this;
    }

}
