package dailycoding.numbers;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import java.math.BigInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.LOGIC)
class NumbersTest {

    @ParameterizedTest
    @DisplayName("Every place of the number is counted, also when the number is 0")
    @CsvSource({"456787, 7, 2", "456787, 4, 1", "456787, 1, 0", "1001, 0, 2", "0, 0, 1"})
    void countsDigits(int number, int digit, int expected) {
        assertThat(DigitCounter.count(number, digit)).isEqualTo(expected);
    }

    @Test
    @DisplayName("Each Fibonacci number is the sum of the two before it")
    void startsTheSeries() {
        assertThat(Fibonacci.first(7)).hasToString("[0, 1, 1, 2, 3, 5, 8]");
    }

    @Test
    @DisplayName("Number 48 is too large for an int, and is still right")
    void survivesLargeNumbers() {
        assertThat(Fibonacci.first(48)).last().isEqualTo(new BigInteger("2971215073"));
    }

    @Test
    @DisplayName("1 is not a prime, 2 is, and squares such as 9 and 25 are not")
    void findsPrimes() {
        assertThat(Primes.upTo(30)).hasToString("[2, 3, 5, 7, 11, 13, 17, 19, 23, 29]");
    }

    @Test
    @DisplayName("There is no prime up to 1")
    void findsNoPrimeUpToOne() {
        assertThat(Primes.upTo(1).size()).isZero();
    }
}
