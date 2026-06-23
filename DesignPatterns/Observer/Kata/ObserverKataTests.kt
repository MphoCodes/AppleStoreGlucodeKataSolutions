package com.mphocodes.katas.observer.kata

import com.mphocodes.katas.testing.expectEquals

fun observerKataFailingTests() {
    val starter = ObserverKataStarter()
    expectEquals("implemented", starter.solve())
}
