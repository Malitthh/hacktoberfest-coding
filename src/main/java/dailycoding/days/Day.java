package dailycoding.days;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;

/** Tells which day a number stands for, and if it is a day off. Java knows the names, so nobody can misspell them. */
public final class Day {

    private Day() {}

    /** Takes a number from 1 for Monday to 7 for Sunday. */
    public static String describe(int number) {
        DayOfWeek day = DayOfWeek.of(number);
        String kind = switch (day) {
            case SATURDAY, SUNDAY -> "weekend";
            default -> "a weekday";
        };
        return day.getDisplayName(TextStyle.FULL, Locale.ENGLISH) + " is " + kind + ".";
    }
}
