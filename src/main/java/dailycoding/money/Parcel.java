package dailycoding.money;

/** A parcel in cm and kg. A large and light one fills the van too, so its size can count more than its weight. */
public record Parcel(double length, double width, double height, double weight) {

    private static final double CUBIC_CM_PER_KILO = 5000;
    private static final int RUPEES_PER_KILO = 150;

    /** Every started kilo counts as a whole one. */
    public int paidKilos() {
        double kilosBySize = length * width * height / CUBIC_CM_PER_KILO;
        return (int) Math.ceil(Math.max(weight, kilosBySize));
    }

    public long price() {
        return (long) paidKilos() * RUPEES_PER_KILO;
    }
}
