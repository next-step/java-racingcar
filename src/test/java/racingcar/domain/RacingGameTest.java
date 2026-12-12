package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

import static org.assertj.core.api.Assertions.*;

class RacingGameTest {

    @DisplayName("주어진 횟수만큼 반복하고 턴마다 위치를 기록해 반환한다")
    @Test
    void raceRecordsEachTurn() {
        List<TurnResult> history = raceToEnd(new RacingGame(List.of("pobi", "crong"), 3), () -> 4);

        assertThat(history).containsExactly(
                new TurnResult(List.of(new CarStatus("pobi", 1), new CarStatus("crong", 1))),
                new TurnResult(List.of(new CarStatus("pobi", 2), new CarStatus("crong", 2))),
                new TurnResult(List.of(new CarStatus("pobi", 3), new CarStatus("crong", 3))));
    }

    @DisplayName("값이 3 이하면 턴을 반복해도 위치가 그대로다")
    @Test
    void raceWithoutMoving() {
        List<TurnResult> history = raceToEnd(new RacingGame(List.of("pobi", "crong"), 3), () -> 3);

        assertThat(history).containsExactly(
                new TurnResult(List.of(new CarStatus("pobi", 0), new CarStatus("crong", 0))),
                new TurnResult(List.of(new CarStatus("pobi", 0), new CarStatus("crong", 0))),
                new TurnResult(List.of(new CarStatus("pobi", 0), new CarStatus("crong", 0))));
    }

    @DisplayName("시도 횟수가 0이면 한 번도 달리지 않는다")
    @Test
    void raceWithoutTry() {
        assertThat(new RacingGame(List.of("pobi"), 0).isEnd()).isTrue();
    }

    private List<TurnResult> raceToEnd(RacingGame game, IntSupplier numbers) {
        List<TurnResult> history = new ArrayList<>();
        while (!game.isEnd()) {
            history.add(game.race(numbers));
        }
        return history;
    }
}
