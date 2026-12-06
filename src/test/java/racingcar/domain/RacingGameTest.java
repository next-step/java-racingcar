package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RacingGameTest {

    private static Cars createCars() {
        return Cars.fromNames(List.of("john", "tom", "jin"));
    }

    @DisplayName("시도 횟수가 0이거나 음수이면 RuntimeException (0, -1)")
    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void test_1(int tryCount) {
        assertThatThrownBy(() -> new RacingGame(createCars(), tryCount, new RandomNumberGenerator(10)))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("시도 횟수");
    }

    @DisplayName("N회 시도하면 어떤 자동차도 N칸을 넘어 전진하지 않는다. (5회 → 위치 ≤ 5)")
    @Test
    void test_2() {
        RacingGame game = new RacingGame(createCars(), 5, new RandomNumberGenerator(10));
        RoundResult result = game.race();
        while (!game.isEnd()) {
            result = game.race();
        }
        assertThat(result.getStatuses()).allMatch(status -> status.getPosition() <= 5);
    }

    @DisplayName("이미 진행한 레이싱 게임을 다시 진행하면 RuntimeException")
    @Test
    public void test_3() {
        RacingGame game = new RacingGame(createCars(), 5, new RandomNumberGenerator(10));
        while (!game.isEnd()) {
            game.race();
        }
        assertThatThrownBy(() -> game.race())
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("이미 완료");
    }

    @DisplayName("레이싱 게임이 끝나면 우승자 이름을 알 수 있다. (이름 1개 → 그 이름)")
    @Test
    public void test_5() {
        RacingGame game = new RacingGame(Cars.fromNames(List.of("john")), 5, new RandomNumberGenerator(10));
        RoundResult result = game.race();
        while (!game.isEnd()) {
            result = game.race();
        }
        assertThat(result.getWinners()).containsExactly("john");
    }

    @DisplayName("한 번 진행하면 그 라운드의 자동차 상태를 알 수 있다. (4 → john 1, tom 1)")
    @Test
    public void test_6() {
        RacingGame game = new RacingGame(Cars.fromNames(List.of("john", "tom")), 5, () -> 4);
        assertThat(game.race().getStatuses()).containsExactly(new CarStatus("john", 1), new CarStatus("tom", 1));
    }

}
