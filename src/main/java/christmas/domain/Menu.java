package christmas.domain;

import java.util.List;

public enum Menu {
    APPETIZER(List.of("양송이수프", "타파스", "시저샐러드"), List.of(6000, 5500, 8000)),
    MAIN(List.of("티본스테이크", "바비큐립", "해산물파스타", "크리스마스파스타"), List.of(55000, 54000, 35000, 25000)),
    DESERT(List.of("초코케이크", "아이스크림"), List.of(15000, 5000)),
    DRINK(List.of("제로콜라", "레드와인", "샴페인"), List.of(3000, 6000, 25000));

    private final List<String> foods;
    private final List<Integer> prices;

    Menu(List<String> foods, List<Integer> prices) {
        this.foods = foods;
        this.prices = prices;
    }

    public static Menu fromFood(String food) {
        for (Menu menu : Menu.values()) {
            if (menu.foods.contains(food)) {
                return menu;
            }
        }
        throw new IllegalArgumentException("존재하지 않는 카테고리입니다.");
    }

    public static Integer getPrice(String food) {
        for (Menu menu : Menu.values()) {
            if (menu.foods.contains(food)) {
                return menu.prices.get(menu.foods.indexOf(food));
            }
        }
        throw new IllegalArgumentException("존재하지 않는 카테고리입니다.");
    }

}
