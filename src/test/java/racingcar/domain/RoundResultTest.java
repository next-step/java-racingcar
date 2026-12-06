package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RoundResultTest {

    @DisplayName("자동차 상태 목록으로 생성하면 그 상태들을 순서대로 알 수 있다. (john 1, tom 2)")
    @Test
    void test_1() {
        RoundResult result = new RoundResult(List.of(new CarStatus("john", 1), new CarStatus("tom", 2)));
        assertThat(result.getStatuses()).containsExactly(new CarStatus("john", 1), new CarStatus("tom", 2));
    }

    @DisplayName("자동차 상태가 같으면 같은 기록이다. (john 1, tom 2 == john 1, tom 2)")
    @Test
    void test_2() {
        assertThat(new RoundResult(List.of(new CarStatus("john", 1), new CarStatus("tom", 2))))
                .isEqualTo(new RoundResult(List.of(new CarStatus("john", 1), new CarStatus("tom", 2))));
    }

    @DisplayName("자동차가 1대이면 그 자동차가 우승이다. (위치 0 → 우승)")
    @Test
    void test_3() {
        RoundResult result = new RoundResult(List.of(new CarStatus("john", 0)));
        assertThat(result.getWinners()).containsExactly("john");
    }

    @DisplayName("자동차가 2대 이상일 때 한 대만 가장 앞서면 그 자동차만 우승이다. (위치 3, 1 → 앞선 쪽만 우승)")
    @Test
    void test_4() {
        RoundResult result = new RoundResult(List.of(new CarStatus("john", 3), new CarStatus("tom", 1)));
        assertThat(result.getWinners()).containsExactly("john");
    }

    @DisplayName("자동차가 2대 이상일 때 가장 앞선 위치가 같으면 모두 우승이다. (위치 3, 3 → 둘 다 우승)")
    @Test
    void test_5() {
        RoundResult result = new RoundResult(List.of(new CarStatus("john", 3), new CarStatus("tom", 3)));
        assertThat(result.getWinners()).containsExactly("john", "tom");
    }
}
