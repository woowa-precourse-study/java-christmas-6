package christmas.controller;

import christmas.exception.ErrorMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class EventController {
    private final InputView inputView;

    public EventController() {
        this.inputView = new InputView();
    }

    public void startEventPlanner() {
        Optional<Integer> date = getVisitedDate();
        int count = 1;
        while (date == null && count <= 10) {
            date = getVisitedDate();
            count++;
        }

        List<String> menus = getMenus();
        count = 1;
        while (menus.isEmpty() && count <= 10) {
            menus = getMenus();
            count++;
        }
    }

    public Optional<Integer> getVisitedDate() {
        Optional<Integer> date = null;
        try {
            date = Optional.of(inputView.readDate());
        } catch (NoSuchElementException e) {
            inputView.printErrorMessage(ErrorMessage.INVALID_DATE_FORMAT.getMessage());
        } catch (IllegalArgumentException e) {
            inputView.printErrorMessage(ErrorMessage.INVALID_DATE_FORMAT.getMessage());
        }
        return date;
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
