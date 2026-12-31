package dailycoding.text;

/** The three things that the first character of a text can be. */
public enum LetterCase {
    LOWERCASE("Lowercase"),
    UPPERCASE("Uppercase"),
    NOT_A_LETTER("Not a letter with a case");

    private final String label;

    LetterCase(String label) {
        this.label = label;
    }

    public static LetterCase of(String text) {
        int first = text.codePointAt(0);
        if (Character.isLowerCase(first)) {
            return LOWERCASE;
        }
        return Character.isUpperCase(first) ? UPPERCASE : NOT_A_LETTER;
    }

    public String label() {
        return label;
    }
}
