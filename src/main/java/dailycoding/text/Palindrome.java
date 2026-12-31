package dailycoding.text;

import java.util.Locale;

/** A text that reads the same from both sides. Spaces, signs and capital letters don't count. */
public final class Palindrome {

    private Palindrome() {}

    public static boolean is(String text) {
        String letters = text.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}]", "");
        for (int left = 0, right = letters.length() - 1; left < right; left++, right--) {
            if (letters.charAt(left) != letters.charAt(right)) {
                return false;
            }
        }
        return !letters.isEmpty();
    }
}
