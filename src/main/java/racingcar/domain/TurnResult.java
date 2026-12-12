package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public record TurnResult(List<CarStatus> statuses) {

    public TurnResult {
        statuses = List.copyOf(statuses);
    }

    public List<String> winners() {
        CarStatus farthest = Collections.max(statuses, Comparator.comparingInt(CarStatus::position));
        List<String> winners = new ArrayList<>();
        for (CarStatus status : statuses) {
            addIfWinner(winners, status, farthest);
        }
        return winners;
    }

    private void addIfWinner(List<String> winners, CarStatus status, CarStatus farthest) {
        if (status.isSamePositionWith(farthest)) {
            winners.add(status.name());
        }
    }
}
