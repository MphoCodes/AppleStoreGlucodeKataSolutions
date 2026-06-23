# Apple Store Kata Solutions in Kotlin

This fork converts the Apple Store kata solutions from the previous package layout into Kotlin/JVM knowledge and executable kata checks.

## What Is Included

- 21 design-pattern solution folders under `DesignPatterns/`.
- One Kotlin implementation file per pattern: `Example.kt`.
- One Kotlin test file per pattern: `ExampleTest.kt`.
- A lightweight test runner with no external test dependency.
- Additional Kotlin idiom examples under `OtherPatterns/`.

## Run Tests

```bash
./scripts/run-kata-tests.sh
```

The script uses `kotlinc` from PATH when available. On this machine it also falls back to Android Studio's bundled compiler.

## Verify Conversion

```bash
./scripts/verify-kotlin-conversion.sh
```

## Learning Path

See [KOTLIN_LEARNING_PATH.md](KOTLIN_LEARNING_PATH.md).
