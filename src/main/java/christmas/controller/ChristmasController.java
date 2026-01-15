package christmas.controller;


import christmas.domain.Badge;
import christmas.domain.Event;
import christmas.domain.Menu;
import christmas.domain.Order;
import christmas.exception.Validator;
import christmas.service.ChristmasService;
import christmas.utils.DateUtil;
import christmas.utils.Parser;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;


public class ChristmasController {
    private final InputView inputView;
    private final ChristmasService service;
    static final int MAX_RETRY = 10;

    public ChristmasController(ChristmasService service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        int date = doRetry(
                inputView::readDate,
                "[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요."
        );
        LocalDate targetDate = LocalDate.of(2023, 12, date);
        String dayOfWeek = DateUtil.getDayOfWeek(targetDate);

        Map<String, Integer> foods = doRetry(
                this::parsingMenu,
                "[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요."
        );

        List<Order> orders = new ArrayList<>();
        for (String food : foods.keySet()) {
            orders.add(new Order(food, foods.get(food)));
        }
        int total = service.calculateTotal(orders);
        Map<Event, Integer> events = service.searchEvent(orders, date, dayOfWeek, total);

        boolean hasGift = total >= 120000;
        if (total >= 120000) {
            events.put(Event.GIFT, Event.GIFT.getPrice());
        }

        int discountTotal = service.getDiscountTotal(events);
        int finalTotal = service.getFinalTotal(total, discountTotal, events);
        OutputView.printTotalPrice(total);
        OutputView.printOrders(orders);
        OutputView.printGiftEvent(hasGift);
        OutputView.printEvent(events);
        OutputView.printTotalDiscountPrice(discountTotal);
        OutputView.printFinalPrice(finalTotal);
        OutputView.printBadge(Badge.fromPrice(discountTotal));
    }


    public Map<String, Integer> parsingMenu() {
        List<String> inputs = Parser.splitBy(inputView.readMenu(), ",");
        int count = 0;
        boolean isOnlyDrink = true;
        Map<String, Integer> foods = new HashMap<>();
        for (String ip : inputs) {
            List<String> parsedInput = Parser.splitBy(ip, "-");
            Validator.validateParingSize(parsedInput);
            String food = parsedInput.get(0);
            Validator.validateInvalidMenu(foods.containsKey(food), "중복 메뉴는 입력할 수 없습니다.");
            Menu menu = Menu.fromFood(food);
            if (menu.getCategory() != Menu.Category.DRINK) {
                isOnlyDrink = false;
            }
            int value = Validator.validateIsNumber(parsedInput.get(1));
            Validator.validateMinimumOrder(value);

            foods.put(food, value);
            count += value;
        }
        Validator.validateInvalidMenu(isOnlyDrink, "음료만 주문 시, 주문할 수 없습니다.");
        Validator.validateOrderRange(count);
        return foods;
    }


    private <T> T doRetry(Supplier<T> action, String errorMessage) {
        int retry = 0;
        while (true) {
            try {
                return action.get();
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(errorMessage);

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }


}

