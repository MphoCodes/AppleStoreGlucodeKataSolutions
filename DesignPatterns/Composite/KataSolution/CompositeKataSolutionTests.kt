package com.mphocodes.katas.composite.solution

import com.mphocodes.katas.testing.expectEquals

fun compositeSolutionTests() {
    val bundle = Bundle("Starter", listOf(Product("iPhone", 999.0), Product("Case", 49.0)))
    expectEquals(1048.0, bundle.price())
}
