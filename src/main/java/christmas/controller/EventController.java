package christmas.controller;

import christmas.exception.ErrorMessage;
import christmas.service.EventService;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class EventController {
    private final InputView inputView;
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.inputView = new InputView();
        this.eventService=eventService;
    }

    public void startEventPlanner() {
        Optional<Integer> date = getVisitedDate();
        int count = 1;
        while (!date.isPresent() && count <= 10) {
            date = getVisitedDate();
            count++;
        }

        if (!date.isPresent()){
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }

        List<String> menus = getMenus();
        count = 1;
        while (menus.isEmpty() && count <= 10) {
            menus = getMenus();
            count++;
        }

        if (menus.isEmpty()){
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }

        eventService.calculateBenefit(menus,date.get());

    }

    public Optional<Integer> getVisitedDate() {
        Optional<Integer> date;
        try {
            return Optional.of(inputView.readDate());
        } catch (NoSuchElementException e) {
            inputView.printErrorMessage(ErrorMessage.INVALID_DATE_FORMAT.getMessage());
        } catch (IllegalArgumentException e) {
            inputView.printErrorMessage(ErrorMessage.INVALID_DATE_FORMAT.getMessage());
        }
        return Optional.empty();
    }

    public List<String> getMenus() {
        List<String> menus = new ArrayList<>();
        try {
            menus = inputView.readMenuAndAmount();
        } catch (NoSuchElementException e) {
            inputView.printErrorMessage(ErrorMessage.INVALID_MENU_AND_AMOUNT_FORMAT.getMessage());
        } catch (IllegalArgumentException e) {
            inputView.printErrorMessage(ErrorMessage.INVALID_MENU_AND_AMOUNT_FORMAT.getMessage());
        }
        return menus;
    }

}
