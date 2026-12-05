package racingcar.domain;

import java.util.ArrayList;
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
