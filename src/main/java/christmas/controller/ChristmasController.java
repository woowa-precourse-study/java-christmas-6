package christmas.controller;


import christmas.domain.Menu;
import christmas.exception.Validator;
import christmas.service.ChristmasService;
import christmas.utils.Parser;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ChristmasController {
    private final InputView inputView;
    private final ChristmasService service;
    static final int MAX_RETRY = 10;

    public ChristmasController(ChristmasService service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        int date = inputView.readDate();
        Map<String,Integer> foods = doRetryMenu(inputView.readMenu());

    }

    public Map<String,Integer> parsingMenu(String input){
        List<String> inputs = Parser.splitBy(input, ",");
        int total = 0;
        boolean isOnlyDrink = true;
        Map<String,Integer> foods = new HashMap<>();
        for (String ip : inputs) {
            List<String> parsedInput = Parser.splitBy(ip, "-");
            String food = parsedInput.get(0);
            if (foods.containsKey(food)) {
                throw new IllegalArgumentException("중복 메뉴는 입력할 수 없습니다.");
            }

            if (Menu.fromFood(food) != Menu.DRINK) {
                isOnlyDrink = false;
            }
            int value = Validator.validateIsNumber(parsedInput.get(1));
            Validator.validateMinimumOrder(value);
            foods.put(food,value);
            total+=value;
        }
        if (isOnlyDrink) {
            throw new IllegalArgumentException("음료만 주문 시, 주문할 수 없습니다.");
        }
        Validator.validateOrderRange(total);
        return foods;
    }

    private Map<String,Integer> doRetryMenu(String input) {
        int retry = 0;
        while (true) {
            try {
                return parsingMenu(input);
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }


}

