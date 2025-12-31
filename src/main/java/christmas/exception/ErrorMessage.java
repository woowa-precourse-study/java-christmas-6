package christmas.exception;

public enum ErrorMessage {

    INVALID_DATE_FORMAT("유효하지 않은 날짜입니다. 다시 입력해 주세요."),
    INVALID_MENU_AND_AMOUNT_FORMAT("유효하지 않은 주문입니다. 다시 입력해 주세요."),
    NOT_EMPTY_VALUE("입력이 비어있습니다.(공백도 빈값으로 봄)"),
    NOT_INTEGER_FORMAT("숫자 형식이 아닙니다."),
    NOT_INTEGER_IN_RANGE("1-31 사이의 숫자만 입력 가능합니다."),
    INPUT_LIMIT_EXCEEDED("입력 횟수를 초과했습니다.");


    private final String message;
    private static final String prefix_message = "[ERROR] ";

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return prefix_message + message;
    }

}
