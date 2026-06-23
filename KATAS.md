# Apple Store: Kotlin Design Pattern Katas

## Overview

This collection of katas helps you understand and apply classic design patterns in the Apple Store domain using Kotlin.

Each copied kata PR adds a dedicated folder under `DesignPatterns/<PatternName>` with three sections:

- `Article`: Kotlin article/example code and checks.
- `Kata`: starter code plus intentionally failing kata checks for learners to complete.
- `KataSolution`: one possible Kotlin solution plus passing checks.

The converted repository also keeps the consolidated solution files in `DesignPatterns/AppleStore*/Example.kt` and `ExampleTest.kt`.

## Running The Main Solution Checks

```bash
./scripts/run-kata-tests.sh
```

## Working A Kata

1. Read `DesignPatterns/<PatternName>/Article/<PatternName>Article.md`.
2. Open `DesignPatterns/<PatternName>/Kata/<PatternName>Kata.md`.
3. Implement the starter code in `Kata/<PatternName>KataCode.kt`.
4. Use `Kata/<PatternName>KataTests.kt` as the failing checks to make pass.
5. Compare with `KataSolution` only after attempting the exercise.

The kata check functions are intentionally not wired into the main runner so `main` can still verify the converted solutions cleanly.
