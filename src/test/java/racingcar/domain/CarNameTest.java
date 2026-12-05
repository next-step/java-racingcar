package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameTest {

    @DisplayName("이름이 5자이면 생성에 성공한다. (5자 → 성공)")
    @Test
    public void test_1() {
        assertThatNoException().isThrownBy(() -> new CarName("abcde"));
    }

    @DisplayName("이름이 5자를 초과하면 RuntimeException (6자 → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new CarName("abcdef"))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("5자");
    }

    @DisplayName("이름이 비어있거나 공백이면 RuntimeException (\"\" → 실패, \" \" → 실패)")
    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    public void test_3(String name) {
        assertThatThrownBy(() -> new CarName(name))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("비어");
    }

    @DisplayName("이름 값이 같으면 같은 이름이다. (john == john)")
    @Test
    public void test_4() {
        assertThat(new CarName("john")).isEqualTo(new CarName("john"));
    }

    @DisplayName("이름 값을 문자열로 알 수 있다. (john → \"john\")")
    @Test
    public void test_5() {
        assertThat(new CarName("john").getValue()).isEqualTo("john");
    }
}
