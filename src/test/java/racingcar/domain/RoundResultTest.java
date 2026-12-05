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
}
