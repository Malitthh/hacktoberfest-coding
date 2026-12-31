package dailycoding.text;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.LOGIC)
class LetterCaseTest {

    @ParameterizedTest
    @DisplayName("A digit is not an uppercase letter")
    @CsvSource({"a, LOWERCASE", "z, LOWERCASE", "A, UPPERCASE", "Z, UPPERCASE", "7, NOT_A_LETTER", "?, NOT_A_LETTER"})
    void tellsTheCase(String text, LetterCase expected) {
        assertThat(LetterCase.of(text)).isEqualTo(expected);
    }
}
