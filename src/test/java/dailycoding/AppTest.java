package dailycoding;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.notes.Notebook;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Runs the app as a person does: words go in, and text comes out. */
class AppTest {

    @TempDir
    private Path folder;

    @ParameterizedTest
    @Tag(Risk.INPUT)
    @DisplayName("A wrong input gets a helpful sentence, never a wrong answer or a page of errors")
    @CsvSource(delimiter = '|', quoteCharacter = '"', textBlock = """
                    coins            | Something is missing. For example: coins 18
                    coins ten        | 'ten' is not a whole number that I can use. For example: coins 18
                    coins 99999999999 | '99999999999' is not a whole number that I can use. For example: coins 18
                    coins 0          | Please use a number from 1 to 1000000. For example: coins 18
                    coins 18 20      | I don't know what to do with '20'. For example: coins 18
                    day 8            | Please use a number from 1 to 7. For example: day 7
                    area circle -3   | Please use a number above 0, up to a million. For example: area circle 3
                    area circle NaN  | Please use a number above 0, up to a million. For example: area circle 3
                    area circle big  | 'big' is not a number. For example: area circle 3
                    area star 3      | Please use circle, rectangle or triangle. For example: area circle 3
                    trip steam 1 1   | Please use petrol or electric. For example: trip electric 120 50
                    """)
    void explainsAWrongInput(String typed, String expected) {
        assertThat(run(typed)).containsExactly(expected);
    }

    @Test
    @Tag(Risk.INPUT)
    @DisplayName("An unknown name shows the list of programs")
    void helpsWithAnUnknownName() {
        assertThat(run("coin 18"))
                .startsWith("There is no program with the name 'coin'.", "Programs, each with an example:")
                .contains("  coins 18");
    }

    @Test
    @Tag(Risk.NOTES)
    @DisplayName("When the notes can't be saved, the person hears it")
    void tellsWhenNotesCannotBeSaved() {
        assertThat(runWithNotesIn(folder, "note Buy milk"))
                .singleElement()
                .asString()
                .startsWith("Can't use the file");
    }

    private List<String> run(String typed) {
        return runWithNotesIn(folder.resolve("notes.txt"), typed);
    }

    private static List<String> runWithNotesIn(Path notes, String typed) {
        var screen = new ByteArrayOutputStream();
        var app = new App(new Toolbox(new Notebook(notes)), new PrintStream(screen, true, StandardCharsets.UTF_8));

        app.run(List.of(typed.split(" ")));

        return screen.toString(StandardCharsets.UTF_8).lines().toList();
    }
}
