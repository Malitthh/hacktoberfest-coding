package dailycoding.money;

/** A drive with one kind of engine. */
public record Trip(Engine engine, double km) {

    /** The price is for one litre of petrol or one unit of electricity. */
    public double cost(double price) {
        return engine.needsFor(km) * price;
    }
}
