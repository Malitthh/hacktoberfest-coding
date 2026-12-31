package dailycoding.money;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.MONEY)
class TripTest {

    private static final double ONE_CENT = 0.01;

    @ParameterizedTest
    @DisplayName("Each engine has its own use: 7 litres or 16 units for 100 km")
    @CsvSource({"petrol, 100, 300, 2100", "petrol, 50, 300, 1050", "electric, 100, 50, 800"})
    void costFollowsTheEngine(String engine, double km, double price, double expected) {
        assertThat(new Trip(Engine.named(engine), km).cost(price)).isCloseTo(expected, within(ONE_CENT));
    }
}
