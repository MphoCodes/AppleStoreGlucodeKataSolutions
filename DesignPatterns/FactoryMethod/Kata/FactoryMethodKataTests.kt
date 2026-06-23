package com.mphocodes.katas.factorymethod.kata

import com.mphocodes.katas.testing.expectEquals

fun factorymethodKataFailingTests() {
    val starter = FactoryMethodKataStarter()
    expectEquals("implemented", starter.solve())
}
