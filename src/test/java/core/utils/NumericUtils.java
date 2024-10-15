package core.utils;

import java.text.DecimalFormat;

public class NumericUtils {
    public enum Operators{
        ADD,
        SUBTRACT,
        MULTIPLY,
        DIVIDE
    }

    public static String convertFloatToStringOfFloatWithDecimal(String number, int numberOfDecimal){
        String format = "#0.";
        for (int i=0; i < numberOfDecimal; i++){
            format = format + "0";
        }
        DecimalFormat formatter = new DecimalFormat(format);
        return formatter.format(Float.parseFloat(number));
    }

    public static String convertFloatToStringOfFloatWithDecimalAndThousandSeparator(String number, int numberOfDecimal){
        String format = "#,##0.";
        for (int i=0; i < numberOfDecimal; i++){
            format = format + "0";
        }
        DecimalFormat formatter = new DecimalFormat(format);
        return formatter.format(Float.parseFloat(number));
    }

    public static String calculateFloatThenFormatWithDecimal(String number1, String number2, Operators operator, int numberOfDecimal) throws Exception {
        Float x1 = Float.parseFloat(number1);
        Float x2 = Float.parseFloat(number2);
        float result;
        switch (operator) {
            case ADD: {
                result = x1 + x2;
                break;
            }
            case SUBTRACT:{
                result = x1 - x2;
                break;
            }
            case MULTIPLY:{
                result = x1 * x2;
                break;
            }
            case DIVIDE:{
                result = x1 / x2;
                break;
            }
            default:
                throw new Exception("Cannot calculate because operator cannot found.");
        }
        String format = "#0.";
        for (int i=0; i < numberOfDecimal; i++){
            format = format + "0";
        }
        DecimalFormat formatter = new DecimalFormat(format);
        return formatter.format(result);
    }

}
