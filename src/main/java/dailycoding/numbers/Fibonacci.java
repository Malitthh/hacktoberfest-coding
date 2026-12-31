package dailycoding.numbers;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/** Each number is the sum of the two before it. An int is too small from number 48 on, so this uses BigInteger. */
public final class Fibonacci {

    private Fibonacci() {}

    public static List<BigInteger> first(int amount) {
        List<BigInteger> series = new ArrayList<>();
        BigInteger current = BigInteger.ZERO;
        BigInteger next = BigInteger.ONE;
        for (int i = 0; i < amount; i++) {
            series.add(current);
            BigInteger sum = current.add(next);
            current = next;
            next = sum;
        }
        return List.copyOf(series);
    }
}
