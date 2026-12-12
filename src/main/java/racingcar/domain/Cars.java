package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class Cars {

    private static final String DELIMITER = ",";

    private final List<Car> cars;

    public Cars(String names) {
        this(toCars(names));
    }

    private Cars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    public void moveAll(IntSupplier numbers) {
        for (Car car : cars) {
            car.move(numbers.getAsInt());
        }
    }

    public TurnResult toTurnResult() {
        List<CarStatus> statuses = new ArrayList<>();
        for (Car car : cars) {
            statuses.add(car.toCarStatus());
        }
        return new TurnResult(statuses);
    }

    private static List<Car> toCars(String names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names.split(DELIMITER)) {
            cars.add(new Car(name));
        }
        return cars;
    }
}
