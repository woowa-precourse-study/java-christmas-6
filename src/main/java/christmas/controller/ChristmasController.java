package christmas.controller;


import christmas.service.ChristmasService;

import java.util.*;

public class ChristmasController {
    private final InputView inputView;
    private final ChristmasService service;
    static final int MAX_RETRY = 10;

    public ChristmasController(ChristmasService service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        int date = inputView.readDate();
        String menu = inputView.readMenu();
    }

//    private void doRetry() {
//        int retry = 0;
//        while (true) {
//            try {
//                run();
//            } catch (IllegalArgumentException | NoSuchElementException e) {
//                retry++;
//                System.out.println(e.getMessage());
//
//                if (retry >= MAX_RETRY) {
//                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
//                }
//            }
//        }
//    }


}

