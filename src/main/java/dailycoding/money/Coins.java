package dailycoding.money;

import java.util.ArrayList;
import java.util.List;

/** Pays an amount with as few coins as possible. */
public final class Coins {

    private static final int[] FROM_LARGE_TO_SMALL = {10, 5, 2, 1};

    private Coins() {}

    /** For example 18: "1 x 10", "1 x 5", "1 x 2", "1 x 1". */
    public static List<String> change(int rupees) {
        List<String> change = new ArrayList<>();
        int rest = rupees;
        for (int coin : FROM_LARGE_TO_SMALL) {
            if (rest >= coin) {
                change.add(rest / coin + " x " + coin);
                rest = rest % coin;
            }
        }
        return List.copyOf(change);
    }
}
