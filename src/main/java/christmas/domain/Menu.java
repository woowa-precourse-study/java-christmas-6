package christmas.domain;

public enum Menu {
    YANSONISOUP("양송이수프", "애피타이저", 6000),
    TAPAS("타파스", "애피타이저", 5500),
    CAESARSALAD("시저샐러드", "애피타이저", 8000),

    TBONSTEAK("티본스테이크", "메인", 55000),
    BARBEQUELIP("바비큐립", "메인", 54000),
    SEAFOODPASTA("해산물파스타", "메인", 35000),
    CHRISTMASPASTA("크리스마스파스타", "메인", 25000),

    CHOCOCAKE("초코케이크", "디저트", 15000),
    ICECREAM("아이스크림", "디저트", 5000),

    ZEROCOKE("초코케이크", "음료", 3000),
    REDWINE("아이스크림", "음료", 60000),
    CHAMPAGNE("초코케이크", "음료", 25000);


    private final String korean_name;
    private final String category;
    private final int price;

    Menu(String korean_name, String category, int price) {
        this.korean_name = korean_name;
        this.category = category;
        this.price = price;
    }

}
