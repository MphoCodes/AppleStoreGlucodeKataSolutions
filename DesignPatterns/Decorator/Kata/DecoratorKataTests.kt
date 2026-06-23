package com.mphocodes.katas.decorator.kata

import com.mphocodes.katas.testing.expectEquals

fun decoratorKataFailingTests() {
    val starter = DecoratorKataStarter()
    expectEquals("implemented", starter.solve())
}
