package dailycoding.money;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@Tag(Risk.MONEY)
class ParcelTest {

    static Stream<Arguments> parcels() {
        return Stream.of(
                Arguments.of("small and heavy", new Parcel(10, 10, 10, 3.0), 3, 450),
                Arguments.of("large and light", new Parcel(50, 40, 30, 1.0), 12, 1800),
                Arguments.of("a little over 3 kg", new Parcel(10, 10, 10, 3.1), 4, 600),
                Arguments.of("lighter than a kilo", new Parcel(10, 10, 10, 0.1), 1, 150));
    }

    @ParameterizedTest(name = "{0}")
    @DisplayName("The larger of weight and size decides, and every started kilo counts")
    @MethodSource("parcels")
    void paysForWeightOrSize(String kind, Parcel parcel, int kilos, long rupees) {
        assertThat(parcel.paidKilos()).as(kind).isEqualTo(kilos);
        assertThat(parcel.price()).as(kind).isEqualTo(rupees);
    }
}
