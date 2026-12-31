package dailycoding.numbers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag(Risk.LOGIC)
class GrowingListTest {

    @Test
    @DisplayName("The list keeps every item when it grows")
    void growsWithoutLoss() {
        var list = listOf("a", "b", "c", "d", "e");

        assertThat(list.size()).isEqualTo(5);
        assertThat(list).hasToString("[a, b, c, d, e]");
    }

    @Test
    @DisplayName("Removing an item closes the gap, and removing the last one works too")
    void removesItems() {
        var list = listOf("a", "b", "c", "d");

        assertThat(list.remove(1)).isEqualTo("b");
        assertThat(list.remove(2)).isEqualTo("d");

        assertThat(list).hasToString("[a, c]");
    }

    @Test
    @DisplayName("There is nothing at the place after the last item, although the array is longer")
    void refusesAnIndexAfterTheEnd() {
        var list = listOf("a");

        assertThatExceptionOfType(IndexOutOfBoundsException.class).isThrownBy(() -> list.get(1));
    }

    private static GrowingList<String> listOf(String... items) {
        var list = new GrowingList<String>();
        for (String item : items) {
            list.add(item);
        }
        return list;
    }
}
