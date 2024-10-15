package core.utils;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Random;

public class DateTimeUtils {
    final static String DEFAULT_DATE_TIME = "dd/MM/yyyy";
    final static long MILLIS_IN_A_DAY = 1000 * 60 * 60 * 24;

    /*********************************************************************************
     '  Function Name:    convertDateStringToLocalDate
     '  Purpose:		  convert a String of date in any format to a LocalDate of date with expected format
     '  Params:			  date - String of date want to change format
     '  Return:           LocalDate of date with expected format
     '  Updated History:
    /*********************************************************************************/
    public static LocalDate convertDateStringToLocalDate(String date){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DEFAULT_DATE_TIME);
        return LocalDate.parse(date, formatter);
    }

    /*********************************************************************************
     '  Function Name:    convertDateTimeStringToLocalDateTime
     '  Purpose:		  convert a String of date in any format to a LocalDateTime of date with expected format
     '  Params:			  date - String of date want to change format
                          format - expected format of date
     '  Return:           LocalDateTime of date with expected format
     '  Updated History:
    /*********************************************************************************/
    public static LocalDateTime convertDateTimeStringToLocalDateTime(String date, String format){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return LocalDateTime.parse(date, formatter);
    }

    /*********************************************************************************
     '  Function Name:    convertDateStringToDateStringByFormat
     '  Purpose:		  convert a String of date in any format to a String of date with expected format
     '  Params:			  dateString - String of date want to change format
                          currentDateFormat - current format of date
                          expectedDateFormat - expected format of date
     '  Return:           String of date with expected format
     '  Updated History:
    /*********************************************************************************/
    public static String convertDateStringToDateStringByFormat(String dateString, String currentDateFormat, String expectedDateFormat){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(currentDateFormat);
        LocalDate date = LocalDate.parse(dateString, formatter);
        DateTimeFormatter expectedFormatter = DateTimeFormatter.ofPattern(expectedDateFormat);
        return date.format(expectedFormatter);
    }

    /*********************************************************************************
     '  Function Name:    getStringCurrentDate
     '  Purpose:		  get String current date with expected format
     '  Params:			  format - expected format of date
     '  Return:           String of current date
     '  Updated History:
    /*********************************************************************************/
    public static String getStringCurrentDate(String format) {
        DateFormat dateFormat = new SimpleDateFormat(format);
        Date currentDate = new Date();
        return dateFormat.format(currentDate);
    }

    /*********************************************************************************
     '  Function Name:    getCurrentDateByFormat
     '  Purpose:		  get current date by LocalDate data type
     '  Params:			  format - expected format of date
     '  Return:           LocalDate of current date
     '  Updated History:
    /*********************************************************************************/
    public static LocalDate getCurrentDateByFormat(String format) {
        String currentDate = getStringCurrentDate(format);
        return LocalDate.parse(currentDate, DateTimeFormatter.ofPattern(format));
    }

    /*********************************************************************************
     '  Function Name:    getCurrentDateTimeByFormat
     '  Purpose:		  get current date by LocalDateTime data type
     '  Params:			  format - expected format of date
     '  Return:           LocalDateTime of current date
     '  Updated History:
    /*********************************************************************************/
    public static LocalDateTime getCurrentDateTimeByFormat(String format) {
        String currentDate = getStringCurrentDate(format);
        return LocalDateTime.parse(currentDate, DateTimeFormatter.ofPattern(format));
    }

    /*********************************************************************************
     '  Function Name:    getStringTargetDate
     '  Purpose:		  get String target date with expected format
     '  Params:			  format - expected format of date
                          targetDateFromNow - the difference between the target date and current date
     '  Return:           String of target date
     '  Updated History:
     /*********************************************************************************/
    public static String getStringTargetDate(String format, int targetDateFromNow) {
        DateFormat dateFormat = new SimpleDateFormat(format);
        Date currentDate = new Date();
        Date targetDate = new Date(currentDate.getTime() + MILLIS_IN_A_DAY*targetDateFromNow);
        return dateFormat.format(targetDate);
    }

    /*********************************************************************************
     '  Function Name:    getRandomDate
     '  Purpose:		  get a random date between 2 periods [minDate,maxDate)
     '  Params:			  minDate - LocalDate of the min time
                          maxDate - LocalDate of the max time
     '  Return:           LocalDate of the random date difference between 2 periods
     '  Updated History:
    /*********************************************************************************/
    public static LocalDate getRandomDate(LocalDate minDate, LocalDate maxDate) {
        Random random = new Random();
        int minDay = (int) minDate.toEpochDay();
        int maxDay = (int) maxDate.toEpochDay();
        long randomDay = minDay + random.nextInt(maxDay - minDay);
        return LocalDate.ofEpochDay(randomDay);
    }

    /*********************************************************************************
     '  Function Name:    getStringRandomDate
     '  Purpose:		  get a random date between 2 periods [minDate,maxDate)
     '  Params:			  minDate - LocalDate of the min time
                          maxDate - LocalDate of the max time
     '  Return:           String of the random date difference between 2 periods
     '  Updated History:
    /*********************************************************************************/
    public static String getStringRandomDate(LocalDate minDate, LocalDate maxDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DEFAULT_DATE_TIME);
        LocalDate randomDate = getRandomDate(minDate, maxDate);
        return randomDate.format(formatter);
    }

    /*********************************************************************************
     '  Function Name:    getStringRandomDate
     '  Purpose:		  get a random date between 2 periods [minDate,maxDate)
     '  Params:			  minDate - String of the min time
                          maxDate - String of the max time
     '  Return:           String of the random date difference between 2 periods
     '  Updated History:
    /*********************************************************************************/
    public static String getStringRandomDate(String minDate, String maxDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DEFAULT_DATE_TIME);
        LocalDate randomDate = getRandomDate(LocalDate.parse(minDate,formatter), LocalDate.parse(maxDate,formatter));
        return randomDate.format(formatter);
    }

    /*********************************************************************************
     '  Function Name:    getTheDifferenceBetweenTwoTime
     '  Purpose:		  get the time difference between 2 periods
     '  Params:			  fromDateTime - LocalDateTime of the first time
                          toDateTime - LocalDateTime of the second time
                          unit - unit of the time difference between 2 periods (minute, seconds, hours, days, months, years)
     '  Return:           Long of the time difference between 2 periods
     '  Updated History:
    /*********************************************************************************/
    public static long getTheDifferenceBetweenTwoTime(LocalDateTime fromDateTime, LocalDateTime toDateTime, String unit) {
        switch (unit.toLowerCase()) {
            case "seconds":
                return ChronoUnit.SECONDS.between(fromDateTime, toDateTime);
            case "hours":
                return ChronoUnit.HOURS.between(fromDateTime, toDateTime);
            case "days":
                return ChronoUnit.DAYS.between(fromDateTime, toDateTime);
            case "months":
                return ChronoUnit.MONTHS.between(fromDateTime, toDateTime);
            case "years":
                return ChronoUnit.YEARS.between(fromDateTime, toDateTime);
            default:
                return ChronoUnit.MINUTES.between(fromDateTime, toDateTime);
        }
    }

    /*********************************************************************************
     '  Function Name:    getDayNumberSuffix
     '  Purpose:		  get day suffix ('st', 'nd', 'th')
     '  Params:			  day - Int of the day
     '  Return:           String of suffix base on day
     '  Updated History:
    /*********************************************************************************/
    public static String getDayNumberSuffix(int day) {
        if (day >= 11 && day <= 13) {
            return "th";
        }
        switch (day % 10) {
            case 1:
                return "st";
            case 2:
                return "nd";
            case 3:
                return "rd";
            default:
                return "th";
        }
    }
}
