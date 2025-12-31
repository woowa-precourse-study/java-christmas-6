package christmas.domain;

public enum Menu {
    SOUP("양송이수프", Category.APPETIZER, 6000),
    TAPAS("타파스", Category.APPETIZER, 5500),
    SALAD("시저샐러드", Category.APPETIZER,8000),

    TBON("티본스테이크",Category.MAIN, 55000),
    BARBEQUELIB("바비큐립", Category.MAIN, 54000),
    PASTA("해산물파스타", Category.MAIN, 35000),
    XPASTA("크리스마스파스타", Category.MAIN, 25000),

    CHOCOCAKE("초코케이크", Category.DESSERT, 15000),
    ICECREAM("아이스크림", Category.DESSERT, 5000),

    COKE("제로콜라", Category.DRINK, 3000),
    WINE("레드와인", Category.DRINK, 6000),
    CHAMPANE("샴페인", Category.DRINK, 25000);


    private final String name;
    private final Category category;
    private final int price;

    Menu(String name, Category category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public static Menu fromFood(String food) {
        for (Menu menu : Menu.values()) {
            if (menu.name.contains(food)) {
                return menu;
            }
        }
        throw new IllegalArgumentException("존재하지 않는 카테고리입니다.");
    }

    public int getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isMain(){
        return category.equals(Category.MAIN);
    }

    public boolean isDessert(){
        return category.equals(Category.DESSERT);
    }

    public enum Category {
        APPETIZER, MAIN, DESSERT, DRINK
    }


}
