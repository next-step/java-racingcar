package racingcar.domain;

public class Car {

    private static final int MAX_NAME_LENGTH = 5;
    private static final int MOVABLE_THRESHOLD = 4;

    private final String name;
    private int position;

    public Car(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 " + MAX_NAME_LENGTH + "글자를 넘을 수 없다.");
        }
        this.name = name;
    }

    public void move(int number) {
        if (canMove(number)) {
            position++;
        }
    }

    public CarStatus toCarStatus() {
        return new CarStatus(name, position);
    }

    private boolean canMove(int number) {
        return number >= MOVABLE_THRESHOLD;
    }
}
