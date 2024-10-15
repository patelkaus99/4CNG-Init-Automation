package core.pages.generic;

import core.pages.BasePage;
import core.utils.DateTimeUtils;
import org.openqa.selenium.WebDriver;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DataList extends BasePage {

    public DataList(WebDriver driver){
        super(driver);
    }

    /*********************************************************************************
     '  Function Name:    filterDataListByCondition
     '  Purpose:		  filter data by their created date time. Return a list of data which were created in the inputted period (compare with current date time)
     '  Params:
                          createdDateList - list of Date
                          period - time period
                          timeUnit - time unit of period
                          dateTimeFormat - format of date time
     '  Returns:          list index of data suitable with condition
     '  Updated History:
    /*********************************************************************************/
    public List<Integer> filterDataListByCondition(List<String> createdDateList, int period, String timeUnit, String dateTimeFormat) {
        List<Integer> listIndexWithSuitableCreatedPeriod = new ArrayList<>();
        LocalDateTime currentDateTime = DateTimeUtils.getCurrentDateTimeByFormat(dateTimeFormat);       //Get current Date Time
        for (int i = 0; i < createdDateList.size(); i++) {          //Compare the actual date time on UI with current date time
            long timePeriod = DateTimeUtils.getTheDifferenceBetweenTwoTime(DateTimeUtils.convertDateTimeStringToLocalDateTime(createdDateList.get(i), dateTimeFormat),
                    currentDateTime, timeUnit);
            if (timePeriod < period) {
                listIndexWithSuitableCreatedPeriod.add(i);
            }
        }
        return listIndexWithSuitableCreatedPeriod;
    }

    /*********************************************************************************
     '  Function Name:    filterDataListByCondition
     '  Purpose:		  filter data by inputted keyword. Return a list of data which suitable with condition (contains or equals with keyword)
     '  Params:
                          data - list of data
                          condition - filtered condition (contains or equals)
                          string - keyword
     '  Returns:          list data suitable with condition
     '  Updated History:
    /*********************************************************************************/
    public List<String> filterDataListByCondition (List<String> data, String condition, String string){
        switch (condition){
            case "equals":
                return data.stream().filter(str -> str.equals(string)).collect(Collectors.toList());
            default:
                return data.stream().filter(str -> str.toLowerCase().contains(string.toLowerCase())).collect(Collectors.toList());
        }
    }
}
