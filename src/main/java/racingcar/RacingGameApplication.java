package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.domain.RandomNumberGenerator;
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
        while (!game.isEnd()) {
            ResultView.viewRound(game.race());
        }
        ResultView.viewWinners(game.getWinners());
    }
}
