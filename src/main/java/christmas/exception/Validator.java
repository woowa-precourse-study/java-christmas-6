package christmas.exception;

import christmas.domain.Menu;
import christmas.utils.Parser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    static void validateDate(String input) {
        try {

            int value = validateIsNumber(input);
            validateRange(value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }

    static void validateRange(int value) {
        if (value < 1 || value > 31) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        }
    }

    static void validateMenu(String input) {
        try {
            List<String> inputs = Parser.splitBy(input, ",");
            int total = 0;
            boolean isOnlyDrink = true;
            Set<String> foods = new HashSet<>();

            for (String ip : inputs) {
                List<String> parsedInput = Parser.splitBy(ip, "-");
                String food = parsedInput.get(0);
                if (foods.contains(food)) {
                    throw new IllegalArgumentException("중복 메뉴는 입력할 수 없습니다.");
                }
                foods.add(food);
                if (Menu.fromFood(food) != Menu.DRINK) {
                    isOnlyDrink = false;
                }
                int value = validateIsNumber(parsedInput.get(1));
                validateMinimumOrder(value);
                total += value;
            }
            if (isOnlyDrink) {
                throw new IllegalArgumentException("음료만 주문 시, 주문할 수 없습니다.");
            }
            validateOrderRange(total);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
        }

    }

    private static void validateOrderRange(int total) {
        if (total > 20) {
            throw new IllegalArgumentException("메뉴는 한 번에 최대 20개까지만 주문할 수 있습니다.");
        }
    }

    static void validateMinimumOrder(int value) {
        if (value < 1) {
            throw new IllegalArgumentException("메뉴는 최소 1개 이상 주문해야합니다.");
        }
    }


}

