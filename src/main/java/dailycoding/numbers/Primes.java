package dailycoding.numbers;

/** Numbers that only 1 and the number itself divide. 1 is not a prime. */
public final class Primes {

    private Primes() {}

    public static GrowingList<Integer> upTo(int largest) {
        GrowingList<Integer> primes = new GrowingList<>();
        for (int number = 2; number <= largest; number++) {
            if (isPrime(number)) {
                primes.add(number);
            }
        }
        return primes;
    }

    // If a number has a divider, one of the pair is not above the square root. So the loop can stop there.
    static boolean isPrime(int number) {
        for (int divider = 2; divider * divider <= number; divider++) {
            if (number % divider == 0) {
                return false;
            }
        }
        return number > 1;
    }
}
