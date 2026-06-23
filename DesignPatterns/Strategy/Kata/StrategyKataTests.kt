package com.mphocodes.katas.strategy.kata

import com.mphocodes.katas.testing.expectEquals

fun strategyKataFailingTests() {
    val starter = StrategyKataStarter()
    expectEquals("implemented", starter.solve())
}
