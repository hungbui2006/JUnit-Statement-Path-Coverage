# JUnit Statement and Path Coverage

A small Java project used to demonstrate statement coverage and path coverage with JUnit 5.

## Program

`NumberCounter.countPositiveNumbers(first, second)` receives exactly two integers, iterates over them with an enhanced `for` loop, and uses an `if` statement to count values greater than zero.

Example output when running the main method:

```text
Number of positive values: 1
```

## Run the program

Requirements: JDK 17+ and Maven 3.8+.

```bash
mvn compile
java -cp target/classes com.example.coverage.NumberCounter
```

## Run JUnit tests

```bash
mvn test
```

## Coverage test suites

- `NumberCounterStatementTest`: executes both outcomes of the conditional so every executable statement in the method is exercised.
- `NumberCounterPathTest`: exercises all four feasible combinations of the two `if` decisions (true/true, true/false, false/true, false/false).

The path analysis is finite because this example deliberately processes exactly two input values. For an unbounded loop, exhaustive path coverage is generally not finite.

GitHub Actions is configured in `.github/workflows/maven.yml` to run the Maven test suite on pushes and pull requests to `main`.
