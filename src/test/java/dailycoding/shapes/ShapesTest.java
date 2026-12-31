package dailycoding.shapes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import dailycoding.Risk;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@Tag(Risk.LOGIC)
class ShapesTest {

    private static final double TINY = 0.0001;

    static Stream<Arguments> shapes() {
        return Stream.of(
                Arguments.of(new Circle(1), 3.1416),
                Arguments.of(new Circle(3), 28.2743),
                Arguments.of(new Rectangle(4, 5), 20.0),
                Arguments.of(new Triangle(4, 5), 10.0));
    }

    @ParameterizedTest
    @DisplayName("Each shape has its own way to work out the area")
    @MethodSource("shapes")
    void hasAnArea(Shape shape, double expected) {
        assertThat(shape.area()).isCloseTo(expected, within(TINY));
    }

    @Test
    @DisplayName("The perimeter goes around all four sides")
    void rectangleHasAPerimeter() {
        assertThat(new Rectangle(4, 5).perimeter()).isEqualTo(18);
    }

    @Test
    @DisplayName("A volume works with any base")
    void volumeUsesTheBase() {
        assertThat(new Cylinder(new Circle(2), 10).volume()).isCloseTo(125.6637, within(TINY));
        assertThat(new Cylinder(new Rectangle(2, 3), 10).volume()).isEqualTo(60);
    }
}
