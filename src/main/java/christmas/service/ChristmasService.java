package christmas.service;

import christmas.domain.Event;
import christmas.domain.Order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChristmasService {

    public int calculateTotal(List<Order> orders) {
        int total = 0;
        for (Order order : orders) {
            total += order.getAmount() * order.getPrice();
        }
        return total;
    }

    public Map<Event, Integer> searchEvent(List<Order> orders, int date, String dayOfWeek, int total) {
        Map<Event, Integer> events = new HashMap<>();
        if (total <= 10000) {
            return events;
        }

        for (Order order : orders) {
            // 주말 할인
            if (Event.isWeekendEventAvailable(dayOfWeek, order.getMenu())) {
                if (!events.containsKey(Event.WEEKEND)) {
                    events.put(Event.WEEKEND, 0);
                }
                events.put(Event.WEEKEND, events.get(Event.WEEKEND) + Event.WEEKEND.getPrice() * order.getAmount());
            }
            // 평일 할인
            if (Event.isWeekdayEventAvailable(dayOfWeek, order.getMenu())) {
                if (!events.containsKey(Event.WEEKDAY)) {
                    events.put(Event.WEEKDAY, 0);
                }
                events.put(Event.WEEKDAY, events.get(Event.WEEKDAY) + Event.WEEKDAY.getPrice() * order.getAmount());
            }

            // 특별 할인
            if (Event.isSpecialEventAvailable(dayOfWeek, date)) {
                if (!events.containsKey(Event.SPECIAL)) {
                    events.put(Event.SPECIAL, Event.SPECIAL.getPrice());
                }
            }

            // 크리스마스 디데이 할인
            if (date <= 25) {
                if (!events.containsKey(Event.CHRISTMAS)) {
                    events.put(Event.CHRISTMAS, Event.CHRISTMAS.getChristmasPrice(date));
                }
            }

        }

        return events;
    }

    public int getFinalTotal(int total, int discountTotal, Map<Event, Integer> events) {
        int finalTotal = 0;
        finalTotal = total - discountTotal;
        if (events.containsKey(Event.GIFT)) {
            finalTotal += 25000;
        }
        return finalTotal;
    }

    public static int getDiscountTotal(Map<Event, Integer> events) {
        int discountTotal = 0;
        for (int p : events.values()) {
            discountTotal += p;
        }
        return discountTotal;
    }
}
