package com.mphocodes.katas.prototype.kata

import com.mphocodes.katas.testing.expectEquals

fun prototypeKataFailingTests() {
    val starter = PrototypeKataStarter()
    expectEquals("implemented", starter.solve())
}
