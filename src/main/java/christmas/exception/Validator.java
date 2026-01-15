package christmas.exception;

import java.util.List;

public interface Validator {
    void validate(String input);

    static void validateNotBlank(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException("빈 값은 입력할 수 없습니다.");
        }
    }

    static int validateIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닙니다.");
        }
    }

    static void validateRange(String input) {
        int value = validateIsNumber(input);
        if (value < 1 || value > 31) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }

    static void validateOrderRange(int total) {
        if (total > 20) {
            throw new IllegalArgumentException("메뉴는 한 번에 최대 20개까지만 주문할 수 있습니다.");
        }
    }

    static void validateMinimumOrder(int value) {
        if (value < 1) {
            throw new IllegalArgumentException("메뉴는 최소 1개 이상 주문해야합니다.");
        }
    }

    static void validateInvalidMenu(boolean foods, String s) {
        if (foods) {
            throw new IllegalArgumentException(s);
        }
    }

    static void validateParingSize(List<String> parsedInput) {
        if (parsedInput.size() != 2){
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
        }
    }

}

