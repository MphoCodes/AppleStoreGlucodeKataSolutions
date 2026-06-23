package com.mphocodes.katas.builder.kata

import com.mphocodes.katas.testing.expectEquals

fun builderKataFailingTests() {
    val starter = BuilderKataStarter()
    expectEquals("implemented", starter.solve())
}
