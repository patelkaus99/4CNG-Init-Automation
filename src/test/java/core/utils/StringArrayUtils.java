package core.utils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

public class StringArrayUtils {
    public static List<String> convertStringToArrayList(String string, String regex ) {
        if(!isBlankString(string)){
            String[] strArray = string.replace("[","").replace("]","").split(regex);
            for (int i = 0;i<strArray.length;i++) {
                strArray[i] = strArray[i].replaceAll("^\\s*","").replaceAll("\\s+$","");
            }
            return Arrays.asList(strArray);
        }else {
            return Collections.emptyList();
        }
    }

    public static boolean isSortedAscending(List<Double> array) {
        return IntStream.range(0, array.size() - 1).allMatch(i -> array.get(i) <= array.get(i + 1));
    }

    public static boolean isBlankString(String string){
        return string == null || string.trim().isEmpty();
    }

    public static String removeLastChar(String str) {
        return removeChars(str, 1);
    }

    public static String removeChars(String str, int numberOfCharactersToRemove) {
        if(str != null && !str.trim().isEmpty()) {
            return str.substring(0, str.length() - numberOfCharactersToRemove);
        }
        return "";
    }

    public static String aOrAn(String str, boolean upperCase) {
        List<Character> vowels = Arrays.asList('a','e','i','o','u');
        if (vowels.contains(str.toLowerCase().charAt(0)) && upperCase){
            return "An " + str;
        } if (vowels.contains(str.toLowerCase().charAt(0)) && !upperCase){
            return "an " + str;
        } if (!vowels.contains(str.toLowerCase().charAt(0)) && upperCase){
            return "A " + str;
        } else {
            return "a " + str;}
    }
}