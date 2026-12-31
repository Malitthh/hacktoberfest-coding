package dailycoding.money;

import dailycoding.BadInputException;
import java.util.Locale;

/** What moves the car, and how much it needs for 100 km: litres of petrol or units of electricity. */
public enum Engine {
    PETROL(7),
    ELECTRIC(16);

    private static final double HUNDRED = 100;

    private final double per100Km;

    Engine(double per100Km) {
        this.per100Km = per100Km;
    }

    public static Engine named(String name) {
        for (Engine engine : values()) {
            if (engine.name().toLowerCase(Locale.ROOT).equals(name)) {
                return engine;
            }
        }
        throw new BadInputException("Please use petrol or electric.");
    }

    double needsFor(double km) {
        return km * per100Km / HUNDRED;
    }
}
