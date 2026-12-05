package racingcar.view;

import racingcar.domain.RoundResult;

import java.util.List;
import java.util.Map;

public class ResultView {

    private static final String POSITION_MARK = "-";

    public static void viewResultTitle() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void viewWinners(List<String> winners) {
        System.out.println(String.join(", ", winners) + "가 최종 우승했습니다.");
    }

    public static void viewRound(RoundResult roundResult) {
        Map<String, Integer> positions = roundResult.getPositions();
        for (Map.Entry<String, Integer> entry : positions.entrySet()) {
            System.out.println(entry.getKey() + " : " + POSITION_MARK.repeat(entry.getValue()));
        }
        System.out.println();
    }
}
