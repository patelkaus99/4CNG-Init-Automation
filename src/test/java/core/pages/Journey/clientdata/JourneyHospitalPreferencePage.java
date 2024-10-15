package core.pages.Journey.clientdata;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JourneyHospitalPreferencePage extends BasePage {
    private final Table table;

    private final By hospitalPreferencePageHeading = By.xpath("//h2[@data-testid='journey_page-title' and text()='Hospital preference']");
    private final By hospitalPreferenceComplianceNote = By.xpath("//h4[text()='Compliance note']/parent::div[@data-testid='compliance-wrapper']");

    private final By searchHospitalTextbox = By.id("search_hospitals");
    private final By searchHospitalButton = By.xpath("//div[@data-testid='search_hospitals-input-trailing_icon']/*");

    private final By closestHospitalsMap = By.xpath("//h3[contains(text(),'These are the closest hospitals ')]/following-sibling::div[1]/div[2]");

    private final By chooseHospitalCheckboxList = By.xpath("//div[contains(@data-testid,'test-row')]//div[@data-testid = 'style_new-checkbox-checkbox']");

    public JourneyHospitalPreferencePage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isHospitalPreferencePageDisplayed
     '  Purpose:          This function returns Hospital Preference page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Hospital Preference page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isHospitalPreferencePageDisplayed() {
        waitForVisibilityOfElementLocated(hospitalPreferencePageHeading);
        return (isElementDisplayed(hospitalPreferenceComplianceNote) &&
                isElementDisplayed(searchHospitalTextbox) &&
                isElementDisplayed(searchHospitalButton) &&
                table.isTableDisplayed() &&
                isElementDisplayed(closestHospitalsMap));
    }

    /*********************************************************************************
     '  Function Name:    getComplianceNote
     '  Purpose:		  get Compliance Note displayed on Hospital Preference page
     '  Returns:          String of Compliance Note text
     '  Updated History:
    /*********************************************************************************/
    public String getComplianceNote(){
        return getElementText(hospitalPreferenceComplianceNote);
    }

    /*********************************************************************************
     '  Function Name:    selectFirstHospitalInClosetHospitalList
     '  Purpose:		  select first hospital in the Closet Hospital list
     '  Updated History:
    /*********************************************************************************/
    public JourneyHospitalPreferencePage selectFirstHospitalInClosetHospitalList(){
        waitForVisibilityOfElementLocated(closestHospitalsMap);
        click(findElements(chooseHospitalCheckboxList).get(0));
        return this;
    }
}