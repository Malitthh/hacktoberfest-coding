package dailycoding.facts;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Facts about classes: which method runs, and when a static block runs. */
@Tag(Risk.FACTS)
class ClassFactsTest {

    @Test
    @DisplayName("The object decides which overridden method runs, not the type of the variable")
    void objectDecidesTheMethod() {
        Animal animal = new Dog();

        assertThat(animal.sound()).isEqualTo("woof");
    }

    @Test
    @DisplayName("The type of the variable decides which overloaded method runs")
    void typeDecidesTheOverload() {
        Animal animal = new Dog();

        assertThat(describe(animal)).isEqualTo("some animal");
        assertThat(describe(new Dog())).isEqualTo("a dog");
    }

    @Test
    @DisplayName("A static block runs once, however many objects there are")
    void staticBlockRunsOnce() {
        new Counted();
        new Counted();

        assertThat(Counted.blockRuns).isEqualTo(1);
        assertThat(Counted.objects).isEqualTo(2);
    }

    private static String describe(Animal animal) {
        return "some animal";
    }

    private static String describe(Dog dog) {
        return "a dog";
    }

    private static class Animal {
        String sound() {
            return "...";
        }
    }

    private static final class Dog extends Animal {
        @Override
        String sound() {
            return "woof";
        }
    }

    private static final class Counted {
        private static int blockRuns;
        private static int objects;

        static {
            blockRuns++;
        }

        Counted() {
            objects++;
        }
    }
}
