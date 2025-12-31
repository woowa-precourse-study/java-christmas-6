package christmas.controller;

import christmas.domain.Event;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class OutputView {
    public void printMenu(List<String> foods) {
        System.out.println("12월 26일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!");
        System.out.println("<주문 메뉴>");
        for (String food : foods){
            System.out.println(String.format("%s %d개",food));
        }

    }

    public static void printTotalPrice(int price) {
        System.out.println("<할인 전 총주문 금액>");
        DecimalFormat df = new DecimalFormat("###,###");
        String money1Str = df.format(price);
        System.out.println(String.format("%s원",money1Str));
    }

    public static void printEvent(Map<Event, Integer> events) {
        System.out.println("<혜택 내역>");
        if (events.isEmpty()){
            System.out.println("없음");
            return;
        }
        for (Event event: events.keySet()){
            System.out.printf("%s: -%d원\n",event.getName(),events.get(event));
        }
    }
}

