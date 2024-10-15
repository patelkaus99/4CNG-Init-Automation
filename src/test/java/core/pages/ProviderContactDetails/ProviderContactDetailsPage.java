package core.pages.ProviderContactDetails;

import core.pages.BasePage;
import core.pages.generic.Table;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProviderContactDetailsPage extends BasePage {
    private Table table;

    private final By providerContactDetailsPageHeading = By.xpath("//h1[@data-testid='heading_1-h1' and text()='Provider contact details']");

    public ProviderContactDetailsPage(WebDriver driver){
        super(driver);
        table = new Table(driver);
    }

    /*********************************************************************************
     '  Function Name:    isProviderContactDetailsPageDisplayed
     '  Purpose:          This function returns Provider Contact Details Page that it is DISPLAYED or NOT
     '  Returns:		  true if all elements of Provider Contact Details Page is displayed, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isProviderContactDetailsPageDisplayed() {
        waitForVisibilityOfElementLocated(providerContactDetailsPageHeading);
        return (table.isTableDisplayed() &&
                table.getTableHeaderByIndex(1).equalsIgnoreCase("Provider name"));
    }
}
