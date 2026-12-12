package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class TurnResultTest {

    @DisplayName("가장 멀리 간 자동차가 우승한다")
    @Test
    void winner() {
        TurnResult turnResult = new TurnResult(List.of(
                new CarStatus("pobi", 3), new CarStatus("crong", 4), new CarStatus("honux", 3)));

        assertThat(turnResult.winners()).containsExactly("crong");
    }

    @DisplayName("가장 멀리 간 자동차가 여럿이면 모두 우승한다")
    @Test
    void winners() {
        TurnResult turnResult = new TurnResult(List.of(
                new CarStatus("pobi", 4), new CarStatus("crong", 3), new CarStatus("honux", 4)));

        assertThat(turnResult.winners()).containsExactly("pobi", "honux");
    }

    @DisplayName("아무도 전진하지 않으면 모두 우승한다")
    @Test
    void winnersWithoutMoving() {
        TurnResult turnResult = new TurnResult(List.of(
                new CarStatus("pobi", 0), new CarStatus("crong", 0)));

        assertThat(turnResult.winners()).containsExactly("pobi", "crong");
    }
}
