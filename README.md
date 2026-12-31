# Daily Coding

![Hacktoberfest banner with the words Ready, Set, Hack](./fallfest-banner.png)

A toolbox of 15 small Java programs for everyday questions: how high is the electricity bill, which coins do I give back, what does it cost to send this parcel. Each one teaches something about Java, and each one has tests, because a small program with a wrong result is worse than none. It is also a friendly place for a first pull request, during [Hacktoberfest](https://hacktoberfest.com) or any other month.

You will practise Java from loops to interfaces, tests that find mistakes at the edges, clear messages for wrong input, and code rules that a tool checks.

## What you need

| Tool | Check it with |
| --- | --- |
| [Java JDK 17 or newer](https://adoptium.net) | `java -version` |
| [Git](https://git-scm.com/downloads) | `git --version` |

You don't need to install Maven, because the Maven wrapper in this project downloads it. Any editor works, for example [IntelliJ IDEA](https://www.jetbrains.com/idea/), [Eclipse](https://eclipseide.org) or [VS Code](https://code.visualstudio.com/docs/languages/java).

## Quick start

Windows PowerShell:

```powershell
git clone https://github.com/Malitthh/hacktoberfest-coding.git
cd hacktoberfest-coding
.\mvnw.cmd -q compile exec:java "-Dexec.args=coins 18"
```

macOS, Linux or Git Bash:

```bash
git clone https://github.com/Malitthh/hacktoberfest-coding.git
cd hacktoberfest-coding
./mvnw -q compile exec:java "-Dexec.args=coins 18"
```

The first start takes a minute or two because it downloads the libraries. With a new Java version you may see some lines that start with `WARNING`. They come from Maven, not from the program. You should see:

```
1 x 10, 1 x 5, 1 x 2, 1 x 1
```

Run the tests:

```powershell
.\mvnw.cmd verify
```

You should see:

```
Tests run: 99, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## The programs

To run one, put its example after `-Dexec.args=`. Without `-Dexec.args`, you get this list on the screen. Read them from top to bottom: the later ones build on the earlier ones.

| Example | What you practise | Code |
| --- | --- | --- |
| `reverse hello world` | StringBuilder | [Toolbox](src/main/java/dailycoding/Toolbox.java) |
| `palindrome Never odd or even` | loops, cleaning up input | [Palindrome](src/main/java/dailycoding/text/Palindrome.java) |
| `letter-case a` | enum, if and else | [LetterCase](src/main/java/dailycoding/text/LetterCase.java) |
| `count-digit 456787 7` | while, the % operator | [DigitCounter](src/main/java/dailycoding/numbers/DigitCounter.java) |
| `fibonacci 7` | lists, BigInteger | [Fibonacci](src/main/java/dailycoding/numbers/Fibonacci.java) |
| `primes 20` | generics, a list built by hand | [Primes](src/main/java/dailycoding/numbers/Primes.java) |
| `area circle 3` | interface, records, switch | [Shape](src/main/java/dailycoding/shapes/Shape.java) |
| `perimeter 4 5` | methods on a record | [Rectangle](src/main/java/dailycoding/shapes/Rectangle.java) |
| `cylinder 2 10` | composition | [Cylinder](src/main/java/dailycoding/shapes/Cylinder.java) |
| `day 7` | java.time, switch | [Day](src/main/java/dailycoding/days/Day.java) |
| `coins 18` | arrays, division with rest | [Coins](src/main/java/dailycoding/money/Coins.java) |
| `electricity-bill 75` | BigDecimal, boundaries | [ElectricityBill](src/main/java/dailycoding/money/ElectricityBill.java) |
| `parcel 40 30 20 2.5` | business rules | [Parcel](src/main/java/dailycoding/money/Parcel.java) |
| `trip electric 120 50` | enum with values, composition | [Trip](src/main/java/dailycoding/money/Trip.java) |
| `note Buy milk` | files, UTF-8, exceptions | [Notebook](src/main/java/dailycoding/notes/Notebook.java) |

- `area` knows `circle` with a radius, and `rectangle` and `triangle` with a width and a height.
- `parcel` takes length, width and height in cm, then the weight in kg.
- `trip` takes `petrol` or `electric`, the km, and the price of one litre or one unit.
- `note` adds a line to `notes.txt` in this folder and shows all notes.
- The prices are examples for practice and not the prices of today.

Some facts about Java aren't programs but tests: [StringFactsTest](src/test/java/dailycoding/facts/StringFactsTest.java) and [ClassFactsTest](src/test/java/dailycoding/facts/ClassFactsTest.java). Change a line, guess the result, and run them.

## Walk the product first

Do this by hand once. Then you know what the tests do, and why.

1. Run `coins 18`, then `coins 29`. Can you find a way with fewer coins?
2. Run `coins`, `coins ten` and `coins 0`. Does each message tell you what to do?
3. Work out the bill for 31 units on paper, with the prices in `ElectricityBill`. Then run `electricity-bill 31`.
4. Run `electricity-bill 30` too. Why does one more unit cost about 100 rupees?
5. Run `letter-case 7`. The first version of this program answered "Uppercase".
6. Run `parcel 50 40 30 1`. The parcel weighs 1 kg, so why do you pay for 12?

## How it is laid out

```
src/main/java/dailycoding/
  App          runs one program, or shows the list
  Toolbox      all programs: turns words into values, and values into a sentence
  Program      one entry of the toolbox
  Arguments    reads and checks what a person typed
  text/ numbers/ shapes/ days/ money/ notes/     the code that knows the answer
src/test/java/dailycoding/      the tests, in the same folders, and facts/ about Java
config/checkstyle.xml           the code rules
docs/                           the test strategy and the code guide
```

The classes in the topic folders never print and never read the keyboard. That is why a test can use them directly.

## Daily commands

On macOS and Linux, use `./mvnw` in place of `.\mvnw.cmd`.

| I want to | Command |
| --- | --- |
| See all programs | `.\mvnw.cmd -q compile exec:java` |
| Run one program | `.\mvnw.cmd -q compile exec:java "-Dexec.args=day 7"` |
| Run everything that GitHub runs | `.\mvnw.cmd verify` |
| Run only the tests | `.\mvnw.cmd test` |
| Run the tests of one risk | `.\mvnw.cmd test "-Dgroups=R1-money"` |
| Run one class | `.\mvnw.cmd test "-Dtest=CoinsTest"` |
| Check only the code rules | `.\mvnw.cmd verify -DskipTests` |
| Fix the formatting | `.\mvnw.cmd spotless:apply` |

## Write your first program

Let's add `fahrenheit 30`, which turns degrees Celsius into Fahrenheit.

**1. Start with the test.** Which values do you know for sure? Water freezes at 32 and boils at 212, and at -40 both scales are equal. Make the file `src/test/java/dailycoding/numbers/FahrenheitTest.java`:

```java
package dailycoding.numbers;

import static org.assertj.core.api.Assertions.assertThat;

import dailycoding.Risk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Tag(Risk.LOGIC)
class FahrenheitTest {

    @ParameterizedTest
    @DisplayName("Known points on both scales match")
    @CsvSource({"0, 32", "100, 212", "-40, -40"})
    void turnsCelsiusIntoFahrenheit(int celsius, long expected) {
        assertThat(Fahrenheit.of(celsius)).isEqualTo(expected);
    }
}
```

**2. Write the code** in `src/main/java/dailycoding/numbers/Fahrenheit.java`:

```java
package dailycoding.numbers;

/** The temperature scale that people use in the United States. */
public final class Fahrenheit {

    private static final double STEP = 1.8;
    private static final int FREEZING_POINT = 32;

    private Fahrenheit() {}

    public static long of(int celsius) {
        return Math.round(celsius * STEP + FREEZING_POINT);
    }
}
```

Run `.\mvnw.cmd test "-Dtest=FahrenheitTest"`. Then make it fail on purpose: change 1.8 to 1.9 and run it again. A test that you never saw fail proves nothing. Change it back.

**3. Put it in the toolbox.** Open `Toolbox.java`. Add this line below the one with `"primes 20"`:

```java
                new Program("fahrenheit 30", "rounding", this::fahrenheit),
```

Then add the smallest and the largest value that you accept, below `LARGEST_DIGIT`:

```java
    private static final int COLDEST = -273;
    private static final int HOTTEST = 10_000;
```

And the method, above the one with the name `area`. Your editor adds the import of `Fahrenheit`.

```java
    private String fahrenheit(Arguments args) {
        return Fahrenheit.of(args.wholeNumber(COLDEST, HOTTEST)) + " degrees Fahrenheit";
    }
```

**4. Show it.** Add a row to the table above, below `primes 20`, and an example to `ToolboxTest`. If you forget the row, a test reminds you. Then run `.\mvnw.cmd verify`.

## Learning path

From easy to hard.

1. **More coins.** Add the 20 rupee coin. *Good looks like:* you change the expected values in the test first and see it fail. Then you change one line in `Coins`.
2. **A leap year program.** `leap-year 2028` says yes or no. *Good looks like:* your test has 2028, 2027, 2100 and 2000, and you can say what each of them finds.
3. **A square.** Let `area` know `square 4`. *Good looks like:* you can explain why you did or didn't make a class for it.
4. **Delete a note.** `note` can only add. *Good looks like:* you decide first how a person names the note to delete, and what happens with a wrong name. Then you write the tests.
5. **A list that you can loop over.** Let `GrowingList` implement `Iterable`. *Good looks like:* `for (String item : list)` works in a test, also for an empty list.
6. **Ask before you answer.** Let the app ask for the values when they are missing. *Good looks like:* `Toolbox` and everything below it stays as it is.

## If something goes wrong

- **`java` is not found or `JAVA_HOME` is not set:** install the JDK, then open a new terminal.
- **`release version 17 not supported`:** your Java is older than 17. Check `java -version`.
- **`Unknown lifecycle phase "18"`:** the quotes are missing. Write `"-Dexec.args=coins 18"` with the quotes around all of it.
- **A note in Sinhala or Tamil becomes `??`:** Windows changes the letters on the way from the terminal to Java. The notebook itself keeps every language, as `NotebookTest` shows.
- **`readmeIsUpToDate` fails:** the table of programs above and `Toolbox` are different. Change one of them.
- **`format violations`:** run `.\mvnw.cmd spotless:apply`.

## Read more

- [Test strategy](docs/TEST-STRATEGY.md): the risks, the techniques and what isn't tested
- [Code guide](docs/CODE-GUIDE.md): the principles, the rules, and weak code made better
- [Learn Java](https://dev.java/learn/) on dev.java, and the [W3Schools Java tutorial](https://www.w3schools.com/java/)
- [JUnit](https://docs.junit.org/current/), [AssertJ](https://assertj.github.io/doc/), [Checkstyle](https://checkstyle.org) and [Spotless](https://github.com/diffplug/spotless/tree/main/plugin-maven)

## Contributing and contact

Pull requests are welcome, also small ones. Please read [CONTRIBUTING.md](CONTRIBUTING.md) first. For a question, see [CONTACT.md](CONTACT.md). Thank you to all [contributors](https://github.com/Malitthh/hacktoberfest-coding/graphs/contributors).
