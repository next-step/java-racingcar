package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {

    @DisplayName("쉼표로 구분된 이름의 수만큼 자동차를 만든다")
    @Test
    void createsCars() {
        Cars cars = new Cars("pobi,crong,honux");

        assertThat(cars.toTurnResult().statuses()).containsExactly(
                new CarStatus("pobi", 0), new CarStatus("crong", 0), new CarStatus("honux", 0));
    }

    @DisplayName("쉼표가 없으면 자동차가 하나다")
    @Test
    void createsSingleCar() {
        Cars cars = new Cars("pobi");

        assertThat(cars.toTurnResult().statuses()).containsExactly(new CarStatus("pobi", 0));
    }

    @DisplayName("한 번의 이동에서 자동차마다 각자의 값으로 움직인다")
    @Test
    void movesEachCarWithItsOwnNumber() {
        Cars cars = new Cars("pobi,crong");
        Iterator<Integer> numbers = List.of(4, 3).iterator();

        cars.moveAll(numbers::next);

        assertThat(cars.toTurnResult().statuses()).containsExactly(
                new CarStatus("pobi", 1), new CarStatus("crong", 0));
    }
}
