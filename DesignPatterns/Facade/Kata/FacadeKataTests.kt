package com.mphocodes.katas.facade.kata

import com.mphocodes.katas.testing.expectEquals

fun facadeKataFailingTests() {
    val starter = FacadeKataStarter()
    expectEquals("implemented", starter.solve())
}
