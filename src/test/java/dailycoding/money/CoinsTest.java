package dailycoding.money;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.MONEY)
class CoinsTest {

    @ParameterizedTest
    @DisplayName("The change has as few coins as possible")
    @CsvSource(delimiter = '|', textBlock = """
                    1  | 1 x 1
                    4  | 2 x 2
                    10 | 1 x 10
                    18 | 1 x 10, 1 x 5, 1 x 2, 1 x 1
                    29 | 2 x 10, 1 x 5, 2 x 2
                    """)
    void givesFewCoins(int rupees, String expected) {
        assertThat(String.join(", ", Coins.change(rupees))).isEqualTo(expected);
    }
}
