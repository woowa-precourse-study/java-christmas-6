package christmas.controller;

import christmas.domain.Event;
import christmas.domain.Order;
import christmas.utils.Parser;

import java.util.List;
import java.util.Map;

public class OutputView {
    public void printMenu(List<String> foods) {
        System.out.println("12월 26일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!");
        System.out.println("<주문 메뉴>");
        for (String food : foods) {
            System.out.println(String.format("%s %d개", food));
        }

    }

    public static void printOrders(List<Order> orders) {
        System.out.println("\n<주문 메뉴>");
        for (Order order : orders) {
            System.out.println(String.format("%s %d개", order.getFood(), order.getAmount()));
        }
    }

    public static void printTotalPrice(int price) {
        System.out.println("\n<할인 전 총주문 금액>");
        System.out.println(String.format("%s원", Parser.formatPrice(price)));
    }

    public static void printGiftEvent(boolean hasGift) {
        System.out.println("\n<증정 메뉴>");
        System.out.println(hasGift ? "샴페인 1개" : "없음");
    }

    public static void printEvent(Map<Event, Integer> events) {
        System.out.println("\n<혜택 내역>");
        if (events.isEmpty()) {
            System.out.println("없음");
            return;
        }
        for (Event event : events.keySet()) {
            System.out.printf("%s: -%s원\n", event.getName(), Parser.formatPrice(events.get(event)));
        }
    }

    public static void printTotalDiscountPrice(int price) {
        System.out.println("\n<총혜택 금액>");
        if (price == 0) {
            System.out.println(String.format("%s원", Parser.formatPrice(price)));
            return;
        }
        System.out.println(String.format("-%s원", Parser.formatPrice(price)));
    }

    public static void printFinalPrice(int price) {
        System.out.println("\n<할인 후 예상 결제 금액>");
        System.out.println(String.format("%s원", Parser.formatPrice(price)));
    }

    public static void printBadge(String badge) {
        System.out.println("\n<12월 이벤트 배지>");
        System.out.println(badge);
    }


}

