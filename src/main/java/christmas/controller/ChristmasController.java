package christmas.controller;


import christmas.service.ChristmasService;

import java.util.*;

public class ChristmasController {
    private final InputView inputView;
    private final ChristmasService service;

    public ChristmasController(ChristmasService service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        int date = inputView.readDate();
    }


}

