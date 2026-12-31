package dailycoding.days;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.LOGIC)
class DayTest {

    @ParameterizedTest
    @DisplayName("The week starts on Monday, and the weekend starts on Saturday")
    @CsvSource({
        "1, Monday is a weekday.",
        "3, Wednesday is a weekday.",
        "5, Friday is a weekday.",
        "6, Saturday is weekend.",
        "7, Sunday is weekend."
    })
    void describesADay(int number, String expected) {
        assertThat(Day.describe(number)).isEqualTo(expected);
    }
}
