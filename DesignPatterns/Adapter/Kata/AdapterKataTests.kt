package com.mphocodes.katas.adapter.kata

import com.mphocodes.katas.testing.expectEquals

fun adapterKataFailingTests() {
    val starter = AdapterKataStarter()
    expectEquals("implemented", starter.solve())
}
