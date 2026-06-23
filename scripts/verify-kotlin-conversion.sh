#!/usr/bin/env bash
set -euo pipefail

expected_patterns=21
pattern_examples=$(find DesignPatterns -mindepth 2 -maxdepth 2 -name Example.kt | wc -l | tr -d ' ')
pattern_tests=$(find DesignPatterns -mindepth 2 -maxdepth 2 -name ExampleTest.kt | wc -l | tr -d ' ')
old_artifacts=$(find . -name .git -prune -o \( -name '*.swift' -o -name 'Package.swift' -o -name '*.xcworkspace' \) -print)

if [[ "$pattern_examples" != "$expected_patterns" ]]; then
  echo "Expected $expected_patterns Kotlin examples, found $pattern_examples" >&2
  exit 1
fi
if [[ "$pattern_tests" != "$expected_patterns" ]]; then
  echo "Expected $expected_patterns Kotlin tests, found $pattern_tests" >&2
  exit 1
fi
if [[ -n "$old_artifacts" ]]; then
  echo "Previous platform artifacts remain:" >&2
  echo "$old_artifacts" >&2
  exit 1
fi

echo "Kotlin kata conversion verified: $pattern_examples examples and $pattern_tests tests."
