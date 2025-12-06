package christmas.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class EventControllerTest extends NsTest {

    @ParameterizedTest
    @ValueSource(strings = {"skf", "49", " ",""})
    void readDate_입력값_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException(text);
            assertThat(output()).contains("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요.");
        });
    }


    @Override
    protected void runMain() {
        EventController eventController = new EventController();
        eventController.startEventPlanner();

    }

}