package com.mphocodes.katas.bridge.kata

import com.mphocodes.katas.testing.expectEquals

fun bridgeKataFailingTests() {
    val starter = BridgeKataStarter()
    expectEquals("implemented", starter.solve())
}
