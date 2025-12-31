package christmas.controller;

import camp.nextstep.edu.missionutils.test.NsTest;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

import christmas.service.EventService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class EventControllerTest extends NsTest {

    @Test
    void readDate_정상_테스트() {
        assertSimpleTest(() -> {
            runException("29", "해산물파스타-2,레드와인-1,초코케이크-1");
            assertThat(output())
                    .contains("""
                    안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.
                    12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)
                    """)
                    .endsWith("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"skf", "49", " ", ""})
    void readDate_입력값_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException(text);
            assertThat(output()).contains("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"skf-skdj", "아아", "-", "레드와인-레드와인", "39-ㅇ", "49", " ", ""})
    void readMenuAndAmount_입력값_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException("25", text);
            assertThat(output()).contains("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");
        });
    }


    @Override
    protected void runMain() {
        EventService eventService = new EventService();
        EventController eventController = new EventController(eventService);
        eventController.startEventPlanner();

    }

}