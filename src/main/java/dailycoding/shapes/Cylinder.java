package dailycoding.shapes;

/** A cylinder has a base. It isn't a kind of circle, so it holds a Shape and doesn't extend one. */
public record Cylinder(Shape base, double height) {

    public double volume() {
        return base.area() * height;
    }
}
