package christmas.domain;

public enum Badge {
    STAR("별",5000),
    TREE("트리",10000),
    SANTA("산타",20000);

    private final String name;
    private final int price;

    Badge(String name, int price) {
        this.name = name;
        this.price=price;
    }

    public static String fromPrice(int amount){
        for (Badge badge :Badge.values()){
            if(amount<badge.price){
                return badge.name;
            }
        }
        return SANTA.name;
    }

}
