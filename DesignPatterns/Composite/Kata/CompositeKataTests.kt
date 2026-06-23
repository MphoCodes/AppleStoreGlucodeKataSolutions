package com.mphocodes.katas.composite.kata

import com.mphocodes.katas.testing.expectEquals

fun compositeKataFailingTests() {
    val starter = CompositeKataStarter()
    expectEquals("implemented", starter.solve())
}
