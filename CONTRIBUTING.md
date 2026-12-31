# Contributing

Thank you for helping. A small pull request is the easiest to review, and one program is enough.

1. Fork this repository on GitHub.
2. Clone your fork, with your own user name in the address: `git clone https://github.com/<your-user-name>/hacktoberfest-coding.git`
3. Go into the folder and create a branch: `git checkout -b my-change`
4. Make your change. For a new program, follow "Write your first program" in the [README](README.md).
5. Run `.\mvnw.cmd verify` on Windows, or `./mvnw verify` on macOS and Linux. It must end with `BUILD SUCCESS`.
6. Commit: `git add .` and then `git commit -m "feat: add a leap year program"`
7. Push: `git push origin my-change`
8. Open a pull request from your branch to `master` of this repository.

If you add a test, change the numbers in the README and in the [test strategy](docs/TEST-STRATEGY.md) too.

## Ideas that fit

A program answers a question that people have in daily life, or shows one idea of Java. It has tests, and an example that works. If the toolbox has something close to it, make that better.

During Hacktoberfest, sign up on [hacktoberfest.com](https://hacktoberfest.com) first, so that your pull request counts.

## Names

| What | How | Example |
| --- | --- | --- |
| Package | one word in small letters | `money` |
| Class, record, interface, enum | a noun, each word with a capital letter | `ElectricityBill` |
| Method | a verb or a question, the first word in small letters | `describe`, `isPrime` |
| Variable | what it holds, the first word in small letters | `inThisBlock` |
| Constant | capital letters with `_` | `TAX_PER_UNIT` |
| Test class | the class with `Test` at the end | `CoinsTest` |
| Program | small letters with `-` | `electricity-bill` |

More about the style is in the [code guide](docs/CODE-GUIDE.md). A tool checks most of it.

## Commit messages

Start with one of these words, then say what you did:

- `feat:` a new program or a new ability
- `fix:` a bug is gone
- `test:` only tests
- `docs:` only texts
- `refactor:` better code that does the same
