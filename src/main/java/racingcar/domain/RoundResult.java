package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class RoundResult {

    private final List<CarStatus> statuses;

    public RoundResult(List<CarStatus> statuses) {
        this.statuses = new ArrayList<>(statuses);
    }

    public List<CarStatus> getStatuses() {
        return new ArrayList<>(statuses);
    }

    public List<String> getWinners() {
        int max = findMaxPosition();
        List<CarStatus> winningStatuses = new ArrayList<>(statuses);
        winningStatuses.removeIf(status -> !status.isAt(max));
        return extractNames(winningStatuses);
    }

    private int findMaxPosition() {
        List<Integer> positions = new ArrayList<>();
        for (CarStatus status : statuses) {
            positions.add(status.getPosition());
        }
        return Collections.max(positions);
    }

    private List<String> extractNames(List<CarStatus> winningStatuses) {
        List<String> names = new ArrayList<>();
        for (CarStatus status : winningStatuses) {
            names.add(status.getName());
        }
        return names;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RoundResult that = (RoundResult) o;
        return statuses.equals(that.statuses);
    }

    @Override
    public int hashCode() {
        return Objects.hash(statuses);
    }
}
