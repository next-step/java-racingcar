package racingcar.domain;

import java.util.List;

public class RacingGame {

    private int remainingTryCount;
    private final Cars cars;
    private final NumberGenerator generator;

    public RacingGame(Cars cars, int tryCount, NumberGenerator generator) {
        validateTryCount(tryCount);
        this.remainingTryCount = tryCount;
        this.cars = cars;
        this.generator = generator;
    }

    public RoundResult race() {
        if (isEnd()) {
            throw new RuntimeException("이미 완료된 게임입니다.");
        }
        cars.move(generator);
        remainingTryCount--;
        return new RoundResult(cars.getPositionsByName());
    }

    public boolean isEnd() {
        return remainingTryCount == 0;
    }

    private static void validateTryCount(int tryCount) {
        if (tryCount < 1) {
            throw new RuntimeException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public List<Integer> getPositions() {
        return cars.getPositions();
    }

    public List<String> getWinners() {
        return cars.getWinners();
    }

}
