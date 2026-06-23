package com.mphocodes.katas.visitor.kata

import com.mphocodes.katas.testing.expectEquals

fun visitorKataFailingTests() {
    val starter = VisitorKataStarter()
    expectEquals("implemented", starter.solve())
}
