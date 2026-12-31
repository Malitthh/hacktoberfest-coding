package dailycoding.numbers;

/** Counts how often a digit is in a number. */
public final class DigitCounter {

    private static final int BASE = 10;

    private DigitCounter() {}

    public static int count(int number, int digit) {
        int count = 0;
        int rest = number;
        // "do" and not "while", because the number 0 has one digit too.
        do {
            if (rest % BASE == digit) {
                count++;
            }
            rest = rest / BASE;
        } while (rest > 0);
        return count;
    }
}
