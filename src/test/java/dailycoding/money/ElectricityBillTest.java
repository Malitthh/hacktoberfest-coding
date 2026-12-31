package dailycoding.money;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.MONEY)
class ElectricityBillTest {

    /** Worked out by hand. For 31 units: 30 x 44.86 + 1 x 49.89 + 31 x 0.25 tax + 100 fixed charge. */
    @ParameterizedTest
    @DisplayName("The bill is right at both sides of every price step")
    @CsvSource({
        "0, 50.00",
        "30, 1403.30",
        "31, 1503.44",
        "60, 2957.50",
        "61, 3029.70",
        "120, 6109.50",
        "121, 6172.35",
        "180, 9290.50",
        "181, 9370.70"
    })
    void billChangesAtEachStep(int units, String expectedRupees) {
        assertThat(ElectricityBill.forUnits(units)).isEqualByComparingTo(expectedRupees);
    }
}
