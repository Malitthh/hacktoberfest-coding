package dailycoding.notes;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

/** Notes in a text file, one per line. Files writes and reads UTF-8, so the file is the same on every computer. */
public final class Notebook {

    private final Path file;

    public Notebook(Path file) {
        this.file = file;
    }

    public void add(String note) {
        try {
            Files.write(file, List.of(note), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public List<String> all() {
        try {
            return Files.exists(file) ? Files.readAllLines(file) : List.of();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
