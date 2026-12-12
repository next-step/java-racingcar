package racingcar.domain;

public record CarStatus(String name, int position) {

    public boolean isSamePositionWith(CarStatus other) {
        return position == other.position;
    }
}
