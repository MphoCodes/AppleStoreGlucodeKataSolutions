package com.mphocodes.katas.testing

fun <T> expectEquals(expected: T, actual: T) {
    if (expected != actual) error("Expected <$expected> but was <$actual>")
}

fun expectTrue(actual: Boolean) {
    if (!actual) error("Expected true but was false")
}

fun expectFalse(actual: Boolean) {
    if (actual) error("Expected false but was true")
}
