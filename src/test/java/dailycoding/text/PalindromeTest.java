package dailycoding.text;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@Tag(Risk.LOGIC)
class PalindromeTest {

    @ParameterizedTest
    @DisplayName("Spaces, signs and capital letters don't count")
    @ValueSource(strings = {"abcba", "abba", "x", "Never odd or even", "Madam, I'm Adam!", "12321"})
    void findsPalindromes(String text) {
        assertThat(Palindrome.is(text)).isTrue();
    }

    @ParameterizedTest
    @DisplayName("One wrong letter is enough, at the edge or in the middle, and signs alone are no text")
    @ValueSource(strings = {"abcbx", "abxcba", "ab", "?!"})
    void refusesOthers(String text) {
        assertThat(Palindrome.is(text)).isFalse();
    }
}
