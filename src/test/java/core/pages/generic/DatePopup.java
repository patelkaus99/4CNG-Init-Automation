package core.pages.generic;

import core.pages.BasePage;
import core.utils.DateTimeUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.LocalDate;

public class DatePopup extends BasePage {

    private final By popupModalBody = By.xpath("//div[contains(@data-testid,'modal-body')]");
    private final By yearDropdown = By.xpath("//select[contains(@data-testid,'datepicker_year')]");
    private final By monthDropdown = By.xpath("//select[contains(@data-testid,'datepicker_month')]");
    private final By previousMonthButton = By.xpath("//button[contains(@data-testid,'datepicker-prev')]");
    private final By nextMonthButton = By.xpath("//button[contains(@data-testid,'datepicker-next')]");
    private String dateButtonLocator = "//button[contains(@data-testid,'datepicker-day_%s') and not(@disabled)]";

    private final By confirmButton = By.xpath("//button[contains(@data-testid,'datepicker_confirm')]");
    private final By cancelButton = By.xpath("//button[contains(@data-testid,'datepicker_cancel')]");

    public DatePopup(WebDriver driver) {
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    selectYear
     '  Purpose:		Select year in Year dropdown list
     '  Params:			year - year (by format 'yyyy')
     '  Updated History:
    /*********************************************************************************/
    public DatePopup selectYear(String year){
        selectDropdownOption(yearDropdown, year);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectMonth
     '  Purpose:		Select month in Month dropdown list
     '  Params:			month - month (by format 'MMMM')
     '  Updated History:
    /*********************************************************************************/
    public DatePopup selectMonth(String month){
        selectDropdownOption(monthDropdown, month.substring(0,1).toUpperCase() + month.substring(1).toLowerCase());
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDay
     '  Purpose:		Select date in calendar popup
     '  Params:			date - date (by format 'd')
     '  Updated History:
    /*********************************************************************************/
    public DatePopup selectDay(String day){
        click(By.xpath(String.format(dateButtonLocator, day)));
        return this;
    }

    /*********************************************************************************
     '  Function Name:    clickConfirmButton
     '  Purpose:		  click on Confirm Button at the bottom of calendar
     '  Updated History:
    /*********************************************************************************/
    public DatePopup clickConfirmButton(){
        click(confirmButton);
        return this;
    }

    /*********************************************************************************
     '  Function Name:    selectDate
     '  Purpose:		  select date, month, year in calendar popup
     '  Params:           date - date string
     '  Updated History:
    /*********************************************************************************/
    public DatePopup selectDate(String date){
        LocalDate localDate = DateTimeUtils.convertDateStringToLocalDate(date);
        selectYear(Integer.toString(localDate.getYear()));
        selectMonth(String.valueOf(localDate.getMonth()));
        selectDay(Integer.toString(localDate.getDayOfMonth()));
        clickConfirmButton();
        return this;
    }
}
