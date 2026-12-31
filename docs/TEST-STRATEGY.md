# Test strategy

## Who uses the toolbox

- **A person with a question** wants a right answer, and a clear sentence if they typed something wrong.
- **A learner** reads the code and believes it. So a wrong fact here spreads.
- **A contributor** wants to add a program without breaking the others.

## Risks

We test what would hurt these people. Every test names its risk as a JUnit tag, so `-Dgroups=R1-money` runs the tests of one risk.

| Risk | What could go wrong | How bad | Test class | Tests |
| --- | --- | --- | --- | --- |
| R1-money | A bill, a price or the change is wrong | High: people act on it | `ElectricityBillTest`, `CoinsTest`, `ParcelTest`, `TripTest` | 21 |
| R2-logic | A program is right for the easy example and wrong at the edges | High: nobody notices | `PalindromeTest`, `LetterCaseTest`, `NumbersTest`, `GrowingListTest`, `ShapesTest`, `DayTest` | 39 |
| R3-input | A typing mistake gives an answer to another question, or a page of errors | High: a wrong answer looks right | `AppTest` | 12 |
| R4-notes | A note gets lost or its letters are destroyed | High: it can't be brought back | `NotebookTest`, `AppTest` | 4 |
| R5-lessons | An example doesn't work, or a program is missing in the README | Medium: a learner gives up | `ToolboxTest` | 16 |
| R6-facts | We tell something about Java that isn't true | Medium: learners repeat it | `StringFactsTest`, `ClassFactsTest` | 7 |

The total is 99. A row of a data table counts as one test.

## Techniques, with an example from this repo

- **Boundary values.** `ElectricityBillTest` checks 30 and 31, 60 and 61, and so on, because a price step goes wrong exactly there. The expected values were worked out by hand, not copied from the program.
- **Equivalence classes.** `LetterCaseTest` has small letters, capital letters and everything else. The old program forgot the third class.
- **Decision table.** `ParcelTest` mixes heavy or light with small or large.
- **Negative tests.** `AppTest.explainsAWrongInput` has one row for each kind of mistake: nothing, text, too large, out of range, one word too many.
- **Examples as tests.** `ToolboxTest.exampleWorks` runs every example from the list, so an example can't become wrong.
- **A test for the docs.** `ToolboxTest.readmeIsUpToDate` compares the table in the README with the code.
- **Learning tests.** `StringFactsTest` doesn't test our code. It writes down how Java works, in a form that can't lie.

## Test levels

Nearly all tests are unit tests: they call one method and take a millisecond. `AppTest` runs the whole app, but with a list of words and a text in place of the keyboard and the screen. Nothing here needs a network.

## What we don't test, and why

- **`App.main`:** it is one line. The quick start in the README shows that it works.
- **The prices:** they are examples. In a real program they would come from the electricity company and need their own check.
- **Speed:** the largest input that the programs accept takes less than a second.

## When are we done

A change can be merged when `mvnw verify` passes: no failed test and no code rule broken. The same command runs on GitHub for each pull request.
