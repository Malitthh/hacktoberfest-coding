package dailycoding;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.notes.Notebook;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.LESSONS)
class ToolboxTest {

    @TempDir
    private Path folder;

    @ParameterizedTest
    @DisplayName("Every example in the list works and gives the result that we promise")
    @CsvSource(delimiter = '|', textBlock = """
                    reverse hello world          | dlrow olleh
                    palindrome Never odd or even | Yes, it reads the same from both sides.
                    letter-case a                | Lowercase
                    count-digit 456787 7         | The digit 7 is there 2 time(s).
                    fibonacci 7                  | [0, 1, 1, 2, 3, 5, 8]
                    primes 20                    | [2, 3, 5, 7, 11, 13, 17, 19]
                    area circle 3                | The area is 28.27.
                    perimeter 4 5                | The perimeter is 18.00.
                    cylinder 2 10                | The volume is 125.66.
                    day 7                        | Sunday is weekend.
                    coins 18                     | 1 x 10, 1 x 5, 1 x 2, 1 x 1
                    electricity-bill 75          | The bill is 3760.50 rupees.
                    parcel 40 30 20 2.5          | You pay for 5 kg: 750 rupees.
                    trip electric 120 50         | The trip costs 960.00 rupees.
                    """)
    void exampleWorks(String example, String expected) {
        assertThat(run(example)).isEqualTo(expected);
    }

    @Test
    @DisplayName("The note example shows the notes")
    void noteExampleWorks() {
        assertThat(run("note Buy milk")).isEqualTo("Your notes:\n- Buy milk");
    }

    @Test
    @DisplayName("The table in the README has every program, in the same order")
    void readmeIsUpToDate() throws IOException {
        List<String> expected = toolbox().programs().stream()
                .map(program -> "| `" + program.example() + "` | " + program.practises() + " |")
                .toList();

        try (Stream<String> readme = Files.lines(Path.of("README.md"))) {
            assertThat(readme.filter(line -> line.startsWith("| `") && !line.contains("mvnw"))
                            .map(line -> line.substring(0, line.indexOf('|', line.indexOf('|', 1) + 1) + 1)))
                    .containsExactlyElementsOf(expected);
        }
    }

    private String run(String example) {
        List<String> words = List.of(example.split(" "));
        Program program = toolbox().find(words.get(0)).orElseThrow();
        assertThat(program.example()).isEqualTo(example);
        return program.run(new Arguments(words.subList(1, words.size())));
    }

    private Toolbox toolbox() {
        return new Toolbox(new Notebook(folder.resolve("notes.txt")));
    }
}
