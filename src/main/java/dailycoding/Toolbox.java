package dailycoding;

import dailycoding.days.Day;
import dailycoding.money.Coins;
import dailycoding.money.ElectricityBill;
import dailycoding.money.Engine;
import dailycoding.money.Parcel;
import dailycoding.money.Trip;
import dailycoding.notes.Notebook;
import dailycoding.numbers.DigitCounter;
import dailycoding.numbers.Fibonacci;
import dailycoding.numbers.Primes;
import dailycoding.shapes.Circle;
import dailycoding.shapes.Cylinder;
import dailycoding.shapes.Rectangle;
import dailycoding.shapes.Shape;
import dailycoding.shapes.Triangle;
import dailycoding.text.LetterCase;
import dailycoding.text.Palindrome;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** All programs, in the order of the lessons. It turns words into values and values into a sentence, nothing more. */
public final class Toolbox {

    private static final int MOST_UNITS = 100_000;
    private static final int MOST_RUPEES = 1_000_000;
    private static final int MOST_FIBONACCI = 100;
    private static final int LARGEST_PRIME = 10_000;
    private static final int DAYS = 7;
    private static final int LARGEST_DIGIT = 9;

    private final Notebook notebook;

    public Toolbox(Notebook notebook) {
        this.notebook = notebook;
    }

    public List<Program> programs() {
        return List.of(
                new Program(
                        "reverse hello world",
                        "StringBuilder",
                        args -> new StringBuilder(args.text()).reverse().toString()),
                new Program("palindrome Never odd or even", "loops, cleaning up input", this::palindrome),
                new Program(
                        "letter-case a",
                        "enum, if and else",
                        args -> LetterCase.of(args.word()).label()),
                new Program("count-digit 456787 7", "while, the % operator", this::countDigit),
                new Program("fibonacci 7", "lists, BigInteger", this::fibonacci),
                new Program("primes 20", "generics, a list built by hand", this::primes),
                new Program("area circle 3", "interface, records, switch", this::area),
                new Program("perimeter 4 5", "methods on a record", this::perimeter),
                new Program("cylinder 2 10", "composition", this::cylinder),
                new Program("day 7", "java.time, switch", this::day),
                new Program("coins 18", "arrays, division with rest", this::coins),
                new Program("electricity-bill 75", "BigDecimal, boundaries", this::electricityBill),
                new Program("parcel 40 30 20 2.5", "business rules", this::parcel),
                new Program("trip electric 120 50", "enum with values, composition", this::trip),
                new Program("note Buy milk", "files, UTF-8, exceptions", this::note));
    }

    public Optional<Program> find(String name) {
        return programs().stream()
                .filter(program -> program.name().equals(name))
                .findFirst();
    }

    private String palindrome(Arguments args) {
        return Palindrome.is(args.text()) ? "Yes, it reads the same from both sides." : "No, it is different.";
    }

    private String countDigit(Arguments args) {
        int number = args.wholeNumber(0, Integer.MAX_VALUE);
        int digit = args.wholeNumber(0, LARGEST_DIGIT);
        int count = DigitCounter.count(number, digit);
        return "The digit " + digit + " is there " + count + " time(s).";
    }

    private String fibonacci(Arguments args) {
        return Fibonacci.first(args.wholeNumber(1, MOST_FIBONACCI)).toString();
    }

    private String primes(Arguments args) {
        return Primes.upTo(args.wholeNumber(1, LARGEST_PRIME)).toString();
    }

    private String area(Arguments args) {
        Shape shape = switch (args.word()) {
            case "circle" -> new Circle(args.size());
            case "rectangle" -> new Rectangle(args.size(), args.size());
            case "triangle" -> new Triangle(args.size(), args.size());
            default -> throw new BadInputException("Please use circle, rectangle or triangle.");
        };
        return "The area is " + twoDecimals(shape.area()) + ".";
    }

    private String perimeter(Arguments args) {
        return "The perimeter is " + twoDecimals(new Rectangle(args.size(), args.size()).perimeter()) + ".";
    }

    private String cylinder(Arguments args) {
        return "The volume is " + twoDecimals(new Cylinder(new Circle(args.size()), args.size()).volume()) + ".";
    }

    private String day(Arguments args) {
        return Day.describe(args.wholeNumber(1, DAYS));
    }

    private String coins(Arguments args) {
        return String.join(", ", Coins.change(args.wholeNumber(1, MOST_RUPEES)));
    }

    private String electricityBill(Arguments args) {
        return "The bill is " + ElectricityBill.forUnits(args.wholeNumber(0, MOST_UNITS)) + " rupees.";
    }

    private String parcel(Arguments args) {
        Parcel parcel = new Parcel(args.size(), args.size(), args.size(), args.size());
        return "You pay for " + parcel.paidKilos() + " kg: " + parcel.price() + " rupees.";
    }

    private String trip(Arguments args) {
        Trip trip = new Trip(Engine.named(args.word()), args.size());
        return "The trip costs " + twoDecimals(trip.cost(args.size())) + " rupees.";
    }

    private String note(Arguments args) {
        notebook.add(args.text());
        return "Your notes:\n- " + String.join("\n- ", notebook.all());
    }

    // Without Locale.ROOT, a computer with German settings would print 28,27.
    private static String twoDecimals(double number) {
        return String.format(Locale.ROOT, "%.2f", number);
    }
}
