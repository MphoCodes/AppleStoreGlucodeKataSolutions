package com.mphocodes.katas.iterator.kata

import com.mphocodes.katas.testing.expectEquals

fun iteratorKataFailingTests() {
    val starter = IteratorKataStarter()
    expectEquals("implemented", starter.solve())
}
