package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;

public class RacingGame {

    private final Cars cars;
    private final int tryCount;
    private int currentCount = 0;

    public RacingGame(List<String> names, int tryCount) {
        this.cars = new Cars(createCars(names));
        this.tryCount = tryCount;
    }

    public TurnResult race(IntSupplier numbers) {
        cars.moveAll(numbers);
        currentCount++;
        return cars.toTurnResult();
    }

    public boolean isEnd() {
        return currentCount == tryCount;
    }

    public List<String> winners() {
        return cars.winners();
    }

    private List<Car> createCars(List<String> names) {
        List<Car> carsList = new ArrayList<>();
        for (String name : names) {
            carsList.add(new Car(name));
        }
        return carsList;
    }
}
