package com.mphocodes.katas.memento.solution

import com.mphocodes.katas.testing.expectEquals

fun mementoSolutionTests() {
    val cart = Cart(); cart.add("iphone"); val saved = cart.save(); cart.add("case"); cart.restore(saved)
    expectEquals(listOf("iphone"), cart.currentItems())
}
