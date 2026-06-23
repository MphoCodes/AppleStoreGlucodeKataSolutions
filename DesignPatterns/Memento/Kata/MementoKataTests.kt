package com.mphocodes.katas.memento.kata

import com.mphocodes.katas.testing.expectEquals

fun mementoKataFailingTests() {
    val starter = MementoKataStarter()
    expectEquals("implemented", starter.solve())
}
