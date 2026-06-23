package com.mphocodes.katas.chain.kata

import com.mphocodes.katas.testing.expectEquals

fun chainKataFailingTests() {
    val starter = ChainOfResponsibilityKataStarter()
    expectEquals("implemented", starter.solve())
}
