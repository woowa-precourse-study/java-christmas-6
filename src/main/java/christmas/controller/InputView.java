package christmas.controller;

import camp.nextstep.edu.missionutils.Console;
import christmas.exception.Validator;

import java.util.HashMap;
import java.util.List;

public class InputView {
    public static final String WELCOME_MESSAGE = "안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.";
    public static final String REQUEST_DATE_INPUT = "12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)";
    public static final String REQUEST_MENU_AND_AMOUNT = "주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)";

    int readDate() {
        System.out.println(WELCOME_MESSAGE);
        System.out.println(REQUEST_DATE_INPUT);
        String input = Console.readLine();
        Validator.validateNotEmpty(input);
        int date = Validator.checkIntegerValue(input);
        Validator.validateRangeOneToThirtyOne(date);
        return date;
    }

    void printErrorMessage(String message) {
        System.out.println(message);
    }

    public List<String> readMenuAndAmount() {
        System.out.println(REQUEST_MENU_AND_AMOUNT);
        String input = Console.readLine();
        List<String> menus = List.of(input.split(","));
        Validator.checkMenuAndAmountInputForm(menus);
        return menus;
    }

}
