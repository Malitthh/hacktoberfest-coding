package dailycoding.facts;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import java.util.Locale;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Facts about Java that surprise many people. Change a line, guess the result, and run it. */
@Tag(Risk.FACTS)
class StringFactsTest {

    @Test
    @DisplayName("== asks for the same object, equals asks for the same text")
    void equalsComparesText() {
        String first = new String("Kandy");
        String second = new String("Kandy");

        assertThat(first == second).isFalse();
        assertThat(first.equals(second)).isTrue();
    }

    @Test
    @DisplayName("A method never changes a text, it gives a new one")
    void textsDoNotChange() {
        String name = "  Galle ";

        String clean = name.strip();

        assertThat(clean).isEqualTo("Galle");
        assertThat(name).isEqualTo("  Galle ");
    }

    @Test
    @DisplayName("+ adds two characters as numbers, and joins as soon as one side is a text")
    void plusAddsCharacters() {
        assertThat('a' + 'b').isEqualTo(97 + 98);
        assertThat("a" + 'b').isEqualTo("ab");
        assertThat("a" + 1 + 2).isEqualTo("a12");
        assertThat((char) ('a' + 3)).isEqualTo('d');
    }

    @Test
    @DisplayName("printf and format use %d for whole numbers, %s for texts and %.2f for two decimals")
    void formatsValues() {
        assertThat(String.format(Locale.ROOT, "%s has %d km and %.2f%%", "Trip", 120, 7.125))
                .isEqualTo("Trip has 120 km and 7.13%");
    }
}
