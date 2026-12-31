package dailycoding;

/** A person typed something that the program can't use. The message is for that person, so it says what to change. */
public class BadInputException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BadInputException(String message) {
        super(message);
    }
}
