# Code guide

How the code in this repo is written, and why. The examples called "weak" come from the first version of this project, which was a folder of loose programs.

## Principles, and where to see them

| Principle | In one sentence | See it in |
| --- | --- | --- |
| Single responsibility | One class works out the bill, another one reads what a person typed, a third one prints. | `ElectricityBill`, `Arguments`, `App` |
| Don't repeat yourself | All programs read and check their input in the same place. | `Arguments` |
| Open for new things | A new shape is a new class. The code that uses an area stays as it is. | `Shape`, `Cylinder` |
| Composition over inheritance | A cylinder has a base and a trip has an engine. Neither of them is one. | `Cylinder`, `Trip` |
| Pass things in | The notebook gets its file from outside, so a test can use a temporary one. | `Notebook`, `Toolbox` |
| Data doesn't change | Records can't be changed after they are made. | `Parcel`, `Rectangle` |
| Data over code | The price steps are a table and not a chain of `if`. | `ElectricityBill` |
| Use what Java has | Java knows the days of the week and how to reverse a text. | `Day`, `Toolbox` |
| Fail fast and say why | A wrong input stops the program at once, with a sentence and an example. | `BadInputException` |
| Keep it simple | A program is a name, a line of text and a method. No framework needed. | `Program` |
| Arrange, act, assert | A test prepares, does one thing, then checks. | `GrowingListTest` |

`GrowingList` breaks "use what Java has" on purpose, to show how `ArrayList` works inside. In real work, take `ArrayList`.

## Weak code made better

### 1. Working something out is not printing it

Weak:

```java
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double radius = input.nextDouble();
    double area = pi * radius * radius;
    System.out.println("The area of the circle with radius " + radius + " is: " + area);
}
```

The only way to test this is to type a number and look at the screen. The same lines were in five programs.

Better, from `Circle`:

```java
public double area() {
    return Math.PI * radius * radius;
}
```

### 2. "Else" catches more than you think

Weak:

```java
if (ch >= 'a' && ch <= 'z') {
    System.out.println("Lowercase");
} else {
    System.out.println("Uppercase");
}
```

A 7 is not a small letter, so this program called it uppercase.

Better, from `LetterCase`:

```java
return Character.isUpperCase(first) ? UPPERCASE : NOT_A_LETTER;
```

Ask what is left for the last case, and test it.

### 3. A table is easier to check than a chain

Weak:

```java
} else if (units <= 120) {
    bill = 30 * priceUpTo30 + 30 * priceUpTo60 + (units - 60) * priceUpTo120;
    serviceCharge = 120;
} else if (units <= 180) {
    bill = 30 * priceUpTo30 + 30 * priceUpTo60 + 60 * priceUpTo120 + (units - 120) * priceUpTo180;
```

Each step repeats all steps before it. A new price means changes in many places, and `double` can't hold most cents exactly.

Better, from `ElectricityBill`:

```java
new Block(120, "51.95", "120"),
new Block(180, "52.60", "130"),
```

One line for each step, with `BigDecimal` for the money.

### 4. Don't write what Java knows

Weak:

```java
case 2 -> System.out.println("Tuesday");
case 3 -> System.out.println("Wednsday");
case 4 -> System.out.println("Thursday");
```

Can you see the mistake? It was there for a long time.

Better, from `Day`:

```java
DayOfWeek day = DayOfWeek.of(number);
```

### 5. Use the class that you wrote

Weak:

```java
public class CustomArrayList {
    private static int DEFUALT_SIZE = 10;
    ...
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
```

The lesson was called "generics", but the class held only `int`. And the example used the list of Java, so nobody saw if the own one worked.

Better, from `GrowingList` and `Primes`:

```java
public final class GrowingList<T> {

GrowingList<Integer> primes = new GrowingList<>();
```

### 6. Say a name once

Weak:

```java
File fo = new File("new-file.txt");
fo.createNewFile();
...
FileWriter fw = new FileWriter("basic.java.fileHandling.txt");
```

The program made one file and wrote into another. It also used the letters of the computer it ran on, so a note in Sinhala could turn into question marks on another one.

Better, from `Notebook`:

```java
Files.write(file, List.of(note), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
```

There is one `file`, and `Files` always uses UTF-8.

## Comments

Good names come first. A comment is for what the code can't say: a reason, a trap, or a surprise.

- A comment has at most 2 lines of 120 characters. The header above a class may have 5.
- It says why, not what.
- No history, no names, no dates, no code in comments, no notes for later.

Weak: `// Close the scanner to prevent resource leak`. It stood in five programs, always above the same line.

Better, from `DigitCounter`: `// "do" and not "while", because the number 0 has one digit too.` Without this comment, somebody would change it back.

## Rules that the build checks

Run all of them with `.\mvnw.cmd verify`, or without the tests: `.\mvnw.cmd verify -DskipTests`. A broken rule stops the build.

| Rule | Checked by |
| --- | --- |
| The format of the code. Fix it with `.\mvnw.cmd spotless:apply` | Spotless |
| No line above 120 characters | Checkstyle |
| Comments: at most 2 lines, headers 5, no code in comments, no notes for later | Checkstyle |
| No `Thread.sleep`, no `printStackTrace`, no empty or too general `catch` | Checkstyle |
| Methods up to 30 lines, 5 parameters and 8 paths | Checkstyle |
| No unused imports or variables, no numbers without a name in the main code | Checkstyle |
| No compiler warnings | the compiler, with `-Xlint:all` |

The rules are in [`config/checkstyle.xml`](../config/checkstyle.xml). Try it: write a comment with three lines and run the check.
