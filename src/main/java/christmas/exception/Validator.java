package christmas.exception;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    public static void validateNotEmpty(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.NOT_EMPTY_VALUE.getMessage());
        }
    }


    public static int checkIntegerValue(String message) {
        try {
            return Integer.parseInt(message);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_FORMAT.getMessage());
        }
    }

    public static void validateRangeOneToThirtyOne(int num) {
        if (num < 1 || num > 31) {
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_IN_RANGE.getMessage());
        }
    }

    public static List<String> checkMenuAndAmountInputForm(List<String> menus) {
        Pattern pattern = Pattern.compile("(^[가-힣]+)-\\d{1,2}$");
        for (String menu : menus) {
            Matcher matcher = pattern.matcher(menu);
            if (!matcher.find()) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_MENU_AND_AMOUNT_FORMAT.getMessage());
            }
        }
        return menus;


    }


}
