package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarsTest {

    @DisplayName("이름 개수만큼 자동차가 만들어진다. (이름 3개 → 3대)")
    @Test
    public void test_5() {
        Cars cars = Cars.fromNames(List.of("john", "tom", "jin"));
        assertThat(cars.getStatuses())
                .containsExactly(new CarStatus("john", 0), new CarStatus("tom", 0), new CarStatus("jin", 0));
    }

    @DisplayName("이름이 중복되면 RuntimeException (john,john → 실패)")
    @Test
    public void test_4() {
        assertThatThrownBy(() -> new Cars(List.of(new Car("john"), new Car("john"))))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("중복");
    }

    @DisplayName("이름 목록이 비어있으면 RuntimeException (직접 정한 부분)")
    @Test
    public void test_6() {
        assertThatThrownBy(() -> new Cars(List.of()))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("비어");
    }

    @DisplayName("자동차들의 위치를 목록으로 알 수 있다. (위치 3, 1 → [3, 1])")
    @Test
    public void test_7() {
        Cars cars = new Cars(List.of(new Car(3, "john"), new Car(1, "tom")));
        assertThat(cars.getPositions()).containsExactly(3, 1);
    }

    @DisplayName("자동차들의 상태(이름, 위치)를 순서대로 알 수 있다. (john 3, tom 1)")
    @Test
    public void test_8() {
        Cars cars = new Cars(List.of(new Car(3, "john"), new Car(1, "tom")));
        assertThat(cars.getStatuses()).containsExactly(new CarStatus("john", 3), new CarStatus("tom", 1));
    }

    @DisplayName("4 이상의 값 명령을 내리면 모든 자동차가 전진한다. (4 → 위치 1, 1)")
    @Test
    public void test_9() {
        Cars cars = Cars.fromNames(List.of("john", "tom"));
        cars.move(() -> 4);
        assertThat(cars.getPositions()).containsExactly(1, 1);
    }

    @DisplayName("4 미만의 값 명령을 내리면 모든 자동차가 멈춘다. (3 → 위치 0, 0)")
    @Test
    public void test_10() {
        Cars cars = Cars.fromNames(List.of("john", "tom"));
        cars.move(() -> 3);
        assertThat(cars.getPositions()).containsExactly(0, 0);
    }
}
