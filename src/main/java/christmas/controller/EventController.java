package christmas.controller;

import christmas.exception.ErrorMessage;

import java.util.NoSuchElementException;
import java.util.Optional;

public class EventController {
    private InputView inputView;

    public EventController() {
        this.inputView = new InputView();
    }

    public void startEventPlanner() {
        Optional<Integer> date = getVisitedDate();
        int count=1;
        while (date == null && count<=10) {
            date = getVisitedDate();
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

}
