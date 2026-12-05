package racingcar.domain;

import java.util.Objects;

public class CarName {

    private static final int MAX_LENGTH = 5;
    private final String value;

    public CarName(String value) {
        validate(value);
        this.value = value;
    }

    private static void validate(String value) {
        if (value == null || value.isBlank()) {
            throw new RuntimeException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (value.length() > MAX_LENGTH) {
            throw new RuntimeException("자동차 이름은 " + MAX_LENGTH + "자를 초과할 수 없습니다.");
        }
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CarName carName = (CarName) o;
        return Objects.equals(value, carName.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
