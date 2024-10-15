package core.pages.generic;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.NoSuchElementException;

public class ToggleButton extends BasePage {

    private String yesButtonLocator = "/button[contains(@data-testid,'yes')]";

    private String noButtonLocator = "/button[contains(@data-testid,'no')]";

    private String dontKnowButtonLocator = "/button[contains(@data-testid,'don_t_know')]";

    private String otherButtonLocator = "/button[contains(@data-testid,'other')]";

    private String monthlyButtonLocator = "/button[contains(@data-testid,'no')]";

    private String yearlyButtonLocator = "/button[contains(@data-testid,'no')]";

    private String perClaimButtonLocator = "/button[contains(@data-testid,'per_claim')]";

    private String perYearButtonLocator = "/button[contains(@data-testid,'per_year')]";

    public ToggleButton(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfYesNoToggleButton
     '  Purpose:          Click on Yes/No button of Toggle Switch Button
     '  Params:           toggleLocator - String locator of the toggle button
                          option - Yes/No
     '  Updated History:
    /*********************************************************************************/
    public ToggleButton selectOptionOfYesNoToggleButton(String toggleLocator, String option){
        if (option.equalsIgnoreCase("yes")){
            click(By.xpath(toggleLocator + yesButtonLocator));}
        else if (option.equalsIgnoreCase("no")){
            click(By.xpath(toggleLocator + noButtonLocator));
        } else {
            throw new NoSuchElementException("This toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfMonthlyYearlyDontKnowOtherToggleButton
     '  Purpose:          Click on Monthly/ Yearly/ Don't know/ Other button of Toggle Switch Button
     '  Params:           toggleLocator - String locator of the toggle button
                          option - Monthly/ Yearly/ Don't know/ Other
     '  Updated History:
    /*********************************************************************************/
    public ToggleButton selectOptionOfMonthlyYearlyDontKnowOtherToggleButton(String toggleLocator, String option){
        if (option.equalsIgnoreCase("monthly")){
            click(By.xpath(toggleLocator + monthlyButtonLocator));}
        else if (option.equalsIgnoreCase("yearly")){
            click(By.xpath(toggleLocator + yearlyButtonLocator));}
        else if (option.equalsIgnoreCase("don't know")){
            click(By.xpath(toggleLocator + dontKnowButtonLocator));}
        else if (option.equalsIgnoreCase("other")){
            click(By.xpath(toggleLocator + otherButtonLocator));}
        else {
            throw new NoSuchElementException("This toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDontKnowPerClaimPerYearOtherToggleButton
     '  Purpose:          Click on Don't know/ PerClaim/ PerYear/ Other button of Toggle Switch Button
     '  Params:           toggleLocator - String locator of the toggle button
                          option - Don't know/ PerClaim/ PerYear/ Other
     '  Updated History:
    /*********************************************************************************/
    public ToggleButton selectOptionOfDontKnowPerClaimPerYearOtherToggleButton(String toggleLocator, String option){
        if (option.equalsIgnoreCase("don't know")){
            click(By.xpath(toggleLocator + dontKnowButtonLocator));}
        else if (option.equalsIgnoreCase("per claim")){
            click(By.xpath(toggleLocator + perClaimButtonLocator));}
        else if (option.equalsIgnoreCase("per year")){
            click(By.xpath(toggleLocator + perYearButtonLocator));}
        else if (option.equalsIgnoreCase("other")){
            click(By.xpath(toggleLocator + otherButtonLocator));}
        else {
            throw new NoSuchElementException("This toggle button NOT have " + option + " option.");
        }
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectOptionOfDontKnowYesNoOtherToggleButton
     '  Purpose:          Click on Don't know/ Yes/ No/ Other button of Toggle Switch Button
     '  Params:           toggleLocator - String locator of the toggle button
                          option - Don't know/ Yes/ No/ Other
     '  Updated History:
    /*********************************************************************************/
    public ToggleButton selectOptionOfDontKnowYesNoOtherToggleButton(String toggleLocator, String option){
        if (option.equalsIgnoreCase("don't know")){
            click(By.xpath(toggleLocator + dontKnowButtonLocator));}
        else if (option.equalsIgnoreCase("yes")){
            click(By.xpath(toggleLocator + yesButtonLocator));}
        else if (option.equalsIgnoreCase("no")){
            click(By.xpath(toggleLocator + noButtonLocator));}
        else if (option.equalsIgnoreCase("other")){
            click(By.xpath(toggleLocator + otherButtonLocator));
        } else {
            throw new NoSuchElementException("This toggle button NOT have " + option + " option.");
        }
        return this;
    }
}
