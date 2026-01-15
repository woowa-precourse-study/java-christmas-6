package christmas.controller;

import camp.nextstep.edu.missionutils.Console;
import christmas.exception.Validator;

import java.util.List;
import java.util.NoSuchElementException;

public class InputView {

    public int readDate() {
        System.out.println("안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.");
        System.out.println("12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)");
        String input = readInput(List.of(
                Validator::validateNotBlank,
                Validator::validateIsNumber,
                Validator::validateRange
        ));
        return Integer.parseInt(input);
    }

    public String readMenu() {
        System.out.println("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return input;
    }

    private String readInput(List<Validator> validators) {
        try{
            String input = Console.readLine().trim();
            for (Validator v : validators) {
                v.validate(input);
            }
            return input;
        } catch(NoSuchElementException e){
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }

    }
}

