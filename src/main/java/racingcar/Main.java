package racingcar;

import racingcar.domain.RacingGame;
import racingcar.domain.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.ResultView;


public class Main {
    public static void main(String[] args) {
        String carNames = InputView.readCarNames();
        int tryCount = InputView.readTryCount();

        RacingGame racingGame = new RacingGame(carNames, tryCount);
        RandomNumberGenerator numbers = new RandomNumberGenerator();

        ResultView.printHeader();
        while (!racingGame.isEnd()) {
            ResultView.printTurn(racingGame.race(numbers));
        }
        ResultView.printWinners(racingGame.winners());
    }
}
