package christmas.controller;

import camp.nextstep.edu.missionutils.Console;
import christmas.exception.Validator;

import java.util.List;
import java.util.NoSuchElementException;

public class InputView {
    private static String PREFIX_ERROR = "[ERROR] ";
    private static final int MAX_RETRY = 10;

    public int readDate() {
        System.out.println("안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.");
        System.out.println("12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)");
        String input = readInputWithRetry(List.of(
                Validator::validateNotBlank,
                Validator::validateDate
        ));
        return Integer.parseInt(input);
    }

    public String readMenu() {
        System.out.println("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)");
        String input = readInputWithRetry(List.of(
                Validator::validateNotBlank,
                Validator::validateMenu
        ));
        return input;
    }


    private String readInput(List<Validator> validators) {
        String input = Console.readLine().trim();
        for (Validator v : validators) {
            v.validate(input);
        }
        return input;
    }


    private String readInputWithRetry(List<Validator> validators) {
        int retry = 0;
        while (true) {
            try {
                return readInput(validators);
            } catch (IllegalArgumentException | NoSuchElementException e) {
                retry++;
                System.out.println(PREFIX_ERROR + e.getMessage());

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }
}

