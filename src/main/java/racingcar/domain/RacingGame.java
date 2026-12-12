package racingcar.domain;

import java.util.List;
import java.util.function.IntSupplier;

public class RacingGame {

    private final Cars cars;
    private final int tryCount;
    private int currentCount = 0;

    public RacingGame(String carNames, int tryCount) {
        this.cars = new Cars(carNames);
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
        return cars.toTurnResult().winners();
    }
}
