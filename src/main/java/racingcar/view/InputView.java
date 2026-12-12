package racingcar.view;

import java.util.List;
import java.util.Scanner;

public class InputView {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {
    }

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요(이름은 쉼표(,)를 기준으로 구분).");
        return splitNames(SCANNER.nextLine());
    }

    public static int readTryCount() {
        System.out.println("시도할 회수는 몇 회 인가요?");
        return readInt();
    }

    static List<String> splitNames(String input) {
        return List.of(input.split(","));
    }

    private static int readInt() {
        try {
            return Integer.parseInt(SCANNER.nextLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다", e);
        }
    }
}
