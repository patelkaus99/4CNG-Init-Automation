package core.utils;

import java.util.regex.Pattern;

public class EmailPhoneFormatUtils {
    final static String EMAIL_PATTERN = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@"
            + "[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";
    final static String UK_PHONE_FORMAT = "^(\\+447|07)\\d{9}$";

    public static boolean isEmailValid(String emailAddress) {
        return Pattern.compile(EMAIL_PATTERN).matcher(emailAddress).matches();
    }

    public static boolean isPhoneValid(String phoneNumbers) {
        return Pattern.compile(UK_PHONE_FORMAT).matcher(phoneNumbers).matches();
    }
}
