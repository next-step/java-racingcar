package racingcar.domain;

import java.util.Objects;

public class Car {

    private static final int MOVE_THRESHOLD = 4;
    private static final int MOVE_DISTANCE = 1;
    private int position;
    private final CarName name;

    public Car(String name) {
        this(0, name);
    }

    public Car(int position, String name) {
        this.position = position;
        this.name = new CarName(name);
    }

    public void tryMove(int number) {
        if (number < MOVE_THRESHOLD) {
            return;
        }
        position += MOVE_DISTANCE;
    }

    public int getPosition() {
        return position;
    }

    public CarStatus toStatus() {
        return new CarStatus(name.getValue(), position);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
