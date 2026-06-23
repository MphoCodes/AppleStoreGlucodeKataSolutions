package com.mphocodes.katas.abstractfactory.kata

import com.mphocodes.katas.testing.expectEquals

fun abstractfactoryKataFailingTests() {
    val starter = AbstractFactoryKataStarter()
    expectEquals("implemented", starter.solve())
}
