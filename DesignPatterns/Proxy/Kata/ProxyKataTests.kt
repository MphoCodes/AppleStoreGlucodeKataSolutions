package com.mphocodes.katas.proxy.kata

import com.mphocodes.katas.testing.expectEquals

fun proxyKataFailingTests() {
    val starter = ProxyKataStarter()
    expectEquals("implemented", starter.solve())
}
