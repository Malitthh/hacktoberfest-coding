package dailycoding;

import java.util.function.Function;

/** One entry of the toolbox. The example is a command that really works: a test runs every one of them. */
public record Program(String example, String practises, Function<Arguments, String> code) {

    public String name() {
        return example.split(" ")[0];
    }

    public String run(Arguments arguments) {
        String result = code.apply(arguments);
        arguments.end();
        return result;
    }
}
