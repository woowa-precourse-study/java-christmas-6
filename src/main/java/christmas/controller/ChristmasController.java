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
        LocalDate targetDate = LocalDate.of(2023, 12, date);
        String dayOfWeek=DateUtil.getDayOfWeek(targetDate);

        Map<String,Integer> foods = doRetryMenu(inputView.readMenu());
        List<Order> orders = new ArrayList<>();
        for (String food : foods.keySet()){
            orders.add(new Order(food,foods.get(food)));
        }


        Map<Event,Integer> events = new HashMap<>();
        int total=0;
        for (Order order:orders){
            // 금액 계산
            total+=order.getAmount()*order.getPrice();

            // 주말 할인
            if(Event.isWeekendEventAvailable(dayOfWeek,order.getMenu())){
                if (!events.containsKey(Event.WEEKEND)){
                    events.put(Event.WEEKEND,0);
                }
                events.put(Event.WEEKEND,events.get(Event.WEEKEND)+Event.WEEKEND.getPrice()*order.getAmount());
            }
            // 평일 할인
            if(Event.isWeekdayEventAvailable(dayOfWeek,order.getMenu())){
                if (!events.containsKey(Event.WEEKDAY)){
                    events.put(Event.WEEKDAY,0);
                }
                events.put(Event.WEEKDAY,events.get(Event.WEEKDAY)+Event.WEEKDAY.getPrice()*order.getAmount());
            }

            // 특별 할인
            if(Event.isSpecialEventAvailable(dayOfWeek,date)){
                if (!events.containsKey(Event.SPECIAL)){
                    events.put(Event.SPECIAL,Event.SPECIAL.getPrice());
                }
            }

            // 크리스마스 디데이 할인
            if (date<=25){
                if (!events.containsKey(Event.CHRISTMAS)){
                    events.put(Event.CHRISTMAS,Event.CHRISTMAS.getChristmasPrice(date));
                }
            }


        }

        String gift="없음";
        OutputView.printTotalPrice(total);
        if (total>=120000){
            events.put(Event.GIFT,Event.GIFT.getPrice());
            gift="샴페인 1개";
        }

        int discountTotal=0;
        for (int p:events.values()){
            discountTotal+=p;
        }

        int finalTotal=0;
        finalTotal=total-discountTotal;
        if (events.containsKey(Event.GIFT)){
            finalTotal+=25000;
        }

        OutputView.printOrders(orders);
        OutputView.printGiftEvent(gift);
        OutputView.printEvent(events);
        OutputView.printTotalDiscountPrice(discountTotal);
        OutputView.printFinalPrice(finalTotal);
        OutputView.printBadge(Badge.fromPrice(discountTotal));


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

