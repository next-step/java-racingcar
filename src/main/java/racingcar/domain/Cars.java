package racingcar.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateNotEmpty(cars);
        validateNoDuplicate(cars);
        this.cars = new ArrayList<>(cars);
    }

    private static void validateNotEmpty(List<Car> cars) {
        if (cars.isEmpty()) {
            throw new RuntimeException("자동차는 한 대 이상이어야 합니다. (이름 목록이 비어 있습니다.)");
        }
    }

    private static void validateNoDuplicate(List<Car> cars) {
        if (new HashSet<>(cars).size() != cars.size()) {
            throw new RuntimeException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public static Cars fromNames(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return new Cars(cars);
    }

    public void move(NumberGenerator generator) {
        for (Car car : cars) {
            car.tryMove(generator.create());
        }
    }

    public List<CarStatus> getStatuses() {
        List<CarStatus> statuses = new ArrayList<>();
        for (Car car : cars) {
            statuses.add(car.toStatus());
        }
        return statuses;
    }

    public List<Integer> getPositions() {
        List<Integer> positions = new ArrayList<>();
        for (Car car : cars) {
            positions.add(car.getPosition());
        }
        return positions;
    }
}
