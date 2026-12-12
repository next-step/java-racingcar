package racingcar;

import racingcar.domain.RacingGame;
import racingcar.domain.RandomNumberGenerator;
import racingcar.domain.TurnResult;
import racingcar.view.InputView;
import racingcar.view.ResultView;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> carNames = InputView.readCarNames();
        int tryCount = InputView.readTryCount();

        RacingGame racingGame = new RacingGame(carNames, tryCount);

        ResultView.printHeader();

        while (!racingGame.isEnd()) {
            TurnResult turnResult = racingGame.race(new RandomNumberGenerator());
            ResultView.printTurn(turnResult);
        }

        ResultView.printWinners(racingGame.winners());
    }
}
