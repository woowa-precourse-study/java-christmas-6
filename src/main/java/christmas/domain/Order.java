package christmas.domain;

import java.util.HashMap;

public class Order {
    private final HashMap<String, Integer> menus;
    private final int date;

    public Order(HashMap<String, Integer> menus, int date) {
        this.menus = menus;
        this.date = date;
    }

    public int calculateTotalPrice(){
        int price=0;

        return price;
    }


}
