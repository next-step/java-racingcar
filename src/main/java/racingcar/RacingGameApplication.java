package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.domain.RandomNumberGenerator;
import racingcar.domain.RoundResult;
import racingcar.view.InputView;
import racingcar.view.ResultView;

public class RacingGameApplication {

    private static final int RANDOM_RANGE = 10;

    public static void main(String[] args) {
        InputView inputView = new InputView();
        Cars cars = Cars.fromNames(inputView.readCarNames());
        int tryCount = inputView.readTryCount();

        RacingGame game = new RacingGame(cars, tryCount, new RandomNumberGenerator(RANDOM_RANGE));
        ResultView.viewResultTitle();
        RoundResult result = null;
        while (!game.isEnd()) {
            result = game.race();
            ResultView.viewRound(result);
        }
        ResultView.viewWinners(result.getWinners());
    }
}
