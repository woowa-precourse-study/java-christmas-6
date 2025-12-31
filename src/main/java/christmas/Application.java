package christmas;

import christmas.controller.ChristmasController;
import christmas.service.ChristmasService;

public class Application {

    public static void main(String[] args) {
        ChristmasService service = new ChristmasService();
        ChristmasController controller = new ChristmasController(service);
        try {
            controller.run();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}


