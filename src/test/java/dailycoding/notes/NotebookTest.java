package dailycoding.notes;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

@Tag(Risk.NOTES)
class NotebookTest {

    @TempDir
    private Path folder;

    @Test
    @DisplayName("Older notes are still there after a restart")
    void keepsOlderNotes() {
        new Notebook(folder.resolve("notes.txt")).add("Buy milk");

        var afterRestart = new Notebook(folder.resolve("notes.txt"));
        afterRestart.add("Call Amma");

        assertThat(afterRestart.all()).containsExactly("Buy milk", "Call Amma");
    }

    @Test
    @DisplayName("Notes in every language survive the file")
    void keepsEveryLanguage() {
        var notebook = new Notebook(folder.resolve("notes.txt"));

        notebook.add("කිරි, பால், milk 🥛");

        assertThat(notebook.all()).containsExactly("කිරි, பால், milk 🥛");
    }

    @Test
    @DisplayName("A new notebook is empty, and reading it is not an error")
    void startsEmpty() {
        assertThat(new Notebook(folder.resolve("notes.txt")).all()).isEmpty();
    }
}
