package dailycoding;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/** The words after the name of a program, read one after the other. All programs check their input here. */
public final class Arguments {

    private static final double LARGEST = 1_000_000;

    private final Deque<String> words;

    public Arguments(List<String> words) {
        this.words = new ArrayDeque<>(words);
    }

    public String word() {
        if (words.isEmpty()) {
            throw new BadInputException("Something is missing.");
        }
        return words.pop();
    }

    /** All words that are left, as one text. */
    public String text() {
        StringBuilder text = new StringBuilder(word());
        while (!words.isEmpty()) {
            text.append(' ').append(words.pop());
        }
        return text.toString();
    }

    public int wholeNumber(int smallest, int largest) {
        String word = word();
        try {
            int number = Integer.parseInt(word);
            if (number >= smallest && number <= largest) {
                return number;
            }
        } catch (NumberFormatException e) {
            throw new BadInputException("'" + word + "' is not a whole number that I can use.");
        }
        throw new BadInputException("Please use a number from " + smallest + " to " + largest + ".");
    }

    /** A length, a weight or a price. Nobody has a circle with a radius of -3. */
    public double size() {
        String word = word();
        try {
            double number = Double.parseDouble(word);
            if (number > 0 && number <= LARGEST) {
                return number;
            }
        } catch (NumberFormatException e) {
            throw new BadInputException("'" + word + "' is not a number.");
        }
        throw new BadInputException("Please use a number above 0, up to a million.");
    }

    /** A word that nobody read is a mistake. To ignore it would give an answer to another question. */
    void end() {
        if (!words.isEmpty()) {
            throw new BadInputException("I don't know what to do with '" + text() + "'.");
        }
    }
}
