package dailycoding;

import dailycoding.notes.Notebook;
import java.io.PrintStream;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/** Runs one program by its name, or shows the list of programs. */
public final class App {

    private static final Path NOTES = Path.of("notes.txt");

    private final Toolbox toolbox;
    private final PrintStream out;

    public App(Toolbox toolbox, PrintStream out) {
        this.toolbox = toolbox;
        this.out = out;
    }

    public static void main(String[] args) {
        new App(new Toolbox(new Notebook(NOTES)), System.out).run(List.of(args));
    }

    public void run(List<String> words) {
        if (words.isEmpty()) {
            showPrograms();
            return;
        }
        Optional<Program> program = toolbox.find(words.get(0));
        if (program.isPresent()) {
            out.println(resultOf(program.get(), new Arguments(words.subList(1, words.size()))));
        } else {
            out.println("There is no program with the name '" + words.get(0) + "'.");
            showPrograms();
        }
    }

    private static String resultOf(Program program, Arguments arguments) {
        try {
            return program.run(arguments);
        } catch (BadInputException e) {
            return e.getMessage() + " For example: " + program.example();
        } catch (UncheckedIOException e) {
            return "Can't use the file " + e.getCause().getMessage();
        }
    }

    private void showPrograms() {
        out.println("Programs, each with an example:");
        toolbox.programs().forEach(program -> out.println("  " + program.example()));
    }
}
