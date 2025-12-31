package christmas.domain;

import java.util.Set;

public enum Event {
    CHRISTMAS("크리스마스 디데이 할인", 1000),
    WEEKDAY("평일 할인", 2023),
    WEEKEND("주말 할인", 2023),
    SPECIAL("특별 할인", 1000),
    GIFT("증정 이벤트", 25000);

    private final String name;
    private final int price;

    Event(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public static boolean isWeekendEventAvailable(String dayOfWeek, Menu menu) {
        if ((Set.of("금", "토").contains(dayOfWeek)) && menu.equals(Menu.MAIN)) {
            return true;
        }
        return false;
    }

    public static boolean isWeekdayEventAvailable(String dayOfWeek, Menu menu) {
        if ((Set.of("일", "월", "화", "수", "목").contains(dayOfWeek)) && menu.equals(Menu.DESERT)) {
            return true;
        }
        return false;
    }

    public static boolean isSpecialEventAvailable(String dayOfWeek, int date) {
        if (dayOfWeek.equals("일") || date == 25) {
            return true;
        }
        return false;
    }

    public int getPrice() {
        return price;
    }

    public int getChristmasPrice(int date) {
        return price + (100 * (date - 1));
    }

    public String getName() {
        return name;
    }


}
