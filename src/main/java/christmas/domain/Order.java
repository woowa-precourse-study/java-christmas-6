package christmas.domain;

public class Order {
    private final Menu menu;
    private final String food;
    private final Integer price;
    private final Integer amount;

    public Order(String food, Integer amount) {
        this.menu = Menu.fromFood(food);
        this.food = food;
        this.price = menu.getPrice(food);
        this.amount = amount;
    }

    public Menu getMenu() {
        return menu;
    }

    public String getFood() {
        return food;
    }

    public int getAmount() {
        return amount;
    }

    public int getPrice() {
        return price;
    }


}
